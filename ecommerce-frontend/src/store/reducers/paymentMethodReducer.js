import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    paymentMethod: null,
};

const paymentMethodSlice = createSlice({
    name: "payment",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("ADD_PAYMENT_METHOD", (state, action) => {
            state.paymentMethod = action.payload;
        });
    },
});

export const paymentMethodReducer = paymentMethodSlice.reducer;
export default paymentMethodSlice.reducer;