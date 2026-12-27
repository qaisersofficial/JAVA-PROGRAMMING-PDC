# JAVA-PROGRAMMING-PDC

Laboratory material for **CS-426L Parallel and Distributed Computing** (Fall 2026), Department of Computer Science, Air University, Kharian Campus. Instructor: Mr. Qaiser Ali.

The labs move from Java basics to multithreading, the Fork/Join framework, concurrent collections, cache-aware programming, and message passing with MPJ Express, and end with group projects.

## Learning outcomes

By the end of the labs, students should be able to:

- Explain processes, threads, concurrency, parallelism, and distributed execution.
- Write and test Java programs using threads, Fork/Join, and concurrent collections.
- Measure performance and explain it in terms of speedup, overhead, and cache locality.
- Use MPJ Express to build message-passing programs and run them with multiple processes.
- Identify common issues such as race conditions, deadlocks, communication overhead, and load imbalance.

## Repository contents

| Folder | Contents |
| --- | --- |
| `Lab 1` to `Lab 8` (also `Lab 1.1`, `LAB 2`) | In-lab examples and practice code |
| [Lab Tasks](<Lab Tasks>) | Graded lab tasks and their solutions |
| [Projects A Section](<Projects A Section>) | Project and presentation archives for Section A, with a tracking spreadsheet |
| [PDC Projects B Section](<PDC Projects B Section>) | Project list and defense slides for Section B |

`Integer.java` in the root folder is a scratch file and is not part of any lab.

## In-lab examples

| Lab | Topic | Main files |
| --- | --- | --- |
| [Lab 1](<Lab 1>) | JDK setup and Java data types | [Setup guide](<Lab 1/README.md>), `Main.java`, `Types.java` |
| [Lab 1.1](<Lab 1.1>) | Input, random numbers, and basic syntax | `Task1/Start.java` |
| [LAB 2](<LAB 2>) | Object-oriented Java: variable hiding, inheritance, encapsulation, strings | `Question 1` to `Question 3`, `folder` |
| [Lab 3](<Lab 3>) | Stacks and queues | `Lab manual`, `Lab Task 2`, `Lab Task 2 v1` |
| [Lab 4](<Lab 4>) | Creating threads with `Thread` and `Runnable`, thread names | `Creating thread in java`, `Thread Runnable`, `Lab Task3`, [Threads.html](<Lab 4/Threads.html>) |
| [Lab 5](<Lab 5>) | Fork/Join: `RecursiveAction` and `RecursiveTask` | `Example 1`, `Example 2` |
| [Lab 6](<Lab 6>) | Sequential vs. parallel maximum finding and merge sort | `AppMax.java`, `AppMerge.java` |
| [Lab 7](<Lab 7>) | Synchronized vs. concurrent maps | `Lab07MapsDemo.java`, `Lab07Maps.java` |
| [Lab 8](<Lab 8>) | Cache locality: row, column, and strided access | `CacheLocality1.java`, `CacheLocality2.java` |

[Lab 7](<Lab 7>) also holds the documentation and code archive for Lab Task 7 (matrix multiplication and memory locality).

## Lab tasks

| Task | Topic | Material |
| --- | --- | --- |
| [1](<Lab Tasks/Lab Task 1>) | Inheritance, encapsulation, and order calculation | Code, PDF solution |
| [2](<Lab Tasks/Lab Task 2>) | Stack and queue applications: transaction log, symmetry check, event pipeline, byte reversal | Code, Word solution |
| [3](<Lab Tasks/Lab Task 3>) | Multithreading with the `Thread` class | Code, Word solution |
| [4](<Lab Tasks/Lab Task 4>) | Fork/Join: multiply, increment, factorial, count even numbers | Code, PDF solution |
| [5](<Lab Tasks/Lab Task 5>) | Fork/Join: parallel sum, maximum, and merge sort | Code, PDF solution |
| [6](<Lab Tasks/Lab Task 6>) | `HashMap`, `SynchronizedMap`, and `ConcurrentHashMap` | Code, Word solution |
| [7](<Lab Tasks/Lab Task 7>) | Matrix multiplication loop orders, memory locality, and cache | Code, Word solution, diagrams |
| [8](<Lab Tasks/Lab Task 8>) | Blocked (tiled) matrix multiplication and block sizes | Code, PDF solution |
| [9](<Lab Tasks/Lab Task 9>) | MPJ Express installation and environment variables | PDF guide, software archive |
| [10](<Lab Tasks/Lab Task 10>) | MPJ Express and Eclipse setup | PDF guides |
| [11](<Lab Tasks/Lab Task 11>) | Java programming practice in four question sets | Code, PDF solution |
| [12](<Lab Tasks/Lab Task 12>) | First MPI program: Hello World in Eclipse | Eclipse project `MPJTest`, PDF solution |
| [13](<Lab Tasks/Lab Task 13>) | `Scatter` and `Gather` collectives | `scatterGather.java`, Word handout |

## Projects

### Section A

