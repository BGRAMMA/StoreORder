package com.bgramma.storeorder.ui.detail

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.bgramma.storeorder.databinding.DialogMenuDetailBinding
import com.bgramma.storeorder.model.MenuModel
import com.bgramma.storeorder.ui.cart.CartViewModel
import com.bgramma.storeorder.util.toWonFormat
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MenuDetailDialog : DialogFragment() {

    private var _binding: DialogMenuDetailBinding? = null
    private val binding get() = _binding!!

    private val cartViewModel: CartViewModel by activityViewModels()

    var quantity = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = DialogMenuDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val model = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable("menu_data", MenuModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable("menu_data") as? MenuModel
        }

        model?.let {
            binding.tvMenuNameDetail.text   = model.name
            binding.tvMenuPriceDetail.text  = model.price.toString()
            binding.tvMenuQuantity.text     = quantity.toString()
        }

        binding.tvMenuQuantity.text = 1.toString()

        binding.btnQuantityPlus.setOnClickListener {
            quantity++
            binding.tvMenuQuantity.text = quantity.toString()
            model?.let { model ->
                updatePriceUI(model)
            }
        }

        binding.btnQuantityMinus.setOnClickListener {
            if ( quantity > 1 ) {
                quantity--
            }
            binding.tvMenuQuantity.text = quantity.toString()
            model?.let { model ->
                updatePriceUI(model)
            }
        }

        binding.tvClose.setOnClickListener {
            dismiss()
        }

        binding.tvCancel.setOnClickListener {
            dismiss()
        }

        binding.tvAdd.setOnClickListener {
            model?.let {
                val calculatedPrice = quantity * model.price
                cartViewModel.addCartItem(model, quantity, calculatedPrice)
                dismiss()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun updatePriceUI(model : MenuModel) {
        binding.tvMenuQuantity.text = quantity.toString()
        binding.tvMenuPriceDetail.text = (model.price * quantity).toWonFormat()
    }
}