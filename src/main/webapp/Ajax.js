$(document).ready(function(){
	
	fetchstudent();
	
	
	$("#openmodal").click(function(){
		$("#exampleModal").modal("show");
	});
	
	
	
	
	$("#submitbtn").click(function(){
		$.ajax({
			url:'StudentController',
			type:'POST',
			data: $("#myform").serialize() + "&action=add",
			dataType:"json",
			
			success:function(response){
				
				alert(response.message);
				alert("inside success");
				$("#exampleModal").modal('hide');
				fetchstudent();
				alter("leaving success");
			},
			error:function(response){
				alert(response.message);
			}
		})
	});
	
	
	
	$("#searchbtn").keyup(function(){
			var data =$("#searchbtn").val();
			
			$.ajax({
				  url:'StudentController',
				  type:'POST',
				  data:{action:"search",str:data},
				  dataType:'json',
				  success:function(response){
				  				
				  				var row="";
				  				$.each(response,function(index,item){
				  					
				  					row +="<tr>";
				  					row +="<td>"+item.sId+"</td>";
				  					row +="<td>"+item.sName+"</td>";
				  					row +="<td>"+item.sCourse+"</td>";
				  					row +="<td>"+item.sFees+"</td>";
									row += "<td>";
									row += "<button class='updatebtn'"+
									       "data-id='"+item.sId +"'"+
									       "data-name='"+item.sName+"'"+
									       "data-course='"+item.sCourse+"'"+
									       "data-fees='"+item.sFees+"'>Update</button>";
								    row += "<button class='deletebtn' data-id='"+ item.sId+"'>Delete</button>";
									row +="</td>";
				  					row +="</tr>";
				  				});
				  				
				  				$("#studentdata").html(row);
				  			},
				  			error:function(){
				  				alert("Error");
				  			}
				  		});
				  
			});
			
			$(document).on('click','.deletebtn',function(){
				let id = $(this).data("id");
				  if (confirm("Are you sure you want to delete student")) {
				      
				      $.ajax({
				          url: 'StudentController',
				          type: 'POST',
				          data: { action: "delete", id: id },
				          success: function(response) {
				              alert("Deleted successfully");
				              fetchstudent(); 
				          },
				          error: function() {
				              alert("Error deleting student");
				          }
				      });
				  }
			});
			
			$(document).on('click','.updatebtn',function(){
				
			        let id = $(this).data("id");
				    let name = $(this).data("name");
				    let course = $(this).data("course");
				    let fees = $(this).data("fees");
					
					   $("#id2").val(id);
					   $("#sname2").val(name);
					   $("#scourse2").val(course);
					   $("#sfees2").val(fees);
					  
					   $("#updateModal").modal("show"); 
			});
			
			$("#update").click(function(){
			   
				 $.ajax({

			        url:'StudentController',
			        type:'POST',
			        data:$("#myform2").serialize() +"&action=update",
			        dataType: 'json',
					
			        success: function (response) {
			            alert(response.message);
			            $("#updateModal").modal("hide");
			            fetchstudent();
						alert("inside Success")
			        },
					
			        error: function () {
			            alert("Error updating student");
			        }
			    });
			});

	
	function fetchstudent(){
		
		$.ajax({
			url:"StudentController",
			type:"GET",
			data:{action:'list'},
			dataType:"json",
			
			success:function(response){
				
				var row="";
				$.each(response,function(index,item){
					
					row +="<tr>";
					row +="<td>"+item.sId+"</td>";
					row +="<td>"+item.sName+"</td>";
					row +="<td>"+item.sCourse+"</td>";
					row +="<td>"+item.sFees+"</td>";
					row += "<td>";
					row += "<button class='updatebtn'"+
					       "data-id='"+item.sId+"'"+
					       "data-name='"+item.sName+"'"+
					       "data-course='"+item.sCourse+"'"+
					       "data-fees='"+item.sFees+"'>Update</button>";
				    row += "<button class='deletebtn' data-id='"+item.sId+"'>Delete</button>";
					row +="</td>";
					row +="</tr>";
					
					
					
				});
				
				$("#studentdata").html(row);
			},
			error:function(){
				alert("Error");
			}
		});
		
	}
	 
    	
});