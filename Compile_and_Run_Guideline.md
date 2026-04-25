# Compile and Run Guideline
## SEHS4701 Group Project - Online EV Seminar Registration System

**Group:** B01_G06
**Members:**
- CHENG Bing Hong Kent (24044918S)
- CHENG Ho Man (24060353S)
- FONG Chung Kan (24059643S) - Leader
- HUNG King Ho (24045141S)
- LI Yuguang (24060501S)
- NG Wai Hang (24049674S)

---

Dear Professor,

This guideline provides three different ways to deploy and run our project. All three methods assume **Docker is already installed**. Please choose the method that best suits your preference.

| Method | App Runs In | Database Runs In | Difficulty |
|--------|------------|------------------|------------|
| **Method A** | Docker Container | Docker Container | Easiest (one command) |
| **Method B** | IntelliJ IDEA | Local MySQL | Moderate |
| **Method C** | IntelliJ IDEA | Docker Container | Moderate |

---

## Method A: Full Docker (App + Database in Docker)

Everything runs inside Docker containers. You do **NOT** need to open IntelliJ IDEA or install Java/Maven/MySQL locally.

### A1. Open Terminal in the Project Root

Open a terminal and navigate to the root directory of this submission folder (where `docker-compose.yml` is located):

```bash
cd path/to/SEHS4701_GroupProject_Submission
```

Verify you are in the correct folder:
```bash
ls docker-compose.yml
```

### A2. Build and Start All Services

```bash
docker-compose up --build -d
```

This single command will:

| Step | What Happens | Container |
|------|-------------|-----------|
| 1 | Pull MySQL 8.0 image and create `ev_seminar_db` database | `ev_mysql` |
| 2 | Wait for MySQL health check to pass | `ev_mysql` |
| 3 | Use Maven to compile the Spring Boot source code into a JAR | `ev_app` (build stage) |
| 4 | Start the Spring Boot application on port 8080 | `ev_app` |
| 5 | Wait 15 seconds for JPA to auto-create tables, then import 9 sample EVs | `ev_data_importer` |

### A3. Check Status

Wait about 30-45 seconds, then verify:

```bash
docker-compose ps
```

Expected output:
```
     Name              Command               State           Ports
--------------------------------------------------------------------------
ev_app            java -jar app.jar            Up      0.0.0.0:8080->8080/tcp
ev_data_importer  bash -c ...                  Exit 0
ev_mysql          docker-entrypoint.sh mysqld  Up      0.0.0.0:3307->3306/tcp
```

- `ev_app` = **Up** means the application is running.
- `ev_mysql` = **Up** means the database is running.
- `ev_data_importer` = **Exit 0** means sample data was imported successfully.

### A4. Access the Application

Open your browser and go to: **http://localhost:8080**

### A5. View Logs (Optional)

```bash
docker-compose logs -f app
```

You should see: `Started EvSeminarApplication in X.X seconds`

Press `Ctrl + C` to stop viewing logs (the app continues running).

### A6. Stop Everything

```bash
docker-compose down
```

To also delete the database data (clean start next time):
```bash
docker-compose down -v
```

---

## Method B: IntelliJ IDEA + Local MySQL

The application runs directly in IntelliJ IDEA, and the database runs on your locally installed MySQL.

### B1. Create the Database

Open your MySQL client (MySQL Workbench, DBeaver, or command line) and run:

```sql
CREATE DATABASE IF NOT EXISTS ev_seminar_db
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;
```

Or simply execute the script file: `database/01_create_database.sql`

### B2. Open the Project in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Click **File → Open**.
3. Navigate to and select the `source_code` folder inside the submission directory.
4. Click **OK**. IntelliJ will detect it as a Maven project.
5. Wait for IntelliJ to finish indexing and downloading Maven dependencies (you can see the progress bar at the bottom).

### B3. Configure the Database Connection

Open the file: `src/main/resources/application.properties`

Modify the following three lines to match your local MySQL:

```properties
db.url=localhost:3306
db.username=root
db.password=your_local_mysql_password
```

| Property | What to Change | Example |
|----------|---------------|---------|
| `db.url` | Your MySQL host and port | `localhost:3306` |
| `db.username` | Your MySQL username | `root` |
| `db.password` | Your MySQL password | `mypassword123` |

**Save the file** (`Ctrl + S`).

### B4. Run the Application

1. In the Project Explorer (left panel), navigate to:
   `src/main/java/com/evseminar/EvSeminarApplication.java`
2. Right-click on the file.
3. Select **Run 'EvSeminarApplication'**.
4. Wait for the console at the bottom to show:
   ```
   Started EvSeminarApplication in X.X seconds
   ```

This means the application is running. JPA Hibernate has automatically created the 3 database tables (`customer`, `electric_vehicle`, `seminar_registration`).

### B5. Import Sample Data

**Important:** This step must be done **after** the application has started, because JPA auto-creates the tables on first startup.

Go back to your MySQL client and execute: `database/02_sample_data.sql`

This inserts 9 sample electric vehicle models into the database.

