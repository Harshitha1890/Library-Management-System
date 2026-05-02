<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${formTitle} - LibraryApp</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f0f4f8; }

        nav {
            background: linear-gradient(135deg, #1a1a2e, #16213e);
            padding: 15px 30px; display: flex; align-items: center; justify-content: space-between;
        }
        nav .brand { color: #e94560; font-size: 22px; font-weight: 700; text-decoration: none; }
        nav ul { list-style: none; display: flex; gap: 25px; }
        nav ul li a { color: #ccc; text-decoration: none; font-size: 15px;
            padding: 6px 14px; border-radius: 20px; transition: all 0.3s; }
        nav ul li a:hover { background: #e94560; color: white; }

        .container { max-width: 600px; margin: 50px auto; padding: 0 20px; }

        .form-card { background: white; border-radius: 16px; box-shadow: 0 8px 30px rgba(0,0,0,0.1); overflow: hidden; }
        .form-header { background: linear-gradient(135deg, #1a1a2e, #16213e); padding: 25px 30px; color: white; }
        .form-header h2 { font-size: 22px; font-weight: 700; }
        .form-header p  { color: #aaa; font-size: 13px; margin-top: 5px; }

        .form-body { padding: 30px; }

        .form-group { margin-bottom: 22px; }
        .form-group label {
            display: block; font-size: 13px; font-weight: 600; color: #555;
            margin-bottom: 8px; text-transform: uppercase; letter-spacing: 0.5px;
        }
        .form-group input,
        .form-group textarea {
            width: 100%; padding: 12px 16px; border: 2px solid #e8ecf0;
            border-radius: 10px; font-size: 15px; color: #333;
            transition: border-color 0.3s, box-shadow 0.3s; outline: none;
            font-family: inherit;
        }
        .form-group input:focus,
        .form-group textarea:focus {
            border-color: #e94560;
            box-shadow: 0 0 0 3px rgba(233,69,96,0.1);
        }
        .form-group textarea { resize: vertical; min-height: 90px; }

        .form-actions { display: flex; gap: 12px; margin-top: 10px; }
        .btn-submit {
            flex: 1; background: linear-gradient(135deg, #e94560, #c0392b);
            color: white; border: none; padding: 14px; border-radius: 10px;
            font-size: 16px; font-weight: 700; cursor: pointer;
            box-shadow: 0 4px 15px rgba(233,69,96,0.4); transition: transform 0.2s;
        }
        .btn-submit:hover { transform: translateY(-2px); }
        .btn-cancel {
            padding: 14px 24px; border-radius: 10px; background: #f0f4f8;
            color: #555; text-decoration: none; font-weight: 600; font-size: 15px;
        }
        .btn-cancel:hover { background: #e0e4e8; }
    </style>
</head>
<body>

<nav>
    <a href="/" class="brand">📚 LibraryApp</a>
    <ul>
        <li><a href="/books">Books</a></li>
        <li><a href="/authors">Authors</a></li>
    </ul>
</nav>

<div class="container">
    <div class="form-card">
        <div class="form-header">
            <h2>✍️ ${formTitle}</h2>
            <p>Fill in the author details below</p>
        </div>
        <div class="form-body">
            <form:form action="${action}" method="post" modelAttribute="author">
                <form:hidden path="id"/>

                <div class="form-group">
                    <label for="name">Full Name *</label>
                    <form:input path="name" id="name" placeholder="Enter author's full name" required="true"/>
                </div>

                <div class="form-group">
                    <label for="email">Email Address *</label>
                    <form:input path="email" id="email" type="email" 
                                placeholder="author@example.com" required="true"/>
                </div>

                <div class="form-group">
                    <label for="nationality">Nationality</label>
                    <form:input path="nationality" id="nationality" placeholder="e.g. Indian, British, American"/>
                </div>

                <div class="form-group">
                    <label for="bio">Biography</label>
                    <form:textarea path="bio" id="bio" placeholder="Short bio about the author..."/>
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn-submit">💾 Save Author</button>
                    <a href="/authors" class="btn-cancel">Cancel</a>
                </div>
            </form:form>
        </div>
    </div>
</div>

</body>
</html>
