package com.monocart.cart.service;

import com.monocart.cart.entity.Cart;

public interface CartService {
    Cart getCartByUserId(Long userId);
    Cart createCart(Cart cart);
    Cart addItemToCart(Long userId, Long productId, int quantity);
}
