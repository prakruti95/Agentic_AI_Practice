<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Agent UI</title>
</head>
<body>
<h2>AI Agent Request</h2>

<form action="/agent/submit" method="post">
    Goal: <input type="text" name="goal" size="50" required>
    <br><br>
    <button type="submit">Submit</button>
</form>

<hr>

<h3>Response:</h3>
<pre>${response}</pre>

</body>
</html>
