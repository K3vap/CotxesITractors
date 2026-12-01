package com.kevintimus.cotxesitractors.afegirCotxe

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.kevintimus.cotxesitractors.R
import com.kevintimus.cotxesitractors.afegirTractor.afegirTractorViewModel
import com.kevintimus.cotxesitractors.databinding.FragmentAfegirCotxeBinding

class AfegirCotxeFragment : Fragment() {

    private lateinit var binding: FragmentAfegirCotxeBinding

    private lateinit var afegirCotxeViewmodel: afegirCotxeViewModel
    private lateinit var afegirTractorViewmodel: afegirTractorViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAfegirCotxeBinding.inflate(inflater, container, false)

        afegirCotxeViewmodel = ViewModelProvider(this)[afegirCotxeViewModel::class.java]
        afegirTractorViewmodel = ViewModelProvider(this)[afegirTractorViewModel::class.java]

        binding.buttonInsert.setOnClickListener {
            val marca = binding.editTextMarca.text.toString()
            val any = binding.editTextAny.text.toString().toIntOrNull()
            val combustible = binding.editTextCombustible.text.toString()
            val cavalls = binding.editTextCavalls.text.toString().toIntOrNull()
            val CocheOTractor = binding.CocheOTractor.isChecked
            if (any != null && cavalls != null && !CocheOTractor) {
                afegirCotxeViewmodel.nouCotxe(requireContext(), any, combustible, marca, cavalls)
            }
            if (any != null && cavalls != null && CocheOTractor) {
                afegirTractorViewmodel.nouTractor(requireContext(), any, combustible, marca, cavalls)
            }

        }

        binding.buttonGoToLlistar.setOnClickListener {
            findNavController().navigate(R.id.action_afegirCotxeFragment_to_llistatCotxesFragment)
        }

        return binding.root
    }
}
