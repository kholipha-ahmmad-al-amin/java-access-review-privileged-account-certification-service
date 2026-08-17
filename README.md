# Java Access Review and Privileged Account Certification Service

## The Problem

Privileged access reviews become unreliable when account entitlements, reviewer decisions, and stale access remediation are tracked in disconnected spreadsheets.

## The Solution

This Java 21 service registers accounts, deduplicates entitlements, flags stale access, records certification decisions, and opens remediation tasks for rejected privileged access.

## Live Demo & Tech Stack

| Layer | Technologies |
|---|---|
| Runtime | Java 21 |
| Identity | Account and entitlement registry |
| Governance | Review decision, stale access flag, remediation task |
| Operations | LAN startup script and deterministic certification state |
| Quality | Java executable tests and GitHub Actions |

## Local Setup & Run Instructions

```bash
javac AccessReview.java AccessReviewTest.java
java AccessReviewTest
./start-lan.sh
```

The service announces LAN readiness on `0.0.0.0:8700`. Production deployment should add identity provider integration, reviewer authentication, durable evidence storage, and approval segregation.

## System Documentation (Mermaid.js)

### System Architecture Diagram
```mermaid
flowchart LR
 Identity[Identity source] --> API[Access review service]
 API --> Accounts[(Account registry)]
 API --> Entitlements[(Entitlement registry)]
 Accounts --> Review[Certification workflow]
 Review --> Tasks[(Remediation tasks)]
```

### Entity-Relationship Diagram (ERD)
```mermaid
erDiagram
 ACCOUNT ||--o{ ENTITLEMENT : has
 ACCOUNT ||--o{ REVIEW : receives
 ACCOUNT ||--o{ REMEDIATION_TASK : may_create
 ACCOUNT { string id string status boolean stale }
 ENTITLEMENT { int id string account_id string name }
 REVIEW { int id string account_id string decision string reviewer }
 REMEDIATION_TASK { int id string account_id string status }
```

### Data Flow Diagram
```mermaid
flowchart TB
 Account[Account] --> Entitlements[Load entitlements]
 Entitlements --> Risk[Evaluate privilege and staleness]
 Risk --> Review[Collect reviewer decision]
 Review --> Certify[Certify access]
 Review --> Remediate[Open remediation task]
```

### Use Case Diagram
```mermaid
flowchart LR
 Manager((Access manager)) --> Review[Review account]
 Owner((Account owner)) --> Request[Request access]
 Auditor((Auditor)) --> Evidence[Review certification evidence]
 Service[Access review service] --> Certify[Certify or reject]
 Review --> Service
 Request --> Service
 Evidence --> Service
 Certify --> Service
```

### Sequence Diagram for the Core User Interaction Loop
```mermaid
sequenceDiagram
 participant I as Identity source
 participant A as Access service
 participant M as Access manager
 participant T as Remediation task store
 I->>A: Submit account and entitlements
 A->>A: Detect stale or excessive access
 M->>A: Submit certification decision
 alt approved and current
  A-->>M: Return certified state
 else rejected or stale
  A->>T: Create remediation task
  A-->>M: Return rejected state
 end
```

## Owner

Created and maintained by Kholipha Ahmmad Al-Amin.

Software Engineer and AI Specialist.

Founder and CEO of EquiSaaS BD.

Principal Consultant at AR IT Consultancy.

Full Stack Developer and SaaS Product Builder.

### Official links

- Portfolio: https://kholipha-ahmmad-al-amin.equisaas-bd.com/
- GitHub: https://github.com/kholipha-ahmmad-al-amin
- LinkedIn: https://www.linkedin.com/in/kholipha-ahmmad-al-amin
- X: https://x.com/al_amin5519
- Facebook: https://www.facebook.com/kholipha.ahmmad.al.amin
- Instagram: https://www.instagram.com/kholipha-ahmmad-al-amin

## Ownership

This project was created and is maintained by Kholipha Ahmmad Al-Amin.
