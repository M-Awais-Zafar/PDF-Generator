package com.easypdf.imageconverter.utils

import com.easypdf.imageconverter.data.PdfModel
import com.easypdf.imageconverter.ui.adapters.PdfAdapter


interface RvListenerPdf {

    fun onPdfClick(pdfModel: PdfModel, position: Int)
    fun onPdfMoreClick(pdfModel: PdfModel, position: Int, holder: PdfAdapter.PdfHolder)
}