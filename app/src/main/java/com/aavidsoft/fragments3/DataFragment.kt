package com.aavidsoft.fragments3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.aavidsoft.fragments3.databinding.DataFragmentBinding

class DataFragment : Fragment(), EditorFragment.OnDataExportListener {

    private lateinit var dataFragmentBinding: DataFragmentBinding
    private var data : String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        dataFragmentBinding = DataFragmentBinding.inflate(inflater)
        return dataFragmentBinding.root
    }

    fun setData(data : String) {
        this.data = data
        dataFragmentBinding.txtData.text = data
    }

    override fun onDataExport(data: String) {
        this.data = data;
        dataFragmentBinding.txtData.text = data
    }
}