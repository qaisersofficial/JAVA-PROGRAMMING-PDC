# JAVA-PROGRAMMING-PDC

Course laboratory material for **Java Parallel and Distributed Computing (PDC)**. The repository is intended to progress from Java and concurrency fundamentals to message-passing programs, multi-node execution, and lab projects. Use the lecture PDFs and the corresponding source-code examples as the primary course material; keep exercises and solutions organized by topic.

## Learning outcomes

By the end of the labs, students should be able to:

- Explain processes, threads, concurrency, parallelism, and distributed execution.
- Write and test Java programs using threads, synchronization, and concurrency utilities.
- Use MPJ Express to build message-passing programs and run them with multiple processes.
- Configure a small cluster, launch a program across its nodes, and interpret its output and performance.
- Identify common issues such as race conditions, deadlocks, communication overhead, and load imbalance.

## Suggested lab sequence

1. Java refresher: syntax, classes, collections, compilation, and command-line execution.
2. Processes, threads, and the difference between concurrency and parallelism.
3. Creating threads with `Thread` and `Runnable`; joining and thread lifecycle.
4. Shared state and synchronization: `synchronized`, locks, race conditions, and critical sections.
5. Thread communication: `wait`, `notify`, and `notifyAll`.
6. Java concurrency utilities: `ExecutorService`, `Callable`, `Future`, atomics, and concurrent collections.
7. Performance and correctness: contention, deadlock, starvation, speedup, and efficiency.
8. Distributed-programming foundations: message passing, client-server concepts, and communication costs.
9. MPJ Express: point-to-point communication, collectives, and multi-process execution.
10. Cluster-based lab exercises and a small parallel/distributed project.

## Repository organization

Keep each lab self-contained and include its source, a short explanation, run instructions, and exercises where applicable. A suggested layout is:

```text
lectures/          # lecture notes and PDFs, if permitted for repository distribution
lab-01-java/       # starter code, exercises, and examples
lab-02-threads/
...
mpj-examples/      # MPJ Express programs and run instructions
cluster-labs/      # host configuration notes and multi-node exercises
```

Follow the actual filenames and topics supplied with the course material; do not assume every suggested folder already exists.

## Software requirements

- A JDK supported by the course's Eclipse and MPJ Express versions. Check version compatibility before choosing a JDK; older MPJ Express distributions may not work with the newest Java releases.
- Eclipse IDE for Java Developers.
- MPJ Express distribution for MPI-style Java message passing.
- Git and a terminal/command prompt.
- For multi-node cluster labs: Linux hosts are generally the simplest environment; each host needs network connectivity and a consistent Java/MPJ Express installation.

Record the tested JDK, Eclipse, and MPJ Express versions in the relevant lab instructions so students can reproduce the setup.

## Eclipse IDE setup

1. Install a compatible JDK and verify it from a terminal with `java -version` and `javac -version`.
2. Download and extract Eclipse IDE for Java Developers from the official Eclipse downloads page. Select a workspace directory when Eclipse starts.
3. In Eclipse, open **Window/Preferences → Java → Installed JREs** (on macOS, **Eclipse/Preferences**). Add or select the installed JDK, not only a JRE.
4. Create or import the lab as a Java project. Set the project JRE to the course JDK and use the required source-compatibility level.
5. For ordinary Java labs, run the class containing `main` with **Run As → Java Application**. Use the Console to inspect output and errors.
6. For MPJ Express labs, add the MPJ Express JAR (commonly `lib/mpj.jar` in the extracted distribution) under **Project → Properties → Java Build Path → Libraries → Add External JARs**. If the installed distribution requires additional libraries, follow its documentation. Keep the same MPJ Express installation on the command line and in Eclipse.

## MPJ Express setup and implementation

MPJ Express provides Java bindings for MPI-style message passing. Use the distribution and instructions specified by the course, and consult its included documentation for version-specific commands.

1. Install the compatible JDK, download the MPJ Express distribution from its official project source, and extract it to a path without problematic spaces where possible.
2. Set `MPJ_HOME` to the extracted MPJ Express directory and add its `bin` directory to `PATH`. Open a new terminal and verify that the MPJ Express launcher is available. The launcher is commonly `mpjrun.bat` on Windows and `mpjrun.sh` on Linux/macOS.
3. Add the distribution's MPJ JAR to the project build path in Eclipse, as described above.
4. Implement an MPJ program using the API provided by the installed version (commonly `mpi.*`). Initialize the MPI environment, obtain the process rank and communicator size, perform communication or a collective operation, then finalize MPI. Ensure all processes follow compatible communication order and use matching message tags and data types.
5. Compile and test first with the distribution's documented single-machine or multicore mode. A typical command pattern is:

	```text
	mpjrun -np <process-count> -dev <device> <MainClass>
	```

	For example, some MPJ Express distributions use `mpjrun.bat -np 4 -dev multicore MyProgram` on Windows or `./mpjrun.sh -np 4 -dev multicore MyProgram` on Linux. Device names and launcher options vary by release; use the installed distribution's examples and help output rather than assuming this example applies unchanged.

6. Compare outputs for different process counts and test edge cases, including fewer data elements than processes. Record the input size, process count, execution time, and any correctness checks.

## Cluster configuration for MPJ Express labs

Cluster mode requires more than adding a host name: verify the network, remote access, software versions, and launcher configuration on every participating machine. Use only systems for which you have authorization.

1. Select the cluster coordinator and worker hosts. Confirm that they can resolve and reach one another and that required communication ports are permitted by the lab network and firewall policy.
2. Install compatible Java and the same MPJ Express version on every host. Configure `JAVA_HOME`, `MPJ_HOME`, and `PATH` consistently; make the application classes and required JARs available at the same paths or distribute them as required by the MPJ Express version.
3. Configure the remote-launch mechanism required by the installed MPJ Express cluster device. On SSH-based Linux setups, configure and test authorized, non-interactive SSH access from the coordinator to each worker using the institution's approved account and security procedures. Do not put passwords or private keys in the repository.
4. Create the machine/host list in the format expected by that MPJ Express release, then check its documentation for the exact cluster device and launcher flags (often a network device such as `niodev` and a machines-file option).
5. Start with a small program and a small process count. Confirm which host runs each process, that messages are exchanged correctly, and that failures on unreachable hosts are reported clearly.
6. Run a larger test only after the small test passes. Report node count, processes per node, input size, elapsed time, and observed speedup; distinguish computation time from startup and communication overhead.

Do not copy cluster-specific IP addresses, credentials, or private network details into public source control. The exact host-file syntax and launch options depend on the MPJ Express version and the lab environment.

## Lab submission and good practice

- Include the objective, algorithm outline, source code, compile/run commands, sample output, and a brief result discussion.
- State the tested software versions and execution environment.
- For parallel programs, explain how work is divided and how results are combined; verify correctness before discussing performance.
- Keep generated files, machine-specific paths, credentials, and private cluster configuration out of commits.
- Add one concept at a time and preserve starter exercises separately from completed examples.
