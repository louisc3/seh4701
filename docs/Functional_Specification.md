# Functional Specification
## Online Electric Vehicle Seminar Registration System

**Version:** 2.0
**Date:** 22 April 2026
**Course:** SEHS4701 Advanced Information Systems Development
**Group:** B01_G06

**Team Members:**
*   CHENG Bing Hong Kent (24044918S)
*   CHENG Ho Man (24060353S)
*   FONG Chung Kan (24059643S) - Leader
*   HUNG King Ho (24045141S)
*   LI Yuguang (24060501S)
*   NG Wai Hang (24049674S)

---

## 1. Introduction

### 1.1 Purpose
The purpose of this document is to specify the functional requirements and design for the Online Electric Vehicle Seminar Registration System. This web application is developed for one of China's largest electric vehicle manufacturers to manage customer memberships, showcase electric vehicle features, and handle seminar registrations efficiently.

### 1.2 Project Scope
The project scope includes the development of a web-based application using the J2EE architecture, specifically leveraging the Spring Boot framework. The system provides a user-friendly interface for customers to register, verify their email, view vehicle details, and book seminar seats. It also includes an administrative dashboard for monitoring registrations and a backend MySQL database to store all related data securely.

### 1.3 Intended Audience
*   **Client Management:** To review the proposed system features and business rules.
*   **Development Team:** To guide the implementation of the Spring Boot application and database schema.
*   **Quality Assurance:** To serve as a basis for creating User Acceptance Test (UAT) cases.

---

## 2. Overall Description

### 2.1 Project Perspective
The client requires a centralized online platform to promote their electric vehicles and engage with potential buyers through seminars. Currently, there is a need for an automated system to handle registrations, manage seat capacities, and communicate with customers via email. This system streamlines the process, providing real-time status updates, waitlist automation, and a seamless user experience.

### 2.2 Product Functions
The web application performs the following main functions:
1.  **Customer Membership Registration:** Capture user details, verify emails via a 6-digit code, and create profiles with SHA-256 hashed passwords.
2.  **Electric Vehicle Feature Description:** Display at least 5 EV models with detailed specifications, pricing, and seminar dates.
3.  **Electric Vehicle Seminar Registration:** Allow users to book 1-2 seats, manage waitlists automatically, and handle cancellations.
4.  **Online Enquiry for Seminar Registration:** Enable users to search their registration history up to one year ago.
5.  **Email Acknowledgement:** Send automated emails for verification, welcome, successful registrations, cancellations, and waitlist promotions.
6.  **Administrative Dashboard:** Provide an overview of total customers, vehicles, registrations, and waitlist counts.

### 2.3 Operating Environment
*   **Frontend:** Modern web browsers (Chrome, Firefox, Safari, Edge) with HTML5/CSS3/JavaScript.
*   **Backend Framework:** Java Spring Boot 3.2.0 (J2EE concepts).
*   **Database:** MySQL Server 8.0.
*   **Server:** Apache Tomcat (embedded in Spring Boot).

---

## 3. Business Rules

The system operates under the following business rules to ensure data integrity and proper workflow:

