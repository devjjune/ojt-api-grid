<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">
<title>기상 정보 조회</title>

<link rel="stylesheet"
	href="https://uicdn.toast.com/grid/latest/tui-grid.css">
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://uicdn.toast.com/grid/latest/tui-grid.js"></script>
</head>

<body>
	<h1>기상 정보 조회</h1>

	<div>
		<label for="bgnde">시작일</label> <input type="date" id="bgnde">

		<label for="endde">종료일</label> <input type="date" id="endde">

		<label for="obsrvtNo">관측소 번호</label> <input type="text" id="obsrvtNo"
			value="108">

		<button type="button" id="btnSearch">조회</button>
	</div>

	<div id="grid"></div>
	<script>
		const grid = new tui.Grid({
			el : document.getElementById('grid'),
			columns : [ {
				header : '관측 일자',
				name : 'obsrDe'
			}, {
				header : '관측소명',
				name : 'obsrvtNm'
			}, {
				header : '평균 기온(℃)',
				name : 'avrgTmprt',
				editor: 'text'
			}, {
				header : '최저 기온(℃)',
				name : 'lwetTmprt',
				editor: 'text'
			}, {
				header : '최고 기온(℃)',
				name : 'topTmprt',
				editor: 'text'
			}, {
				header : '일강수량(mm)',
				name : 'rnfl',
				editor: 'text'
			}, {
				header : '평균 풍속(m/s)',
				name : 'avrgPblmrl',
				editor: 'text'
			}, {
				header : '평균 상대 습도(%)',
				name : 'avrgPartnHd',
				editor: 'text'
			} ]
		});
		
		/**
		* 조회 버튼을 누르면 입력값으로 기상 정보를 조회해 그리드에 넣는다. 
		*/
		$('#btnSearch').on('click', function () {

		    // 1. 입력값 꺼내기
		    const bgnde = $('#bgnde').val().replace(/-/g, '');
		    const endde = $('#endde').val().replace(/-/g, '');
		    const obsrvtNo = $('#obsrvtNo').val();

		    $.ajax({
		        url: 'list',        // 2. 요청 주소
		        type: 'GET',
		        data: { bgnde: bgnde, endde: endde, obsrvtNo: obsrvtNo, pgeNo: 1},      // 3. 서버로 보낼 값
		        dataType: 'json',
		        success: function (data) {
		            // 4. 받은 데이터를 그리드에 넣기 
		            grid.resetData(data.wetherList);
		        },
		        error: function (xhr) {
		            // 5. 오류 메시지 띄우기
		            alert(xhr.responseJSON.message);
		        }
		    });
		});
	</script>
</body>

</html>