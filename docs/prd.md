# Product Requirements Document (PRD)

# JobRadar

**Document Status:** MVP  
**Version:** 1.0  
**Architecture:** Modular Monolith  
**Backend:** Java + Spring Boot + PostgreSQL  
**Frontend:** Separate Application  
**Development Approach:** Event-Driven

---

# Part 1: Product Foundation

## 1. Executive Summary

JobRadar is a web-based job discovery platform designed to automatically search configured job sources based on a user's search queries and preferences.

The system collects relevant job postings, stores them, prevents duplicate postings, and notifies users when new opportunities are discovered.

The initial version focuses on automating job discovery and reducing the time users spend manually searching for jobs.

---

## 2. Problem Statement

Job seekers spend significant time manually searching multiple platforms for relevant job opportunities.

This often results in:

- Missed job opportunities
- Repetitive searching
- Time wasted checking multiple platforms
- Difficulty tracking discovered jobs
- Inconsistent daily job searches

JobRadar provides a centralized platform that automates job discovery and presents relevant opportunities to users.

---

## 3. Product Goal

To provide users with an automated job discovery platform that continuously searches configured job sources, identifies relevant opportunities, and notifies users about new job postings.

---

## 4. Objectives

JobRadar aims to:

- Automate job discovery.
- Search configured job sources.
- Allow users to define job search queries.
- Allow users to configure job preferences.
- Store discovered job postings.
- Prevent duplicate job postings.
- Notify users about new opportunities.
- Allow users to track applications.
- Help users reach their daily application target.

---

## 5. Target Users

The system is designed for:

- Job seekers
- Students
- Graduates
- Interns
- Professionals seeking employment

---

## 6. User Role

### User

Users can:

- Create an account.
- Login securely.
- Manage their profile.
- Configure job preferences.
- Create search queries.
- View discovered jobs.
- View job details.
- Save jobs.
- Ignore jobs.
- Track applications.
- Receive notifications.

---

# 7. MVP Scope

## 7.1 User Management

- Register
- Login
- View profile
- Update profile

## 7.2 Job Preferences

- Configure preferred locations
- Configure preferred employment types
- Configure preferred experience levels
- Set daily application target

## 7.3 Search Queries

- Create search query
- Update search query
- Activate search query
- Deactivate search query
- Delete search query

## 7.4 Job Sources

- Configure supported job sources
- Activate/deactivate job sources
- Search active job sources

### Initial Source

- Adzuna

Additional sources will be implemented using the Strategy Pattern.

## 7.5 Job Discovery

- Execute searches
- Retrieve job postings
- Store discovered jobs
- Prevent duplicate job postings
- Match jobs against user preferences
- Provide source and application links

## 7.6 Job Management

Users can:

- View discovered jobs
- View job details
- Save jobs
- Ignore jobs

## 7.7 Application Tracking

Users can:

- Mark a job as applied
- Update application status
- Add application notes
- View application history

## 7.8 Notifications

- Notify users of new jobs
- Send notifications through supported channels
- Track notification status

### Initial Notification Channels

- Telegram
- Email

---

# 8. Out of Scope — Version 1

The following features are not included in the MVP:

- Automatic job application
- Resume generation
- Cover-letter generation
- AI interview preparation
- AI resume matching
- AI job scoring
- LinkedIn automation
- X automation
- Automatic account creation on external job platforms
- Automatic CAPTCHA handling

These features may be considered in future versions.

---

# Part 2: Functional Specification

# Module 1: User Management

## Purpose

The User Management module manages user accounts and profile information.

## Model

```text
User
├── id
├── name
├── email
├── passwordHash
└── createdAt
```

## Functional Requirements

### FR-001 — Register User

The system shall allow a user to create an account.

**Required information:**

- Name
- Email
- Password

### FR-002 — Login User

The system shall authenticate registered users.

### FR-003 — View User Profile

The user shall be able to view their profile information.

### FR-004 — Update User Profile

The user shall be able to update their profile information.

## Business Rules

### BR-001

Email addresses must be unique.

### BR-002

Passwords must be securely hashed.