| ID | Function | Business Rule | Remark |
| :--- | :--- | :--- | :--- |
| BR-01 | Membership Registration | Customer type must be selected as either "Company" or "Personal". | Mandatory field during sign-up. |
| BR-02 | Membership Registration | A one-time 6-digit code must be sent to the provided email for verification before account activation. | Ensures email validity. |
| BR-03 | Membership Registration | The verified email address will be used as the unique login ID for the system. | Prevents duplicate accounts. |
| BR-04 | Security | User passwords must be hashed using the SHA-256 algorithm before being stored in the database. | Enhances security. |
| BR-05 | EV Description | The system must display at least 5 different types of electric vehicles. | Minimum product showcase requirement. |
| BR-06 | EV Description | Each EV listing must include Model Number, Description, Picture, Feature Functions, Unit Price, and Seminar Date with maximum seat capacity. | Standardized product information. |
| BR-07 | Seminar Registration | Only registered and logged-in customers can access the seminar registration function. | Guest users are restricted to viewing EV descriptions only. |
| BR-08 | Seminar Registration | Customers can only register for upcoming (future) seminars. | Past seminars are locked for registration. |
| BR-09 | Seminar Registration | A customer can reserve a maximum of 2 seats per registration. | Prevents bulk booking by a single user. |
| BR-10 | Seminar Registration | If the number of available seats is sufficient, the registration status is set to "Success". | Immediate confirmation. |
| BR-11 | Seminar Registration | If the seminar has reached its maximum seat capacity, new registrations are placed in a "Wait" status. | Waitlist management. |
| BR-12 | Seminar Cancellation | Customers are allowed to cancel their existing seminar registrations. | Status changes to "Cancel". |
| BR-13 | Waitlist Promotion | Upon a cancellation, the system automatically promotes the next eligible customer in the "Wait" queue to "Success" status. | First-come, first-served basis. |
| BR-14 | Online Enquiry | Customers can only search and view their own seminar registration history. | Data privacy protection. |
| BR-15 | Online Enquiry | The search history is limited to records from the past one year. | Performance optimization. |
| BR-16 | Email Notification | A verification email with a 6-digit code must be sent during registration. | Email validation. |
| BR-17 | Email Notification | A welcome email must be sent upon successful email verification. | Welcome email. |
| BR-18 | Email Notification | An email must be sent when a seminar registration achieves "Success" or "Wait" status. | Booking confirmation. |
| BR-19 | Email Notification | An email must be sent to confirm a cancelled seminar registration. | Cancellation receipt. |
| BR-20 | Email Notification | An email must be sent to a customer when their status changes from "Wait" to "Success". | Waitlist promotion notification. |

---

## 4. UI Design

The User Interface (UI) design for the Online Electric Vehicle Seminar Registration System focuses on providing a clean, intuitive, and mobile-responsive experience for customers. The design follows a modern aesthetic suitable for a leading electric vehicle manufacturer, utilizing a dark theme with glass-morphism elements.

### 4.1 Key Screens and Layouts

#### 4.1.1 Home Page & EV Feature Description
*   **Purpose:** To showcase the available electric vehicle models and attract users to register for seminars.
*   **Layout:**
    *   **Header:** Company logo, Navigation Menu (Home, Seminars, Sign In, Get Started).
    *   **Hero Banner:** High-quality visual with a "Browse Seminars" call-to-action (CTA).
    *   **EV Listing Section:** A grid view displaying EV models. Each card includes:
        *   Picture of the EV (or fallback icon).
        *   Model Number and brief Description.
        *   Key Feature Functions.
        *   Unit Price.
        *   Upcoming Seminar Date and available seats.
    *   **Footer:** Links to Terms & Conditions, Privacy Policy, and Contact Us.

#### 4.1.2 Customer Membership Registration & Verification
*   **Purpose:** To capture user details, create a new membership profile, and verify the email address.
*   **Layout:**
    *   **Registration Form:**
        *   Customer Type (Radio buttons: Company / Personal).
        *   Name (First Name, Last Name).
        *   Telephone Number.
        *   Email Address (used as Login ID).
        *   Password and Confirm Password.
    *   **Verification Screen:** A dedicated page to enter the 6-digit one-time code sent to the user's email.
    *   **Action Buttons:** "Create Account", "Verify Email".

#### 4.1.3 Seminar Registration (Logged-in Users)
*   **Purpose:** To allow registered users to book seats for upcoming EV seminars.
*   **Layout:**
    *   **Seminar Selection:** Users click "Register" from the vehicle catalog.
    *   **Seat Reservation:** A selector to choose the number of seats (1 or 2).
    *   **Confirmation Summary:** Displays the selected seminar details and user information before final submission.
    *   **Action Button:** "Confirm Registration".
    *   **Status Display:** After submission, a clear message indicates the status ("Success" or "Wait").

