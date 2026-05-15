<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<meta charset="UTF-8">

<style>
body {
    font-family: Arial;
    background: #9FE4FB;
}

.container {
    width: 50%;
    margin: 60px auto;
    background: white;
    padding: 30px;
    border-radius: 10px;
    text-align: center;
}

input, select {
    width: 80%;
    padding: 10px;
    margin: 10px;
}

.btn {
    padding: 10px 20px;
    border: 2px solid #1359B9;
    color: #1359B9;
    background: white;
    cursor: pointer;
}

.btn:hover {
    background: #1359B9;
    color: white;
}
</style>

</head>

<body>

<div class="container">

<h2>Add Product</h2>

<form action="AddProductServlet" method="post">

<input type="text" 
       name="productName" 
       placeholder="Product Name" 
       required><br>

<select name="category" required>

    <option value="">Select Category</option>

    <option value="Electronics">
        Electronics
    </option>

    <option value="Furniture">
        Furniture
    </option>

    <option value="Accessories">
        Accessories
    </option>

    <option value="Clothing">
        Clothing
    </option>

    <option value="Groceries">
        Groceries
    </option>

</select><br>

<input type="number" 
       name="price" 
       placeholder="Price" 
       required><br>

<input type="number" 
       name="quantity" 
       placeholder="Quantity" 
       required><br>

<input type="submit" 
       value="Add" 
       class="btn">

</form>

<br><br>

<button onclick="history.back()" class="btn">
    ← Back
</button>

</div>

</body>
</html>