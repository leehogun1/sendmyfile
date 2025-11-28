function handleScroll() {
	const elements = document.querySelectorAll('.on-screen');
	elements.forEach(element => {
		if(element.getBoundingClientRect().y > window.innerHeight) {
			element.style.opacity="0";
			element.style.transform = 'translateY(70px)';
		}
		else {
			element.style.opacity="1";
			element.style.transform = 'translateY(0px)';
			
		}
	});
}


window.addEventListener('scroll', handleScroll);















