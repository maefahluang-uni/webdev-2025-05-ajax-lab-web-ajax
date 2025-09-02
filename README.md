# Web Lab - AJAX Javascript

We will learn about developing Ajax Javascript that calls web services. We will reuse the user management services from the previous lab.

## User Reservice 

 `UserController` class help to store the registered users. The key of the HashMap should be the username, and the value should be the user object. Complete the source code in `UserController` class that implements the following functions (You can copy the code from the previous lab and  follow `TODO` for hints.):

* `registerUser`: This function should register a new user by adding the user to the HashMap. This function should be called by a `POST` request to receive the user’s JSON and return a `201 CREATED` status. If the username already exists, the function should return `409 CONFLICT`.
* `list`: This function should return a list of all registered users, with a `200 OK` status.

*** Before you begining developing client, please make sure you successfully run maven `verify`. You can also use Testing view in VSCode to run unit testing. ***



## Ajax Client 
Dive into the `src/main/resources/public/users.html` file. It's your canvas for creating a dynamic user management interface. Please follow `TODO` for hints. Here's what you'll be building:

1. **User Listing:**

   * **Dynamic Display:** The page should showcase a list of all registered users. This list should update automatically whenever a new user is added.
   * **AJAX Power:** Use AJAX to fetch the user list from the GET `/users` endpoint. The `loadUserList()` function is your key to making this happen.

2. **User Registration Form:**

   * **Add New Users:** Provide a form for users to register. This form should include fields for username, display name, and email.
   * **AJAX Submission:** When the form is submitted, use AJAX to send a POST request to the `/users` endpoint with the new user's information in JSON format. The `$("#registrationForm").submit(function(event)` function is your AJAX maestro.

## Look & Feel
Modify `users.html` to make it look beautiful with CSS and table.


## Testing
Run the application by running maven command `spring-boot:run` or run the command

```
mvn spring-boot:run
```
With the client, it is the best to test our application by going to users.html located on the server.

```
http://localhost:8080/users.html
```


