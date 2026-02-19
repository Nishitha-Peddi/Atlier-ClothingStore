<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.Category"%>
<!DOCTYPE html>
<html>
<head>
<title>Atelier | Add Product</title>
<style>
:root {
	--at-yellow: #EAB308;
	--at-black: #0F0F0F;
	--at-gray: #18181B;
	--at-border: #27272A;
}

body {
	background-color: var(--at-black);
	color: #fff;
	font-family: 'Montserrat', sans-serif;
	padding: 40px;
}

.container {
	max-width: 600px;
	margin: 0 auto;
	background: var(--at-gray);
	border: 1px solid var(--at-border);
	border-radius: 8px;
	padding: 40px;
}

h2 {
	color: var(--at-yellow);
	text-transform: uppercase;
	letter-spacing: 2px;
	margin-bottom: 30px;
}

.field-group {
	margin-bottom: 20px;
}

label {
	display: block;
	margin-bottom: 8px;
	font-size: 11px;
	color: #888;
	text-transform: uppercase;
	font-weight: bold;
}

input, select, textarea {
	width: 100%;
	padding: 12px;
	background: #000;
	border: 1px solid var(--at-border);
	color: #fff;
	border-radius: 4px;
	box-sizing: border-box;
	font-family: inherit;
}

input:focus, textarea:focus, select:focus {
	border-color: var(--at-yellow);
	outline: none;
}

.submit-btn {
	width: 100%;
	padding: 18px;
	background: var(--at-yellow);
	color: #000;
	border: none;
	font-weight: bold;
	cursor: pointer;
	text-transform: uppercase;
	margin-top: 20px;
	border-radius: 4px;
	transition: 0.3s;
}

.submit-btn:hover {
	background: #D97706;
}
</style>
</head>
<body>

	<div class="container">
		<form action="saveProduct" method="post">
			<h2>Add Clothing</h2>

			<div class="field-group">
				<label>Category</label> <select name="category_id" required>
					<option value="">-- Select Category --</option>
					<% 
                    List<Category> cats = (List<Category>) request.getAttribute("categoryList");
                    if(cats != null) {
                        for(Category c : cats) { 
                %>
					<option value="<%= c.getId() %>"><%= c.getName() %></option>
					<% 
                        }
                    } 
                %>
				</select>
			</div>

			<div class="field-group">
				<label>Product Name</label> <input type="text" name="name"
					placeholder="e.g. Signature Oversized Tee" required>
			</div>

			<div class="field-group">
				<label>Brand</label> <input type="text" name="brand"
					placeholder="e.g. Atelier">
			</div>

			<div class="field-group">
				<label>Base Price ($)</label> <input type="number" step="0.01"
					name="base_price" placeholder="0.00" required>
			</div>

			<div class="field-group">
				<label>Description</label>
				<textarea name="description" rows="3"
					placeholder="Enter product details..."></textarea>
			</div>

			<div class="field-group">
				<label>Image URL</label> <input type="text" name="image_url"
					placeholder="https://example.com/image.jpg">
			</div>

			<hr
				style="border: 0; border-top: 1px solid var(--at-border); margin: 30px 0;">

			<div class="field-group">
				<label>Size</label> <input type="text" name="size"
					placeholder="e.g. XL">
			</div>

			<div class="field-group">
				<label>Color</label> <input type="text" name="color"
					placeholder="e.g. Black">
			</div>

			<div class="field-group">
				<label>Stock Quantity</label> <input type="number" name="stock"
					placeholder="0">
			</div>

			<button type="submit" class="submit-btn">Save Product &
				Variant</button>
		</form>
	</div>

</body>
</html>