### BR-003

Only authenticated users can access protected resources.

---

# Module 2: Job Preference

## Purpose

The Job Preference module stores the criteria a user uses when evaluating job opportunities.

## Model

```text
JobPreference
├── id
├── userId
├── dailyApplicationTarget
├── locations
├── employmentTypes
└── experienceLevels
```

## Functional Requirements

### FR-005 — Configure Job Preferences

A user shall be able to configure their job preferences.

### FR-006 — Update Job Preferences

A user shall be able to update their job preferences.

## Business Rules

### BR-004

Each user shall have one JobPreference.

### BR-005

Job preferences may be used when determining relevant job postings.

---

# Module 3: Search Query

## Purpose

The Search Query module manages the keywords users want JobRadar to search for.

## Model

```text
SearchQuery
├── id
├── userId
├── query
└── active
```

## Functional Requirements

### FR-007 — Create Search Query

A user shall be able to create a search query.

### FR-008 — Update Search Query

A user shall be able to update a search query.

### FR-009 — Activate Search Query

A user shall be able to activate a search query.

### FR-010 — Deactivate Search Query

A user shall be able to deactivate a search query.

### FR-011 — Delete Search Query

A user shall be able to delete a search query.

## Business Rules

### BR-006

Only active search queries shall be used during job discovery.

---

# Module 4: Job Source

## Purpose

The Job Source module manages external sources from which JobRadar retrieves job postings.

## Model

```text
JobSource
├── id
├── name
├── provider
└── active
```

## Source Provider

```text
SourceProvider
└── ADZUNA
```

Additional providers may be added when implemented.

## Functional Requirements

### FR-012 — Configure Job Source

The system shall support configured job sources.

### FR-013 — Activate Job Source

The system shall allow a supported source to be activated.

### FR-014 — Deactivate Job Source

The system shall allow a supported source to be deactivated.

## Business Rules

### BR-007

Only active job sources can be searched.

### BR-008

Each job source provider shall have its own discovery implementation.

---

# Module 5: Job Discovery

## Purpose

The Job Discovery module searches external job sources and converts external job data into JobRadar job postings.

## Strategy

Each job source shall have its own implementation.

```text
JobSourceStrategy
        |
        ├── AdzunaJobSource
        ├── XJobSource
        └── OtherJobSource
```

Only `AdzunaJobSource` is required for Version 1.

## Functional Requirements

### FR-015 — Search Job Source

The system shall execute searches using active search queries.

### FR-016 — Retrieve Job Postings

The system shall retrieve available job postings from active job sources.

### FR-017 — Store Job Posting

The system shall store newly discovered job postings.

### FR-018 — Prevent Duplicate Jobs

The system shall prevent the same external job from being stored multiple times.

### FR-019 — Match Jobs

The system shall determine whether discovered jobs match applicable user preferences.

## Business Rules

### BR-009

Only active search queries shall be executed.

### BR-010

Only active job sources shall be searched.

### BR-011

A job posting must have a unique `(sourceId, externalId)` combination.

---

# Module 6: Job Management

## Purpose

The Job Management module stores and manages job postings discovered from external job sources.

## Model

```text
JobPosting
├── id
├── sourceId
├── externalId
├── title
├── companyName
├── description
├── location
├── workType
├── employmentType
├── experienceLevel
├── sourceUrl
├── applicationUrl
├── postedAt
└── discoveredAt
```

## Enums

### WorkType

```text
REMOTE
HYBRID
ONSITE
UNKNOWN
```

### EmploymentType

```text
FULL_TIME
PART_TIME
CONTRACT
INTERNSHIP
TEMPORARY
UNKNOWN
```

### ExperienceLevel

```text
ENTRY
JUNIOR
MID
SENIOR
LEAD
UNKNOWN
```

## Functional Requirements

### FR-020 — View Jobs

Users shall be able to view discovered job postings.

### FR-021 — View Job Details

Users shall be able to view detailed information about a job posting.

### FR-022 — Save Job

Users shall be able to save a job for later review or application.

### FR-023 — Ignore Job

Users shall be able to ignore a job posting.

