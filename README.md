# 📊 Web Data Extraction & JSON Automation using Selenium (Gradle)

## 📌 Project Description
This project automates web data extraction from dynamic websites using Selenium WebDriver and stores the extracted data in structured JSON format using the Jackson library. It covers real-world scenarios like pagination handling, table data extraction, and file generation.

---

## 🚀 Tech Stack
- Java  
- Selenium WebDriver  
- TestNG  
- Gradle  
- Jackson (for JSON processing)  

---

## 📂 Framework Design
- TestNG-based execution  
- Wrapper methods for reusable actions  
- Data handling using:
  - ArrayList & HashMap (TestCase01)  
  - POJO classes (TestCase02)  
- JSON serialization using Jackson  

---

## ✅ Test Scenarios Covered

### 🔹 testCase01: Hockey Teams Data Extraction
- Navigate to **"Hockey Teams: Forms, Searching and Pagination"**  
- Iterate through table data across **4 pages**  
- Extract:
  - Team Name  
  - Year  
  - Win % (only if < 40%)  
- Store data in ArrayList and processed using HashMap

📦 JSON Output (`hockey-team-data.json`):
- Epoch Time of Scrape  
- Team Name  
- Year  
- Win %  

---

### 🔹 testCase02: Oscar Winning Films Data Extraction
- Navigate to **"Oscar Winning Films"**  
- Click each year and extract **Top 5 movies**  
- Identify:
  - Best Picture Winner (`isWinner = true`)

👉 Data is stored using a **POJO class**, improving:
- Code readability  
- Type safety  
- Maintainability 

📦 JSON Output (`oscar-winner-data.json`):
- Epoch Time of Scrape  
- Year  
- Title  
- Nomination  
- Awards  
- isWinner  

- Assert file is created and not empty  

---

## ⚙️ Key Concepts Used
- Web scraping using Selenium  
- Pagination handling  
- Table data extraction
- POJO-based data modeling
- Dynamic navigation  
- JSON file creation using Jackson  
- Data structures (ArrayList, HashMap)  
- File validation using TestNG  

---

## ▶️ How to Run (Gradle)

1. Clone the repository  
2. Open project in IntelliJ / Eclipse  
3. Build the project: ./gradlew build
4. Run tests:./gradlew test


---

## 📁 Output Files
Generated in `/output` directory:
- `hockey-team-data.json`  
- `oscar-winner-data.json`  

---

## ⚠️ Challenges Handled
- Pagination across multiple pages  
- Dynamic table parsing  
- Handling external website delays/captcha  
- JSON file generation and validation  

---

## 📸 Output
- Structured JSON files generated successfully  
- Data filtered and stored correctly  
- TestNG assertions passed  

---

## 👨‍💻 Author
Shubham Mamde  

---

## ⭐ Note
This project demonstrates real-world automation involving web scraping, data processing, and JSON file handling using Selenium.
