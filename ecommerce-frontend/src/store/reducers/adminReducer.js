import { createSlice } from "@reduxjs/toolkit";

const initialState = {
    analytics: {},
};

const adminSlice = createSlice({
    name: "admin",
    initialState,
    reducers: {},
    extraReducers: (builder) => {
        builder.addCase("FETCH_ANALYTICS", (state, action) => {
            state.analytics = action.payload;
        });
    },
});

export const adminReducer = adminSlice.reducer;
export default adminSlice.reducer;