#### 4.1.4 Online Enquiry & Registration Management
*   **Purpose:** To let users view their past and upcoming registrations, and manage current bookings.
*   **Layout:**
    *   **Registration List:** A table showing the user's seminar history (up to one year ago). Columns include Seminar Date, EV Model, Status (Success, Wait, Cancel), and Action.
    *   **Action Area:** For upcoming seminars with "Success" or "Wait" status, a "Cancel Registration" button is available.
    *   **Cancellation Confirmation:** A pop-up modal asking for confirmation to prevent accidental cancellations.

#### 4.1.5 Administrative Dashboard
*   **Purpose:** To provide administrators with an overview of system usage and registrations.
*   **Layout:**
    *   **Statistics Cards:** Total Customers, Total Registrations, Total Vehicles, and Waitlist Count.
    *   **Tabbed Data Tables:** Recent Registrations, Customer List, and Seminar List.

#### 4.1.6 Chatbot Interface
*   **Purpose:** To provide instant assistance and answer common queries regarding EVs and seminar registrations.
*   **Layout:**
    *   **Floating Widget:** A persistent chat icon in the bottom right corner of the screen.
    *   **Chat Window:** Opens upon clicking the widget. Displays a welcome message and suggested topics.
    *   **Input Area:** Text box for users to type their questions, with a send button.

---

## 5. Database Design

The database design for the Online Electric Vehicle Seminar Registration System is structured to support the core functionalities: customer management, EV cataloging, and seminar registrations. The relational database is implemented using MySQL and accessed via Spring Data JPA (Hibernate) in the Spring Boot backend.

### 5.1 Entity Relationship Diagram (ERD) Overview

![Entity Relationship Diagram](erd.png)

The system consists of three primary entities:
1.  **Customer:** Stores user profiles and authentication details.
2.  **ElectricVehicle:** Contains the catalog of EV models available for seminars.
3.  **SeminarRegistration:** Links Customers to ElectricVehicles, tracking booking status and seat reservations.

### 5.2 Data Dictionary

#### Table: Customer
Stores registered user information. The `Email` field serves as the unique login identifier.

| Field Name | Data Type | Allow Null | Description |
| :--- | :--- | :--- | :--- |
| CustomerId | INT (Auto Increment) | No | Primary Key. Unique identifier for the customer. |
| CustomerType | VARCHAR(20) | No | Type of customer: 'Company' or 'Personal'. |
| FirstName | VARCHAR(50) | No | Customer's first name. |
| LastName | VARCHAR(50) | No | Customer's last name. |
| Telephone | VARCHAR(20) | No | Contact phone number. |
| Email | VARCHAR(100) | No | Unique email address used for login and communication. |
| PasswordHash | VARCHAR(255) | No | Password hashed using SHA-256 algorithm for secure authentication. |
| IsVerified | BOOLEAN | No | Indicates if the email has been verified via the 6-digit code. Default is FALSE. |
| VerificationCode | VARCHAR(6) | Yes | Temporary 6-digit code for email verification. |
| CreatedAt | DATETIME | No | Timestamp of account creation. |

#### Table: ElectricVehicle
Stores details of the electric vehicle models showcased online.

| Field Name | Data Type | Allow Null | Description |
| :--- | :--- | :--- | :--- |
| VehicleId | INT (Auto Increment) | No | Primary Key. Unique identifier for the EV model. |
| ModelNumber | VARCHAR(50) | No | Unique model number (e.g., 'EV-Sedan-X1'). |
| Description | TEXT | No | Detailed description of the vehicle. |
| PictureUrl | VARCHAR(255) | Yes | URL path to the vehicle's image. |
| FeatureFunctions | TEXT | No | Key features (e.g., 'Autopilot, 500km Range'). |
| UnitPrice | DECIMAL(10, 2) | No | Price of the vehicle. |
| SeminarDate | DATETIME | No | Scheduled date and time for the seminar related to this EV. |
| MaxSeats | INT | No | Maximum number of seats available for the seminar. |
| CurrentSeats | INT | No | Current number of confirmed seats reserved. |

