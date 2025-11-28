document.getElementById("submitB").addEventListener('submit', async (e) => {
		e.preventDefault();
		
		const formData = {
				username: document.querySelector('input[name="username"]').value,
		        title : document.querySelector('input[name="title"]').value,
		        contents : document.querySelector('textarea[name="contents"]').value
		}
		
		const ValRes = await fetch('/boardW', {
			method: 'POST',
			headers: {'Content-Type': 'application/json'},
			body: JSON.stringify(formData)
		
		}); 
		
		const Valresult = await ValRes.json();
		
		if(Valresult.status === 'error') {
			if(Valresult["errors"].title != null) {
				alert("제목을 입력하세요!");
			} else {
				
				alert("내용을 입력하세요!");
			}
		} else {
			if(Valresult.status === 'fail') {
				alert(Valresult.message);
			} else {
				alert(Valresult.message);
				window.location.href = "/board";
			}
			
		} 
		
	});