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

        .search-container {
            padding: 20px;
            text-align: center;
        }

        .search-container input {
            width: 60%;
            max-width: 400px;
            padding: 10px;
            font-size: 1rem;
            border-radius: 6px;
            border: none;
        }

        .gallery {
            display: grid;
            grid-template-columns: repeat(auto-fit, 300px);
            gap: 20px;
            padding: 20px;
        }

        .card {
            width: 300px;
            height: 600px;
            background: #020617;
            border-radius: 10px;
            overflow: hidden;
        }

        .card img {
            width: 100%;
            height: 350px;
            object-fit: cover;
        }

        .card-content {
            padding: 15px;
        }

        .card-content h2 {
            margin-top: 0;
        }
    </style>
</head>

<body>

<header>
    <h1>${title}</h1>
    <nav>
        <a href="/characters">Home</a>
        <a href="/about">About</a>
        <a href="/add">New Character</a>
    </nav>
</header>

<div class="search-container">
    <input
        type="text"
        id="searchInput"
        placeholder="Search characters..."
        onkeyup="filterCharacters()"
    >
</div>

<div class="gallery" id="gallery">

    <#list charactersList as character>
        <div class="card" data-search="${character.name?lower_case} ${character.universe?lower_case} ${character.team?lower_case}">
            
            <img src="${character.imageUrl!'/default.png'}" alt="${character.name}">
            
            <div class="card-content">
                <h2>${character.name}</h2>
                <p>Universe: ${character.universe}</p>
                <p>Team: ${character.team}</p>
                <p>${character.description}</p>
            
                <a href="/details/${character.characterId}" style="color:#60a5fa;">
                    View Details
                </a>
                <a href="/characters/update/${character.characterId}" style="color:#facc15; margin-left:10px;">
                    Update
                </a>
                <a href="/delete/${character.characterId}" style="color:#ff0000; margin-left:10px";
                onclick="return confirm('Delete this character?')">
                    Delete
                </a>
            </div>
        </div>
    </#list>

</div>

<script>
function filterCharacters() {
    const input = document.getElementById("searchInput").value.toLowerCase();
    const cards = document.getElementsByClassName("card");

    for (let i = 0; i < cards.length; i++) {
        const searchData = cards[i].getAttribute("data-search");

        if (searchData.includes(input)) {
            cards[i].style.display = "";
        } else {
            cards[i].style.display = "none";
        }
    }
}
</script>

</body>
</html>