#### Table: SeminarRegistration
Tracks the booking records, linking customers to specific EV seminars.

| Field Name | Data Type | Allow Null | Description |
| :--- | :--- | :--- | :--- |
| RegistrationId | INT (Auto Increment) | No | Primary Key. Unique identifier for the registration record. |
| CustomerId | INT | No | Foreign Key referencing `Customer.CustomerId`. |
| VehicleId | INT | No | Foreign Key referencing `ElectricVehicle.VehicleId`. |
| SeatsReserved | INT | No | Number of seats booked (1 or 2). |
| Status | VARCHAR(20) | No | Current status: 'Success', 'Wait', or 'Cancel'. |
| RegistrationDate | DATETIME | No | Timestamp when the booking was made. |

---

## 6. System Diagram and Workflow

The system architecture follows a modern web application design, utilizing a frontend interface communicating with a backend API, supported by a relational database and external services for email functionalities.

### 6.1 Logical System Architecture

![System Architecture Diagram](architecture.png)

The architecture is divided into three main tiers:
1.  **Presentation Tier (Client):** The web browser interface where customers interact with the system. It includes the UI components for registration, browsing EVs, and the chatbot widget.
2.  **Application Tier (Server):** The Spring Boot backend (J2EE architecture). It handles business logic, authentication (SHA-256 hashing), data validation, and communicates with the database via Spring Data JPA (Hibernate). It also integrates with an SMTP server (FastMail) for sending emails.
3.  **Data Tier (Database):** The MySQL database storing all persistent data (Customers, EVs, Registrations).

### 6.2 Process Workflow: Seminar Registration

![Workflow Diagram](workflow.png)

The following workflow describes the process of a customer registering for an EV seminar, including the handling of seat capacity and waitlists.

| Step | Input / Action | Description | Output / Result | Performed By |
| :--- | :--- | :--- | :--- | :--- |
| 1. Login | User credentials (Email, Password) | Customer logs into the system. | Authentication token generated. | Customer |
| 2. Browse Seminars | Select 'Seminars' menu | System retrieves upcoming seminars from the database. | List of available EV seminars displayed. | System |
| 3. Select Seminar | Choose specific EV seminar | Customer selects a seminar and specifies the number of seats (1 or 2). | Registration request initiated. | Customer |
| 4. Check Capacity | Registration request data | Backend API checks the `ElectricVehicle` table to compare `CurrentSeats` + requested seats against `MaxSeats`. | Capacity status determined. | System (API) |
| 5a. Process 'Success' | Capacity available | If seats are available, the system creates a record with status 'Success' and increments `CurrentSeats`. | Registration saved as 'Success'. | System (API) |
| 5b. Process 'Wait' | Capacity full | If requested seats exceed available capacity, the system creates a record with status 'Wait'. | Registration saved as 'Wait'. | System (API) |
| 6. Send Email | Registration record | System triggers an email notification to the customer confirming their status ('Success' or 'Wait'). | Acknowledgement email sent. | System (SMTP) |
| 7. Display Result | API response | UI updates to show the final registration status to the user. | Confirmation message displayed. | System (UI) |

### 6.3 Process Workflow: Seminar Cancellation and Waitlist Promotion

This workflow details the automated process when a customer cancels a 'Success' registration, triggering the promotion of a waitlisted user.

