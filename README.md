SMART WASTE COLLECTION MOBILE APP

System  Capability of the app

1. Access Management  Module

Multi-Role Provisioning: The system registers users into three distinct roles: Customer, Collector, and Admin.
Authentication: The system securely validates user credentials to prevent unauthorized access.
Role-Based Access Control (RBAC): The system restricts functionality based on the user's role (e.g., only Admins can view the master dashboard; only Collectors can view assigned routes).

2. Landmark-Based Booking Engine

Location Selection: The system provides customers with a predefined list of landmarks (e.g., 15 static zones in Hawassa) rather than raw GPS coordinates, bypassing the lack of formal street addressing in Ethiopia.
Pickup Request: The system allows customers to create a booking by selecting a landmark, choosing a waste type, and selecting a preferred time window.
State Machine Lifecycle: The system manages the booking through strict states: Pending → Assigned → Completed.

3. Static Dispatch & Routing Engine

Distance Matrix: The system utilizes a pre-calculated, static distance matrix between all 15 landmarks.
Route Optimization: When triggered by an Admin, the system runs a Nearest Neighbor Algorithm to sort the day's Pending bookings into the most efficient route, starting from a fixed depot.
Collector Assignment: The system assigns the optimized route to a specific collector, updating the booking state to Assigned.

4. Collector Operations Module

Route View: The system displays the ordered list of stops (landmarks) for the collector's assigned route.
Task Completion: The system allows collectors to mark specific pickups as Completed, which instantly updates the Admin dashboard.

5. Admin Dashboard & Analytics

Live Overview: The system provides Admins with a list of all bookings, their current states, and the assigned collectors.
Basic Analytics: The system aggregates data to show total daily pickups, collector completion rates, and the most active landmarks.

WHAT ARE EACH USER CAPABILITY 
Customer 
Collector
Admin


Customers
Registeration 
Loging in

Registration
Name of the user.
Email address of the user
Location of the user from the list of the land marks(so can be used as default location while booking).
Category of the user as household, hotel and small business.
Password for the account(view password as ux option for the user registering).

Logged user
Book a collection.
Watch the status of collection as pending, on process(assigned), and completed.
See collection history.
Setting for theme(only dark and default of light, change password).
See the current booking which is not completed.
When booking there are 3 categories of waste (recyclable, organic and others) with the time as morning(8:00 -12:00 or 2:00-6:00 ethiopianlocal time) and afternoon( 1:30-5:00 or 7:30-11 local time) and location but by default registration location is used with the option to change it as well.
Cancel Booking: Option to cancel a pickup request while it is still in the Pending state.
Report complaint and feedback through registered email.

 Collectors
View Task Details: See the specific waste type, the landmark location, and the customer's preferred time window for each stop.
Mark a specific assigned job as Completed (which removes it from their active list and updates the Admin dashboard)
Adim 
Dashboard Overview: See high-level metrics (e.g., "15 Pending Bookings," "5 Active Collectors," "40 Completed Pickups this week").
Handle Complaints.
