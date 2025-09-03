package com.aavidsoft.fragments3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.aavidsoft.fragments3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private lateinit var editorFragment: EditorFragment
    private lateinit var dataFragment: DataFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)
        initFragments()
    }

    private fun initFragments() {
        editorFragment = supportFragmentManager.findFragmentById(R.id.editorFragment) as EditorFragment
        dataFragment = supportFragmentManager.findFragmentById(R.id.dataFragment) as DataFragment

        //Approach 1
        //editorFragment.onDataExportListener = MyOnDataExportListener()
        //Approach 2
        editorFragment.onDataExportListener = dataFragment
    }

    private inner class MyOnDataExportListener :  EditorFragment.OnDataExportListener {
        override fun onDataExport(data: String) {
            dataFragment.setData(data)
        }
    }

    fun receiveData(data : String) {
        mt(data)
    }

    private fun mt(data : String) {
        Toast.makeText(this, data, Toast.LENGTH_LONG).show()
        dataFragment.setData(data)
    }
}