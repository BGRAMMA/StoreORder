package com.bgramma.storeorder.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.bgramma.storeorder.databinding.FragmentCartBinding
import com.bgramma.storeorder.util.toWonFormat
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CartFragment: Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvCart.layoutManager = LinearLayoutManager(requireContext())

        val cartAdapter = CartAdapter(
            { model -> cartViewModel.deleteCartItem(model) },
            { model, updatedQuantity -> cartViewModel.updateCartItem(model, updatedQuantity)}
        )

        binding.rvCart.adapter = cartAdapter

        cartViewModel.cartItems.observe(viewLifecycleOwner) { carts ->
            cartAdapter.submitList(carts)
            binding.tvTotalPrice.text = carts.sumOf {
                it.price
            }.toWonFormat()
        }

        binding.tvOrder.setOnClickListener {
            if ( cartViewModel.cartItems.value.isNullOrEmpty() ) {
                Toast.makeText(requireContext(), "장바구니가 비었습니다.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else {
                cartViewModel.orderCartItem(cartViewModel.cartItems.value ?: return@setOnClickListener) {
                    if ( it ) {
                        Toast.makeText(requireContext(), "주문을 성공했습니다.", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(requireContext(), "주문을 실패했습니다.", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}