## Business Rules

### BR-012

A JobPosting must have a unique `(sourceId, externalId)` combination.

### BR-013

`postedAt` represents the date and time provided by the external source for when the job was posted.

### BR-014

`discoveredAt` represents the date and time JobRadar discovered the job.

### BR-015

The system shall store the original source URL for every discovered job.

### BR-016

The system shall provide the external application URL when one is available.

---

# Module 7: Application Tracking

## Purpose

The Application Tracking module allows users to track their applications to discovered jobs.

## Model

```text
JobApplication
├── id
├── userId
├── jobPostingId
├── status
├── appliedAt
└── notes
```

## Application Status

```text
SAVED
APPLIED
REJECTED
INTERVIEW
OFFER
WITHDRAWN
```

## Functional Requirements

### FR-024 — Save Job

A user shall be able to save a job for later application.

### FR-025 — Mark Job as Applied

A user shall be able to mark a job as applied.

### FR-026 — Update Application Status

A user shall be able to update the application status.

### FR-027 — Add Application Notes

A user shall be able to add notes to an application.

### FR-028 — View Application History

A user shall be able to view their application history.

## Business Rules

### BR-017

A JobApplication belongs to one user and one JobPosting.

### BR-018

A user shall not create duplicate active applications for the same job.

### BR-019

An application shall reference an existing JobPosting.

### BR-020

`appliedAt` shall be recorded when an application is marked as `APPLIED`.

---

# Module 8: Notification Management

## Purpose

The Notification module manages notifications sent to users when relevant jobs are discovered.

## Model

```text
Notification
├── id
├── userId
├── jobPostingId
├── channel
├── status
└── sentAt
```

## Notification Channel

```text
TELEGRAM
EMAIL
```

## Notification Status

```text
PENDING
SENT
FAILED
```

## Functional Requirements

### FR-029 — Create Notification

The system shall create a notification when a relevant job is discovered.

### FR-030 — Send Notification

The system shall send the notification through the configured notification channel.

### FR-031 — Track Notification

The system shall record the delivery status of a notification.

### FR-032 — View Notifications

Users shall be able to view their notifications.

## Business Rules

### BR-021

A notification must belong to a user.

### BR-022

A notification must reference the relevant JobPosting.

### BR-023

A notification must use a supported notification channel.

### BR-024

Failed notifications shall be recorded with `FAILED` status.

### BR-025

Successfully delivered notifications shall be recorded with `SENT` status.

---

# Part 3: Domain Models

## User

```text
User
├── id: UUID
├── name: String
├── email: String
├── passwordHash: String
└── createdAt: LocalDateTime
```

## JobPreference

```text
JobPreference
├── id: UUID
├── userId: UUID
├── dailyApplicationTarget: Integer
├── locations
├── employmentTypes
└── experienceLevels
```

## SearchQuery

```text
SearchQuery
├── id: UUID
├── userId: UUID
├── query: String
└── active: Boolean
```

## JobSource

```text
JobSource
├── id: UUID
├── name: String
├── provider: SourceProvider
└── active: Boolean
```

## JobPosting

```text
JobPosting
├── id: UUID
├── sourceId: UUID
├── externalId: String
├── title: String
├── companyName: String
├── description: String
├── location: String
├── workType: WorkType
├── employmentType: EmploymentType
├── experienceLevel: ExperienceLevel
├── sourceUrl: String
├── applicationUrl: String
├── postedAt: LocalDateTime
└── discoveredAt: LocalDateTime
```

## JobApplication

```text
JobApplication
├── id: UUID
├── userId: UUID
├── jobPostingId: UUID
├── status: ApplicationStatus
├── appliedAt: LocalDateTime
└── notes: String
```

## Notification

```text
Notification
├── id: UUID
├── userId: UUID
├── jobPostingId: UUID
├── channel: NotificationChannel
├── status: NotificationStatus
└── sentAt: LocalDateTime
```

---

# Part 4: Enumerations

## SourceProvider

```text
ADZUNA
```

Additional providers may be added in future versions.

## WorkType

