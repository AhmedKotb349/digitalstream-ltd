# 📡 DigitalStream LTD — Audience Segmentation System

A Java console application for managing content categories and audience segments, built to demonstrate three classic **GoF design patterns** working together.

## ✨ What it does

- **Admin login** — only registered admins can enter the system
- **Create audience segments** and **edit their descriptions**
- **Search users** and **assign them to segments**
- **Real-time event logging** — every assignment is announced to registered observers

## 🧩 Design patterns

| Pattern | Where | Purpose |
|---|---|---|
| **Singleton** | `SegmentManager` | One shared manager that owns all segments and users |
| **Proxy** | `SegmentProxy` → real segment service | Adds validation and logging in front of the real operations |
| **Observer** | `AssignmentLogger` (a `SegmentObserver`) | Gets notified whenever a user is assigned to a segment |

## 📁 Repository contents

```
Project Code/            NetBeans project and a VS Code copy of the sources
Diagrams/                UML diagrams for the system (EdrawMax .eddx + images)
DigitalStream-LTD_Project_Report.pdf   Full project report
```

**UML set (7 diagrams):** Use Case, Class, Sequence (×2), Activity (×2) and State Chart — also collected in the [uml-portfolio](https://github.com/AhmedKotb349/uml-portfolio) repo.

## 🛠️ Tech Stack

`Java` · `OOP` · `GoF Design Patterns` · `NetBeans`

## ▶️ Run it

Open the project in **NetBeans** (or the VS Code copy), then run the `Digitalstream_Ltd` main class and log in with an admin account.

> The demo admin accounts are defined in the source as part of the coursework exercise — they are not meant for production use.

---

Built by **[Ahmed Kotb](https://github.com/AhmedKotb349)** · [Portfolio](https://ahmedkotb349.github.io) · [LinkedIn](https://www.linkedin.com/in/ahmedkotb349)
