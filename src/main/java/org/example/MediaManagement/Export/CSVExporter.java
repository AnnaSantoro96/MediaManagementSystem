package org.example.MediaManagement.Export;

import org.example.MediaManagement.Model.Media;

import java.util.List;

public class CSVExporter implements MediaExportStrategy{
    @Override
    public void export(List<Media> medias) {
        IO.println("Exporting media to CSV");
    }
}
