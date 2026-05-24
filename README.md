# Hospital Management System

A full-stack Hospital Management System built with Java Servlets, JSP, MySQL, HTML, CSS, JavaScript, Bootstrap, and Apache Tomcat 10.1.

## Features

- Admin, doctor, and staff authentication
- Session-based protected dashboard
- Patient management: add, view, edit, delete, search
- Doctor management: add, view, edit, delete, search
- Appointment management: book, update status, cancel, delete
- Medical records management: diagnosis, prescription, treatment, notes
- Billing management: generate bills and calculate totals
- Department management
- Responsive Bootstrap UI with sidebar and top navbar

## Project Structure

```text
HospitalManagementSystem/
├── src/main/java/com/hospital/
│   ├── controller/
│   ├── dao/
│   ├── model/
│   └── util/
├── src/main/webapp/
│   ├── css/
│   ├── js/
│   ├── index.jsp
│   ├── login.jsp
│   ├── dashboard.jsp
│   ├── patients.jsp
│   ├── doctors.jsp
│   ├── appointments.jsp
│   ├── medical-records.jsp
│   ├── billing.jsp
│   ├── departments.jsp
│   └── WEB-INF/
│       ├── web.xml
│       └── jspf/
├── database/
│   └── hospital_db.sql
├── pom.xml
└── README.md
```

## Files and Where They Belong

- `pom.xml` at the project root.
- `DBConnection.java` in `src/main/java/com/hospital/util/`.
- Model classes in `src/main/java/com/hospital/model/`.
- DAO classes in `src/main/java/com/hospital/dao/`.
- Servlet and filter classes in `src/main/java/com/hospital/controller/`.
- JSP pages in `src/main/webapp/`.
- Shared JSP fragments in `src/main/webapp/WEB-INF/jspf/`.
- `web.xml` in `src/main/webapp/WEB-INF/`.
- MySQL script in `database/hospital_db.sql`.

## Database Setup

1. Open MySQL Workbench.
2. Import `database/hospital_db.sql`.
3. Confirm the database name is `hospital_db`.
4. Set your local MySQL password using one of these options:
   - Add `HOSPITAL_DB_USERNAME=hospital_app` and `HOSPITAL_DB_PASSWORD=Hospital@123` as system environment variables, or
   - Start Tomcat with `-Dhospital.db.username=hospital_app -Dhospital.db.password=Hospital@123`

If you prefer a quick local edit, you can also replace the database username and password in `src/main/java/com/hospital/util/DBConnection.java`.

The script creates the tables below:
- `users`
- `departments`
- `patients`
- `doctors`
- `appointments`
- `medical_records`
- `bills`

It also inserts a sample admin user:
- Username: `admin`
- Password: `admin123`
- Role: `ADMIN`

## Run the Project in VS Code with Apache Tomcat

### Option 1: Build and deploy the WAR manually

1. Open the project folder in VS Code.

2. Run:

```bash
mvn clean package
```

3. Copy the generated WAR from `target/HospitalManagementSystem.war` to Tomcat's `webapps` folder.
4. Start Tomcat on Windows:

```bat
apache-tomcat\bin\startup.bat
```

5. Open the app in the browser:

```text
http://localhost:8080/HospitalManagementSystem
```

### Option 2: Use the Tomcat extension in VS Code

1. Install a Tomcat extension in VS Code.
2. Add the built WAR or project to the Tomcat server.
3. Start the server from VS Code.
4. Open the deployed app URL from the server output.

## Login

Use the sample admin credentials after importing the database:

- Username: `admin`
- Password: `admin123`

## Notes

- The app uses `PreparedStatement` for database access.
- Protected pages require a valid session.
- Logout invalidates the session and returns to the login page.
- The project is designed for Tomcat 10.1 with `jakarta.servlet` APIs.
