function getData()
{
  
      var check=document.getElementsByName("checkedProducts");
      for(c in check){
	  if(c.checked){
	  var id=c.getPid();
        //1. create object
	  xhr = new XMLHttpRequest();
      xhr.open("GET","getcheckedProducts?id="+id,true);;
	  xhr.onreadystatechange=function(){
		  //alert("ready state"+xhr.readyState);
		  if((xhr.readyState==4) && (xhr.status==200)){
			  var plist=xhr.responseText;
			  alert(plist);
			/* document.getElementById("mydata").innerHTML="My Details:";
			 displayUserDetails();
		     document.getElementById("mydiv").innerHTML="Preference Details:";
			 displayData(plist);*/
		  }
	 }
	 xhr.send();
    }
	}

}
function totalprice(){
	document.getElementById("price").value=parseInt(document.getElementById("price").value);
	var price=document.getElementById("price").value;
	document.getElementById("qty").value=parseInt(document.getElementById("qty").value);
	var qty=document.getElementById("qty").value;
	var total=price*qty;
	return total;
	document.getElementById("tprice").innerHTML=total;
}


