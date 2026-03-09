<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="css/style.css">
  <title>メニュー</title>
</head>
<body>
  <div class="container">
    <header class="header">
      <h1>メニュー画面</h1>
      <p class="sub">学生管理システム</p>
    </header>

    <div class="grid">
      <a class="card" href="list">
        <h2>学生一覧</h2>
        <p>登録されている学生を表示</p>
      </a>

      <a class="card" href="search">
        <h2>学生検索</h2>
        <p>名前で検索</p>
      </a>

      <a class="card" href="add">
        <h2>学生追加</h2>
        <p>新規学生を登録</p>
      </a>
    </div>
  </div>
</body>
</html>