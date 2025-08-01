\# REMWASTE QA Automation Challenge

This project includes a simple and complete QA automation solution for a locally hosted full-stack application. It covers both \*\*UI\*\* and \*\*API\*\* test automation, along with test documentation and setup instructions.

\#\# 📁 Project Structure

REMWASTE/  
 │  
 ├── Automation Testing/  
 │ ├── API Test Automation/ \# API automation with Postman & Newman  
 │ │ └── Remwaste API Tests.postman\_collection.json  
 │ ├── UI Test Automation/ \# UI automation with Selenium (Java)  
 │ │ └── UIAutoRemwaste/  
 │  
 ├── To-Do/ \# Sample data or project-related tasks (if applicable)  
 │  
 ├── remwaste-backend/ \# Express.js backend with login and CRUD APIs  
 ├── remwaste-frontend/ \# React frontend (Login, Todo UI)  
 │  
 ├── Documents/  
 │ ├── REMWASTE QA Automation Challenge – Test Plan \_ Strategy  
 │ └── README.md

\#\# 🧪 Technologies Used

\- \*\*Java \+ Selenium\*\* (UI Testing)

\- \*\*Postman \+ Newman CLI\*\* (API Testing)

\- \*\*Node.js \+ Express\*\* (Backend)

\- \*\*React\*\* (Frontend)

\#\# 🚀 How to Run

\#\#\# 1️⃣ Start the Backend & Frontend Servers

\> 🛠️ \*\*Make sure Node.js and npm are installed and working.\*\*

1\. Open the folders \`remwaste-backend\` and \`remwaste-frontend\` in any IDE (preferably \*\*VS Code\*\*).

2\. Open terminals inside each folder.

3\. Run the following command inside both:

   \`\`\`bash

   npm start

* Backend will run on: `http://localhost:5000`  
* Frontend will run on: `http://localhost:3000`

### **2️⃣ UI Test Automation (Selenium \+ Java)**

📋 **Prerequisites**

* Java JDK (17 or above)  
* Maven  
* Chrome Browser  
* ChromeDriver (same version as Chrome, added to PATH)  
* IntelliJ IDEA or any compatible Java IDE

🏁 **How to Run**

1. Import the folder `UI Test Automation/UIAutoRemwaste` from `Automation Testing`.  
2. Make sure required dependencies are in `pom.xml`.  
3. Run the test cases from your IDE.

✅ **Covered Test Cases**

* Login (valid & invalid)  
* Create Todo  
* Edit Todo  
* Delete Todo  
* Assertions on UI changes

### **3️⃣ API Test Automation (Postman \+ Newman)**

📋 **Prerequisites**

* [Postman](https://www.postman.com/)  
* Newman (install via npm)

🔧 **Install Newman globally**

npm install \-g newman

▶️ **Run the Tests**

newman run "Automation Testing/API Test Automation/Remwaste API Tests.postman\_collection.json"

✅ **Covered Endpoints**

* `POST /login`  
* `GET /todos`  
* `POST /todos`  
* `PUT /todos/:id`  
* `DELETE /todos/:id`

🧪 Positive and negative test cases are covered.

## **📄 Test Documentation**

`Full test strategy and plan are documented in:`

`` - 📁 `REMWASTE/Documents/REMWASTE QA Automation Challenge – Test Plan _ Strategy` ``

`- 🌐 [View on Google Docs](https://docs.google.com/document/d/1y6V4uqPuJmt5YPWhXmBMKbgIPxTcJYskAz-jv8li-2Q/edit?usp=sharing)`

Includes:

* Test Strategy \+ Plan  
* Tools used  
* Scope & coverage  
* Assumptions  
* How to run the tests

## **✅ Requirements Checklist**

| Area | Implemented | Notes |
| ----- | ----- | ----- |
| UI Automation | ✅ Yes | Login \+ Full Todo flow |
| API Automation | ✅ Yes | Full CRUD \+ Auth |
| Test Documentation | ✅ Yes | Strategy \+ Setup |
| Code Structure | ✅ Yes | Clear file/folder separation |
| Bonus: CI / Coverage | ❌ No | Not implemented |

## **🧠 Notes**

* All services run **locally only**.  
* Backend authentication is based on **one hardcoded user**.  
* No external databases or CI/CD pipelines were used.

## **📬 Author**

**Dilusha M.**