```text
REMOTE
HYBRID
ONSITE
UNKNOWN
```

## EmploymentType

```text
FULL_TIME
PART_TIME
CONTRACT
INTERNSHIP
TEMPORARY
UNKNOWN
```

## ExperienceLevel

```text
ENTRY
JUNIOR
MID
SENIOR
LEAD
UNKNOWN
```

## ApplicationStatus

```text
SAVED
APPLIED
REJECTED
INTERVIEW
OFFER
WITHDRAWN
```

## NotificationChannel

```text
TELEGRAM
EMAIL
```

## NotificationStatus

```text
PENDING
SENT
FAILED
```

---

# Part 5: Domain Relationships

The primary relationships between the domain models are:

```text
User
 |
 +── 1 : 1 ── JobPreference
 |
 +── 1 : N ── SearchQuery
 |
 +── 1 : N ── JobApplication
 |
 +── 1 : N ── Notification


JobSource
 |
 +── 1 : N ── JobPosting


JobPosting
 |
 +── 1 : N ── JobApplication
 |
 +── 1 : N ── Notification
```

## Relationship Rules

### User → JobPreference

A user has one JobPreference.

### User → SearchQuery

A user can have multiple SearchQueries.

### JobSource → JobPosting

A job source can provide many JobPostings.

### User → JobApplication

A user can have multiple JobApplications.

### JobPosting → JobApplication

A JobPosting can have applications from multiple users.

### User → Notification

A user can receive multiple notifications.

### JobPosting → Notification

A JobPosting can generate notifications for multiple users.

---

# Part 6: Event-Driven Communication

JobRadar uses domain events for communication between modules within the modular monolith.

The event-driven approach reduces direct dependencies between modules.

## Events

### UserRegisteredEvent

Published when a new user successfully registers.

```text
UserRegisteredEvent
├── userId
└── occurredAt
```

### JobDiscoveredEvent

Published when a new job posting is successfully discovered.

```text
JobDiscoveredEvent
├── jobPostingId
├── sourceId
└── occurredAt
```

### JobSavedEvent

Published when a user saves a job.

```text
JobSavedEvent
├── userId
├── jobPostingId
└── occurredAt
```

### ApplicationCreatedEvent

Published when a user creates an application.

```text
ApplicationCreatedEvent
├── applicationId
├── userId
├── jobPostingId
└── occurredAt
```

### NotificationRequestedEvent

Published when a user needs to be notified about a job.

```text
NotificationRequestedEvent
├── userId
├── jobPostingId
├── channel
└── occurredAt
```

## Event Flow

```text
Job Discovery
      |
      v
JobDiscoveredEvent
      |
      +-----------------------+
      |                       |
      v                       v
Job Management        Notification Management
      |                       |
      v                       v
Store Job              Create Notification
                              |
                              v
                        Send Notification
```

---

# Part 7: Job Source Strategy

JobRadar shall use the Strategy Pattern to support multiple job sources.

## Strategy Interface

```text
JobSourceStrategy
```

The interface defines the contract for searching a job source.

## Initial Implementation

```text
JobSourceStrategy
        |
        +── AdzunaJobSource
```

## Future Implementations

```text
JobSourceStrategy
        |
        +── AdzunaJobSource
        +── XJobSource
        +── JobBoardSource
        +── CompanyCareerPageSource
```

The system shall not require changes to the core Job Discovery logic when a new source is added.

---

# Part 8: Notification Strategy

Notification delivery shall use a similar strategy-based approach.

## Strategy Interface

```text
NotificationStrategy
```

## Implementations

```text
NotificationStrategy
        |
        +── TelegramNotification
        +── EmailNotification
```

Additional notification channels can be added without modifying the core notification logic.

---

# Part 9: API Requirements

The backend shall expose REST APIs for the frontend application.

## Authentication

### POST `/api/auth/register`

Register a new user.

### POST `/api/auth/login`

Authenticate a user.

### POST `/api/auth/logout`

Log out the authenticated user.

---

## User

### GET `/api/users/me`

Return the authenticated user's profile.

### PUT `/api/users/me`

Update the authenticated user's profile.

