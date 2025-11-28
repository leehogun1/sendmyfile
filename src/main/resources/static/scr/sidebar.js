const icon1 = document.getElementById('icon1');
	const icon2 = document.getElementById('icon2');
	
	icon1.addEventListener('mousedown', () => {
		icon1.classList.toggle('bi-arrow-down-circle');
		icon1.classList.toggle('bi-arrow-down-circle-fill');
		
		
	});
	icon1.addEventListener('mouseup', () => {
		icon1.classList.toggle('bi-arrow-down-circle-fill');
		icon1.classList.toggle('bi-arrow-down-circle');
		
		window.scrollTo(0, document.body.scrollHeight);
	});
	icon2.addEventListener('mousedown', () => {
		icon2.classList.toggle('bi-arrow-up-circle');
		icon2.classList.toggle('bi-arrow-up-circle-fill');
		
		window.scrollTo(0, 0);
	});
	icon2.addEventListener('mouseup', () => {
		icon2.classList.toggle('bi-arrow-up-circle-fill');
		icon2.classList.toggle('bi-arrow-up-circle');
		
	});