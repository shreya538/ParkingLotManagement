##  Project Overview

The **Parking Lot Management System** is a console-based Java application developed using **Core Java and JDBC with Oracle Database**.  
It allows a parking lot manager to manage parking slots and vehicle tickets efficiently with proper validation and transaction handling.

##  Technologies Used

- Java (JDK 21)
- JDBC
- Oracle Database (XE)
- SQL
- Object Oriented Programming
- Exception Handling


##  Features

The system supports the following operations:

- Add new parking slots  
- View slot details  
- View all parking slots  
- Park a vehicle (ticket generation)  
- Exit vehicle (ticket closing)  
- Prevent parking when slot is full  
- Prevent deletion of slots with active tickets  


##  Project Structure

ParkingLotManagementSystem
│
├── com.parking.app
│ └── ParkingMain.java → Application Entry Point
│
├── com.parking.bean
│ ├── Slot.java → Slot Entity Class
│ └── Ticket.java → Ticket Entity Class
│
├── com.parking.dao
│ ├── SlotDAO.java → Database Operations for Slots
│ └── TicketDAO.java → Database Operations for Tickets
│
├── com.parking.service
│ └── ParkingService.java → Business Logic Layer
│
└── com.parking.util
├── DBUtil.java → Database Connection Utility
├── ValidationException.java
├── ParkingFullException.java
└── ActiveTicketException.java

##  Future Enhancements
  
- Dynamic parking charge calculation  
- Slot-wise reporting  
- Web-based interface using Servlets/JSP  

  <img width="795" height="241" alt="image" src="https://github.com/user-attachments/assets/8e33a396-9c4f-4257-ae1c-e61f50bbf525" />


