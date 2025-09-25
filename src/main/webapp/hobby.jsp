<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>취미 출력하기</title>
</head>
<body>
	
<!--     form action = "/servlet/my-hobby  -->
	<form action="home" method="post">
        <input name = 'memberName' placeholder="이름을 입력하세요" />
		<input name = 'memberHobby' placeholder="취미를 입력하세요" />
		<br>
		
		<label><input type="checkbox" name="hobby" value="축구">축구<label>
		<label><input type="checkbox" name="hobby" value="농구">농구</label>
		<label><input type="checkbox" name="hobby" value="야구">야구</label>
		<br>
		<button>전송</button> <br>
		
	</form>

</body>
</html>