package com.kevintimus.cotxesitractors.llistatCotxes

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.kevintimus.cotxesitractors.R
import com.kevintimus.cotxesitractors.databinding.FragmentLlistatCotxesBinding
import com.kevintimus.cotxesitractors.llistaTractors.TractosAdapter

class LlistatCotxesFragment : Fragment() {

    private lateinit var binding: FragmentLlistatCotxesBinding

    private lateinit var llistarViewModel: llistarCotxesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLlistatCotxesBinding.inflate(inflater, container, false)

        llistarViewModel = ViewModelProvider(this)[llistarCotxesViewModel::class.java]
        llistarViewModel.llistar_cotxes(requireContext())
        binding.recyclerViewCotxes.layoutManager = LinearLayoutManager(requireContext())

        //COCHES

        llistarViewModel.llistat_cotxes?.observe(viewLifecycleOwner) { cotxesLlistat ->
            if (!binding.CocheTractorSwitch.isChecked) {
                binding.recyclerViewCotxes.adapter = CotxesAdapter(cotxesLlistat)
            }
        }


        //TRACTORS
        llistarViewModel.llistar_tractors(requireContext())


        llistarViewModel.llistat_tractors?.observe(viewLifecycleOwner) { tractorsLlistat ->
            if (binding.CocheTractorSwitch.isChecked) {
                binding.recyclerViewCotxes.adapter = TractosAdapter(tractorsLlistat)
            }
        }

        //VER CUANDO SE HA CLICADO EL SWITCH
        binding.CocheTractorSwitch.setOnClickListener {
            if (binding.CocheTractorSwitch.isChecked) {
                llistarViewModel.llistat_tractors?.value?.let {
                    TractosAdapter(it)
                    binding.recyclerViewCotxes.adapter = TractosAdapter(it)
                }
            } else {
                llistarViewModel.llistat_cotxes?.value?.let {
                    CotxesAdapter(it)
                    binding.recyclerViewCotxes.adapter = CotxesAdapter(it)

                }
            }
        }

        binding.buttonTornar.setOnClickListener {
            findNavController().navigate(R.id.action_llistatCotxesFragment_to_afegirCotxeFragment)
        }

        return binding.root
    }
}
