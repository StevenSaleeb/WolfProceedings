# WolfProceedings
# Conference Management System

**Contributors:** Steven Saleeb, Wali Viqas  

## Overview

The Conference Management System is a Java-based application that allows users to **create and manage conferences**, including sessions and accepted presentations. The system supports various presentation types such as **Papers, Panels, and Lightning Talks**, and provides functionality to **add, remove, and reorder sessions and presentations**. It is designed with **object-oriented principles, custom collection classes, and file persistence** to ensure a robust and maintainable structure.  

## Features

1. **Session Management**
   - Create, edit, and remove sessions.
   - Track session duration and remaining available time.
   - Move sessions up or down in the order.

2. **Accepted Item Management**
   - Supports **Paper, Panel, and Lightning Talk** presentation types.
   - Assign items to sessions while respecting time constraints.
   - Remove or edit accepted items in sessions or the general proceedings list.

3. **Custom Collections**
   - `SwapList`: A dynamic array list allowing element reordering and iteration.
   - `SortedList`: Automatically maintains elements in sorted order, ensuring easy access and lookup.

4. **File Input/Output**
   - Load conference data from formatted text files.
   - Save conference sessions and presentations with full formatting support.

5. **Collaboration & Documentation**
   - Clear **JavaDoc comments** and structured code to facilitate teamwork.
   - Methods are carefully documented to make it easier for both developers to maintain and extend the system.

## Technologies Used

- Java 17 (or higher)
- Object-Oriented Programming (OOP)
- Generics and Interfaces
- File I/O with validation
- Custom data structures (`SwapList`, `SortedList`)

## Team Contributions

**Steven Saleeb**
- Implemented `SwapList` and iterator logic.
- Designed session management and item assignment logic.
- Developed the file reading system (`ConferenceReader`) with robust validation.

**Wali Viqas**
- Implemented accepted item types (`Paper`, `Panel`, `LightningTalk`) with fixed durations.
- Developed the file writing system (`ConferenceWriter`) for saving conference data.
- Assisted in session and proceedings management, including sorted lists and item reordering.

Both team members **collaborated on planning, testing, and documenting the code**, ensuring a clean architecture and maintainable project.  

## How to Run

1. Clone the repository.  
2. Compile all Java classes in the `edu.ncsu.csc216.wolf_proceedings` package.  
3. Use the main class (if provided) or run unit tests to interact with the conference system.  
4. Load conference files using the `ConferenceReader` and save updates using the `ConferenceWriter`.  

## File Format

- **Session Line:**  
