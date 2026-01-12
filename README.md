# BookEater Web Application

Information System

Authors: Lucía Brígido Pérez, 
         Mar Selfa Cuñat.

## Project Description
BookEater is a native Android mobile application that allows users to browse books, view details and reviews by consuming data from the BOOKEATER web backend through a REST API.

## Main Features

- Book listing
- Book detail view
- Review visualization
- Backend communication
- Simple and intuitive user interface

## Functionality Overview

The application follows a simple and clear user flow:

1. **Home Screen**
   - Displays a list of available books retrieved from the backend.

2. **Book Selection**
   - When a user selects a book, the app navigates to a detail screen.

3. **Book Detail Screen**
   - Shows detailed information about the selected book.
   - Displays associated reviews retrieved via the API.

4. **Backend Communication**
   - All data is fetched dynamically from the BOOKEATER web backend using HTTP requests.
   - Responses are handled in JSON format.

## Screenshots

1. **Home Screen**
   
![catalog](https://github.com/user-attachments/assets/dfa06f00-c8aa-4bd0-a571-eecd9f19b0df)

2. **Twilight Detail Screen**
   
![twilight community rev](https://github.com/user-attachments/assets/1607e31c-3d3c-44c7-9a15-de37446a2508)

3. **Rating Twilight**
   
![rate](https://github.com/user-attachments/assets/3d9b26ea-f946-48c6-8cec-9791858ec20f)

4. **Thilight Detail Screen after a new rating**
   
![WhatsApp Image 2026-01-12 at 10 48 48](https://github.com/user-attachments/assets/15519d9f-6e84-4246-a1e6-af44550bd93a)

## Code Explanation

### MainActivity
- Acts as the entry point of the application.
- Requests the list of books from the backend.
- Initializes and binds the `RecyclerView` with the adapter.

### Book & Review Models
- Represent the data structures received from the API.
- Used to map JSON responses into Java objects.

### BookAdapter
- Handles the display of book items inside the `RecyclerView`.
- Manages user interactions and navigation to the detail screen.

### BookDetailActivity
- Displays detailed information about a selected book.
- Loads and displays reviews related to that book.

### BookEaterApi
- Defines the REST API endpoints using Retrofit.
- Manages HTTP requests and responses between the app and the backend.