| Group | Project |
| --- | --- |
| 1 | GPU-Accelerated ML Intrusion Detection System |
| 2 | Real-Time Fraud Detection System |
| 3 | GPU-Accelerated Distributed Ransomware Early Detection and Behavioral Analysis System |
| 4 | Network Traffic Threat Analyzer |
| 5 | Cyber City (smart city management system) |
| 6 | Integrated Parallel Network Security Monitoring System |
| 7 | Distributed Security Log Analyzer |
| 8 | CyberShield: Parallel and Distributed Simulation of Network Attack Containment |
| 9 | Distributed Port Scanner with GPU Vulnerability Detection |
| 10 | Distributed Network Traffic Analysis and Anomaly Detection System |
| 11 | AI-Based Sensitive Data Detector |
| 12 | Parallel Cloud Log Anomaly and Brute-Force Detector |
| 13 | Parallel Deep Packet Inspection Engine |
| 14 | Distributed Phishing URL Detector |
| 15 | LogHunter: brute-force login detection |
| 16 | Distributed Chat Application |

### Section B

| Group | Project |
| --- | --- |
| 1 | Smart Exam System: Online Examination and Parallel Evaluation |
| 2 | Parallel VisionLab: CPU, Multicore, and CUDA Image Processing |
| 3 | Post-Quantum Blockchain with Parallel Signature Verification |
| 4 | DistriCompute: Distributed Parallel Computing and Performance Analysis |
| 5 | TaskStorm: Live Parallel and Distributed Computing Observatory |
| 6 | Multi-Threaded Log Parsing and Threat Detection Engine |
| 7 | Parallel and Distributed Network Scanner |
| 8 | Parallel and Distributed Student Result Processing System |
| 9 | Multithreaded Cybersecurity Log Analysis and Performance Monitoring |
| 10 | Parallel Matrix and Graph Computing Engine |
| 11 | ForenSync: Parallel Digital Forensics Evidence Triage |

## Getting started

### Requirements

- **JDK 21 LTS** is recommended (see the [setup guide](<Lab 1/README.md>)). The `MPJTest` Eclipse project is configured for JavaSE-25, so change its JRE under **Project → Properties → Java Build Path** if you use another version.
- **Eclipse IDE for Java Developers** or **VS Code** with the Java extensions.
- **MPJ Express 0.44**, for the MPI labs.
- **Git**.

```bash
git clone https://github.com/qaisersofficial/JAVA-PROGRAMMING-PDC.git
cd JAVA-PROGRAMMING-PDC
```

### Running a Java example

Compile and run from the folder that holds the source file. Quote paths that contain spaces.

```bash
cd "Lab 6/Maximum Finding sequential vs parrallel"
javac *.java
java AppMax
```

If a folder contains `tempCodeRunnerFile.java` (created by the VS Code Code Runner extension), compile only the file you need, for example `javac Stack.java`.

## MPJ Express

### Setup

1. Install the JDK and check it with `java -version` and `javac -version`.
2. Download [MPJ Express](http://www.mpjexpress.org/download.php) and extract it, for example to `C:\mpj-v0_44`.
3. Set the `MPJ_HOME` environment variable to that folder and add `%MPJ_HOME%\bin` to `Path`.
4. Open a new terminal and run `mpjrun.bat` to confirm that it is found.
5. In Eclipse, add `lib/mpj.jar` under **Project → Properties → Java Build Path → Libraries → Add External JARs**.

Step-by-step guides with screenshots are in [Lab Task 9](<Lab Tasks/Lab Task 9>) and [Lab Task 10](<Lab Tasks/Lab Task 10>).

### Running the MPI programs

On Windows, in multicore mode:

```bat
cd "Lab Tasks\Lab Task 13"
javac -cp "%MPJ_HOME%\lib\mpj.jar" scatterGather.java
mpjrun.bat -np 4 scatterGather
```

On Linux or macOS, use `mpjrun.sh` and `$MPJ_HOME/lib/mpj.jar`.

`scatterGather` is written for exactly **4 processes**. It scatters `10 20 30 40`, each process doubles its value, and the root gathers `20 40 60 80`. The order of the per-process output lines can change between runs.

### Cluster mode

The repository does not yet include a multi-node lab (the `machines` file in `MPJTest` lists only `localhost`). To run on a cluster, use only machines you are authorized to use:

1. Install the same JDK and MPJ Express version on every host, with `MPJ_HOME` and `Path` set.
2. Confirm that the hosts can reach each other and that the firewall allows the required ports.
3. List the hosts in a `machines` file, then start the MPJ Express daemons and run with the `niodev` device, following the MPJ Express documentation.
4. Test with a small program first, then measure elapsed time and speedup for larger inputs.

Do not commit passwords, private keys, or private network details.

## Lab submission and good practice

- Include the objective, algorithm outline, source code, run commands, sample output, and a short discussion of results.
- State the JDK and MPJ Express versions and the machine used.
- Check that a parallel program gives correct results before discussing its performance.
- Keep compiled `.class` files, installers, machine-specific paths, and credentials out of new commits.
