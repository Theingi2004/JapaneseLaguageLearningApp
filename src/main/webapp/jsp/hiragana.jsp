<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Katakana</title>
<style>
body {
	font-family: Arial, sans-serif;
}

.container {
	width: 90%;
	max-width: 900px;
	margin: 50px auto;
	padding: 20px;
	background-color: whitesmoke;
}

.title {
	display: flex;
	justify-content: center;
	margin-bottom: 10px;
}

.title button {
	width: 35px;
	height: 35px;
	border-radius: 50%;
	background-color: #c9550c;
	border: none;
	margin: 0 5px;
	cursor: pointer;
}

h1.hira {
	text-align: center;
	color: #c9550c;
	font-weight: bold;
	margin-bottom: 30px;
}

.btn-group {
	margin-bottom: 20px;
}

.btn {
	display: grid;
	grid-template-columns: repeat(5, 1fr);
	gap: 5px;
}

.btn1 {
	display: grid;
	grid-template-columns: repeat(3, 1fr);
	gap: 5px;
}

.btn button {
	width: 110px;
	height: 70px;
	border: 1px solid #c9550c;
	border-radius: 15px;
	background-color: #f9f9f9;
	color: #c9550c;
	font-weight: 600;
	cursor: pointer;
	transition: 0.3s;
}

.btn1 button {
	width: 200px;
	height: 90px;
	border: 1px solid #c9550c;
	border-radius: 15px;
	background-color: #f9f9f9;
	color: #c9550c;
	font-weight: 600;
	cursor: pointer;
	transition: 0.3s;
}

.btn button:hover {
	background-color: #e6f7ff;
	transform: scale(1.05);
}

.btn button .char {
	font-size: 30px;
	margin-top: -5px;
}

.btn button .romaji {
	font-size: 20px;
	margin-top: -35px;
}

.btn1 button:hover {
	background-color: #e6f7ff;
	transform: scale(1.05);
}

.btn1 button .char {
	font-size: 30px;
	margin-top: -5px;
}