| Step | Input / Action | Description | Output / Result | Performed By |
| :--- | :--- | :--- | :--- | :--- |
| 1. Initiate Cancellation | Select 'Cancel' on a 'Success' record | Customer requests to cancel an existing successful registration. | Cancellation request sent to API. | Customer |
| 2. Update Status | Cancellation request | System updates the specific `SeminarRegistration` record status to 'Cancel'. | Record status changed to 'Cancel'. | System (API) |
| 3. Send Cancel Email | Cancelled record | System sends an email confirming the cancellation to the customer. | Cancellation email sent. | System (SMTP) |
| 4. Check Waitlist | Freed seats | System queries the database for the oldest 'Wait' records for the same `VehicleId` that fit within the newly available seats. | Next eligible waitlist record(s) identified. | System (API) |
| 5. Promote Waitlist | Eligible 'Wait' record | System updates the identified record's status from 'Wait' to 'Success'. | Record status changed to 'Success'. | System (API) |
| 6. Send Promotion Email | Promoted record | System sends an email to the promoted customer notifying them of their new 'Success' status. | Status change email sent. | System (SMTP) |

---

## 7. System Functions

This section details the specific functionalities of the Online Electric Vehicle Seminar Registration System, outlining the processes, logic, and validations required for each feature.

### 7.1 Customer Membership Registration

#### 7.1.1 Description
Allows new users to create an account by providing their personal or company details. The system enforces email verification to ensure communication channels are valid before activating the account.

#### 7.1.2 Process & Logic
1.  **Input Form:** The user navigates to the registration page and fills in the required fields (Customer Type, First Name, Last Name, Telephone, Email, Password).
2.  **Validation:** The system validates the input data. The raw password is hashed using SHA-256 before storage.
3.  **Verification Code Generation:** Upon submitting valid data, the backend generates a random 6-digit verification code.
4.  **Email Dispatch:** The system sends an email containing the 6-digit code to the provided email address.
5.  **Code Entry:** The user is prompted to enter the received code on the verification screen.
6.  **Account Activation:** The backend verifies the entered code against the generated code. If they match, the `IsVerified` flag in the `Customer` table is set to TRUE, and the account is activated.
7.  **Welcome Email:** A final acknowledgement email is sent confirming successful registration.

#### 7.1.3 Validation Rules
*   **Email:** Must be a valid format and unique in the `Customer` table.
*   **Password:** Stored as a SHA-256 hash in the database. The system uses a custom `SHA256Util` utility class for hashing.
*   **Customer Type:** Must be explicitly selected as 'Company' or 'Personal'.
*   **Verification Code:** Must exactly match the 6-digit code generated and sent to the user's email.

### 7.2 Electric Vehicle Feature Description

#### 7.2.1 Description
Displays a catalog of electric vehicle models available for upcoming seminars. This section is accessible to both guest users and logged-in customers.

#### 7.2.2 Process & Logic
1.  **Data Retrieval:** The system queries the `ElectricVehicle` table to fetch all active EV models.
2.  **Display:** The UI renders the retrieved data, presenting each EV with its Model Number, Description, Picture, Feature Functions, Unit Price, Seminar Date, Max Seats, and Available Seats.
3.  **Call to Action:** For logged-in users, a "Register" button is displayed next to each EV. For guest users, a "Sign In" button is shown, redirecting them to the authentication page.

### 7.3 Electric Vehicle Seminar Registration

#### 7.3.1 Description
Enables registered customers to book seats for upcoming EV seminars. The system manages seat capacity, assigning 'Success' or 'Wait' statuses based on availability.

#### 7.3.2 Process & Logic
1.  **Authentication Check:** The system verifies that the user is logged in.
2.  **Seminar Selection:** The user selects an upcoming seminar and specifies the number of seats (1 or 2).
3.  **Capacity Calculation:** The backend checks if `CurrentSeats` + requested seats <= `MaxSeats`.
4.  **Status Assignment:**
    *   If seats are available, the registration is saved with a 'Success' status, and `CurrentSeats` is incremented.
    *   If the requested seats exceed the remaining capacity, the registration is saved with a 'Wait' status.
