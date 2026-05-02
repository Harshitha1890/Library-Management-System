<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors - Library Management</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f0f4f8; color: #333; }

        nav {
            background: linear-gradient(135deg, #1a1a2e, #16213e);
            padding: 15px 30px; display: flex; align-items: center;
            justify-content: space-between; box-shadow: 0 2px 10px rgba(0,0,0,0.3);
        }
        nav .brand { color: #e94560; font-size: 22px; font-weight: 700; text-decoration: none; }
        nav ul { list-style: none; display: flex; gap: 25px; }
        nav ul li a {
            color: #ccc; text-decoration: none; font-size: 15px;
            padding: 6px 14px; border-radius: 20px; transition: all 0.3s;
        }
        nav ul li a:hover, nav ul li a.active { background: #e94560; color: white; }

        .container { max-width: 1100px; margin: 40px auto; padding: 0 20px; }

        .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 25px; }
        .page-header h1 { font-size: 28px; color: #1a1a2e; }
        .btn-add {
            background: linear-gradient(135deg, #e94560, #c0392b);
            color: white; padding: 10px 22px; border-radius: 25px;
            text-decoration: none; font-weight: 600;
            box-shadow: 0 4px 15px rgba(233,69,96,0.4); transition: transform 0.2s;
        }
        .btn-add:hover { transform: translateY(-2px); }

        .alert { padding: 12px 20px; border-radius: 8px; margin-bottom: 20px; font-weight: 500; }
        .alert-success { background: #d4edda; color: #155724; border-left: 4px solid #28a745; }
        .alert-error   { background: #f8d7da; color: #721c24; border-left: 4px solid #dc3545; }

        .card { background: white; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.08); overflow: hidden; }
        table { width: 100%; border-collapse: collapse; }
        thead { background: linear-gradient(135deg, #1a1a2e, #16213e); color: white; }
        thead th { padding: 16px 18px; text-align: left; font-size: 14px; letter-spacing: 0.5px; }
        tbody tr { transition: background 0.2s; }
        tbody tr:nth-child(even) { background: #f8f9fa; }
        tbody tr:hover { background: #e8f0fe; }
        tbody td { padding: 14px 18px; font-size: 14px; border-bottom: 1px solid #eee; }

        .actions { display: flex; gap: 8px; }
        .btn-edit, .btn-delete {
            padding: 6px 14px; border-radius: 20px; font-size: 12px;
            font-weight: 600; text-decoration: none; transition: all 0.2s;
        }
        .btn-edit   { background: #e3f2fd; color: #1565c0; }
        .btn-edit:hover { background: #1565c0; color: white; }
        .btn-delete { background: #fce4ec; color: #c62828; }
        .btn-delete:hover { background: #c62828; color: white; }

        .bio-text { max-width: 250px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; color: #666; }

        footer { text-align: center; padding: 20px; color: #999; font-size: 13px; margin-top: 40px; }
    </style>
</head>
<body>

<nav>
    <a href="/" class="brand">📚 LibraryApp</a>
    <ul>
        <li><a href="/books">Books</a></li>
        <li><a href="/authors" class="active">Authors</a></li>
    </ul>
</nav>

<div class="container">

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">✅ ${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">❌ ${errorMessage}</div>
    </c:if>

    <div class="page-header">
        <h1>✍️ Authors</h1>
        <a href="/authors/new" class="btn-add">+ Add New Author</a>
    </div>

    <div class="card">
        <c:choose>
            <c:when test="${empty authors}">
                <div style="text-align:center; padding:60px; color:#999;">
                    <p style="font-size:18px; margin-bottom:15px;">No authors found.</p>
                    <a href="/authors/new" class="btn-add">Add Your First Author</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Nationality</th>
                            <th>Bio</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="author" items="${authors}" varStatus="status">
                            <tr>
                                <td>${status.count}</td>
                                <td><strong>${author.name}</strong></td>
                                <td>${author.email}</td>
                                <td>${author.nationality}</td>
                                <td><span class="bio-text" title="${author.bio}">${author.bio}</span></td>
                                <td>
                                    <div class="actions">
                                        <a href="/authors/edit/${author.id}" class="btn-edit">✏️ Edit</a>
                                        <a href="/authors/delete/${author.id}" class="btn-delete"
                                           onclick="return confirm('Delete this author? All associated books will also be deleted.')">🗑️ Delete</a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

<footer>
    <p>📚 Library Management System | Spring Boot + JPA + JSP</p>
</footer>

</body>
</html>
