# CCRM Application Usage Guide

This guide provides instructions on how to run the Campus Course & Records Manager (CCRM) and explains the format for data files.

## How to Run

1.  Open the project in Eclipse IDE.
2.  Navigate to `src/edu/ccrm/cli/Main.java`.
3.  Right-click on the `Main.java` file and select `Run As > Java Application`.
4.  The application menu will appear in the console.

## Sample Walkthrough

Here is a typical user session showing how to add and then list a student:

```console
Welcome to the Campus Course & Records Manager (CCRM)

--- CCRM Menu ---
1. Add New Student
2. List All Students
0. Exit

Enter your choice: 1
Enter student full name: John Vitti
Enter student email: john.vitti11@email.com
Enter student registration number: S2025099
Student added successfully!

--- CCRM Menu ---
1. Add New Student
2. List All Students
0. Exit

Enter your choice: 2

--- List of Students ---
Student [RegNo=S2025099, fullName=John Vitti]

--- CCRM Menu ---
1. Add New Student
2. List All Students
0. Exit