.btn1 button .romaji {
	font-size: 20px;
	margin-top: -35px;
}
</style>
</head>
<body>

	<div class="title">
		<button onclick="showHiragana()"></button>
		<button onclick="showKatakana()"></button>
	</div>

	<h1 class="hira">HIRAGANA</h1>

	<div class="container">
		<!-- あ行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('a')">
					<p class="char">あ</p>
					<p class="romaji">a</p>
				</button>
				<button onclick="playAudio('i')">
					<p class="char">い</p>
					<p class="romaji">i</p>
				</button>
				<button onclick="playAudio('u')">
					<p class="char">う</p>
					<p class="romaji">u</p>
				</button>
				<button onclick="playAudio('e')">
					<p class="char">え</p>
					<p class="romaji">e</p>
				</button>
				<button onclick="playAudio('o')">
					<p class="char">お</p>
					<p class="romaji">o</p>
				</button>
			</div>
		</div>

		<!-- か行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ka')">
					<p class="char">か</p>
					<p class="romaji">ka</p>
				</button>
				<button onclick="playAudio('ki')">
					<p class="char">き</p>
					<p class="romaji">ki</p>
				</button>
				<button onclick="playAudio('ku')">
					<p class="char">く</p>
					<p class="romaji">ku</p>
				</button>
				<button onclick="playAudio('ke')">
					<p class="char">け</p>
					<p class="romaji">ke</p>
				</button>
				<button onclick="playAudio('ko')">
					<p class="char">こ</p>
					<p class="romaji">ko</p>
				</button>
			</div>
		</div>

		<!-- さ行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('sa')">
					<p class="char">さ</p>
					<p class="romaji">sa</p>
				</button>
				<button onclick="playAudio('shi')">
					<p class="char">し</p>
					<p class="romaji">shi</p>
				</button>
				<button onclick="playAudio('su')">
					<p class="char">す</p>
					<p class="romaji">su</p>
				</button>
				<button onclick="playAudio('se')">
					<p class="char">せ</p>
					<p class="romaji">se</p>
				</button>
				<button onclick="playAudio('so')">
					<p class="char">そ</p>
					<p class="romaji">so</p>
				</button>
			</div>
		</div>

		<!-- た行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ta')">
					<p class="char">た</p>
					<p class="romaji">ta</p>
				</button>
				<button onclick="playAudio('chi')">
					<p class="char">ち</p>
					<p class="romaji">chi</p>
				</button>
				<button onclick="playAudio('tsu')">
					<p class="char">つ</p>
					<p class="romaji">tsu</p>
				</button>
				<button onclick="playAudio('te')">
					<p class="char">て</p>
					<p class="romaji">te</p>
				</button>
				<button onclick="playAudio('to')">
					<p class="char">と</p>
					<p class="romaji">to</p>
				</button>
			</div>
		</div>

		<!-- な行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('na')">
					<p class="char">な</p>
					<p class="romaji">na</p>
				</button>
				<button onclick="playAudio('ni')">
					<p class="char">に</p>
					<p class="romaji">ni</p>
				</button>
				<button onclick="playAudio('nu')">
					<p class="char">ぬ</p>
					<p class="romaji">nu</p>
				</button>
				<button onclick="playAudio('ne')">
					<p class="char">ね</p>
					<p class="romaji">ne</p>
				</button>
				<button onclick="playAudio('no')">
					<p class="char">の</p>
					<p class="romaji">no</p>
				</button>
			</div>
		</div>

		<!-- は行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ha')">
					<p class="char">は</p>
					<p class="romaji">ha</p>
				</button>
				<button onclick="playAudio('hi')">
					<p class="char">ひ</p>
					<p class="romaji">hi</p>
				</button>
				<button onclick="playAudio('fu')">
					<p class="char">ふ</p>
					<p class="romaji">fu</p>
				</button>
				<button onclick="playAudio('he')">
					<p class="char">へ</p>
					<p class="romaji">he</p>
				</button>
				<button onclick="playAudio('ho')">
					<p class="char">ほ</p>
					<p class="romaji">ho</p>
				</button>
			</div>
		</div>

		<!-- ま行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ma')">
					<p class="char">ま</p>
					<p class="romaji">ma</p>
				</button>
				<button onclick="playAudio('mi')">
					<p class="char">み</p>
					<p class="romaji">mi</p>
				</button>
				<button onclick="playAudio('mu')">
					<p class="char">む</p>
					<p class="romaji">mu</p>
				</button>
				<button onclick="playAudio('me')">
					<p class="char">め</p>
					<p class="romaji">me</p>
				</button>
				<button onclick="playAudio('mo')">
					<p class="char">も</p>
					<p class="romaji">mo</p>
				</button>
			</div>
		</div>

		<!-- や行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ya')">
					<p class="char">や</p>
					<p class="romaji">ya</p>
				</button>
				<button></button>
				<button onclick="playAudio('yu')">
					<p class="char">ゆ</p>
					<p class="romaji">yu</p>
				</button>
				<button></button>
				<button onclick="playAudio('yo')">
					<p class="char">よ</p>
					<p class="romaji">yo</p>
				</button>
			</div>
		</div>

		<!-- ら行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ra')">
					<p class="char">ら</p>
					<p class="romaji">ra</p>
				</button>
				<button onclick="playAudio('ri')">
					<p class="char">り</p>
					<p class="romaji">ri</p>
				</button>
				<button onclick="playAudio('ru')">
					<p class="char">る</p>
					<p class="romaji">ru</p>
				</button>
				<button onclick="playAudio('re')">
					<p class="char">れ</p>
					<p class="romaji">re</p>
				</button>
				<button onclick="playAudio('ro')">
					<p class="char">ろ</p>
					<p class="romaji">ro</p>
				</button>
			</div>
		</div>

		<!-- わ行 -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('wa')">
					<p class="char">わ</p>
					<p class="romaji">wa</p>
				</button>
				<button></button>
				<button></button>
				<button></button>
				<button onclick="playAudio('wo')">
					<p class="char">を</p>
					<p class="romaji">wo</p>
				</button>
			</div>
		</div>

		<!-- ん -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('n')">
					<p class="char">ん</p>
					<p class="romaji">n</p>
				</button>
				<button></button>
				<button></button>
				<button></button>
				<button></button>
			</div>
		</div>
		<hr width="100%" color="#c9550c">
		<h1 style="color: #c9550c; font-weight: 600;">Dakuon</h1>
		<p style="color: #c9550c; font-size: 20px; font-weight: 600;">Add
			a symbol to change the sound</p>
		<!-- Dakuten: がぎぐげご -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ga')">
					<p class="char">が</p>
					<p class="romaji">ga</p>
				</button>
				<button onclick="playAudio('gi')">
					<p class="char">ぎ</p>
					<p class="romaji">gi</p>
				</button>
				<button onclick="playAudio('gu')">
					<p class="char">ぐ</p>
					<p class="romaji">gu</p>
				</button>
				<button onclick="playAudio('ge')">
					<p class="char">げ</p>
					<p class="romaji">ge</p>
				</button>
				<button onclick="playAudio('go')">
					<p class="char">ご</p>
					<p class="romaji">go</p>
				</button>
			</div>
		</div>

		<!-- Dakuten: ざじずぜぞ -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('za')">
					<p class="char">ざ</p>
					<p class="romaji">za</p>
				</button>
				<button onclick="playAudio('ji')">
					<p class="char">じ</p>
					<p class="romaji">ji</p>
				</button>
				<button onclick="playAudio('zu')">
					<p class="char">ず</p>
					<p class="romaji">zu</p>
				</button>
				<button onclick="playAudio('ze')">
					<p class="char">ぜ</p>
					<p class="romaji">ze</p>
				</button>
				<button onclick="playAudio('zo')">
					<p class="char">ぞ</p>
					<p class="romaji">zo</p>
				</button>
			</div>
		</div>

		<!-- Dakuten: だぢづでど -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('da')">
					<p class="char">だ</p>
					<p class="romaji">da</p>
				</button>
				<button onclick="playAudio('ji')">
					<p class="char">ぢ</p>
					<p class="romaji">ji</p>
				</button>
				<button onclick="playAudio('zu')">
					<p class="char">づ</p>
					<p class="romaji">zu</p>
				</button>
				<button onclick="playAudio('de')">
					<p class="char">で</p>
					<p class="romaji">de</p>
				</button>
				<button onclick="playAudio('do')">
					<p class="char">ど</p>
					<p class="romaji">do</p>
				</button>
			</div>
		</div>

		<!-- Dakuten: ばびぶべぼ -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('ba')">
					<p class="char">ば</p>
					<p class="romaji">ba</p>
				</button>
				<button onclick="playAudio('bi')">
					<p class="char">び</p>
					<p class="romaji">bi</p>
				</button>
				<button onclick="playAudio('bu')">
					<p class="char">ぶ</p>
					<p class="romaji">bu</p>
				</button>
				<button onclick="playAudio('be')">
					<p class="char">べ</p>
					<p class="romaji">be</p>
				</button>
				<button onclick="playAudio('bo')">
					<p class="char">ぼ</p>
					<p class="romaji">bo</p>
				</button>
			</div>
		</div>

		<!-- Handakuten: ぱぴぷぺぽ -->
		<div class="btn-group">
			<div class="btn">
				<button onclick="playAudio('pa')">
					<p class="char">ぱ</p>
					<p class="romaji">pa</p>
				</button>
				<button onclick="playAudio('pi')">
					<p class="char">ぴ</p>
					<p class="romaji">pi</p>
				</button>
				<button onclick="playAudio('pu')">
					<p class="char">ぷ</p>
					<p class="romaji">pu</p>
				</button>
				<button onclick="playAudio('pe')">
					<p class="char">ぺ</p>
					<p class="romaji">pe</p>
				</button>
				<button onclick="playAudio('po')">
					<p class="char">ぽ</p>
					<p class="romaji">po</p>
				</button>
			</div>
		</div>
		<!-- Youon (Combinations) -->
		<hr width="100%" color="#c9550c">
		<h1 style="color: #c9550c; font-weight: 600;">Combo</h1>
		<p style="color: #c9550c; font-size: 20px; font-weight: 600;">Add
			small characters to make new syllables</p>
		<!-- きゃ きゅ きょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('kya')">
					<p class="char">きゃ</p>
					<p class="romaji">kya</p>
				</button>
				<button onclick="playAudio('kyu')">
					<p class="char">きゅ</p>
					<p class="romaji">kyu</p>
				</button>
				<button onclick="playAudio('kyo')">
					<p class="char">きょ</p>
					<p class="romaji">kyo</p>
				</button>
			</div>
		</div>

		<!-- しゃ しゅ しょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('sha')">
					<p class="char">しゃ</p>
					<p class="romaji">sha</p>
				</button>
				<button onclick="playAudio('shu')">
					<p class="char">しゅ</p>
					<p class="romaji">shu</p>
				</button>
				<button onclick="playAudio('sho')">
					<p class="char">しょ</p>
					<p class="romaji">sho</p>
				</button>
			</div>
		</div>

		<!-- ちゃ ちゅ ちょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('cha')">
					<p class="char">ちゃ</p>
					<p class="romaji">cha</p>
				</button>
				<button onclick="playAudio('chu')">
					<p class="char">ちゅ</p>
					<p class="romaji">chu</p>
				</button>
				<button onclick="playAudio('cho')">
					<p class="char">ちょ</p>
					<p class="romaji">cho</p>
				</button>
			</div>
		</div>

		<!-- にゃ にゅ にょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('nya')">
					<p class="char">にゃ</p>
					<p class="romaji">nya</p>
				</button>
				<button onclick="playAudio('nyu')">
					<p class="char">にゅ</p>
					<p class="romaji">nyu</p>
				</button>
				<button onclick="playAudio('nyo')">
					<p class="char">にょ</p>
					<p class="romaji">nyo</p>
				</button>
			</div>
		</div>

		<!-- ひゃ ひゅ ひょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('hya')">
					<p class="char">ひゃ</p>
					<p class="romaji">hya</p>
				</button>
				<button onclick="playAudio('hyu')">
					<p class="char">ひゅ</p>
					<p class="romaji">hyu</p>
				</button>
				<button onclick="playAudio('hyo')">
					<p class="char">ひょ</p>
					<p class="romaji">hyo</p>
				</button>
			</div>
		</div>

		<!-- みゃ みゅ みょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('mya')">
					<p class="char">みゃ</p>
					<p class="romaji">mya</p>
				</button>
				<button onclick="playAudio('myu')">
					<p class="char">みゅ</p>
					<p class="romaji">myu</p>
				</button>
				<button onclick="playAudio('myo')">
					<p class="char">みょ</p>
					<p class="romaji">myo</p>
				</button>
			</div>
		</div>

		<!-- りゃ りゅ りょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('rya')">
					<p class="char">りゃ</p>
					<p class="romaji">rya</p>
				</button>
				<button onclick="playAudio('ryu')">
					<p class="char">りゅ</p>
					<p class="romaji">ryu</p>
				</button>
				<button onclick="playAudio('ryo')">
					<p class="char">りょ</p>
					<p class="romaji">ryo</p>
				</button>
			</div>
		</div>

		<!-- ぎゃ ぎゅ ぎょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('gya')">
					<p class="char">ぎゃ</p>
					<p class="romaji">gya</p>
				</button>
				<button onclick="playAudio('gyu')">
					<p class="char">ぎゅ</p>
					<p class="romaji">gyu</p>
				</button>
				<button onclick="playAudio('gyo')">
					<p class="char">ぎょ</p>
					<p class="romaji">gyo</p>
				</button>
			</div>
		</div>

		<!-- じゃ じゅ じょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('ja')">
					<p class="char">じゃ</p>
					<p class="romaji">ja</p>
				</button>
				<button onclick="playAudio('ju')">
					<p class="char">じゅ</p>
					<p class="romaji">ju</p>
				</button>
				<button onclick="playAudio('jo')">
					<p class="char">じょ</p>
					<p class="romaji">jo</p>
				</button>
			</div>
		</div>

		<!-- びゃ びゅ びょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('bya')">
					<p class="char">びゃ</p>
					<p class="romaji">bya</p>
				</button>
				<button onclick="playAudio('byu')">
					<p class="char">びゅ</p>
					<p class="romaji">byu</p>
				</button>
				<button onclick="playAudio('byo')">
					<p class="char">びょ</p>
					<p class="romaji">byo</p>
				</button>
			</div>
		</div>

		<!-- ぴゃ ぴゅ ぴょ -->
		<div class="btn-group">
			<div class="btn1">
				<button onclick="playAudio('pya')">
					<p class="char">ぴゃ</p>
					<p class="romaji">pya</p>
				</button>
				<button onclick="playAudio('pyu')">
					<p class="char">ぴゅ</p>
					<p class="romaji">pyu</p>
				</button>
				<button onclick="playAudio('pyo')">
					<p class="char">ぴょ</p>
					<p class="romaji">pyo</p>
				</button>
			</div>
		</div>

	</div>

	<audio id="audioPlayer" preload="auto"></audio>

	<script>
	
		function showHiragana(){
			window.location.href = "hiragana.jsp";
		}
		function showKatakana(){
			window.location.href = "katakana.jsp";
		}
		// Store context path in a variable first
		const contextPath = '<%=request.getContextPath()%>';
		
		function playAudio(value) {
		    // Now use the pre-calculated contextPath
		    const url = contextPath + '/char?romaji=' + encodeURIComponent(value);
		    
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
