import { createSlice } from "@reduxjs/toolkit";

const initialState = {
  sellers: null,
  pagination: {},
};

const sellerSlice = createSlice({
  name: "seller",
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    builder.addCase("GET_SELLERS", (state, action) => {
      state.sellers = action.payload;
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

export const sellerReducer = sellerSlice.reducer;
export default sellerSlice.reducer;