package com.example.navigationtypes

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.navigationtypes.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            FragmentHomeBinding.inflate(
                inflater,
                container,
                false
            )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        binding.btnProfile.setOnClickListener {
            parentFragmentManager
                .beginTransaction()
                .replace(
                    R.id.container,
                    ProfileFragment(),
                    "PROFILE"
                )
                // stores parent (which opened this fragment) in stack
                .addToBackStack(null)
                .commit()
        }

        val profile = parentFragmentManager.findFragmentByTag("PROFILE")
        // returns fragment
        Log.d("FRAGMENT", parentFragmentManager.findFragmentById(R.id.container).toString())
        Log.d("FRAGMENT HOME", profile.toString())

        Log.d("FRAGMENT TEST", "profile=$profile")
        Log.d("TEST FRAGMENT", "isAdded=${profile?.isAdded}")
        Log.d("TEST FRAGMENT", "isVisible=${profile?.isVisible}")
        Log.d("TEST FRAGMENT", "isRemoving=${profile?.isRemoving}")
    }
}