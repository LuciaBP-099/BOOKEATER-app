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
   
<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/a8b89e47-a8aa-4bb1-aed9-0945f84986bf" />

3. **Twilight Detail Screen**
   
<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/eddfd584-63b7-400d-93a8-c3bf97c9e8bc" />


3. **Rating Twilight**
   
<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/2ab53c7c-1d44-43a7-8285-72ee33d91762" />


4. **Thilight Detail Screen after a new rating**
   
<img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/04b7db06-d052-4fc8-908d-34208074c5ff" />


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
