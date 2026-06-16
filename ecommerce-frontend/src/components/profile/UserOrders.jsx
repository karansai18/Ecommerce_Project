import React, { useEffect } from 'react';
import { FaShoppingBag } from 'react-icons/fa';
import { useDispatch, useSelector } from 'react-redux';
import { getUserOrders } from '../../store/actions';
import { formatPrice } from '../../utils/formatPrice';

const UserOrders = () => {
    const dispatch = useDispatch();
    const { userOrders } = useSelector((state) => state.order);
    const { isLoading, errorMessage } = useSelector((state) => state.errors);

    useEffect(() => {
        dispatch(getUserOrders());
    }, [dispatch]);

    if (isLoading) {
        return (
            <div className='min-h-[calc(100vh-100px)] flex items-center justify-center'>
                <p className='text-lg text-gray-600'>Loading your orders...</p>
            </div>
        );
    }

    if (errorMessage) {
        return (
            <div className='min-h-[calc(100vh-100px)] flex items-center justify-center'>
                <p className='text-lg text-red-600'>{errorMessage}</p>
            </div>
        );
    }

    const hasOrders = Array.isArray(userOrders) && userOrders.length > 0;

    return (
        <div className='max-w-5xl mx-auto px-4 py-10 min-h-[calc(100vh-100px)]'>
            <h1 className='text-2xl font-bold text-slate-800 mb-6'>My Orders</h1>

            {!hasOrders ? (
                <div className='flex flex-col items-center justify-center text-gray-600 py-10'>
                    <FaShoppingBag size={50} className='mb-3' />
                    <h2 className='text-2xl font-semibold'>No orders found</h2>
                    <p className='text-sm mt-2'>Your placed orders will appear here.</p>
                </div>
            ) : (
                <div className='space-y-4'>
                    {userOrders.map((order) => (
                        <div key={order.orderId} className='bg-white border rounded-lg p-4 shadow-sm'>
                            <div className='flex flex-wrap justify-between items-center gap-2 border-b pb-3 mb-3'>
                                <p className='font-semibold text-slate-800'>Order #{order.orderId}</p>
                                <p className='text-sm text-gray-600'>
                                    Date: {order.orderDate || 'N/A'}
                                </p>
                                <p className='text-sm font-medium text-green-700'>
                                    {order.orderStatus || 'Pending'}
                                </p>
                            </div>

                            <div className='space-y-2'>
                                {(order.orderItems || []).map((item) => (
                                    <div
                                        key={item.orderItemId}
                                        className='flex justify-between items-center text-sm text-slate-700'
                                    >
                                        <p>
                                            {item.product?.productName || 'Product'} x {item.quantity || 0}
                                        </p>
                                        <p className='font-medium'>
                                            {formatPrice(item.orderedProductPrice || 0)}
                                        </p>
                                    </div>
                                ))}
                            </div>

                            <div className='mt-3 pt-3 border-t flex justify-end'>
                                <p className='font-semibold text-slate-800'>
                                    Total: {formatPrice(order.totalAmount || 0)}
                                </p>
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
};

export default UserOrders;