5.  **Notification:** An email is dispatched to the customer confirming their registration details and assigned status.

#### 7.3.3 Validation Rules
*   **Seminar Date:** Must be in the future. Past seminars cannot be registered.
*   **Seat Limit:** A user can only request 1 or 2 seats per registration transaction.

### 7.4 Online Enquiry and Registration Management

#### 7.4.1 Description
Allows customers to view their registration history and manage upcoming bookings, including the ability to cancel existing reservations.

#### 7.4.2 Process & Logic
1.  **History Retrieval:** The system queries the `SeminarRegistration` table for records associated with the logged-in `CustomerId`, filtering for records created within the past year.
2.  **Display List:** The UI presents the registration history, showing the EV Model, Seminar Date, Seats Reserved, and current Status.
3.  **Cancellation Action:** For upcoming seminars with a 'Success' or 'Wait' status, a "Cancel" button is provided.
4.  **Cancellation Processing:**
    *   User confirms cancellation.
    *   Backend updates the record status to 'Cancel'.
    *   A cancellation confirmation email is sent.
5.  **Waitlist Promotion (Triggered by Cancellation):**
    *   If a 'Success' registration is cancelled, the system checks for 'Wait' records for the same seminar.
    *   The oldest eligible 'Wait' record is promoted to 'Success'.
    *   A status change email is sent to the promoted customer.

### 7.5 Administrative Dashboard

#### 7.5.1 Description
Provides an overview of system metrics and data for administrators.

#### 7.5.2 Process & Logic
1.  **Data Aggregation:** The system calculates total customers, total vehicles, total registrations, and the number of registrations currently in 'Wait' status.
2.  **Display:** The dashboard presents these metrics in summary cards and provides tabbed tables to view recent registrations, all customers, and all vehicles.

### 7.6 Chatbot Assistance

#### 7.6.1 Description
Integrates a client-side chatbot widget to provide automated, conversational support to users navigating the system.

#### 7.6.2 Process & Logic
1.  **Initialization:** The chatbot widget loads on the client interface.
2.  **User Interaction:** The user types a query or selects a quick-reply button.
3.  **Response Generation:** Based on predefined keywords, the chatbot provides relevant information regarding registration steps, waitlist behavior, or contact details.

---

## 8. Test Cases (User Acceptance Testing)

This section outlines the User Acceptance Test (UAT) cases designed to verify that the Online Electric Vehicle Seminar Registration System meets the specified business requirements.

### 8.1 UAT Overview

The UAT focuses on the core user journeys: Membership Registration, EV Browsing, Seminar Registration, and Registration Management.

### 8.2 Test Case Scenarios

#### UAT-01: Customer Membership Registration
*   **Objective:** Verify that a new user can successfully register and verify their email.
*   **Pre-conditions:** The user is on the Registration page. The email address used is not already registered in the system.
*   **Test Steps:**
    1.  Select Customer Type (e.g., 'Personal').
    2.  Enter valid First Name, Last Name, and Telephone.
    3.  Enter a valid, unique Email address.
    4.  Enter a valid Password and confirm it.
    5.  Click "Create Account".
    6.  Check the provided email inbox for the 6-digit code.
    7.  Enter the received 6-digit code into the verification field.
    8.  Click "Verify Email".
*   **Expected Result:** The system validates the code, activates the customer profile, and redirects to the login page with a success message. A welcome email is sent to the user.

#### UAT-02: EV Feature Description Display
*   **Objective:** Verify that the system correctly displays at least 5 EV models with all required details.
*   **Pre-conditions:** The database contains at least 5 active EV records. The user is on the Home/EV Catalog page.
*   **Test Steps:**
    1.  Navigate to the EV Catalog section.
    2.  Count the number of distinct EV models displayed.
    3.  For each model, verify the presence of: Picture, Model Number, Description, Feature Functions, Unit Price, Seminar Date, and Max Seats.
