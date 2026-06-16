import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    products: null,
    categories: null,
    pagination: {},
};

const productSlice = createSlice({
    name: "products",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("FETCH_PRODUCTS", (state, action) => {
            state.products = action.payload;
            state.pagination = {
                ...state.pagination,
                pageNumber: action.pageNumber,
                pageSize: action.pageSize,
                totalElements: action.totalElements,
                totalPages: action.totalPages,
                lastPage: action.lastPage,
            };
        });

        builder.addCase("FETCH_CATEGORIES", (state, action) => {
            state.categories = action.payload;
            state.pagination = {
                ...state.pagination,
                pageNumber: action.pageNumber,
                pageSize: action.pageSize,
                totalElements: action.totalElements,
                totalPages: action.totalPages,
                lastPage: action.lastPage,
            };
        });
    },
});

export const productReducer = productSlice.reducer;
export default productSlice.reducer;