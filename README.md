# Java Servlets & Web Applications

Server-side Java web applications built using **Java Servlets**, HTML/CSS forms, and **Apache Tomcat**. This repository demonstrates HTTP request-response handling, servlet lifecycle management, and multi-domain web modules.

## 📂 Modules Included

* **`MultiDomainServlets`:** Multi-endpoint servlet architecture handling distinct business workflows.
* **`garage`:** Automobile service and garage management request-processing module.
* **`plumber`:** Service booking and form-handling module for plumbing services.
* **`user-info`:** User registration and profile submission module processing HTML form inputs.
* **`servlet-request-processing`:** Demonstrations of `GenericServlet`, `HttpServlet`, `@WebServlet` annotations, `doGet`/`doPost` methods, and file/form data handling.

## 🛠 Tech Stack

* **Backend:** Java, Java Servlets (`HttpServlet`, `GenericServlet`), `@WebServlet`
* **Frontend:** HTML5, CSS3
* **Server & Tools:** Apache Tomcat, Apache Maven, IntelliJ IDEA

## 🚀 How to Deploy & Run

1. Clone the repository:
   ```bash
   git clone https://github.com/Pallavikt/servlet.git
   ```
2. Open the desired module in **IntelliJ IDEA**.
3. Configure **Apache Tomcat** (Smart Tomcat or Local Tomcat Server) with the project's `webapp` directory.
4. Start the server and access the mapped `@WebServlet` URLs via your browser (e.g., `http://localhost:8080/<context-path>/`).
