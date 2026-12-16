# DevConnect API — Group C

Spring Boot Lab 01 implementation for the Developer and Project modules.

## Stack
Java 17, Spring Boot Web MVC, Spring Data JPA/Hibernate, PostgreSQL, Maven.

## Run locally
1. Create a fresh PostgreSQL database named `devconnect_groupc` (the default database URL uses this name).
2. Set environment variables for `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`. The default URL is `jdbc:postgresql://localhost:5432/devconnect_groupc`; the default username is `devconnect_user`. The password must be configured locally and is not committed.
3. Run with Windows PowerShell:
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/devconnect_groupc"
$env:DB_USERNAME="devconnect_user"
$env:DB_PASSWORD="YOUR_LOCAL_PASSWORD"
.\mvnw.cmd spring-boot:run
```
The server starts at http://localhost:8080. Hibernate uses `ddl-auto=update` for this lab database. If you previously ran an older version of this project with a different entity schema, use a separate fresh database for this version rather than deleting existing data.

## DTO fields
**Developer create/PUT:** `name`, `phoneNumber`, `email`, `bio`, `city`, `skills` (string array), `linkedInURL`, `githubInURL`, `yearsOfExperience`. Responses additionally include server-controlled `id`, `createdAt`, and `updatedAt`.

**Project create/PUT:** `projectTitle`, `projectDescription`, `skills` (string array), `projectOwnerId` (existing Developer ID), `gitHubUrl`, and `memberIds` (array of existing Developer IDs). Responses additionally include `projectId` and `projectCreatedAt`.

Skill names supplied in Developer or Project requests are resolved to Skill records; a Skill record is created when the name does not already exist. The Developer model uses a many-to-many Skill relationship. The Project model uses its Developer owner relationship and ProjectMember records for members.

**PATCH rule:** omitted fields and explicit JSON null values are unchanged. Empty `skills` or `memberIds` arrays clear those lists. IDs and creation timestamps are server-managed. Project owner/member IDs are resolved through the Developer repository before relationships are assigned.

## Endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/v1/developers` | List developers |
| GET | `/api/v1/developers/{id}` | Developer by ID |
| GET | `/api/v1/developers/search?skill=Java` | Search developer skill |
| POST | `/api/v1/developers` | Create developer |
| PUT | `/api/v1/developers/{id}` | Full developer update |
| PATCH | `/api/v1/developers/{id}` | Partial developer update |
| GET | `/api/v1/projects` | List projects |
| GET | `/api/v1/projects/{projectId}` | Project by ID |
| GET | `/api/v1/projects/search?skill=Java` | Search project skill |
| GET | `/api/v1/projects/developer/{developerId}` | Projects owned by or joined by developer |
| POST | `/api/v1/projects` | Create project |
| PUT | `/api/v1/projects/{projectId}` | Full project update |
| PATCH | `/api/v1/projects/{projectId}` | Partial project update |

Create returns 201; successful reads/updates return 200; missing IDs return 404; duplicate developer email/phone return 409. Empty list/search results return 200 with an empty array.

## Example JSON
Developer:
```json
{"name":"Aarav Sharma","phoneNumber":"9876543210","email":"aarav@example.com","bio":"Backend developer","city":"Bengaluru","skills":["Java","Spring Boot"],"linkedInURL":"https://linkedin.com/in/aarav","githubInURL":"https://github.com/aarav","yearsOfExperience":1.5}
```
Project:
```json
{"projectTitle":"DevConnect","projectDescription":"Developer collaboration platform","skills":["Java","Spring Boot"],"projectOwnerId":1,"gitHubUrl":"https://github.com/example/devconnect","memberIds":[1]}
```

## Verification checklist
Use `DevConnect_GroupC.postman_collection.json`:
- [ ] Create/list/get Developer.
- [ ] PUT Developer and verify all supplied fields.
- [ ] PATCH one field and verify other fields stay unchanged.
- [ ] Search matching and nonmatching developer skills.
- [ ] Check duplicate email/phone and unknown developer ID.
- [ ] Create/list/get Project with valid owner/member IDs.
- [ ] PUT/PATCH Project and verify omitted PATCH fields remain unchanged.
- [ ] Search matching/nonmatching project skills.
- [ ] Retrieve projects for a developer who owns or joins a project.
- [ ] Check unknown project/developer IDs.
- [ ] Restart the app and verify PostgreSQL data persists.

**Local verification still required:** run against your own PostgreSQL instance and execute the Postman checklist. The hosted repository-editing session cannot access your local database password or run your local Postman client. Record any failed checks before submission.

Bean Validation, global exception handling, authentication, and pagination are outside this lab's stated scope.
