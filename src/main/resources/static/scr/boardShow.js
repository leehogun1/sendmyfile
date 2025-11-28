async function aa() {




	try {

		const urlParams = new URLSearchParams(location.search);
		let param;
		if (urlParams.size != 0) {
			param = "?page=" + urlParams.get('page');
		} else {
			param = "";
		}
		const response = await fetch('/board/findAll' + param);

		const result = await response.json();

		// page 숫자 구하기 
		const base = result["result"].size * result["result"].number;

		const boardInfo = result["result"].content;

		let secter = document.getElementById("boardSecter");



		boardInfo.forEach((item, inx) => {
			const tr = document.createElement('tr');
			const td1 = document.createElement('td');
			const td2 = document.createElement('td');
			const td3 = document.createElement('td');
			const a = document.createElement('a');

			a.textContent = item.title;
			a.setAttribute('href', '/board/Detail/' + item.id);

			td1.textContent = base + inx + 1;
			td2.appendChild(a);
			td3.textContent = item.username;

			tr.appendChild(td1);
			tr.appendChild(td2);
			tr.appendChild(td3);

			secter.appendChild(tr);

		});
			const ul = document.getElementById('b1');
			
			const leftl = document.createElement('li');		
			const lefta = document.createElement('a');
			const lefts = document.createElement('span');
			leftl.setAttribute('class', 'page-item');
			console.log(result['result'].first);
			if(result['result'].first) {
				
			lefta.setAttribute('href', '/board');
			} else {
				
			lefta.setAttribute('href', '/board?page=' + (Number(result["result"].number) - 1));
			}
			lefta.setAttribute('class', 'page-link');
			lefta.setAttribute('aria-label', 'Previous');
			lefts.textContent = "«";
			lefts.setAttribute('aria-hidden', 'true');
			lefta.appendChild(lefts);
			leftl.appendChild(lefta);
			ul.appendChild(leftl);
			
			
		for (let i = 0; i < result["result"].totalPages; i++) {
			const li = document.createElement('li');
			const a = document.createElement('a');
			li.setAttribute('class', 'page-item');
			a.textContent = i + 1;
			a.setAttribute('href', '/board?page=' + i);
			a.setAttribute('class', 'page-link');
			li.appendChild(a);
			ul.appendChild(li);

		}
		
			const rightl = document.createElement('li');		
			const righta = document.createElement('a');
			const rights = document.createElement('span');
			rightl.setAttribute('class', 'page-item');
			if(result['result'].totalPages == (Number(result["result"].number) + 1)) {
			righta.setAttribute('href', '/board?page=' + result["result"].number);
			} else {
				
			righta.setAttribute('href', '/board?page=' + (parseInt(result["result"].number) + 1));
			}
			righta.setAttribute('class', 'page-link');
			righta.setAttribute('aria-label', 'Next');
			rights.textContent = "»";
			rights.setAttribute('aria-hidden', 'true');
			righta.appendChild(rights);
			rightl.appendChild(righta);
			ul.appendChild(rightl);
		


	} catch (e) {
		console.log("error : " + e);
	}



}
window.addEventListener('load', aa);