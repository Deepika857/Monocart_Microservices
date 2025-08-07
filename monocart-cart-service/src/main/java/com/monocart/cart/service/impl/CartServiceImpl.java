package com.monocart.cart.service.impl;

import com.monocart.cart.entity.Cart;
import com.monocart.cart.entity.CartItem;
import com.monocart.cart.repository.CartRepository;
import com.monocart.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Override
    public Cart getCartByUserId(Long userId) {
        Optional<Cart> optionalCart = cartRepository.findByUserId(userId);
        return optionalCart.orElse(new Cart(userId));
    }

    @Override
    public Cart createCart(Cart cart) {
        return cartRepository.save(cart);
    }

    @Override
    public Cart addItemToCart(Long userId, Long productId, int quantity) {
        Cart cart = getCartByUserId(userId);
        if (cart.getItems() == null) {
            cart.setItems(new ArrayList<>());
        }
        CartItem item = new CartItem(productId, quantity, cart);
        cart.getItems().add(item);
        return cartRepository.save(cart);
    }
}
