<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"
         import="java.time.ZonedDateTime, java.time.format.DateTimeFormatter, java.time.temporal.ChronoUnit, java.util.Locale"%>
<%-- Copy this file to <Tomcat-installation-directory>/webapps/ROOT and
     open http://localhost:8080/showDateTime.jsp --%>
<%
    // The date and time of the server, read again on every request
    ZonedDateTime now = ZonedDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    String date = now.format(DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.ENGLISH));
    String time = now.format(DateTimeFormatter.ofPattern("hh:mm:ss a z", Locale.ENGLISH));
    // The browser must not show an old copy of the page
    response.setHeader("Cache-Control", "no-store");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>System Date and Time</title>
    <style>
        body {
            margin: 0;
            min-height: 100vh;
            display: grid;
            place-items: center;
            font-family: system-ui, sans-serif;
            background: #f5f7fa;
            color: #1f2937;
        }
        main {
            margin: 16px;
            padding: 32px;
            text-align: center;
            background: #ffffff;
            border: 1px solid #d1d5db;
            border-radius: 12px;
        }
        h1 { margin: 0 0 16px; font-size: 1.25rem; }
        .date, .clock { display: block; margin: 8px 0; }
        .clock { font-size: 2rem; font-weight: 700; }
        a { display: inline-block; margin-top: 16px; color: #1d4ed8; }
        a:hover { text-decoration: none; }
        a:focus-visible { outline: 3px solid #1d4ed8; outline-offset: 4px; }
    </style>
</head>
<body>
    <main>
        <h1>Current System Date and Time</h1>
        <time datetime="<%= now.toOffsetDateTime() %>">
            <span class="date"><%= date %></span>
            <span class="clock"><%= time %></span>
        </time>
        <a href="showDateTime.jsp">Refresh</a>
    </main>
</body>
</html>