---

## Job Preferences

### GET `/api/job-preferences`

Return the user's job preferences.

### PUT `/api/job-preferences`

Create or update the user's job preferences.

---

## Search Queries

### GET `/api/search-queries`

Return the user's search queries.

### POST `/api/search-queries`

Create a search query.

### PUT `/api/search-queries/{id}`

Update a search query.

### PATCH `/api/search-queries/{id}/activate`

Activate a search query.

### PATCH `/api/search-queries/{id}/deactivate`

Deactivate a search query.

### DELETE `/api/search-queries/{id}`

Delete a search query.

---

## Jobs

### GET `/api/jobs`

Return discovered jobs.

### GET `/api/jobs/{id}`

Return details for a specific job.

### POST `/api/jobs/{id}/save`

Save a job.

### POST `/api/jobs/{id}/ignore`

Ignore a job.

---

## Applications

### GET `/api/applications`

Return the user's applications.

### POST `/api/applications`

Create an application.

### GET `/api/applications/{id}`

Return application details.

### PATCH `/api/applications/{id}/status`

Update application status.

### PATCH `/api/applications/{id}/notes`

Update application notes.

---

## Notifications

### GET `/api/notifications`

Return the user's notifications.

### PATCH `/api/notifications/{id}/read`

Mark a notification as read.

---

# Part 10: API Responsibilities

The backend is responsible for:

- Authentication
- Authorization
- Validation
- Business rules
- Job source integration
- Job discovery
- Job persistence
- Duplicate detection
- Application tracking
- Notification processing
- Event publishing
- Event handling

The frontend is responsible for:

- User interface
- Forms
- Client-side validation
- Displaying jobs
- Displaying notifications
- Application tracking interface
- Calling backend APIs
- Handling authentication state

The frontend shall not directly access the PostgreSQL database.

---

# Part 11: Backend Modular Monolith Structure

```text
backend/
└── src/
    └── main/
        └── java/
            └── com/
                └── jobradar/
                    │
                    ├── common/
                    │   ├── event/
                    │   ├── exception/
                    │   ├── response/
                    │   └── util/
                    │
                    ├── user/
                    │   ├── controller/
                    │   ├── dto/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    ├── preference/
                    │   ├── controller/
                    │   ├── dto/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    ├── searchquery/
                    │   ├── controller/
                    │   ├── dto/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    ├── source/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    ├── discovery/
                    │   ├── service/
                    │   ├── strategy/
                    │   └── event/
                    │
                    ├── job/
                    │   ├── controller/
                    │   ├── dto/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    ├── application/
                    │   ├── controller/
                    │   ├── dto/
                    │   ├── model/
                    │   ├── repository/
                    │   └── service/
                    │
                    └── notification/
                        ├── controller/
                        ├── dto/
                        ├── model/
                        ├── repository/
                        ├── service/
                        └── strategy/
```

---

# Part 12: GitHub Repository Structure

```text
jobradar/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── Dockerfile
│   └── README.md
│
├── frontend/
│   ├── src/
│   ├── package.json
│   └── README.md
│
├── docs/
│   ├── PRD.md
│   ├── API.md
│   ├── ARCHITECTURE.md
│   ├── use-case-diagram.puml
│   ├── class-diagram.puml
│   └── erd.puml
│
├── .gitignore
└── README.md
```

---

# Part 13: Database Requirements

JobRadar shall use PostgreSQL as the primary relational database.

## Tables

The MVP database shall contain:

```text
users
job_preferences
search_queries
job_sources
job_postings
job_applications
notifications
```

## Primary Keys

All tables shall use UUID primary keys.

## Important Constraints

### users

```text
email UNIQUE
```

### job_preferences

```text
user_id UNIQUE
```

### job_postings

```text
(source_id, external_id) UNIQUE
```

### job_applications

```text
(user_id, job_posting_id) UNIQUE
```

---

# Part 14: Data Integrity Rules

### BR-026

A JobPosting cannot exist without a valid JobSource.

### BR-027

A JobApplication cannot exist without a valid User.

### BR-028

A JobApplication cannot exist without a valid JobPosting.

