<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.Product"%>
<!DOCTYPE html>
<html>
<head>
<title>ATELIER | Home</title>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">

<style>
:root {
	--at-yellow: #EAB308;
	--at-black: #0F0F0F;
	--at-gray: #18181B;
}

body {
	margin: 0;
	background-color: var(--at-black);
	color: #fff;
	font-family: 'Montserrat', sans-serif;
}

header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 20px 60px;
	border-bottom: 1px solid #222;
	background: #000;
	position: sticky;
	top: 0;
	z-index: 1000;
}

.logo {
	font-size: 32px;
	letter-spacing: 5px;
	color: #fff;
	text-decoration: none;
	font-weight: bold;
}

nav.categories a {
	color: #888;
	text-decoration: none;
	margin-right: 25px;
	font-weight: 600;
	font-size: 13px;
	text-transform: uppercase;
	transition: 0.3s;
}

nav.categories a:hover {
	color: var(--at-yellow);
}

.user-actions {
	display: flex;
	align-items: center;
	gap: 25px;
}

/* Search Bar Styling */
.search-container {
	position: relative;
	display: flex;
	align-items: center;
}

.search-box {
	background: transparent;
	border: none;
	border-bottom: 1px solid #444;
	color: #fff;
	padding: 5px 5px 5px 25px;
	font-size: 12px;
	width: 120px;
	transition: 0.4s;
}

.search-box:focus {
	width: 200px;
	outline: none;
	border-bottom-color: var(--at-yellow);
}

.search-icon {
	position: absolute;
	left: 5px;
	font-size: 12px;
	color: #888;
}

/* Icon Styling */
.nav-icon-link {
	color: #fff;
	text-decoration: none;
	font-size: 20px;
	transition: 0.3s ease;
	display: flex;
	align-items: center;
}

.nav-icon-link:hover {
	color: var(--at-yellow);
	transform: scale(1.1);
}

/* Grid Styling */
.grid {
	display: grid;
	grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
	gap: 30px;
	padding: 50px 60px;
}

.product-link {
	text-decoration: none;
	color: inherit;
	display: block;
	transition: transform 0.2s;
}

.product-link:hover {
	transform: translateY(-5px);
}

.card {
	background: #18181B;
	border: 1px solid #27272A;
	border-radius: 4px;
	overflow: hidden;
}

.card img {
	width: 100%;
	height: 350px;
	object-fit: cover;
	border-bottom: 1px solid #27272A;
}

.card-info {
	padding: 20px;
}

.brand-name {
	color: var(--at-yellow);
	font-size: 11px;
	margin-bottom: 5px;
	text-transform: uppercase;
	letter-spacing: 1px;
}

.price {
	font-weight: 700;
	font-size: 1.1rem;
	color: #fff;
	margin-top: 10px;
}
</style>
</head>
<body>
	<header>
		<a href="home" class="logo">ATELIER</a>

		<nav class="categories">
			<a href="home">All</a> <a href="home?catId=1">Men</a> <a
				href="home?catId=2">Women</a> <a href="home?catId=3">Kids</a> <a
				href="home?catId=4">Accessories</a>
		</nav>

		<div class="user-actions">
			<form action="search" method="get" class="search-container">
				<i class="fa-solid fa-magnifying-glass search-icon"></i> <input
					type="text" name="query" placeholder="SEARCH..." class="search-box">
			</form>

			<a href="${pageContext.request.contextPath}/viewCart"
				class="nav-icon-link"> <i class="fa-solid fa-bag-shopping"></i>
			</a> <a href="profile" class="nav-icon-link" title="My Profile"> <i
				class="fa-solid fa-user"></i>
			</a>
		</div>
	</header>

	<div class="grid">
		<%
            List<Product> productList = (List<Product>) request.getAttribute("productList");
            if (productList != null && !productList.isEmpty()) {
                for (Product p : productList) {
        %>
		<a href="productDetails?id=<%= p.getId() %>" class="product-link">
			<div class="card">
				<img src="<%= p.getImageUrl() %>" alt="<%= p.getName() %>">
				<div class="card-info">
					<div class="brand-name"><%= p.getBrand() != null ? p.getBrand() : "ATELIER" %></div>
					<h3 style="margin: 0; font-weight: 500;"><%= p.getName() %></h3>
					<div class="price">
						$
						<%= p.getBasePrice() %></div>
				</div>
			</div>
		</a>
		<% 
                } 
            } else { 
        %>
		<div
			style="grid-column: 1/-1; text-align: center; color: #71717A; padding: 100px;">
			<i class="fa-solid fa-box-open"
				style="font-size: 50px; margin-bottom: 20px;"></i>
			<p>No products available at the moment.</p>
			<a href="home"
				style="color: var(--at-yellow); text-decoration: none;">Browse
				all collections</a>
		</div>
		<% } %>
	</div>
</body>
</html>