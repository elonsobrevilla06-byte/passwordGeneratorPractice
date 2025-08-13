let slider = document.getElementById("slider");
let value = document.getElementById("sliderValue");

slider.oninput = function(){
	value.textContent = slider.value;
	
}