### B6. Access the Application

Open your browser and go to: **http://localhost:8080**

### B7. Stop the Application

In IntelliJ IDEA, click the **red square (Stop)** button in the Run panel at the bottom.

---

## Method C: IntelliJ IDEA + Docker MySQL

The application runs in IntelliJ IDEA for easy debugging, but the database runs in a Docker container (no need to install MySQL locally).

### C1. Start MySQL in Docker

Open a terminal and run the following command to start a MySQL container:

```bash
docker run -d \
  --name ev_mysql \
  -e MYSQL_ROOT_PASSWORD=888@jzy.com \
  -e MYSQL_DATABASE=ev_seminar_db \
  -p 3306:3306 \
  mysql:8.0
```

**What this command does:**

| Flag | Meaning |
|------|---------|
| `-d` | Run in background (detached mode) |
| `--name ev_mysql` | Name the container `ev_mysql` |
| `-e MYSQL_ROOT_PASSWORD=888@jzy.com` | Set MySQL root password |
| `-e MYSQL_DATABASE=ev_seminar_db` | Automatically create the database |
| `-p 3306:3306` | Map container port 3306 to your local port 3306 |
| `mysql:8.0` | Use MySQL 8.0 image |

Wait about 10 seconds for MySQL to fully start. You can check the status:

```bash
docker ps
```

You should see `ev_mysql` with status **Up**.

### C2. Open the Project in IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Click **File → Open**.
3. Select the `source_code` folder.
4. Wait for Maven dependencies to download.

### C3. Configure the Database Connection

Open: `src/main/resources/application.properties`

Set the following values:

```properties
db.url=localhost:3306
db.username=root
db.password=888@jzy.com
```

Since the Docker MySQL container is mapped to `localhost:3306`, the application connects to it just like a local MySQL.

**Save the file** (`Ctrl + S`).

### C4. Run the Application

1. Navigate to `src/main/java/com/evseminar/EvSeminarApplication.java`.
2. Right-click → **Run 'EvSeminarApplication'**.
3. Wait for: `Started EvSeminarApplication in X.X seconds`

### C5. Import Sample Data

After the application has started, import the sample data into the Docker MySQL:

```bash
docker exec -i ev_mysql mysql -uroot -p888@jzy.com ev_seminar_db < database/02_sample_data.sql
```

Or you can connect to the Docker MySQL using any MySQL client (host: `localhost`, port: `3306`, user: `root`, password: `888@jzy.com`) and run the SQL script manually.

### C6. Access the Application

Open your browser and go to: **http://localhost:8080**

### C7. Stop Everything

1. In IntelliJ IDEA, click the **red square (Stop)** button to stop the application.
2. Stop and remove the MySQL container:

```bash
docker stop ev_mysql
docker rm ev_mysql
```

To restart MySQL later, run the `docker run` command from Step C1 again.

---

## Quick Reference: All Available Pages

After the application is running (any method), you can test these pages:

| URL | Page | Login Required |
|-----|------|---------------|
| http://localhost:8080 | Home page (hero banner + featured EVs) | No |
| http://localhost:8080/seminar/vehicles | Full EV catalog (9 models) | No |
| http://localhost:8080/customer/register | Create new account | No |
| http://localhost:8080/customer/login | Sign in | No |
| http://localhost:8080/seminar/register/{id} | Register for a seminar | Yes |
| http://localhost:8080/seminar/history | View registration history | Yes |
| http://localhost:8080/admin/dashboard | Admin dashboard | No |

---

## Testing the Full Workflow

1. **Browse:** Visit http://localhost:8080/seminar/vehicles to see all 9 EV models.
2. **Register:** Go to http://localhost:8080/customer/register and create an account using a **real email address** (the system sends a real verification code via FastMail SMTP).
3. **Verify:** Check your email inbox for the 6-digit code and enter it on the verification page.
4. **Login:** Go to http://localhost:8080/customer/login and sign in.
5. **Book:** Click "Register Now" on any EV to book 1-2 seats.
6. **History:** View your bookings at http://localhost:8080/seminar/history.
7. **Cancel:** Cancel a registration and observe the automatic waitlist promotion.

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| `Port 3306 already in use` (Method C) | Your local MySQL is running. Either stop it (`sudo systemctl stop mysql`) or change the Docker port to `-p 3307:3306` and set `db.url=localhost:3307` |
| `Port 8080 already in use` | Stop any other app on port 8080, or change the port in `application.properties` by adding: `server.port=9090` |
| `Communications link failure` | MySQL is not ready yet. Wait 10-15 seconds and restart the application |
| Cannot receive verification email | Check your spam/junk folder. The email is sent from `seh4517@fastmail.com` |
| IntelliJ cannot find Maven dependencies | Right-click `pom.xml` → **Maven → Reload Project** |
| `Table 'ev_seminar_db.electric_vehicle' doesn't exist` | You ran the sample data script before starting the application. Start the app first, then run the script |

---

Thank you for reviewing our project!
Group B01_G06
