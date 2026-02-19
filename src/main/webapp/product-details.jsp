<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="model.Product, java.util.List"%>
<%
    Product product = (Product) request.getAttribute("product");
    Product.ProductVariant firstVariant = (product != null && product.getVariants() != null && !product.getVariants().isEmpty()) 
                                          ? product.getVariants().get(0) : null;
    
    // Check if the item was just added successfully
    String status = request.getParameter("status");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ATELIER | <%= (product != null) ? product.getName() : "Product Details" %></title>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">

<style>
:root {
	--at-yellow: #EAB308;
	--at-black: #0F0F0F;
	--at-gray: #18181B;
}

body {
	background-color: var(--at-black);
	color: #fff;
	font-family: 'Montserrat', sans-serif;
	margin: 0;
}

/* Navigation Bar */
.header {
	padding: 25px 60px;
	border-bottom: 1px solid #222;
	background: #000;
}

.logo {
	font-size: 32px;
	letter-spacing: 5px;
	color: #fff;
	text-decoration: none;
	font-weight: bold;
}

/* Main Layout */
.container {
	display: flex;
	padding: 60px;
	gap: 60px;
	max-width: 1200px;
	margin: 0 auto;
	align-items: flex-start;
}

/* Image Section */
.image-section {
	flex: 1.2;
}

.image-section img {
	width: 100%;
	height: auto;
	border: 1px solid #27272A;
	background: #fff;
	display: block;
}

/* Info Section */
.info-section {
	flex: 1;
}

.brand {
	color: #888;
	text-transform: uppercase;
	letter-spacing: 2px;
	font-size: 14px;
}

h1 {
	font-size: 48px;
	margin: 10px 0;
	text-transform: capitalize;
}

.price {
	color: #fff;
	font-size: 56px;
	font-weight: 700;
	margin: 20px 0;
}

.description-box {
	margin-bottom: 40px;
}

.section-title {
	font-weight: bold;
	font-size: 18px;
	margin-bottom: 10px;
	display: block;
}

.description-text {
	color: #A1A1AA;
	line-height: 1.6;
}

.specs-container {
	display: flex;
	gap: 40px;
	margin-bottom: 40px;
}

.spec-item {
	flex: 1;
}

.spec-label {
	display: block;
	font-weight: bold;
	font-size: 16px;
	margin-bottom: 10px;
}

.spec-value {
	background: #000;
	border: 1px solid #333;
	padding: 15px;
	border-radius: 4px;
	color: #fff;
	font-size: 16px;
	display: block;
}

/* Fixed Popup Message Styling */
.success-popup {
	position: fixed;
	top: 20px;
	right: 20px;
	z-index: 1000;
	background: #10B981;
	color: white;
	padding: 15px 30px;
	border-radius: 4px;
	box-shadow: 0 4px 15px rgba(0, 0, 0, 0.5);
	display: flex;
	flex-direction: column;
	gap: 10px;
	min-width: 280px;
	opacity: 1;
	transition: opacity 0.5s ease;
}

.view-bag-link {
	background: white;
	color: #10B981;
	text-decoration: none;
	padding: 5px 10px;
	border-radius: 3px;
	font-size: 12px;
	text-align: center;
	font-weight: bold;
	text-transform: uppercase;
}

.add-btn {
	padding: 20px;
	background: var(--at-yellow);
	color: #000;
	border: none;
	width: 100%;
	font-weight: 800;
	text-transform: uppercase;
	letter-spacing: 2px;
	cursor: pointer;
	transition: 0.3s;
	border-radius: 4px;
	font-size: 18px;
}

.add-btn:hover {
	background: #fff;
}
</style>
</head>
<body>

	<div class="header">
		<a href="home" class="logo">ATELIER</a>
	</div>

	<% if (product != null) { %>
	<% if ("success".equals(status)) { %>
	<div id="toast" class="success-popup">
		<div
			style="display: flex; justify-content: space-between; align-items: center;">
			<span><i class="fa-solid fa-circle-check"></i> ADDED
				SUCCESSFULLY!</span>
		</div>
		<a href="viewCart" class="view-bag-link">View Shopping Bag</a>
	</div>
	<% } %>

	<div class="container">
		<div class="image-section">
			<img
				src="<%= (product.getImageUrl() != null) ? product.getImageUrl() : "placeholder.jpg" %>"
				alt="<%= product.getName() %>">
		</div>

		<div class="info-section">
			<span class="brand"><%= (product.getBrand() != null) ? product.getBrand() : "Atelier" %></span>
			<h1><%= product.getName() %></h1>
			<div class="price">
				$
				<%= product.getBasePrice() %></div>

			<div class="description-box">
				<span class="section-title">Product Description</span>
				<p class="description-text"><%= product.getDescription() %></p>
			</div>

			<div class="specs-container">
				<div class="spec-item">
					<span class="spec-label">Size</span>
					<div class="spec-value"><%= (firstVariant != null) ? firstVariant.getSize() : "32" %></div>
				</div>
				<div class="spec-item">
					<span class="spec-label">Color</span>
					<div class="spec-value"><%= (firstVariant != null) ? firstVariant.getColor() : "Blue" %></div>
				</div>
			</div>

			<form action="addToCart" method="post">
				<input type="hidden" name="productId" value="<%= product.getId() %>">
				<% if (firstVariant != null) { %>
				<input type="hidden" name="variantId"
					value="<%= firstVariant.getId() %>">
				<% } %>
				<button type="submit" class="add-btn">ADD TO BAG</button>
			</form>
		</div>
	</div>
	<% } else { %>
	<div style="text-align: center; padding: 100px;">
		<h2>Product not found.</h2>
		<a href="home" style="color: var(--at-yellow);">Return to Home</a>
	</div>
	<% } %>

	<script>
    window.onload = function() {
        const toast = document.getElementById('toast');
        if (toast) {
            // Set a timer for 3 seconds (3000ms)
            setTimeout(function() {
                // Fade out
                toast.style.opacity = '0';
                
                // Remove completely after fade is done
                setTimeout(function() {
                    toast.style.display = 'none';
                }, 500); 
            }, 3000);
        }
    }
</script>

</body>
</html>