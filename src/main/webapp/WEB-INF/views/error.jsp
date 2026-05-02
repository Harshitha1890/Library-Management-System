<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error - LibraryApp</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4f8;
               display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .error-box { background: white; border-radius: 16px; padding: 50px;
                     text-align: center; box-shadow: 0 8px 30px rgba(0,0,0,0.1); max-width: 450px; }
        .error-box h1 { font-size: 60px; color: #e94560; margin-bottom: 10px; }
        .error-box h2 { color: #333; margin-bottom: 15px; }
        .error-box p  { color: #777; margin-bottom: 25px; }
        .btn { background: #e94560; color: white; padding: 12px 28px; border-radius: 25px;
               text-decoration: none; font-weight: 600; }
    </style>
</head>
<body>
    <div class="error-box">
        <h1>⚠️</h1>
        <h2>Something went wrong!</h2>
        <p>An error occurred while processing your request. Please check the data and try again.</p>
        <a href="/books" class="btn">Go Back to Books</a>
    </div>
</body>
</html>
