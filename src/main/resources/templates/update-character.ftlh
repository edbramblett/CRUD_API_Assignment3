<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${title}</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #152033;
            color: #ffffff;
        }

        header {
            padding: 20px;
            background: #000000;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        header h1 {
            margin: 0;
            font-size: 1.8rem;
        }

        nav a {
            color: #ffffff;
            text-decoration: none;
            margin-left: 15px;
            font-weight: bold;
        }

        nav a:hover {
            text-decoration: underline;
        }

        .form-container {
            padding: 30px;
            display: flex;
            justify-content: center;
        }

        form {
            background: #020617;
            padding: 20px;
            border-radius: 10px;
            width: 350px;
            display: flex;
            flex-direction: column;
        }

        label {
            margin-top: 10px;
            margin-bottom: 5px;
        }

        input, textarea {
            padding: 8px;
            border-radius: 5px;
            border: none;
            margin-bottom: 10px;
        }

        button {
            margin-top: 15px;
            padding: 10px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-weight: bold;
        }

        button:hover {
            background: #1d4ed8;
        }
    </style>
</head>

<body>

<header>
    <h1>${title}</h1>
    <nav>
        <a href="/characters">Home</a>
        <a href="/add">New Character</a>
    </nav>
</header>

<div class="form-container">
    <form action="/characters/update/${character.characterId}" method="post">

        <!-- Optional: helps if you're using PUT -->
        <input type="hidden" name="_method" value="put">

        <label>Name</label>
        <input type="text" name="name" value="${character.name!}" required>

        <label>Universe</label>
        <input type="text" name="universe" value="${character.universe!}" required>

        <label>Team</label>
        <input type="text" name="team" value="${character.team!}">

        <label>Description</label>
        <textarea name="description" rows="4" required>${character.description!}</textarea>

        <label>Image URL</label>
        <input type="text" name="imageUrl" value="${character.imageUrl!}">

        <button type="submit">Update Character</button>

    </form>
</div>

</body>
</html>