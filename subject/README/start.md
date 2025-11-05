# Store Inventory Project - Getting Started 🚀

**Important:** Read this file completely before starting your project.

---

## 📋 Quick Overview

You will:

1. ✅ Accept the Gitee invitation (within 48 hours)
2. ✅ Clone the project repository
3. ✅ Create your personal branch (student-id)
4. ✅ Work on your project with regular commits
5. ✅ Push your completed work

---

## 🎯 Step-by-Step Instructions

### Step 1: Accept Gitee Invitation ⏰

**Deadline: Within 48 hours of receiving the invitation**

1. Click on the invitation link
2. Accept the invitation to join the project repository

⚠️ **CRITICAL:** If you don't accept within 48 hours, you will not be able to submit your project! (and you will lose point :''''( ))

---

### Step 2: Clone the Repository 💻

Once you've accepted the invitation:

```bash
# Clone the project repository
git clone git@gitee.com/....

# Navigate into the repository folder
cd java-project-01
```

**Note:** Your professor will provide the exact repository URL.

**⚠️ IMPORTANT: Project Structure**

Inside the `java-project-01` repository, you MUST create your project folder named **exactly** `StoreInventory`:

```bash
# After cloning, create your project folder
mkdir StoreInventory
cd StoreInventory
```

**🔴 CRITICAL: Project Name**

- Your project folder MUST be named `StoreInventory` (capital S, capital I)
- ❌ NOT `storeinventory`, `store-inventory`, `StoreInventory-Final`, or any other name
- ✅ ONLY `StoreInventory`
- **Penalty: -10 points if the project name is incorrect!**

---

### Step 3: Create Your Personal Branch 🌿

**IMPORTANT:** Each student must work on their own branch named with their student ID.

```bash
# Create and switch to your branch (replace with YOUR actual student ID)
git checkout -b YOUR-STUDENT-ID

# Example: If your student ID is "202300000"
git checkout -b 202300000
```

**Branch Naming Rules:**

- ✅ Use ONLY your student ID number
- ✅ No prefix, no suffix, just the ID
- ✅ Numbers only
- ✅ No spaces or special characters

**Examples:**

- ✅ `202300000`
- ✅ `202301234`
- ✅ `202305678`
- ❌ `student-202300000` (wrong: has prefix)
- ❌ `202300000-final` (wrong: has suffix)
- ❌ `my-branch` (wrong: not your ID)

---

### Step 4: Start Working on Your Project 💪

Now you're ready to code!

Create your project structure inside `StoreInventory/`:

```
java-project-01/                    ← Repository (already exists)
└── StoreInventory/                 ← Your project folder (YOU create this)
    ├── src/
    │   └── main/
    │       └── java/
    │           └── com/
    │               └── store/
    │                   ├── models/
    │                   ├── services/
    │                   ├── utils/
    │                   └── Main.java
    ├── pom.xml
    ├── .gitignore
    └── README.md (your project documentation)
```

**Remember:**

- ✅ Repository name: `java-project-01` (given by professor)
- ✅ Your project folder: `StoreInventory` (YOU create this - exact name required!)
- ❌ Wrong names will lose 10 points

---

### Step 5: Commit Regularly! 📝

**🔴 CRITICAL: Your commits are part of your grade (15 points)!**

### Why Commits Matter

Professor Baptiste will review:

- ✅ Your commit frequency (minimum 10 commits)
- ✅ Your commit messages (must be in English)
- ✅ Project evolution through commits

**Good commit practices:**

```bash
# After creating Product class
git add src/main/java/com/store/models/Product.java
git commit -m "Add Product class with validation"

# After implementing InventoryService
git add src/main/java/com/store/services/InventoryService.java
git commit -m "Implement InventoryService with add/remove methods"

# After fixing a bug
git add src/main/java/com/store/services/OrderService.java
git commit -m "Fix stock deduction bug in processOrder method"
```

### Commit Message Rules

**✅ GOOD Commit Messages (English):**

- `"Add Product class with validation"`
- `"Implement OrderService processOrder method"`
- `"Fix bug in loyalty points calculation"`
- `"Add input validation to Customer constructor"`
- `"Create Main class with demo scenarios"`

**❌ BAD Commit Messages:**

- `"update"` (not descriptive)
- `"可颂"` (not in English)
- `"asdfasdf"` (meaningless)
- `"final"` (not descriptive)
- `"changes"` (too vague)

### How Often Should You Commit?

**Commit after:**

- ✅ Completing a class
- ✅ Implementing a method
- ✅ Fixing a bug
- ✅ Adding a feature
- ✅ Any working checkpoint

**Rule of thumb:** If you've written 20+ lines of code that work, commit it!

**Minimum:** +10 meaningful commits throughout the project

---

### Step 6: Push Your Work to Gitee 🚀

After each coding session, push your commits:

```bash
# Check what branch you're on
git branch

# Push your branch to Gitee (replace with YOUR student ID)
git push origin YOUR-STUDENT-ID

# Example:
git push origin 202300000
```

**Push frequency:**

- At least once per day when working
- After completing major features
- Before taking a break
- When you're done for the day

**Benefits of pushing regularly:**

- ✅ Your work is backed up
- ✅ Professor can see your progress
- ✅ You won't lose work if computer fails

---

## ⚠️ Important Warnings

### 1. Never Work on the `main` Branch ❌

```bash
# ❌ WRONG - Don't do this!
git checkout main
git commit -m "my changes"

# ✅ CORRECT - Always work on your branch
git checkout 202300000
git commit -m "Add Product class"
```

### 2. Don't Forget .gitignore 📁

Create a `.gitignore` file to exclude unnecessary files:

```gitignore
# Compiled class files
*.class
target/

# IDE files
.idea/
*.iml
.vscode/
.DS_Store

# Maven files
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
```

### 3. Commit Messages Must Be in English 🇬🇧

**Why?** Professional software development uses English.

**If you use Chinese commit messages:**

- ❌ You will lose points (see GRADING_RUBRIC.md)

### 4. Commit Regularly, Not Once at the End ⏰

**❌ BAD:**

```
Day 1: [no commits]
Day 2: [no commits]
Day 3: [no commits]
Day 4: "Initial commit - complete project"
```

**✅ GOOD:**

```
Day 1: "Add Product and Customer classes"
Day 1: "Implement Product validation"
Day 2: "Add InventoryService"
Day 2: "Implement addProduct and removeProduct methods"
Day 3: "Add OrderService"
Day 3: "Implement order processing logic"
Day 4: "Add Main class with demo scenarios"
Day 4: "Fix bug in stock deduction"
```

---

## 🎯 Complete Workflow Example

Here's a typical workflow:

```bash
# Day 1: Setup
git clone https://gitee.com/[url]/java-project-01.git
cd java-project-01
git checkout -b 202300000

# Create your project folder (MUST be named StoreInventory!)
mkdir StoreInventory
cd StoreInventory

# Create initial structure inside StoreInventory
mkdir -p src/main/java/com/store/{models,services,utils}
git add .
git commit -m "Create initial project structure"
git push origin 202300000

# Day 2: Start coding
# ... write Product.java ...
git add StoreInventory/src/main/java/com/store/models/Product.java
git commit -m "Add Product class with validation"
git push origin 202300000

# ... write Customer.java ...
git add StoreInventory/src/main/java/com/store/models/Customer.java
git commit -m "Add Customer class with loyalty points"
git push origin 202300000

# Day 3: Continue coding
# ... write InventoryService.java ...
git add StoreInventory/src/main/java/com/store/services/InventoryService.java
git commit -m "Implement InventoryService with CRUD operations"
git push origin 202300000

# Day 4: Bug fixes
# ... fix a bug ...
git add StoreInventory/src/main/java/com/store/services/OrderService.java
git commit -m "Fix stock deduction bug in processOrder"
git push origin 202300000

# Final day: Complete
cd StoreInventory
git add .
git commit -m "Add comprehensive test scenarios in Main"
git push origin 202300000
```

---

## 📊 Grading Related to Git (15 Points Total)

From [GRADING_RUBRIC.md](GRADING_RUBRIC.md):

**Git Workflow & Version Control: 15 points**

- **Commit Frequency:**

  - 10+ commits: Full credit
  - 7-9 commits: Partial credit
  - 4-6 commits: Low credit
  - <4 commits: No credit

- **Commit Quality:**

  - All messages in English: Required
  - Messages are clear and descriptive: Required

- **Project Evolution Understanding:**
  - Professor can follow your development process
  - Commits show logical progression
  - Each commit represents meaningful work

**Remember:** This is 15% of your grade!

---

## ✅ Pre-Submission Checklist

Before considering your project complete:

### Git Checklist

- [ ] Working on my personal branch (my student ID: `202300000`)
- [ ] At least 10 meaningful commits
- [ ] All commit messages in English
- [ ] All commit messages are descriptive
- [ ] Pushed all commits to Gitee
- [ ] .gitignore is configured

### Code Checklist

- [ ] All required classes implemented
- [ ] All required methods implemented
- [ ] Code compiles without errors
- [ ] Main.java demonstrates all features
- [ ] Input validation working
- [ ] README.md written

### Final Check

- [ ] Read [GRADING_RUBRIC.md](GRADING_RUBRIC.md)
- [ ] Checked all requirements met
- [ ] Tested everything works
- [ ] Pushed final version

---

## 🆘 Common Issues & Solutions

### Issue 1: "I forgot to create my branch"

**Solution:**

```bash
# Check current branch
git branch

# If you're on main, create your branch now
git checkout -b YOUR-STUDENT-ID

# Example:
git checkout -b 202300000

# Your commits will come with you
```

### Issue 2: "I can't push to Gitee"

**Possible causes:**

1. Didn't accept invitation → Go accept it
2. Wrong repository URL → Check with professor
3. Not on your branch → Run `git checkout YOUR-STUDENT-ID`
4. Authentication issue → Configure Git credentials

### Issue 3: "I made commits with Chinese messages"

**Solution:**
You can change your last commit message:

```bash
git commit --amend -m "New message in English"
git push origin YOUR-STUDENT-ID --force
```

**⚠️ Only do this if you haven't pushed yet, or be very careful!**

### Issue 4: "I accidentally worked on main branch"

**Solution:**

```bash
# Create your branch from current position
git checkout -b YOUR-STUDENT-ID

# Example:
git checkout -b 202300000

# Push your branch
git push origin YOUR-STUDENT-ID
```

---

## 📞 Need Help?

**If you're stuck with Git:**

1. Check this README again
2. Search online: "git [your problem]"
3. Ask classmates
4. Contact professor during office hours

**If you're stuck with coding:**

1. Read [WHAT_TO_BUILD.md](WHAT_TO_BUILD.md)
2. Check the examples in that file
3. Review the requirements
4. Ask for help

---

## 🎓 Summary

**The 5 Essential Steps:**

1. ✅ **Accept invitation** (within 48 hours)
2. ✅ **Clone repository**
3. ✅ **Create your branch** (just your student ID: `202300000`)
4. ✅ **Commit regularly** (minimum 10 commits, English messages)
5. ✅ **Push your work**

**Remember:**

- Branch name = ONLY your student ID (e.g., `202300000`)
- Commit often (after each feature/class/fix)
- Write clear commit messages in English
- Push regularly (daily when working)
- Work only on your branch, never on `main`

**Your commits tell a story of how you built the project. Make it a good story!** 📖

---

**Good luck with your project! 🚀💪**
