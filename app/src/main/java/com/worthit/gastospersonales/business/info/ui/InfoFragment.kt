package com.worthit.gastospersonales.business.info.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.worthit.gastospersonales.R
import com.worthit.gastospersonales.databinding.FragmentInfoBinding

// About the app, and a pointer to other related products.
class InfoFragment : Fragment(R.layout.fragment_info) {

    private var _binding: FragmentInfoBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentInfoBinding.bind(view)
        binding.buttonProducts.setOnClickListener { openRelatedProducts() }
    }

    // The link opens in the user's browser, so the app needs no internet permission.
    private fun openRelatedProducts() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.related_products_url)))
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), R.string.products_no_browser, Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
