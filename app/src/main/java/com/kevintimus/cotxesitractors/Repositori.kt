package com.kevintimus.cotxesitractors

import android.content.Context
import androidx.lifecycle.LiveData
import com.kevintimus.cotxesitractors.data.Cotxe
import com.kevintimus.cotxesitractors.data.Tractor
import com.kevintimus.cotxesitractors.data.dataBase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch

class Repositori {
    companion object {
        var repositori_database: dataBase? = null

        //funció per a inicialitzar la BD
        fun initializeDB(context: Context): dataBase {
            return dataBase.getDatabase(context)
        }

        //funció que crida a l'insert (fora del fil principal)
        fun inserirCotxe(context: Context, cotxe: Cotxe) {
            repositori_database = initializeDB(context)

            CoroutineScope(IO).launch {
                repositori_database!!.cotxeDao().afegirCotxe(cotxe)
            }
        }

        fun inserirTractor(context: Context, tractor: Tractor) {
            repositori_database = initializeDB(context)

            CoroutineScope(IO).launch {
                repositori_database!!.tractorDao().afegirTractor(tractor)
            }
        }

        //funció que torna la select.
        // Room ja executa les consultes que retornen LiveData en un fil de fons,
        // així que es pot retornar directament (abans es retornava null
        // si la corrutina encara no havia acabat).
        fun obtenirCotxes(context: Context): LiveData<List<Cotxe>> {
            repositori_database = initializeDB(context)
            return repositori_database!!.cotxeDao().obtenirCotxes()
        }

        fun obtenirTactors(context: Context): LiveData<List<Tractor>> {
            repositori_database = initializeDB(context)
            return repositori_database!!.tractorDao().obtenirTractors()
        }
    }
}
