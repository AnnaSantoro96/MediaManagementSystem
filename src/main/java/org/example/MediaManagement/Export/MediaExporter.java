package org.example.MediaManagement.Export;

import org.example.MediaManagement.Model.Media;

import java.util.List;

public class MediaExporter {
    private final MediaExportStrategy mediaExport;

    public MediaExporter(MediaExportStrategy mediaExport){
        this.mediaExport = mediaExport;
    }

    public void export(List<Media> medias){
        mediaExport.export(medias);
    }

    
}
