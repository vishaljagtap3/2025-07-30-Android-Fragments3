package com.aavidsoft.fragments3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.aavidsoft.fragments3.databinding.DataFragmentBinding
import com.aavidsoft.fragments3.databinding.EditorFragmentBinding

class EditorFragment : Fragment() {

    interface OnDataExportListener {
        fun onDataExport(data : String)
    }
    var onDataExportListener : OnDataExportListener? = null

    private lateinit var editorFragmentBinding: EditorFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        editorFragmentBinding = EditorFragmentBinding.inflate(inflater)
        //initListeners1()
        //initListeners2()
        initListener3()
        return editorFragmentBinding.root;
    }

    private fun initListener3() {
        editorFragmentBinding.btnExportData.setOnClickListener {
            onDataExportListener?.onDataExport(
                editorFragmentBinding.edtData.text.toString()
            )
        }
    }

    //Handover the data to Activity
    private fun initListeners2() {
        editorFragmentBinding.btnExportData.setOnClickListener {
            (activity as MainActivity).receiveData(
                editorFragmentBinding.edtData.text.toString()
            )
        }
    }

    //Not flexible approach
    private fun initListeners1() {
        editorFragmentBinding.btnExportData.setOnClickListener {
            val dataFragment: DataFragment =
                parentFragmentManager.findFragmentById(R.id.dataFragment) as DataFragment
            dataFragment.setData(editorFragmentBinding.edtData.text.toString())
        }
    }
}