*   **Expected Result:** At least 5 EV models are visible. All specified details are accurately displayed for each model.

#### UAT-03: Seminar Registration (Success Status)
*   **Objective:** Verify that a logged-in user can successfully register for a seminar when seats are available.
*   **Pre-conditions:** The user is logged in. A future seminar exists with available seats.
*   **Test Steps:**
    1.  Navigate to the Seminar Registration page.
    2.  Select the target seminar.
    3.  Select '1' or '2' seats.
    4.  Click "Confirm Registration".
*   **Expected Result:** The system processes the registration, assigns a 'Success' status, displays a confirmation message, and sends a 'Success' acknowledgement email.

#### UAT-04: Seminar Registration (Wait Status)
*   **Objective:** Verify that the system correctly assigns a 'Wait' status when a seminar is fully booked.
*   **Pre-conditions:** The user is logged in. A future seminar exists where the current 'Success' registrations equal the Max Seats.
*   **Test Steps:**
    1.  Navigate to the Seminar Registration page.
    2.  Select the fully booked seminar.
    3.  Select '1' or '2' seats.
    4.  Click "Confirm Registration".
*   **Expected Result:** The system processes the registration, assigns a 'Wait' status, displays a waitlist notification, and sends a 'Wait' acknowledgement email.

#### UAT-05: Online Enquiry and Cancellation
*   **Objective:** Verify that a user can view their history and cancel an upcoming registration.
*   **Pre-conditions:** The user is logged in and has at least one upcoming 'Success' registration.
*   **Test Steps:**
    1.  Navigate to the "History" page.
    2.  Verify that the registration history from the past year is displayed.
    3.  Locate an upcoming 'Success' registration.
    4.  Click the "Cancel" button next to it.
    5.  Confirm the cancellation in the pop-up modal.
*   **Expected Result:** The registration status changes to 'Cancel' in the list. A cancellation confirmation email is sent to the user.

#### UAT-06: Waitlist Promotion Automation
*   **Objective:** Verify that cancelling a 'Success' registration automatically promotes the next eligible 'Wait' registration.
*   **Pre-conditions:** User A has a 'Success' registration for Seminar X. User B has a 'Wait' registration for Seminar X.
*   **Test Steps:**
    1.  Log in as User A.
    2.  Navigate to "History" and cancel the registration for Seminar X.
    3.  Log out User A.
    4.  Log in as User B.
    5.  Navigate to "History".
*   **Expected Result:** User B's registration status for Seminar X has automatically changed from 'Wait' to 'Success'. User B receives an email notifying them of the status change.

---

## 9. Team Roles & Responsibilities

The project team consists of six members, each assigned specific roles and responsibilities to ensure efficient collaboration and timely delivery. The following diagram illustrates the team structure, individual responsibilities, and presentation slide assignments.

![Team Roles & Responsibilities](team_roles.png)

| Member | Student ID | Role | Responsibilities | Presentation Slides |
| :--- | :--- | :--- | :--- | :--- |
| FONG Chung Kan | 24059643S | Leader / PM | Project coordination, timeline management, system integration, code review | Slides 1-3 |
| CHENG Bing Hong Kent | 24044918S | Frontend Developer | Thymeleaf templates, CSS styling (1000+ lines), responsive design, UI components | Slides 4-5 |
| CHENG Ho Man | 24060353S | Backend Developer | Spring Boot controllers, service layer logic, email integration, session management | Slides 6-8 |
| HUNG King Ho | 24045141S | Database Designer | ERD design (3 tables), SQL scripts, JPA entity mapping, data relationships | Slides 9-10 |
| LI Yuguang | 24060501S | QA / Tester | 7 UAT test cases, functional testing, bug reporting, test documentation | Slides 11-13 |
| NG Wai Hang | 24049674S | Chatbot / Documentation | Power Virtual Agents, chatbot integration, project documentation, functional specification | Slides 14-15 |

---

*End of Functional Specification*
