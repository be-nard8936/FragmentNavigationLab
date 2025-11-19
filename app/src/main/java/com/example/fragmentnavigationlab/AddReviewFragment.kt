package com.example.fragmentnavigationlab

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.fragmentnavigationlab.databinding.FragmentAddReviewBinding

class AddReviewFragment : Fragment(R.layout.fragment_add_review) {

    private var _binding: FragmentAddReviewBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAddReviewBinding.bind(view)

        binding.buttonBackHome.setOnClickListener {
            findNavController().navigate(R.id.action_addReviewFragment_to_homeFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
