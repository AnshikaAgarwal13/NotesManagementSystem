# Notes Management System

A Java Swing-based desktop application to manage and upload notes with user input, file uploads, and date selection.

## 🚀 Features
- GUI form for adding notes
- Date chooser using `JDateChooser`
- File upload via `JFileChooser`
- Database connectivity via `Connect` class
- Stores note metadata including file path

## 🛠️ How to Run

1. Ensure you have Java installed (`java -version`)
2. Place your `.java` files inside `src/Notes/management/system/`
3. Include `jcalendar.jar` in the `lib/` directory
4. Compile:
   ```bash
   javac -cp ".;lib/jcalendar.jar" src/Notes/management/system/AddNotes.java
   ```
5. Run:
   ```bash
   java -cp ".;lib/jcalendar.jar" Notes.management.system.AddNotes
   ```

## 📂 Folder Structure

```
NotesManagementSystem/
├── src/Notes/management/system/    # Java source files
├── assets/icons/                   # Image assets
├── lib/                            # External libraries (e.g., jcalendar.jar)
├── .gitignore
├── README.md
```

## 📦 Requirements
- Java 8+
- `jcalendar` library (`jcalendar-1.4.jar` or newer)
