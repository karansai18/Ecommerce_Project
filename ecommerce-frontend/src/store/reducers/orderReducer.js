import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    adminOrder: null,
    userOrders: [],
    pagination: {},
};

const orderSlice = createSlice({
    name: "order",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("GET_ADMIN_ORDERS", (state, action) => {
            state.adminOrder = action.payload;
            state.pagination = {
                ...state.pagination,
                pageNumber: action.pageNumber,
                pageSize: action.pageSize,
                totalElements: action.totalElements,
                totalPages: action.totalPages,
                lastPage: action.lastPage,
            };
        });

        builder.addCase("GET_USER_ORDERS", (state, action) => {
            state.userOrders = action.payload || [];
        });
    },
});

export const orderReducer = orderSlice.reducer;
export default orderSlice.reducer;