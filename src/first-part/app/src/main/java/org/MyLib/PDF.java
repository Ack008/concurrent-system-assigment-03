package org.MyLib;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;

public record PDF(String name, String path, int numberOfPages) {
    public String toString() {
        return "PDF{" +
                "name='" + name + '\'' +
                ", path='" + path + '\'' +
                ", numberOfPages=" + numberOfPages +
                "} ";
    }
    public static PDF fromPath(File file) {
        try {
            PDDocument document = Loader.loadPDF(file);
            int numberOfPages = document.getNumberOfPages();
            document.close();
            return new PDF(file.getName(), file.getAbsolutePath(), numberOfPages);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read PDF: " + file.getAbsolutePath(), e);
        }
    }
}
