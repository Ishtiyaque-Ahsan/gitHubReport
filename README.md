# GitHub Access Report Service

This project is a **Spring Boot application** that connects to the GitHub API and generates a report showing **which users have access to which repositories** in a given organization.

---

# How to Run the Project

## 1. Prerequisites

* Java and Maven installed


## 2. Clone the Repository

```bash
git clone <your-repo-url>
cd github-report
```

---

## 3. Configure Environment (IMPORTANT)

You need a **GitHub Personal Access Token (PAT)** for authentication.

### Create Token:

1. Go to GitHub → Settings → Developer Settings → Personal Access Tokens
2. Generate token with:

   * `repo` access (for private repos)
   * `read:org`

---

## 4. Add Token to Application

Update your configuration (recommended in `application.properties`):

```properties
github.token=YOUR_GITHUB_TOKEN
github.base-url=https://api.github.com
```

---

## 5. Run the Application


###  using IDE:

* Open project
* Run main class:

```
GithubReportApplication.java
```

---

## 6. Application Starts On:

```
http://localhost:8095
```

---

# 🔐 How Authentication is Configured

The application uses **GitHub Personal Access Token (PAT)** authentication.

### 🔹 Mechanism

Every API call to GitHub includes:

```http
Authorization: Bearer <your_token>
```

---



#  How to Call the API Endpoint

## Endpoint

```http
GET /api/access-report
```

---

## Query Parameter

| Parameter | Type   | Description              |
| --------- | ------ | ------------------------ |
| org       | String | GitHub organization name |

---

## Example Request

```bash
curl "http://localhost:8080/api/access-report?org=github"
```

---

## Example Response

```json
{
  "users": [
    {
      "username": "john",
      "repositories": [
        {
          "repository": "repo1",
          "permission": "write"
        },
        {
          "repository": "repo2",
          "permission": "read"
        }
      ]
    }
  ]
}
```

---

# ⚙️ How It Works (Internally)

1. Fetch all repositories of an organization
2. For each repository:

   * Fetch collaborators
3. Map:

   * user → repositories → permissions
4. Return structured DTO response

---

#  Notes

* Uses **WebClient** for GitHub API calls
* Uses **DTO-based design** (no raw Map usage)
* Uses **parallel processing (CompletableFuture)** for faster execution
* Uses **Spring Cache (`@Cacheable`)** to reduce repeated API calls

---


