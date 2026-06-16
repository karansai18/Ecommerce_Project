import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    cart: [],
    totalPrice: 0,
    cartId: null,
};

const cartSlice = createSlice({
    name: "carts",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("ADD_CART", (state, action) => {
            const productToAdd = action.payload;
            const existingProduct = state.cart.find(
                (item) => item.productId === productToAdd.productId
            );

            if (existingProduct) {
                state.cart = state.cart.map((item) =>
                    item.productId === productToAdd.productId ? productToAdd : item
                );
            } else {
                state.cart.push(productToAdd);
            }
        });

        builder.addCase("REMOVE_CART", (state, action) => {
            state.cart = state.cart.filter(
                (item) => item.productId !== action.payload.productId
            );
        });

        builder.addCase("GET_USER_CART_PRODUCTS", (state, action) => {
            state.cart = action.payload;
            state.totalPrice = action.totalPrice;
            state.cartId = action.cartId;
        });

        builder.addCase("CLEAR_CART", (state) => {
            state.cart = [];
            state.totalPrice = 0;
            state.cartId = null;
        });
    },
});

export const cartReducer = cartSlice.reducer;
export default cartSlice.reducer;