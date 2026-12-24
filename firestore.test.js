const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// 1. Unauthenticated access denied everywhere
test("Unauthenticated user cannot read or write users, custom_cards, or leaderboard", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(unauthDb.collection("leaderboard").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("custom_cards").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Anon",
      targetExam: "SSC CGL",
      streakDays: 1,
      totalBookmarks: 0,
      customCardsCount: 0,
      averageAccuracy: 0,
      testsCompleted: 0,
      createdAt: now,
      updatedAt: now,
    })
  );
});

// 2. Owner backup create + partial update matching CloudSyncRepository.kt
test("Owner can create and update private backup; immutable fields and ghost fields rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);
  const updated = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      targetExam: "UPSC Prelims",
      streakDays: 5,
      totalBookmarks: 12,
      customCardsCount: 2,
      averageAccuracy: 84,
      testsCompleted: 7,
      bookmarkIds: ["ca_1", "job_ssc_cgl"],
      createdAt: created,
      updatedAt: created,
    })
  );

  // Valid partial update (mirrors CloudSyncRepository)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Alice",
      targetExam: "SSC CGL",
      streakDays: 6,
      totalBookmarks: 15,
      customCardsCount: 3,
      averageAccuracy: 88,
      testsCompleted: 8,
      bookmarkIds: ["ca_1", "job_ssc_cgl", "gk_1"],
      updatedAt: updated,
    })
  );

  // Reject mutating immutable createdAt
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: updated,
      updatedAt: updated,
    })
  );

  // Reject ghost field / @DocumentId 'id'
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      extraRole: "admin",
      updatedAt: updated,
    })
  );

  // Reject accuracy > 100
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      averageAccuracy: 105,
      updatedAt: updated,
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      streakDays: 7,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject listing /users collection
  await assertFails(aliceDb.collection("users").get());
});

// 3. Cross-user isolation on /users/{uid} and custom_cards
test("User cannot read or write another user's backup or custom_cards", async () => {
  const now = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const db = context.firestore();
    await db.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      targetExam: "RRB NTPC",
      streakDays: 3,
      totalBookmarks: 4,
      customCardsCount: 1,
      averageAccuracy: 70,
      testsCompleted: 2,
      bookmarkIds: ["b1"],
      createdAt: now,
      updatedAt: now,
    });
    await db
      .collection("users")
      .doc(BOB_UID)
      .collection("custom_cards")
      .doc("card_1")
      .set({
        userId: BOB_UID,
        cardType: "FLASHCARD",
        deck: "Polity",
        frontOrQuestion: "Article 21?",
        backOrExplanation: "Right to Life",
        updatedAt: now,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).update({ streakDays: 99, updatedAt: now })
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("custom_cards").get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("custom_cards")
      .doc("card_1")
      .delete()
  );
});

// 4. Owner custom_cards create, list, update, delete & validation
test("Owner can manage custom_cards; invalid cardType rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 2000);
  const cardRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("custom_cards")
    .doc("card_1");

  await assertSucceeds(
    cardRef.set({
      userId: ALICE_UID,
      cardType: "MCQ",
      deck: "History",
      frontOrQuestion: "Battle of Plassey year?",
      backOrExplanation: "1757",
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("custom_cards").get()
  );

  await assertSucceeds(
    cardRef.update({
      cardType: "FLASHCARD",
      deck: "Modern History",
      frontOrQuestion: "Battle of Plassey?",
      backOrExplanation: "23 June 1757",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Invalid cardType enum rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("custom_cards")
      .doc("card_2")
      .set({
        userId: ALICE_UID,
        cardType: "NOTES",
        deck: "History",
        frontOrQuestion: "Invalid",
        backOrExplanation: "Type",
        updatedAt: now,
      })
  );

  await assertSucceeds(cardRef.delete());
});

// 5. Leaderboard: signed-in read & orderBy query, owner-only write, non-PII only
test("Leaderboard allows signed-in ordered query and owner-only valid writes", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("leaderboard").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      targetExam: "SSC CGL",
      accuracyPercent: 91,
      streakDays: 12,
      testsCompleted: 14,
      updatedAt: now,
    })
  );

  // Matches CloudSyncRepository.observeLeaderboard()
  await assertSucceeds(
    bobDb
      .collection("leaderboard")
      .orderBy("accuracyPercent", "desc")
      .limit(25)
      .get()
  );

  // Bob cannot overwrite Alice's leaderboard entry
  await assertFails(
    bobDb.collection("leaderboard").doc(ALICE_UID).update({
      accuracyPercent: 10,
      updatedAt: now,
    })
  );

  // Reject PII field (email) on leaderboard
  await assertFails(
    bobDb.collection("leaderboard").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      email: "bob@example.com",
      targetExam: "SSC CGL",
      accuracyPercent: 80,
      streakDays: 4,
      testsCompleted: 5,
      updatedAt: now,
    })
  );

  // Reject invalid accuracyPercent > 100
  await assertFails(
    bobDb.collection("leaderboard").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      targetExam: "SSC CGL",
      accuracyPercent: 150,
      streakDays: 4,
      testsCompleted: 5,
      updatedAt: now,
    })
  );
});
