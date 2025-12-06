<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <style>
	*{
    margin: 0px;
    padding: 0px;
}
.menu{
	width:20px;
	height:20px;
}

body .admin_btn{
    border-color: #c9550c;
    border-radius: 20px;
    width: 230px;
    height: 150px;
    background-color: white;
}

form :hover{
    background-color: #c9550c;
    color: white;
}
body .admin_btn img{
    width: 60px;
    height: 60px;
}
body .admin_btn p{
    color: #c9550c;
    font-size: 20px ;
    font-weight: 600;
    margin-top: 20px;
}
.container1{
    margin: 70px 150px 30px 80px;
    display: flex;
    justify-content: space-between;
}
.container2{
    margin: 90px 80px 0px 150px;
    display: flex;
    justify-content: space-between;
}
</style>
</head>

<body>
    <div>
    	<c:import url="admin_menu.jsp"></c:import>
    </div>
    <body>
         <section class="container1">
            <form action="admin" method="post">
            <input type="hidden" name="mode" value="VOCALIST">
                <button type="submit" class="admin_btn">
                    <img src="images/Dashboard/home.png" alt="">
                    <p>Vocabulary</p>
                </button>
            </form>
            
            <form action="admin" method="post">
            <input type="hidden" name="mode" value="SETENCELIST">
            <button class="admin_btn">
                <img src="images/Dashboard/home.png" alt="">
                <p>Setence</p>
            </button>
            </form>
    
            <form action="admin" method="post">
            <input type="hidden" name="mode" value="KANJILIST">
            <button class="admin_btn">
                <img src="images/Dashboard/home.png" alt="">
                <p>Kanji</p>
            </button>
            </form>
        </section>
        
        <section class="container2">
        	<form action="admin" method="get">
        	<input type="hidden" name="mode" value="AUDIOLIST">
            <button class="admin_btn">
                <img src="images/Dashboard/home.png" alt="">
                <p>Audio</p>
            </button>
            </form>
    
           <form action="admin" method="post">
            <input type="hidden" name="mode" value="SONGLIST">
            <button class="admin_btn">
                <img src="images/Dashboard/home.png" alt="">
                <p>Song</p>
            </button>
            </form>
    
            <form action="admin" method="post">
            <input type="hidden" name="mode" value="IMAGELIST">
            <button class="admin_btn">
                <img src="images/Dashboard/home.png" alt="">
                <p>Image</p>
            </button>
            </form>
        </section>
    </body>
</body>
</html>