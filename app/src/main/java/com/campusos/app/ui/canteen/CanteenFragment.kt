package com.campusos.app.ui.canteen

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.campusos.app.OrderConfirmationActivity
import com.campusos.app.data.model.CartItem
import com.campusos.app.data.model.MenuItem
import com.campusos.app.data.model.SampleData
import com.campusos.app.databinding.FragmentCanteenBinding
import com.google.android.material.chip.Chip

class CanteenFragment : Fragment() {

    private var _binding: FragmentCanteenBinding? = null
    private val binding get() = _binding!!

    private val cart = mutableListOf<CartItem>()
    private lateinit var menuAdapter: MenuAdapter
    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCanteenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCategoryChips()
        setupMenuList()
        setupCartList()
        updateCartUI()
    }

    private fun setupCategoryChips() {
        val categories = listOf("All", "Breakfast", "Lunch", "Snacks", "Beverages")
        binding.chipGroupCategory.removeAllViews()

        categories.forEach { category ->
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = (category == "All")
                setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) menuAdapter.filter(category)
                }
            }
            binding.chipGroupCategory.addView(chip)
        }
    }

    private fun setupMenuList() {
        menuAdapter = MenuAdapter(SampleData.menuItems.toMutableList()) { menuItem ->
            addToCart(menuItem)
        }
        binding.rvMenu.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMenu.adapter = menuAdapter
    }

    private fun setupCartList() {
        cartAdapter = CartAdapter(cart) { updateCartUI() }
        binding.rvCart.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCart.adapter = cartAdapter
    }

    private fun addToCart(item: MenuItem) {
        val existing = cart.find { it.menuItem.name == item.name }
        if (existing != null) {
            existing.quantity++
            cartAdapter.notifyDataSetChanged()
        } else {
            cart.add(CartItem(item))
            cartAdapter.notifyItemInserted(cart.size - 1)
        }
        updateCartUI()
    }

    private fun updateCartUI() {
        val total = cart.sumOf { it.menuItem.price * it.quantity }

        if (cart.isEmpty()) {
            binding.cardCart.visibility = View.GONE
        } else {
            binding.cardCart.visibility = View.VISIBLE
            binding.tvTotal.text = "₹$total"
            binding.tvCartCount.text =
                "${cart.size} item${if (cart.size > 1) "s" else ""}"
        }

        // EP 19 — Confirm Dialog before placing order
        binding.btnPlaceOrder.setOnClickListener {
            val total = cart.sumOf { it.menuItem.price * it.quantity }
            val itemList = cart.joinToString("\n") {
                "• ${it.menuItem.emoji} ${it.menuItem.name} x${it.quantity} = ₹${it.menuItem.price * it.quantity}"
            }

            AlertDialog.Builder(requireContext())
                .setTitle("Confirm Order")
                .setMessage("$itemList\n\n Total: ₹$total\nPickup at 1:15 PM")
                .setPositiveButton("Place Order") { dialog, _ ->
                    dialog.dismiss()
                    // EP 8 — Explicit Intent to OrderConfirmationActivity
                    val intent = Intent(
                        requireContext(),
                        OrderConfirmationActivity::class.java
                    ).apply {
                        putExtra(OrderConfirmationActivity.EXTRA_TOTAL, total)
                    }
                    startActivity(intent)
                    cart.clear()
                    cartAdapter.notifyDataSetChanged()
                    updateCartUI()
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}