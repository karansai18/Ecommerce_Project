import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    isLoading: false,
    errorMessage: null,
    categoryLoader: false,
    categoryError: null,
    btnLoader: false,
};

const errorSlice = createSlice({
    name: "errors",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("IS_FETCHING", (state) => {
            state.isLoading = true;
            state.errorMessage = null;
        });
        builder.addCase("BUTTON_LOADER", (state) => {
            state.btnLoader = true;
            state.errorMessage = null;
            state.categoryError = null;
        });
        builder.addCase("IS_SUCCESS", (state) => {
            state.isLoading = false;
            state.errorMessage = null;
            state.btnLoader = false;
            state.categoryError = null;
            state.categoryLoader = false;
        });
        builder.addCase("IS_ERROR", (state, action) => {
            state.isLoading = false;
            state.errorMessage = action.payload;
            state.btnLoader = false;
            state.categoryLoader = false;
        });
        builder.addCase("CATEGORY_SUCCESS", (state) => {
            state.categoryLoader = false;
            state.categoryError = null;
        });
        builder.addCase("CATEGORY_LOADER", (state) => {
            state.categoryLoader = true;
            state.categoryError = null;
            state.errorMessage = null;
        });
    },
});

export const errorReducer = errorSlice.reducer;
export default errorSlice.reducer;