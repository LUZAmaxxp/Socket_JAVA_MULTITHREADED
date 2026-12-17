# Socket_JAVA_MULTITHREADED — Vignette Tax Calculator

A multithreaded Java client/server application over TCP sockets that calculates the **vehicle vignette tax** (taxe de vignette) in Morocco. Clients send car information as serialized objects; the server computes the tax and replies with a formatted response.

---

## Table of Contents

1. [Overview](#overview)
2. [Architecture](#architecture)
3. [Project Structure](#project-structure)
4. [How It Works](#how-it-works)
5. [Tax Calculation Rules](#tax-calculation-rules)
6. [Requirements](#requirements)
7. [Compile & Run](#compile--run)
8. [Program Output](#program-output)
9. [Screenshots](#screenshots)
10. [Features](#features)
11. [Protocol Summary](#protocol-summary)

---

## Overview

| Item | Value |
|------|-------|
| Language | Java 17 |
| Transport | TCP sockets (`localhost:700`) |
| Serialization | Java `Serializable` objects (`ObjectInputStream` / `ObjectOutputStream`) |
| Concurrency | One thread per client (`ServiceClient extends Thread`) |
| UI | Interactive terminal CLI with ANSI colors |

The **server** listens on port **700**, accepts connections, and spawns a dedicated thread per client. Each thread receives a `Voiture` object, computes the vignette tax, and sends back a human-readable response.

The **client** connects to the server, prompts the user for vehicle data (matricule, fuel type, power), sends the object, displays the server's answer, and loops until the user chooses to quit.

---

## Architecture

```
┌──────────────────┐         TCP :700          ┌──────────────────────────────┐
│                  │  ──── Voiture object ───► │                              │
│   CLIENT         │                           │   SERVER (Serveur.java)      │
│  (Client.java)   │  ◄─── String response ─── │                              │
│                  │                           │  ┌────────────────────────┐  │
│  • Scanner input │                           │  │ ServiceClient #1 (thread)│ │
│  • Send Voiture  │                           │  │ ServiceClient #2 (thread)│ │
│  • Print result  │                           │  │ ...                     │ │
└──────────────────┘                           │  └────────────────────────┘  │
                                               │  calculerTaxe(Voiture)      │
                                               └──────────────────────────────┘
```

### Components

| Class | Role |
|-------|------|
| `seveur.Serveur` | Main entry point of the server. Binds `ServerSocket(700)`, accepts clients in a loop, increments a client counter, and starts a `ServiceClient` thread for each. |
| `seveur.ServiceClient` | Worker thread. Reads `Voiture` objects from the socket, calls `calculerTaxe()`, sends back a formatted string, and logs each request with a timestamp. Handles disconnect (`EOFException`) gracefully. |
| `client.Client` | Interactive CLI client. Connects to `localhost:700`, loops: prompt → send `Voiture` → receive response → ask to continue. Validates fuel type input. |
| `entity.Voiture` | Serializable data class: `carburant`, `matricule`, `puissance`. Shared between client and server. |

---

## Project Structure

```
VIgnette_Socket/
├── README.md
├── screenshot_client.png          # Client terminal output
├── screenshot_server.png          # Server terminal output
├── run_server.bat                 # Helper: launch server (Windows)
├── run_client.bat                 # Helper: launch client (Windows)
├── bin/                           # Compiled .class files
│   ├── client/Client.class
│   ├── entity/Voiture.class
│   └── seveur/
│       ├── Serveur.class
│       └── ServiceClient.class
└── src/
    ├── client/
    │   └── Client.java
    ├── entity/
    │   └── Voiture.java
    └── seveur/
        ├── Serveur.java
        └── ServiceClient.java
```

---

## How It Works

### 1. Server startup
1. Creates a `ServerSocket` on port **700**.
2. Prints a banner and waits for connections (`accept()`).
3. On each connection: increments the client counter and starts `new ServiceClient(socket, num).start()`.

### 2. Client connection
1. Opens a `Socket("localhost", 700)`.
2. Wraps streams in `ObjectOutputStream` / `ObjectInputStream`.
3. Enters a loop:
   - Asks for **matricule**, **carburant** (validated: `hybride` / `gazoil` / `essence`), **puissance**.
   - Creates a `Voiture` and writes it to the stream.
   - Reads the server's `String` response and prints it.
   - Asks whether to continue (`Oui`/`Non`).

### 3. Per-client thread (`ServiceClient`)
1. Logs client IP and assigned number with timestamp.
2. Loop: read `Voiture` → `calculerTaxe(v)` → build response string → write back.
3. On disconnect (`EOFException`): logs "Client #N deconnecte" and closes the socket.

### 4. Data flow

```
Client                          Server
  │                               │
  │  ObjectOutputStream.writeObject(Voiture)
  │ ─────────────────────────────►│
  │                               │  taxe = calculerTaxe(v)
  │  ObjectOutputStream.writeObject(String)
  │ ◄─────────────────────────────│
  │  print response               │  log request
```

---

## Tax Calculation Rules

Implemented in `ServiceClient.calculerTaxe(Voiture v)`:

| Fuel (carburant) | Power (puissance) | Tax (DH) |
|------------------|-------------------|----------|
| **hybride** | any | **0** (exonéré) |
| **essence** | < 8 ch | 350 |
| **essence** | 8 – 10 ch | 650 |
| **essence** | 11 – 14 ch | 3 000 |
| **essence** | > 14 ch | 8 000 |
| **gazoil** | < 8 ch | 700 |
| **gazoil** | 8 – 10 ch | 1 500 |
| **gazoil** | 11 – 14 ch | 6 000 |
| **gazoil** | > 14 ch | 20 000 |
| *unknown* | — | -1 (error) |

---

## Requirements

- **JDK 17+** (`javac` and `java` on PATH)
- Windows / Linux / macOS terminal supporting ANSI colors (optional; works without colors too)
- Port **700** free on localhost

Check your version:

```bash
java -version
javac -version
```

---

## Compile & Run

### Compile

```bash
# From project root
javac --release 17 -encoding UTF-8 -d bin src/client/Client.java src/entity/Voiture.java src/seveur/Serveur.java src/seveur/ServiceClient.java
```

Or compile everything at once (PowerShell):

```powershell
javac --release 17 -encoding UTF-8 -d bin (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object FullName)
```

### Run — Terminal 1 (Server)

```bash
java -cp bin seveur.Serveur
```

### Run — Terminal 2 (Client)

```bash
java -cp bin client.Client
```

> **Important:** start the **server first**, then the client. The client will fail with `Connection refused` if no server is listening.

### Windows helpers

```bat
run_server.bat    :: starts server in a new window
run_client.bat    :: starts client with sample input
```

---

## Program Output

### Server terminal

```
========================================
 SERVEUR - Calcul de taxe vignette
========================================
  [16:00:17] Serveur demarre sur le port 700
  [16:00:17] En attente de connexions ...

  [16:00:56] Client #1 connecte depuis /127.0.0.1:55621
  [16:00:56] Client #1 demande : 12345AB | taxe = 650 DH
  [16:00:56] Client #1 demande : AB999CD | taxe = 0 DH
  [16:00:56] Client #1 deconnecte.
```

### Client terminal

```
========================================
 CLIENT - Calcul de taxe vignette
========================================
  Connexion au serveur localhost:700 ...
  [OK] Connecte au serveur !

  --- Nouvelle voiture ---
  Matricule          : 12345AB
  Carburant (hybride/gazoil/essence) : essence
  Puissance (ch)     : 9
  >> Vignette : 12345AB (essence, 9ch) -> 650 DH

  Voulez-vous continuer ? (Oui/Non) : Oui

  --- Nouvelle voiture ---
  Matricule          : AB999CD
  Carburant (hybride/gazoil/essence) : hybride
  Puissance (ch)     : 12
  >> Vignette : AB999CD (hybride, 12ch) -> EXONERE (0 DH)

  Voulez-vous continuer ? (Oui/Non) : Non

  Client deconnecte. Au revoir !
```

### Sample interaction explained

| Step | Input | Server computes | Response |
|------|-------|-----------------|----------|
| 1 | `12345AB`, `essence`, `9` | essence + 9 ch → 650 DH | `Vignette : 12345AB (essence, 9ch) -> 650 DH` |
| 2 | `Oui` | — | continue loop |
| 3 | `AB999CD`, `hybride`, `12` | hybride → 0 DH | `Vignette : AB999CD (hybride, 12ch) -> EXONERE (0 DH)` |
| 4 | `Non` | — | disconnect |

---

## Screenshots

### Client

![Client output](screenshot_client.png)

### Server

![Server output](screenshot_server.png)

---

## Features

- **Multithreaded server** — each client is served in its own `ServiceClient` thread; multiple clients can connect concurrently.
- **Java object serialization** — `Voiture` is sent as a real object, not a raw string.
- **Input validation** — fuel type is checked against `hybride` / `gazoil` / `essence`; invalid values re-prompt.
- **Colored terminal UI** — ANSI colors (cyan prompts, green success, yellow warnings, red errors, bold values).
- **Timestamped server logs** — every connection, request, and disconnect is logged with `HH:mm:ss`.
- **Graceful disconnect** — server catches `EOFException` and closes the socket cleanly; client closes all streams on exit.
- **Error handling** — friendly messages for unreachable server, network errors, and invalid responses.

---

## Protocol Summary

| Direction | Type | Content |
|-----------|------|---------|
| Client → Server | `entity.Voiture` | `carburant`, `matricule`, `puissance` |
| Server → Client | `String` | Formatted vignette result (e.g. `Vignette : AB123CD (essence, 9ch) -> 650 DH`) |
| Disconnect | stream close | Server detects `EOFException` |

**Port:** `700/tcp`  
**Host:** `localhost` (configurable in `Client.java` via `HOST` constant)

---

## License

Educational project — free to use and modify for learning purposes.
