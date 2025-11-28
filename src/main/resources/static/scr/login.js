
document.getElementById('signupForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const formData = {
        username: document.querySelector('input[name="username"]').value,
        password: document.querySelector('input[name="password"]').value
    };
	
    // json 형식으로 값을 보내기 때문에 @requestbody로 받아야한다.
    const ValRes = await fetch('/login-Val', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json'},
        body: JSON.stringify(formData)});

    const Valresult = await ValRes.json();
        document.getElementById('errorUser').textContent = "";
        document.getElementById('errorPs').textContent = "";
    if(Valresult.status === 'error') {
        if(Valresult["errors"].username != null) {
    	const errorUser = Valresult["errors"].username;
        document.getElementById('errorUser').textContent = errorUser;
        	
        }
        
        if(Valresult["errors"].password != null) {
    	const errorPs = Valresult["errors"].password;
        document.getElementById('errorPs').textContent = errorPs;
        	
        }
    } else {
    	
    	// URLSeaechParamems를 쓰면 인코딩 문제업이 전송됨
    	const params = new URLSearchParams();
    	params.append("username", formData.username);
    	params.append("password", formData.password);
    	
    	const res = await fetch("/login", {
            method: "POST",
            headers: {"Content-Type": "application/x-www-form-urlencoded"},
            body: params.toString()
        });
    	 const data = await res.json();
	console.log(data)
    	    
    	    if (data.status === "success") {
    	        window.location.href = "/";  // 로그인 성공 시 이동
    	    } else {
    	        alert(data.message);
    	    } 
    
    }
});
