package com.pkg.spring.msvc.creditos.util.general;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.repository.general.ArchivoDigitalRepository;
import lombok.RequiredArgsConstructor;
import org.bouncycastle.util.Objects;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class PdfGenerador {
    private ArchivoDigitalRepository archivoDigitalRepository;

}
