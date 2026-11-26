# 💬 Multi-Client Console Chat Application

A real-time multi-client chat application developed using **Java 21**, **Socket Programming**, **TCP/IP Networking**, and **Multithreading**. The application follows a Client-Server architecture, allowing multiple users to connect to a centralized server and communicate simultaneously.

## 📌 Project Overview

The Multi-Client Console Chat Application enables multiple clients to exchange messages in real time through a centralized Java server. Each client connection is managed independently using threads, allowing multiple users to communicate concurrently.

This project demonstrates practical implementation of Core Java, network communication, concurrent programming, and client-server architecture without requiring an external database or third-party libraries.

## ✨ Features

- **Multiple Client Connections:** Supports multiple users connecting to a single server simultaneously.
- **Real-Time Messaging:** Enables instant message exchange between connected users.
- **Message Broadcasting:** Automatically delivers messages to all connected clients.
- **Unique Usernames:** Prevents multiple connected users from registering with the same username.
- **Online User Tracking:** Displays the list of currently connected users.
- **Join Notifications:** Notifies users when a new participant joins.
- **Leave Notifications:** Notifies users when someone disconnects.
- **Multithreading:** Handles each client connection independently.
- **Command Support:** Provides commands to view online users and leave the chat.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| Socket Programming | Client-server communication |
| TCP/IP | Reliable network communication |
| Multithreading | Simultaneous client handling |
| Java I/O Streams | Sending and receiving messages |
| ConcurrentHashMap | Managing connected clients |

## 🏗️ System Architecture

The application follows a centralized Client-Server architecture.

```text
             CHAT SERVER
             (Port 5000)
                  |
       +----------+----------+
       |          |          |
    Client 1   Client 2   Client 3
     Alice       Bob      Charlie
       |          |          |
       +----------+----------+
          Message Exchange
```

### How It Works

1. The server starts and listens for incoming connections on port 5000.
2. Clients connect to the server using TCP sockets.
3. The server creates a separate thread for each connected client.
4. Each client registers with a unique username.
5. Messages are sent to the server and broadcast to all connected clients.
6. The server manages client connections and disconnections.

## 📂 Project Structure

```text
multi-client-chat-application/
│
├── src/
│   ├── Server.java
│   └── Client.java
│
├── .gitignore
├── LICENSE
└── README.md
```

## ⚙️ Installation and Execution

### Prerequisites

- Java Development Kit (JDK 21 or later)
- Command Prompt or PowerShell
- Basic understanding of Java

### Step 1: Clone the Repository

```bash
git clone https://github.com/Nisvika/multi-client-chat-application.git
```

### Step 2: Navigate to the Project Directory

```bash
cd multi-client-chat-application
```

### Step 3: Compile the Java Files

```bash
javac -d out src/Server.java src/Client.java
```

### Step 4: Start the Server

```bash
java -cp out Server
```

The server will start listening on port 5000.

### Step 5: Start the Clients

Open separate terminal windows and execute:

```bash
java -cp out Client
```

Run the command in multiple terminals to connect additional users.

Enter a different username for each client.

## 💻 Available Chat Commands

| Command | Description |
|---|---|
| `/users` | Displays all currently connected users |
| `/quit` | Disconnects the client from the chat |

## 🚀 Future Enhancements

- Private messaging between users
- Multiple group chat rooms
- Message timestamps
- Chat history and message storage
- User authentication
- File sharing
- Graphical user interface
- Secure communication using encryption


## 📸 Application Screenshots

### 1. Server Running
![Server Running](screenshots/server-running.png)

### 2. Client joining
![Client joining](screenshots/user1-joined.png) ![Client joining](screenshots/user2-joined.png)

### 3. Client Communication
![Client Communication](screenshots/client-communication.png)

### 4. Online Users
![Online Users](screenshots/online-users.png)

### 5. User leaving notification
![User leaving notification](screenshots/user-leaving-notification.png)


## 🎯 Learning Outcomes

- Understanding Java Socket Programming.
- Implementing TCP/IP client-server communication.
- Working with Java Multithreading.
- Managing concurrent client connections.
- Understanding Java I/O Streams.
- Developing real-time network applications.

## 👨‍💻 Author

**NISVIKA**

Java Developer | Software Development Enthusiast

## 📄 License

This project is licensed under the MIT License.
