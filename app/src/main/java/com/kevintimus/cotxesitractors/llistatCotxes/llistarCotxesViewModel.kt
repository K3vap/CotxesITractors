package com.kevintimus.cotxesitractors.llistatCotxes

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.kevintimus.cotxesitractors.Repositori
import com.kevintimus.cotxesitractors.data.Cotxe
import com.kevintimus.cotxesitractors.data.Tractor

class llistarCotxesViewModel:ViewModel() {

    //HAuria de ser MutableLiveData!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    private var _llistat_cotxes: LiveData<List<Cotxe>>?=null
    val llistat_cotxes: LiveData<List<Cotxe>>?
        get()=_llistat_cotxes


    //funció obtenirCotxes

    fun llistar_cotxes(context: Context) {
        _llistat_cotxes = Repositori.obtenirCotxes(context)
    }



    private var _llistat_tractors: LiveData<List<Tractor>>? = null
    var llistat_tractors: LiveData<List<Tractor>>? = null
        get()=_llistat_tractors

    fun llistar_tractors(context: Context) {
        _llistat_tractors = Repositori.obtenirTactors(context)
    }

}