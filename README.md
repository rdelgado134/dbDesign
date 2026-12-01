# dbDesign
Project for COMP 440:Database Design

## Phase 2

[Phase 2 demo video ](https://youtu.be/O2FWZEAeL18)

## Contributions

Josiah Weber:

- Designed the ER Diagram and basis of the relational schema. (Some later edits made by teammates)
- Built the SQL commands which established the initial tables that were used during early development. (Some later edits made by teammates.)
- Developed the initial program with basic UI based on a template I found online.
- Established the logical layout of the program: how menus are organized, what needs to be within each menu, and what things a user interacts with to get the expected results.
- After login, developed the main screen UI and “project SQL queries” screen UI, along with formatting and checking what user-defined values (if any) were needed in which query to be able to perform them. Built the functionality that displays the SQL code to be executed before actual execution.

Sean Lee:

- Wrote the MySQL schema for the user table and centralized the database connection settings (overridable with the DB_USERNAME / DB_PASSWORD environment variables).
- Implemented secure password storage with PBKDF2 hashing, and the user data-access methods for registration and login (inserting users, checking for duplicate usernames/emails/phones, looking up password hashes).
- Built the login form and controller, and the screen navigation and welcome page; documented database setup in the README.
- Enforced the business rules in the database: wrote the triggers for the 2-items-per-day and 2-reviews-per-day limits, no reviewing your own item, read-only reviews, and keeping at least one category per item; added the rating CHECK, the case-sensitive lowercase-category CHECK, and ON DELETE CASCADE on reviews.
- Created the demo data script (seed.sql) with items across multiple dates and reviews designed to test every query, including ties and edge cases.
- Built review management: the Reviews page, the View Reviews button in the Item Browser, and the review database methods. The form explains when a user can't review an item.
- Wrote the SQL for Queries 1–6 and connected them to the queries page so results display in a table; made the app show the database's rule messages (e.g. "You can post at most 2 items per day") instead of a generic error.
- Finalized the ER diagram and relational schema (keys, table details, and where each business rule is enforced) and wrote the README's submission notes with the rule-enforcement table.

Richie Delgado:

- Replaced the template registration form with the project's required fields and adjusted the form layout to fit the app window.
- Added registration validation: schema enforcement, rejecting mismatched passwords, and normalizing phone numbers to digits only; removed unused template code.
- Documented SQL injection examples and added the demo video link.
- Planned and shot both demo videos.
- Added the project requirements and item to-do list to the README.
- Built the Session class to remember the logged-in user (stored on login, used for the welcome name, cleared on logout).
- Created the Item model and the item and category database methods, with every update and delete limited to the item's seller.
- Added input validation for item title, description, price, and categories.
- Built the My Items page: add an item, update its price, delete it, and add or remove categories.
- Built the Item Browser with category search, and the shared item listing with click-to-show description.
- Project initialization.



### Running Phase 2
1. Rebuild the database so the new constraints and triggers are installed. In Workbench run
   `DROP DATABASE comp440;` then run all of `app/src/main/resources/sql/schema.sql`.
2. Load the demo data: run `app/src/main/resources/sql/seed.sql`. It is safe to re-run.
   Demo users `alice`, `bob`, `carol`, `dave`, `erin`, `frank` all use the password **`Password1!`**.
   The top of `seed.sql` lists the expected result of every query.
3. Start the app as usual (`.\mvnw.cmd clean javafx:run` / `./mvnw clean javafx:run` in `app/`).


## Phase 1 ( Due Oct 4th ) 

[Phase 1 demo video ](https://youtu.be/7HrhmnZ-Bko)

 1. Create a database schema. 
    - The schema of the user table should be:user(username, password, firstName, lastName, email, phone)
 2. UI pages
    - User registration
    - login

## Developer tooling install
- JDK version 21 or newer.
   
- Maven:

      - windows users: run .\mvnw.cmd clean javafx:run

      - mac users: run ./mvnw clean javafx:run

   Run these from the `app/` folder.

## Database setup
The app connects to a local MySQL 8 server at `localhost:3306`, database `comp440`.

1. Install MySQL Server 8 and MySQL Workbench, and make sure the MySQL service is running.
2. In Workbench, connect to your local server as `root`, then **File → Open SQL Script...** and open
   `app/src/main/resources/sql/schema.sql`.
3. Run the whole script (lightning bolt / Ctrl+Shift+Enter). It creates the `comp440` database, all four tables and the business-rule triggers. Then run `seed.sql` the same way for demo data.
4. Check it with:

   ```sql
   DESCRIBE comp440.`user`;
   ```
   `username` should be `PRI`; `email` and `phone` should be `UNI`.

The script uses `IF NOT EXISTS`, so re-running it is safe, but it will not change an existing table.
To pick up schema changes, run `DROP DATABASE comp440;` first (this deletes all users).

### Database login
The app logs in to MySQL as `root` / `root` by default. If your MySQL login is different, set these
environment variables in the same terminal before running the app:

- windows users (PowerShell):

      $env:DB_USERNAME = "root"
      $env:DB_PASSWORD = "yourpassword"

- mac users:

      export DB_USERNAME=root
      export DB_PASSWORD=yourpassword

### Troubleshooting
- **Access denied for user 'root'**: wrong MySQL password; set `DB_PASSWORD` as above.
- **Unknown database 'comp440'** or **Table ... doesn't exist**: run `schema.sql` (see above).
- **Public Key Retrieval is not allowed**: already handled by `allowPublicKeyRetrieval=true` in the
  connection URL in `JdbcDao.java`; make sure you have the latest code.
- **Database Error!** alert in the app: check the terminal for the underlying SQL error.

## Security notes
- **SQL injection**: every query in `JdbcDao.java` is a fixed string with `?` placeholders, and user input is
  only bound through `PreparedStatement.setString`, so input is always treated as data, never as SQL.
- **Hashed passwords**: `PasswordHasher.java` hashes passwords with PBKDF2-HMAC-SHA256 (210,000 iterations,
  random 16-byte salt per user). The `password` column stores `iterations:salt:hash`, never the plain password.
- **Login errors**: a wrong username and a wrong password show the same message, so the form doesn't reveal
  which usernames exist.

### Project directory structure
This project follows the standard Maven directory layout. Here is a quick overview of what each folder does:

```text
app/
├── .mvn/                  # Maven Wrapper files (ensures everyone uses the same Maven version)
├── src/
│   └── main/
│       ├── java/          # All Java source code (.java files)
│       └── resources/     # Non-code assets (images, CSS styles, SQL scripts, FXML if used)
├── target/                # Automatically generated build output (ignored by Git)
├── mvnw / mvnw.cmd        # Wrapper executable scripts for running the project
└── pom.xml                # Main project configuration (dependencies, plugins, database drivers)