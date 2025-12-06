<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Song</title>
</head>
<style>
	*{
    margin: 0px;
    padding: 0px;
	}
	table{
	    justify-content: center;
	    align-items: center;
	    width: 100%;
	}
	
	.song-table-container{
	        width: 100%;
	    	align-items: center;
	    	position:relative;
	    }
	.song-table{
	        width: 100%;
	        height:100%;
	    	align-items: center;
	    	justify-content: center;
	        border: 1px solid #c9550c;
	        position:absolute;
	}
	.form-control{
		color: #c9550c;
		justify-content: center;
	    align-items: center;
	}    
	.song-table th {
	        background-color: #f8f9fa;
	        text-align: center; 
	        color: #c9550c;
			font-size:20px;
			font-weight:600;
	    }
	    
	.song-table td {
	        vertical-align: middle; 
	        word-break: break-word; 
	        background-color: #f8f9fa;
	        text-align: center; 
	        color: #c9550c;
			font-size:20px;
			font-weight:600;
	    }
	    
	.name-column {
	        width: 90%;
	    }
	    
	.id-column {
	        width: 10%;
	}
	
	tr{
		color: #c9550c;
	}
	.container{
	    display: flex;
	    justify-content: center;
	    align-items: center;
	    width: 100%;
	}
	.display-song, .tbl-song{
	    width: 50%;
	    border: 1px solid blue;
	}
	.jp-song{
		font-size: 25px;
		color:#c9550c;
		font-weight:600;
	}
	.song-name{
		font-size: 20px;
		color:#c9550c;
		font-weight:600;
	}
	.title{
	    text-align: left;
	    font-size: 25px;
		color:#c9550c;
		font-weight:600;
	}
	p{
	    text-align: center;
	}
	.imgaes{
		padding: 100px 0px 0px 40%;
	}
</style>
<body>
	<div class="container">
        <div class="display-song">
            <p class="title">MochiLearn</p><br><br>
            <p class="song-name">Song Name</p>
            <div class="imgaes">
       			<img src="images/song/next.png" alt="" onclick="next()">
       			<img src="images/song/pause.png" alt="" onclick="pause()">
       			<img src="images/song/prev.png" alt="" onclick="prev()">
  		 	</div>
        </div>
        
        <div class="tbl-song">
             <input type="text" id="search_song" name="song_id" placeholder="Search Song"
			           class="form-control text-center" style="width: 200px; text-align: center;">
			 <img src="images/Dashboard/learn.png" alt="Search" width="20px" height="20px"
			         onclick="search()" style="cursor:pointer;" title="Search"><br><br>
            <p class="jp-song">Japanese Song</p>
            <div class="song-table-container">
				<table class="table table-bordered border-danger table-hover song-table">
					<thead class="table table-light">
						<tr>
							<th class="text-center id-column">Song No</th>
							<th class="text-center name-column">Song Name</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="song" items="${songs}">
							<tr onclick="playAudio('${song.song_id}')" style="cursor:pointer;">
								<td class="text-center">${song.song_id}</td>
								<td class="text-center">${song.song_name}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
        </div>
    </div>
    <script>
		const contextPath = '<%= request.getContextPath() %>';
		console.log("contextPath "+contextPath)
		function playAudio(value) {
		    console.log("value = "+value);
		    const url = contextPath + '/song?id=' + encodeURIComponent(value);
		    console.log("Request URL:", url);
		    
		    const audio = new Audio(url);
		    
		    audio.addEventListener('error', function() {
		        console.error('Audio Error:', {
		            code: audio.error.code,
		            message: audio.error.message,
		            networkState: audio.networkState,
		            readyState: audio.readyState
		        });
		    });
		    
		    audio.play()
		        .then(() => console.log("Audio playing successfully"))
		        .catch(e => console.error("Audio play failed:", e));
		   
		}
</script>
</body>
</html>