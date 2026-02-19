<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.CartItem"%>
<!DOCTYPE html>
<html>
<head>
<title>ATELIER | Your Bag</title>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">

<style>
:root {
	--at-yellow: #EAB308;
	--at-black: #0F0F0F;
}

body {
	background-color: #f4f4f4;
	font-family: 'Montserrat', sans-serif;
	margin: 0;
}

header {
	background: var(--at-black);
	padding: 20px 60px;
	border-bottom: 4px solid var(--at-yellow);
}

.logo {
	color: #fff;
	font-size: 24px;
	letter-spacing: 4px;
	text-decoration: none;
	font-weight: bold;
}

.container {
	max-width: 1000px;
	margin: 50px auto;
	padding: 0 20px;
}

.cart-card {
	background: #fff;
	border-radius: 8px;
	padding: 30px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

.item-row {
	display: flex;
	align-items: center;
	padding: 25px 0;
	border-bottom: 1px solid #eee;
}

.item-row img {
	width: 90px;
	height: 110px;
	object-fit: cover;
	border-radius: 4px;
	margin-right: 20px;
}

.item-details {
	flex: 2;
}

/* Updated Quantity Styles */
.item-qty {
	flex: 1;
	display: flex;
	align-items: center;
	justify-content: center;
	gap: 10px;
}

.qty-btn {
	text-decoration: none;
	color: var(--at-black);
	background: #eee;
	width: 25px;
	height: 25px;
	display: flex;
	align-items: center;
	justify-content: center;
	border-radius: 4px;
	font-weight: bold;
	transition: 0.2s;
}

.qty-btn:hover {
	background: var(--at-yellow);
}

.qty-val {
	font-weight: bold;
	color: #444;
	min-width: 20px;
	text-align: center;
}

.item-price {
	flex: 1;
	text-align: right;
	font-weight: bold;
	font-size: 18px;
	color: var(--at-black);
}

.item-remove {
	flex: 0.8;
	text-align: right;
}

.remove-text-link {
	color: #ef4444;
	text-decoration: none;
	font-size: 11px;
	font-weight: 700;
	text-transform: uppercase;
	letter-spacing: 1px;
	padding: 8px 15px;
	border: 1px solid #ef4444;
	border-radius: 4px;
	transition: all 0.3s ease;
}

.remove-text-link:hover {
	background-color: #ef4444;
	color: #fff;
	box-shadow: 0 2px 5px rgba(239, 68, 68, 0.3);
}

.summary-box {
	margin-top: 30px;
	background: var(--at-black);
	color: #fff;
	padding: 30px;
	border-radius: 8px;
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.total-text {
	font-size: 28px;
	color: var(--at-yellow);
	font-weight: bold;
}

.checkout-btn {
	background: var(--at-yellow);
	color: #000;
	border: none;
	padding: 15px 40px;
	font-weight: bold;
	border-radius: 4px;
	cursor: pointer;
	text-transform: uppercase;
	letter-spacing: 1px;
	transition: 0.3s;
}

.checkout-btn:hover {
	background: #d9a306;
	transform: translateY(-2px);
}
</style>
</head>
<body>

	<header>
		<a href="home" class="logo">ATELIER</a>
	</header>

	<div class="container">
		<div class="cart-card">
			<h2
				style="border-left: 5px solid var(--at-yellow); padding-left: 15px; margin-bottom: 30px;">Your
				Shopping Bag</h2>

			<% 
            List<CartItem> items = (List<CartItem>) request.getAttribute("cartItems");
            double grandTotal = 0;
            if (items != null && !items.isEmpty()) {
                for (CartItem item : items) {
                    double subtotal = item.getQuantity() * item.getProduct().getBasePrice();
                    grandTotal += subtotal;
        %>
			<div class="item-row">
				<img src="<%= item.getProduct().getImageUrl() %>"
					alt="<%= item.getProduct().getName() %>">

				<div class="item-details">
					<div style="font-size: 18px; font-weight: bold; color: #111;"><%= item.getProduct().getName() %></div>
					<div style="color: #666; font-size: 13px; margin-top: 5px;">
						Size:
						<%= item.getVariant().getSize() %>
						| Color:
						<%= item.getVariant().getColor() %>
					</div>
				</div>

				<div class="item-qty">
					<a
						href="${pageContext.request.contextPath}/updateCart?variantId=<%= item.getVariant().getId() %>&action=decrease"
						class="qty-btn">-</a> <span class="qty-val"><%= item.getQuantity() %></span>
					<a
						href="${pageContext.request.contextPath}/updateCart?variantId=<%= item.getVariant().getId() %>&action=increase"
						class="qty-btn">+</a>
				</div>

				<div class="item-price">
					$
					<%= String.format("%.2f", subtotal) %></div>

				<div class="item-remove">
					<a
						href="${pageContext.request.contextPath}/removeFromCart?variantId=<%= item.getVariant().getId() %>"
						class="remove-text-link"
						onclick="return confirm('Are you sure you want to remove this item from your bag?')">
						Remove </a>
				</div>
			</div>
			<% 
                }
            } else { 
        %>
			<div style="text-align: center; padding: 60px 0;">
				<i class="fa-solid fa-bag-shopping"
					style="font-size: 50px; color: #ddd; margin-bottom: 20px;"></i>
				<p style="color: #888; font-size: 18px;">Your bag is empty.</p>
				<a href="home"
					style="color: var(--at-yellow); text-decoration: none; font-weight: bold; text-transform: uppercase; font-size: 14px;">Shop
					Latest Collections</a>
			</div>
			<% } %>
		</div>

		<% if (grandTotal > 0) { %>
		<div class="summary-box">
			<div>
				<div
					style="color: #aaa; text-transform: uppercase; font-size: 11px; letter-spacing: 1px;">Total
					Amount</div>
				<div class="total-text">
					$
					<%= String.format("%.2f", grandTotal) %></div>
			</div>
			<button class="checkout-btn">Proceed to Checkout</button>
		</div>
		<% } %>
	</div>

</body>
</html>