package com.example.jadwalku

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.NumberPicker
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Setting : Fragment() {

    private var param1: String? = null
    private var param2: String? = null

    private var fabInsert: FloatingActionButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_setting, container, false)
        val numberPicker: NumberPicker = view.findViewById(R.id.numberPicker)
        numberPicker.minValue = 1
        numberPicker.maxValue = 60
        numberPicker.value = 30
        numberPicker.wrapSelectorWheel = true


        // ambil FAB dari activity
        fabInsert = activity?.findViewById(R.id.btn_insert)
        fabInsert?.visibility = View.GONE // sembunyikan

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // pastikan FAB kembali muncul saat fragment ini hilang
        fabInsert?.visibility = View.VISIBLE
    }


    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Setting().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}
