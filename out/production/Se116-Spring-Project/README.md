FSM Designer - SE116 Project (Spring 2025)

Team Members:
- Kutluay AYDIN
- Efe Berkay SOYUCAK
- Kaan PAMUK
- Irmak AL

Description:
This project is a basic Finite State Machine (FSM) designer. It is written in Java and works through a command-line interface. Users can define symbols, states, transitions, and test input strings to see if they are accepted by the FSM. The program follows the rules given in the SE116 Spring 2025 project document.

Main Features:
- Define symbols (alphanumeric only)
- Define states (with support for initial and final states)
- Set up transitions between states
- Execute input strings and get YES/NO result
- Print the current FSM structure
- Compile the FSM to a .fs binary file
- Load FSM from a .fs or .txt file
- Logging system that records user commands and system responses
- Clear the current FSM and start fresh

Commands Implemented:
- SYMBOLS
- STATES
- INITIAL-STATE
- FINAL-STATES
- TRANSITIONS
- EXECUTE
- PRINT
- COMPILE
- LOAD
- LOG <filename> and LOG; to stop logging
- CLEAR
- EXIT

Sample Usage:
> java -jar fsm.jar
? SYMBOLS 0 1;
? STATES Q0 Q1 Q2;
? INITIAL-STATE Q0;
? FINAL-STATES Q2;
? TRANSITIONS 0 Q0 Q0, 1 Q0 Q1, 1 Q1 Q2;
? EXECUTE 011;
Q0 Q0 Q1 Q2 YES
? PRINT;
? COMPILE example.fs;
? CLEAR;
? LOAD example.fs;
? EXECUTE 011;
Q0 Q0 Q1 Q2 YES
? EXIT;

Files Included:
- All Java source files
- fsm.jar file for execution
- report.pdf with UML diagram, screenshots, and explanation



