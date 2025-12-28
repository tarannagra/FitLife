# TO-DO for FitLife

## Frontend

- [ ] Login Page Styling
- [ ] Log out Page Styling 
- [ ] Add content to ALL `jsp` file
- [ ] For workouts servlet, add content pertaining to the workout list. Look at the `final.docx` from Aula.
- [ ] Validate dates on the client-side since it's no use doing it in the server-side.

## Backend

- [ ] Move from DatabaseConfiguration and keeping the content in the class definition, and move to using a local file such as the `config.toml` file.
- [ ] Add viable error page which accurately displays the error received.
- [ ] On each servlet's `destroy()` method, make use of `con.close();` where `con` is the database connection, and `close()` closes the connection to the database.


