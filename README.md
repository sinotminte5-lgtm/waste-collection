# 🌿 CleanCity

### Smart Waste Collection Mobile Application

> **A smarter way to keep our city clean.**
>
> A landmark-based waste collection platform designed to simplify waste pickup requests, coordinate collectors, and improve urban waste management.

---

## 📌 Project Overview

CleanCity is a mobile-based waste collection management system that connects customers, waste collectors, and administrators through a centralized digital platform.

The system enables customers to request waste collection using predefined landmarks, track their booking progress, and manage their collection history. Collectors receive optimized pickup routes, while administrators manage bookings, assign collectors, monitor operations, and handle customer complaints.

Unlike systems that depend on precise GPS coordinates, CleanCity uses predefined geographical landmarks to simplify location selection in areas where formal street addressing is limited.

---

## ⚙️ Core System Capabilities

### 01. 🔐 Access Management Module

Provides secure authentication and role-based access control across three user categories.

| Feature | Description |
|:---|:---|
| Multi-Role Provisioning | Supports Customer, Collector, and Admin accounts. |
| Authentication | Securely validates user credentials. |
| Role-Based Access Control | Restricts system functionality according to assigned user roles. |

**User Roles:**
- `Customer` — Requests and tracks waste collections.
- `Collector` — Views assigned routes and completes pickup tasks.
- `Admin` — Manages bookings, collectors, and system operations.

---

### 02. 📍 Landmark-Based Booking Engine

Simplifies waste collection requests through predefined geographical landmarks rather than raw GPS coordinates.

**Key Features**

- **Location Selection:** Provides a predefined list of 15 static landmarks in Hawassa.
- **Pickup Request:** Allows customers to select a landmark, waste category, and preferred collection time.
- **Booking Lifecycle:** Maintains a structured booking state machine.

**Booking Lifecycle**

`Pending` → `Assigned` → `Completed`

---

### 03. 🗺️ Static Dispatch & Routing Engine

Organizes daily waste collection requests into efficient pickup routes.

| Component | Function |
|:---|:---|
| Distance Matrix | Uses pre-calculated distances between 15 landmarks. |
| Route Optimization | Applies the Nearest Neighbor Algorithm to organize pending bookings. |
| Fixed Depot | Uses a predefined starting location for route calculation. |
| Collector Assignment | Assigns the optimized route to a specific collector. |

The routing process is triggered by the administrator and updates the corresponding booking states to `Assigned`.

---

### 04. 🚛 Collector Operations Module

Provides collectors with the information and functionality required to manage assigned pickup tasks.

- **Route View:** Displays an ordered list of assigned collection stops.
- **Task Details:** Shows waste categories, customer landmarks, and preferred collection time windows.
- **Task Completion:** Allows collectors to mark individual pickups as `Completed`.
- **Automatic Updates:** Reflects completed collection tasks on the administrator dashboard.

---

### 05. 📊 Admin Dashboard & Analytics

Provides administrators with a centralized overview of collection activities.

**Dashboard Metrics**

| Metric | Example |
|:---|---:|
| Pending Bookings | 15 |
| Active Collectors | 5 |
| Completed Pickups This Week | 40 |

**Administrative Capabilities**

- Monitor all customer bookings and their current states.
- View assigned collectors.
- Manage and monitor collection activities.
- Analyze daily pickup statistics.
- Identify the most active collection landmarks.
- Monitor collector completion rates.
- Review and handle customer complaints.

---

## 👥 User Capabilities

The application provides three separate user experiences, each designed around its specific responsibilities.

### 🟢 01. Customer

Customers can register, request waste collection, track their bookings, and manage their accounts.

**Registration & Authentication**

Users can create an account using the following information:

| Field | Description |
|:---|:---|
| Full Name | Customer's name |
| Email Address | Registered email address |
| Landmark | Default collection location |
| Customer Category | Household, Hotel, or Small Business |
| Password | Account authentication password |

Additional registration functionality includes a password visibility option.

**Customer Dashboard & Features**

