<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
.header{
    width: 100%;
    height: 80px;
    background-color: #c9550c;
    display: flex;
    align-items: center;
}
.header img{
    width: 50px;
    height: 50px;
    margin-left: 30px;
}
.header p{
    margin-top: 15px;
    color: white;
    font-size: 30px;
    font-weight: 500;
    padding-left: 20px;
    font-style: italic;
}
</style>
</head>

<body>
	<header class="header">
       <img src="images/Dashboard/home.png" alt="showAdmin" width="20px" height="20px"
			         onclick="showAdmin()" style="cursor:pointer;" title="showAdmin">
		<p onclick="showAdmin()" style="cursor:pointer;">Mochilearn</p>
    </header>
	<script>
		function showAdmin(){
			window.location.href = "admin?mode=ADMIN";
		}
		
	</script>
</body>
</html>