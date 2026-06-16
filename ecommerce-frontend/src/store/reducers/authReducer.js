import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    user: null,
    address: [],
    clientSecret: null,
    selectedUserCheckoutAddress: null,
};

const authSlice = createSlice({
    name: "auth",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("LOGIN_USER", (state, action) => {
            state.user = action.payload;
        });
        builder.addCase("USER_ADDRESS", (state, action) => {
            state.address = action.payload;
        });
        builder.addCase("SELECT_CHECKOUT_ADDRESS", (state, action) => {
            state.selectedUserCheckoutAddress = action.payload;
        });
        builder.addCase("REMOVE_CHECKOUT_ADDRESS", (state) => {
            state.selectedUserCheckoutAddress = null;
        });
        builder.addCase("CLIENT_SECRET", (state, action) => {
            state.clientSecret = action.payload;
        });
        builder.addCase("REMOVE_CLIENT_SECRET_ADDRESS", (state) => {
            state.clientSecret = null;
            state.selectedUserCheckoutAddress = null;
        });
        builder.addCase("LOG_OUT", (state) => {
            state.user = null;
            state.address = null;
            state.clientSecret = null;
            state.selectedUserCheckoutAddress = null;
        });
    },
});
export const authReducer = authSlice.reducer;
export default authSlice.reducer;