- Book a new waste collection.
- View the current active booking.
- Track collection status.
- Access previous collection history.
- Cancel pending collection requests.
- Submit complaints and feedback through their registered email.
- Change application theme.
- Change account password.

**Waste Collection Booking**

Customers can select one of three waste categories:

| Category | Description |
|:---|:---|
| ♻️ Recyclable | Recyclable waste materials |
| 🌱 Organic | Organic waste materials |
| 🗑️ Others | Other waste categories |

**Available Collection Time Windows**

| Period | Collection Time |
|:---|:---|
| Morning | 08:00 – 12:00 |
| Morning | 14:00 – 18:00 |
| Afternoon | 13:30 – 17:00 |
| Afternoon | 19:30 – 23:00 |

*All collection times follow the Ethiopian local-time conventions specified for the application.*

**Booking Location**

The landmark selected during registration is automatically used as the default booking location. Customers can change the location when creating a collection request.

**Booking Management**

Customers can monitor the following booking states:

- `Pending` — Collection request has been received.
- `Assigned` — A collector has been assigned.
- `Completed` — Waste collection has been completed.

> **Cancellation Rule:** A customer can cancel a booking only while its status is `Pending`.

---

### 🟡 02. Collector

Collectors are responsible for completing the collection tasks assigned by the administrator.

**Collector Capabilities**

- View assigned collection routes.
- Access the ordered list of pickup landmarks.
- View specific waste categories for each collection.
- View customer-selected collection time windows.
- Access individual pickup task details.
- Mark assigned collection tasks as `Completed`.

Once a task is completed, it is removed from the collector's active task list and the administrator dashboard is updated.

---

### 🔴 03. Administrator

The administrator oversees the application's overall collection operations.

**Administrative Capabilities**

- Access the main administration dashboard.
- View total pending bookings.
- Monitor active collectors.
- Track completed pickups.
- View all collection requests and their statuses.
- View assigned collectors.
- Trigger route optimization.
- Assign optimized routes to collectors.
- Monitor collection statistics.
- Identify the most active landmarks.
- Review and handle customer complaints.

---

## 🔄 Booking & Collection Workflow

The application follows a structured workflow to manage collection requests from submission to completion.

1. **Customer Registration** — A customer creates an account and selects a default landmark.
2. **Booking Creation** — The customer selects a waste category, landmark, and preferred time window.
3. **Pending Request** — The booking is registered with the status `Pending`.
4. **Route Optimization** — The administrator triggers the Nearest Neighbor Algorithm to organize pending collection requests.
5. **Collector Assignment** — The optimized route is assigned to a collector.
6. **Collection Process** — The collector views assigned stops and performs the collection tasks.
7. **Completion** — The collector marks the pickup as `Completed`.
8. **Dashboard Update** — The system updates the administrator's collection records and analytics.

---

## 🏗️ System Architecture Overview

CleanCity is organized around five core functional modules:

| Module | Primary Responsibility |
|:---|:---|
| Access Management | Authentication and role-based permissions |
| Booking Engine | Landmark selection and collection requests |
| Routing Engine | Route optimization and collector assignment |
| Collector Operations | Pickup execution and task completion |
| Admin Dashboard | Operational management and analytics |

These modules work together to provide a centralized waste collection management system.

---

## 🎯 Project Objectives

- Digitize the traditional waste collection request process.
- Simplify collection location selection through predefined landmarks.
- Improve coordination between customers and collectors.
- Optimize daily collection routes using a computational algorithm.
- Provide transparent booking status tracking.
- Improve administrative monitoring and operational decision-making.
- Support more organized and efficient urban waste collection.

---

## 🌍 Project Vision

> **Cleaner Today. Greener Tomorrow.**
>
> Building a more organized, accessible, and efficient waste collection experience through technology.

---

<p align="center">
  <strong>CleanCity</strong>
  <br/>
  <sub>Smart Waste Collection Management System</sub>
  <br/><br/>
  Made with purpose for a cleaner city. 🌱
</p>
