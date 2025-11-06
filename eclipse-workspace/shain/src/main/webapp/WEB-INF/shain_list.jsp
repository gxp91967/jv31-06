<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, model.Shain" %>
<%
    List<Shain> list = (List<Shain>) request.getAttribute("shainList");
    String name = (String) request.getAttribute("name");
    String gender = (String) request.getAttribute("gender");
    String note = (String) request.getAttribute("note");
    String sortField = (String) request.getAttribute("sortField");
    String sortOrder = (String) request.getAttribute("sortOrder");
%>
<html>
<head><title>社員一覧</title></head>
<body>
<h2>社員一覧（絞り込み検索＋ソート）</h2>

<form method="get" action="maintenance">
    <input type="hidden" name="action" value="list">
    氏名: <input type="text" name="name" value="<%= name != null ? name : "" %>"><br>
    性別:
    <select name="gender">
        <option value="">--選択--</option>
        <option value="1" <%= "1".equals(gender) ? "selected" : "" %>>男性</option>
        <option value="2" <%= "2".equals(gender) ? "selected" : "" %>>女性</option>
        <option value="3" <%= "3".equals(gender) ? "selected" : "" %>>その他</option>
    </select><br>
    備考: <input type="text" name="note" value="<%= note != null ? note : "" %>"><br>
    ソート項目:
    <select name="sortField">
        <option value="">--選択--</option>
        <option value="name" <%= "name".equals(sortField) ? "selected" : "" %>>氏名</option>
        <option value="gender" <%= "gender".equals(sortField) ? "selected" : "" %>>性別</option>
        <option value="note" <%= "note".equals(sortField) ? "selected" : "" %>>備考</option>
    </select>
    <select name="sortOrder">
        <option value="asc" <%= !"desc".equals(sortOrder) ? "selected" : "" %>>昇順</option>
        <option value="desc" <%= "desc".equals(sortOrder) ? "selected" : "" %>>降順</option>
    </select><br>
    <input type="submit" value="検索">
</form>

<p><a href="maintenance?action=add">新規追加</a></p>

<% if (list == null || list.isEmpty()) { %>
    <p>データが登録されていません</p>
<% } else { %>
    <table border="1">
    <tr><th>操作</th><th>ID</th><th>氏名</th><th>性別</th><th>備考</th></tr>
    <% for (Shain s : list) { %>
    <tr>
        <td>
            <a href="maintenance?action=edit&id=<%= s.getId() %>">編集</a> |
            <a href="maintenance?action=delete&id=<%= s.getId() %>">削除</a>
        </td>
        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getGenderLabel() %></td>
        <td><%= s.getNote() %></td>
    </tr>
    <% } %>
    </table>
<% } %>
</body>
</html>