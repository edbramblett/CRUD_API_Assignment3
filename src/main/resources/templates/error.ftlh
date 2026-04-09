<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${title! "Error"}</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #152033;
            color: #ffffff;
            text-align: center;
        }

        .container {
            margin-top: 100px;
        }

        h1 {
            font-size: 3rem;
            margin-bottom: 20px;
        }

        p {
            font-size: 1.2rem;
            margin-bottom: 30px;
        }

        a {
            color: #facc15;
            text-decoration: none;
            font-weight: bold;
            border: 1px solid #facc15;
            padding: 10px 15px;
            border-radius: 6px;
        }

        a:hover {
            background: #facc15;
            color: #000;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Error</h1>

    <p>
        ${errorMessage! "Something went wrong."}
    </p>

    <a href="/characters">Back to Home</a>
</div>

</body>
</html>