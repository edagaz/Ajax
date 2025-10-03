<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<script src="Jquery.js"></script>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">

<script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>
<script src="Ajax.js"></script>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<input type="text" id="searchbtn" placeholder="Search..." name="searchinput">
<br> 
<br>

<!-- Button trigger modal -->
<button type="button" class="btn btn-primary" id="openmodal">
  Add Student
</button>

<!-- Modal -->
<div class="modal fade" id="exampleModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
  <div class="modal-dialog" role="document">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="exampleModalLabel">add Student</h5>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body">
        
  <form   id="myform">
  <div class="form-group">
    <label for="exampleInputEmail1">Name</label>
    <input type="text" class="form-control" id="sname" name="sname">
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Course</label>
    <input type="text" class="form-control" id="scourse" name="scourse">
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Fees</label>
    <input type="text" class="form-control" id="sfees" name="sfees">
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Fees</label>
    <input type="text" class="form-control" id="sfees" name="sfees">
  </div>
  <button type="submit" class="btn btn-primary" id="submitbtn">Submit</button>
</form>
        
      </div>
    </div>
  </div>
</div>


<!-- Update modal -->


<div class="modal fade" id="updateModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
  <div class="modal-dialog" role="document">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="exampleModalLabel">Update student</h5>
        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div class="modal-body">
        
  <form   id="myform2">
  <div class="form-group">
     <input type="hidden" class="form-control" id="id2" name="sid">
    <label for="exampleInputEmail1">Name</label>
    <input type="text" class="form-control" id="sname2" name="sname">
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Course</label>
    <input type="text" class="form-control" id="scourse2" name="scourse">
  </div>
  <div class="form-group">
    <label for="exampleInputPassword1">Fees</label>
    <input type="text" class="form-control" id="sfees2" name="sfees">
  </div>
  
  <button type="submit" class="btn btn-primary" id="update">Update</button>
</form>
        
      </div>
    </div>
  </div>
</div>
<span id="tp"></span>
<table class="table">
  <thead>
    <tr>
      <th scope="col">id</th>
      <th scope="col">Name</th>
      <th scope="col">Course</th>
      <th scope="col">Fees</th>
       <th scope="col">Action</th>
    </tr>
  </thead>
  <tbody id="studentdata">
    </tbody>
</table>

</body>
</html>