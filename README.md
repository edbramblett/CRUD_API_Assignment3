# CRUD_API_Assignment3
## Installation & Setup

### Prerequisites

Before you begin, ensure you have installed:

1. **Java 25 JDK**
   - Download from [Oracle Java](https://www.oracle.com/java/technologies/downloads/) or use a package manager
   - Verify installation: `java -version`

2. **Neon.tech PostgreSQL Database** (Cloud-based, Serverless)
   - This project uses [Neon.tech](https://neon.tech), a serverless PostgreSQL database in the cloud
   - You don't need to install PostgreSQL locally
   - Sign up for a free account at [Neon.tech](https://neon.tech)
   - You only need an internet connection to connect to the database

3. **Git** (optional, for cloning the project)
   - Download from [Git Official Site](https://git-scm.com/)

### About Maven Wrapper

**Good news!** This project includes the **Maven Wrapper** (`mvnw` on Mac/Linux and `mvnw.cmd` on Windows). This means you **do not need to install Maven separately**. The wrapper automatically downloads the correct Maven version for you.

The Maven Wrapper is a handy tool that ensures everyone working on the project uses the same Maven version, reducing compatibility issues.

### Setup Instructions

1. **Clone or Download the Project**

   ```bash
   git clone <repository-url>
   cd CRUD_API_Assignment3
   ```

2. **Install Dependencies**
   The Maven Wrapper will automatically download dependencies from the `pom.xml` file:

   **On Windows**:

   ```cmd
   mvnw.cmd clean install
   ```

   **On Mac/Linux**:

   ```bash
   ./mvnw clean install
   ```

   This command:
   - `clean`: Removes previous build artifacts
   - `install`: Downloads all dependencies and compiles the project
   - First run may take a few minutes as Maven is downloaded

3. **Database Configuration (Neon.tech Serverless PostgreSQL)**

   #### Step 1: Get Your Neon.tech Connection String

   1. Navigate to [Neon.tech](https://neon.tech)
   2. Sign in to your account
   3. In your project dashboard, find your connection string
   4. It will look like: `postgresql://username:password@host:5432/dbname`

   #### Step 2: Stop Tracking `application.properties` Locally

   To prevent accidentally committing your database credentials to Git, use `git skip-worktree` to exclude your local copy:

   ```bash
   git update-index --skip-worktree src/main/resources/application.properties
   ```

   This tells Git to ignore any changes you make to this file locally. You can now safely edit the file without worrying about committing sensitive data.

   #### Step 3: Update Your Connection String

   Edit `src/main/resources/application.properties` and add your Neon.tech PostgreSQL connection string:

   ```properties
   spring.application.name=crud-api
   spring.datasource.url=jdbc:postgresql://host:5432/dbname
   spring.datasource.username=your_neon_username
   spring.datasource.password=your_neon_password
   spring.jpa.hibernate.ddl-auto=update

   #Log out sql queries
   logging.level.org.hibernate.SQL=DEBUG
   logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
   logging.level.org.hibernate.orm.jdbc.bind=TRACE
   ```

   Replace with your actual Neon.tech credentials:
   - `host`: Your Neon.tech host (e.g., `some-cool-projectName-pooler.c-7.us-east-1.aws.neon.tech`)
   - `dbname`: Your database name (usually `neondb`)
   - `your_neon_username`: Your Neon.tech username
   - `your_neon_password`: Your Neon.tech password

   #### Example Connection String

   ```properties
   spring.datasource.url=jdbc:postgresql://ep-cool-cherry-ai9ih0ua-pooler.c-7.us-east-1.aws.neon.tech:5432/neondb
   spring.datasource.username=neondb_owner
   spring.datasource.password=your_password_here
   ```

   #### To Resume Tracking the File

   If you need to revert and track the file again:

   ```bash
   git update-index --no-skip-worktree src/main/resources/application.properties
   ```

   **Important Note**: This approach (using `git skip-worktree`) keeps credentials safe locally while the file can be tracked in Git. However, in production environments, database credentials should be managed using environment variables or cloud-based secret management services like AWS Secrets Manager or Azure Key Vault.

4. **Verify Setup**

   **On Windows (PowerShell)**:

   ```cmd
   mvnw.cmd compile
   ```

   **On Mac/Linux (Bash/zsh)**:

   ```bash
   ./mvnw compile
   ```

   If successful, you'll see `BUILD SUCCESS` at the end.

---

## API Endpoints

All endpoints use the base URL: `http://localhost:8080/api/characters/`

### 1. Get All Students

```http
GET /api/characters/
```

**Description**: Retrieve a list of all characters in the database.

**Parameters**: None

**Response**:

- **Status Code**: `200 OK`
- **Body**: Array of Character objects

#### Example Request

```bash
curl http://localhost:8080/api/characters/
```

#### Example Response (Status: 200 OK)

```json
[
  {
    "characterID": 1,
    "name": "Superman",
    "description": "Man of Steel, last son of Krypton",
    "role": "Hero",
    "universe": "DC"
  },
  {
    "characterID": 2,
    "name": "Thanos",
    "description": "The last Titan, collector of the 6 infinity stones",
    "role": "Villian",
    "universe": "Marvel"
  }
]
```

---

### 2. Get Student by ID

```http
GET /api/characters/{id}
```

**Description**: Retrieve a single character by their ID.

**Path Parameters**:

- `id` (Long, required): The unique identifier of the character

**Response**:

- **Status Code**: `200 OK` (if found) or `404 Not Found` (if not found)
- **Body**: Character object

#### Example Request

```bash
curl http://localhost:8080/api/students/1
```

#### Example Response (Status: 200 OK)

```json
{
  "characterID": 1,
  "name": "Superman",
  "description": "Man of Steel, last son of Krypton",
  "role": "Hero",
  "universe": "DC"
}
```

#### Example Response if not found (Status: 404 Not Found)

```
(Empty body)
```

---

### 3. Create a New Character

```http
POST /api/character/
```

**Description**: Create a new character record in the database.

**Request Body**: Character object with the following fields:

- `name` (String, required): Character name
- `description` (String, required): A short description of the character
- `role` (String, optional): Character's affiliation
- `universe` (String, required): Character's comic universe

**Response**:

- **Status Code**: `200 OK` (if created successfully)
- **Body**: Created Student object with assigned `studentId`

#### Example Request

```bash
curl -X POST http://localhost:8080/api/characters/ \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Batman",
    "description": "The protector of Gotham City",
    "role": "Hero",
    "universe": "DC"
  }'
```

#### Example Response (Status: 200 OK)

```json
{
  "characterID": 3,
  "name": "Batman",
  "description": "The protector of Gotham City",
  "role": "Hero",
  "universe": "DC"
}
```

---

### 4. Get Character by Universe

```http
GET /api/students/universe/{universe}
```

**Description**: Retrieve all characters from a specific universe

**Path Parameters**:

- `universe` (String, required): The universe to filter by (e.g., "Marvel")

**Response**:

- **Status Code**: `200 OK`
- **Body**: Array of Character objects

---

### 5. Get Role of Characters

```http
GET /api/students/role/{role}
```

**Description**: Retrieve characters of a certain type of role/affiliation

**Path Parameters**:

- `role` (String, required): Role of the character (e.g., "Hero")

**Response**:

- **Status Code**: `200 OK`
- **Body**: Array of Charactres objects matching that role

#### Example Request

```bash
curl http://localhost:8080/api/students/role/Hero
```

#### Example Response (Status: 200 OK)

```json
[
  {
    "characterID": 1,
    "name": "Superman",
    "description": "Man of Steel, last son of Krypton",
    "role": "Hero",
    "universe": "DC"
  },
  {
    "characterID": 2,
    "name": "Iron Man",
    "description": "Billionare playboy, philanthropist",
    "role": "Hero",
    "universe": "Marvel"
  }
]
```

---

### 6. Search Character by Name

```http
GET /api/character/search?name={name}
```

**Description**: Search for characters by name (partial match supported) or retrieve all characters if no name is provided.

**Query Parameters**:

- `name` (String, optional): The name or part of the name to search for

**Response**:

- **Status Code**: `200 OK`
- **Body**: Array of matched Character objects

#### Example Request

```bash
curl "http://localhost:8080/api/students/search?name=Man"
```

#### Example Response (Status: 200 OK)

```json
[
  {
    "characterID": 2,
    "name": "Iron Man",
    "description": "Billionare playboy, philanthropist",
    "role": "Hero",
    "universe": "Marvel"
  }
]
```

### 7. Update a Character

```http
PUT /api/character/{id}
```

**Description**: Update an existing character's information.

**Path Parameters**:

- `id` (Long, required): The ID of the character to update

**Request Body**: Student object with fields to update:

- `name` (String, required): Character name
- `description` (String, required): A short description of the character
- `role` (String, optional): Character's affiliation
- `universe` (String, required): Character's comic universe

**Response**:

- **Status Code**: `200 OK` (if updated successfully) or `404 Not Found` (if character not found)
- **Body**: Updated Character object

#### Example Request

```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Batman",
    "description": "The protector of Nothing",
    "role": "Hero",
    "universe": "DC"
  }'
```

#### Example Response (Status: 200 OK)

```json
{
  "characterID": 3,
  "name": "Batman",
  "description": "The protector of Nothing",
  "role": "Hero",
  "universe": "DC"
}
```

---

### 9. Delete a Character

```http
DELETE /api/character/{id}
```

**Description**: Delete an existing character record from the database.

**Path Parameters**:

- `id` (Long, required): The ID of the character to delete

**Response**:

- **Status Code**: `204 No Content` (successful deletion)
- **Body**: Empty

#### Example Request

```bash
curl -X DELETE http://localhost:8080/api/character/1
```

#### Example Response (Status: 204 No Content)

```
(Empty body)
```

---


### 10. Demo Presentation

CRUD API DEMO
https://uncg-my.sharepoint.com/:v:/g/personal/edbramblett_uncg_edu/IQCCpfutCMmNTaOBxmjVvGTvAQJHIpQRWJiMkV3NHr334Qg?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=3SFP90

MVC APP DEMO
https://uncg-my.sharepoint.com/:v:/g/personal/edbramblett_uncg_edu/IQCwhXKe2aywQKfruHNTZ0_8Ab_ebN_4AhLxmDpaDQ6ymX8?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=GGV27l
