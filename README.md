SMART WASTE COLLECTION MOBILE APP

System  Capability of the app

**1. Access Management  Module**

-Multi-Role Provisioning: The system registers users into three distinct roles: Customer, Collector, and Admin.

-Authentication: The system securely validates user credentials to prevent unauthorized access.

-Role-Based Access Control (RBAC): The system restricts functionality based on the user's role (e.g., only Admins can view the master dashboard; only Collectors can view assigned routes).

**2. Landmark-Based Booking Engine**

-Location Selection: The system provides customers with a predefined list of landmarks (e.g., 15 static zones in Hawassa) rather than raw GPS coordinates, bypassing the lack of formal street addressing in Ethiopia.

-Pickup Request: The system allows customers to create a booking by selecting a landmark, choosing a waste type, and selecting a preferred time window.

-State Machine Lifecycle: The system manages the booking through strict states: Pending → Assigned → Completed.

**3. Static Dispatch & Routing Engine**

Distance Matrix: The system utilizes a pre-calculated, static distance matrix between all 15 landmarks.

Route Optimization: When triggered by an Admin, the system runs a Nearest Neighbor Algorithm to sort the day's Pending bookings into the most efficient route, starting from a fixed depot.

Collector Assignment: The system assigns the optimized route to a specific collector, updating the booking state to Assigned.

**4. Collector Operations Module**

Route View: The system displays the ordered list of stops (landmarks) for the collector's assigned route.

Task Completion: The system allows collectors to mark specific pickups as Completed, which instantly updates the Admin dashboard.

**5. Admin Dashboard & Analytics**

Live Overview: The system provides Admins with a list of all bookings, their current states, and the assigned collectors.

Basic Analytics: The system aggregates data to show total daily pickups, collector completion rates, and the most active landmarks.

 
