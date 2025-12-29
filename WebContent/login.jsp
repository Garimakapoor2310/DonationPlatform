<form action="user" method="post">

    <input type="hidden" name="action" value="login">

    <label>Username:</label><br>
    <input type="text" name="username"
           required
           minlength="3"
           placeholder="Enter username"><br><br>

    <label>Password:</label><br>
    <input type="password" name="password"
           required
           minlength="6"
           placeholder="Enter password"><br><br>

    <button type="submit">Login</button>

</form>