### BR-029

A Notification cannot exist without a valid User.

### BR-030

A Notification cannot exist without a valid JobPosting.

### BR-031

Duplicate external job postings must not be stored.

### BR-032

A user's data must only be accessible to that authenticated user.

---

# Part 15: MVP Acceptance Criteria

## Authentication

### Scenario 1

**Given** a user does not have an account  
**When** valid registration details are submitted  
**Then** an account should be created successfully.

### Scenario 2

**Given** a registered user  
**When** valid login credentials are submitted  
**Then** the user should be authenticated.

---

## Search Query

### Scenario 3

**Given** an authenticated user  
**When** a valid search query is created  
**Then** the search query should be stored successfully.

### Scenario 4

**Given** an inactive search query  
**When** the job discovery process runs  
**Then** the search query should not be executed.

---

## Job Discovery

### Scenario 5

**Given** an active search query and active job source  
**When** job discovery runs  
**Then** the system should retrieve available jobs.

### Scenario 6

**Given** a job already exists with the same source and external ID  
**When** the same job is discovered again  
**Then** the system should not create a duplicate JobPosting.

---

## Notifications

### Scenario 7

**Given** a new relevant job is discovered  
**When** the JobDiscoveredEvent is published  
**Then** the notification process should be triggered.

### Scenario 8

**Given** a notification is successfully delivered  
**When** delivery completes  
**Then** the notification status should be `SENT`.

---

## Application Tracking

### Scenario 9

**Given** an authenticated user  
**When** the user marks a job as applied  
**Then** a JobApplication should be created with status `APPLIED`.

### Scenario 10

**Given** an existing application  
**When** the user changes its status  
**Then** the application status should be updated.

---

# Part 16: MVP Definition of Done

The JobRadar MVP is complete when a user can:

1. Register an account.
2. Login.
3. Configure job preferences.
4. Create search queries.
5. Activate and deactivate search queries.
6. JobRadar searches the configured job source.
7. Retrieve job postings.
8. Store new job postings.
9. Prevent duplicate job postings.
10. Match jobs against applicable preferences.
11. Generate a job-discovered event.
12. Notify the user about relevant jobs.
13. View discovered jobs.
14. View job details.
15. Save a job.
16. Ignore a job.
17. Mark a job as applied.
18. Update application status.
19. Add application notes.
20. View application history.
21. View notifications.

---

# Part 17: Non-Functional Requirements

## Performance

The system should return normal API requests within an acceptable response time under normal MVP usage.

## Security

The system shall:

- Hash passwords securely.
- Authenticate protected endpoints.
- Authorize access to user-owned resources.
- Validate incoming requests.
- Prevent unauthorized access to another user's data.
- Store external API credentials securely.

## Reliability

A failure from one external job source should not prevent the system from processing other available sources.

## Maintainability

The system shall:

- Follow modular monolith principles.
- Keep modules loosely coupled.
- Use interfaces for external integrations.
- Use events for cross-module communication where appropriate.
- Follow separation of concerns.

## Extensibility

The system shall allow:

- New job sources to be added.
- New notification channels to be added.
- New application statuses to be introduced.
- New job filtering criteria to be introduced.

---

# Part 18: Future Enhancements

Future versions may include:

- Additional job sources.
- X job discovery.
- LinkedIn job discovery where technically and legally supported.
- Company career page discovery.
- Automatic job application.
- Resume matching.
- AI job scoring.
- Resume generation.
- Cover-letter generation.
- Advanced job recommendations.
- Additional notification channels.
- Application analytics.
- Automated daily application workflows.
- Job ranking and prioritization.
- Duplicate detection across different sources.

---

# Part 19: MVP Success Metrics

The MVP will be considered successful if it can:

- Automatically discover jobs without manual searching.
- Successfully retrieve jobs from the initial job source.
- Prevent duplicate job postings.
- Deliver new-job notifications.
- Allow users to track discovered jobs.
- Allow users to track applications.
- Reduce the time required to manually search for jobs.

The primary goal of Version 1 is reliable automated job discovery, not automatic job application.