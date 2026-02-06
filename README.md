# 📺 YouTube UI Automation — Selenium + TestNG

This project is a Selenium WebDriver + TestNG automation suite that validates different sections of YouTube using UI tests.
It uses a reusable **Wrappers** class for common actions like clicking, waiting, and fetching elements to keep tests clean and stable.

Tests are executed using Gradle.

---

# 🛠 Tech Stack

* Java
* Selenium WebDriver
* TestNG
* Gradle
* ChromeDriver
* Explicit Waits + Wrapper utilities

---

# ▶️ How to Run

From the project root folder:

```
./gradlew.bat build
```

This command compiles the project and runs all TestNG test cases.

Test reports are generated under:

```
build/reports/tests/test/index.html
```

---

# 🧪 Test Cases Covered

## ✅ testCase01 — About Page Check

* Open YouTube.com
* Verify correct URL is loaded
* Click **About** from the sidebar footer
* Print the About page message content

---

## ✅ testCase02 — Movies Tab Validation

* Open YouTube Movies/Films tab
* Go to **Top Selling** section
* Scroll carousel to the extreme right
* Pick the last movie card
* Soft assert that:

  * Category is one of → Comedy / Animation / Drama
  * Rating badge is **A (Mature)**

---

## ✅ testCase03 — Music Playlist Check

* Open YouTube Music tab
* Locate first featured playlist section
* Get the **rightmost playlist name**
* Extract track count
* Soft assert that total tracks ≤ 50

---

## ✅ testCase04 — Latest News Posts

* Open YouTube News tab
* Locate **Latest News Posts**
* Read first 3 posts
* Print:

  * Title
  * Body text
  * Likes count (0 if not present)
* Compute total likes across all 3 posts

---

# 🧱 Framework Design Notes

* Reusable wrapper methods handle:

  * waits
  * clicks
  * text extraction
  * list fetching
* Explicit waits used to handle dynamic YouTube loading
* Soft assertions used where multiple validations are needed in one test
* No locator or logic shortcuts — follows real UI behavior

---

## 🤝 Contributions

Not open for contributions yet, but ideas, improvements, and suggestions are welcome.

---

## 📎 Author

**Tejaswini Thambabathula**
Learning automation, testing, and SDET workflow building.

