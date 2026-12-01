package com.kevintimus.cotxesitractors.afegirTractor

import android.content.Context
import androidx.lifecycle.ViewModel
import com.kevintimus.cotxesitractors.Repositori
import com.kevintimus.cotxesitractors.data.Cotxe
import com.kevintimus.cotxesitractors.data.Tractor

class afegirTractorViewModel:ViewModel() {

    //funció cridar repositori fegir tractors
    fun nouTractor(context: Context, any:Int, combustible:String, marca:String, cavalls:Int) {

        var tractorVM= Tractor(any,combustible,marca,cavalls)
        Repositori.inserirTractor(context,tractorVM)
    }
}