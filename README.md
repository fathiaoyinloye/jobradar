# JobRadar

JobRadar is a web-based job discovery platform that automatically searches configured job sources for relevant job opportunities, stores discovered jobs, prevents duplicates, and notifies users when new opportunities are found.

The system is designed to reduce the time job seekers spend manually searching multiple platforms for opportunities.

## Project Status

**Version:** MVP  
**Status:** In Development

## Core Features

- User registration and authentication
- Job preference management
- Search query management
- Automated job discovery
- External job source integration
- Duplicate job detection
- Job posting management
- Job saving and ignoring
- Application tracking
- Job notifications

## Architecture

JobRadar uses a **Modular Monolith** architecture with event-driven communication between modules.

```text
                         JobRadar
                            |
        +-------------------+-------------------+
        |                   |                   |
       User             Discovery              Job
        |                   |                   |
        |                   |                   |
   Preferences         Job Sources        Applications
        |                   |                   |
        +-------------------+-------------------+
                            |
                      Notifications
```

## Technology Stack

### Backend

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL

### Frontend

- Separate frontend application
- REST API communication with the backend

## Initial Job Source

The MVP initially supports:

- Adzuna

Additional sources will be implemented using the Strategy Pattern.

## Notification Channels

The MVP initially supports:

- Telegram
- Email

## Project Structure

```text
jobradar/
│
├── backend/
│
├── frontend/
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

## Backend Modules

```text
backend/
└── src/main/java/com/jobradar/
    ├── common/
    ├── user/
    ├── preference/
    ├── searchquery/
    ├── source/
    ├── discovery/
    ├── job/
    ├── application/
    └── notification/
```

## Documentation

Project documentation is available in the `docs` directory.

- [Product Requirements Document](docs/PRD.md)
- [API Documentation](docs/API.md)
- [Architecture](docs/ARCHITECTURE.md)
- [Use Case Diagram](docs/use-case-diagram.puml)
- [Class Diagram](docs/class-diagram.puml)
- [ER Diagram](docs/erd.puml)

## MVP Goal

The MVP is considered complete when a user can:

1. Register and log in.
2. Configure job preferences.
3. Create search queries.
4. Search configured job sources.
5. Discover and store new jobs.
6. Prevent duplicate job postings.
7. Receive notifications for relevant jobs.
8. View job details.
9. Save jobs.
10. Track job applications.

## Future Plans

Future versions may include:

- Additional job sources
- Company career page discovery
- X job discovery
- Automated job application
- Resume matching
- AI job scoring
- Cover-letter generation
- Application analytics
- Additional notification channels

## License

This project is currently for educational and development purposes.
