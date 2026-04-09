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

        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 20px;
            display: grid;
            grid-template-columns: 1fr 1.2fr;
            gap: 30px;
        }

        .character-image img {
            width: 100%;
            max-height: 500px;
            object-fit: cover;
            border-radius: 12px;
        }

        .details h2 {
            margin-top: 0;
            font-size: 2rem;
        }

        .info {
            margin: 10px 0;
            line-height: 1.6;
        }

        .label {
            font-weight: bold;
            color: #ffffff;
        }

        @media (max-width: 800px) {
            .container {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>

<header>
    <h1>${title}</h1>
    <nav>
        <a href="/characters">Home</a>
        <a href="/characters/update/${character.characterId}">Update Character</a>
        <a href="/delete/${character.characterId}" 
            onclick="return confirm('Delete this character?')">
            Delete Character
        </a>
    </nav>
</header>

<div class="container">

    <div class="character-image">
        <!-- If you don't have an image field yet, this will still work safely -->
        <img src="${character.imageUrl!'/default.png'}" alt="${character.name}">
    </div>

    <div class="details">
        <!-- Character Name -->
        <h2>${character.name}</h2>

        <p class="info">
            <span class="label">Universe:</span> ${character.universe}
        </p>

        <p class="info">
            <span class="label">Team:</span> ${character.team}
        </p>

        

        <p class="info">
            <span class="label">Description:</span>
            ${character.description}
        </p>

    </div>

</div>

</body>
</html>