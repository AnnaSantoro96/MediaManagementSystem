package org.example.MediaManagement.Export;

import org.example.MediaManagement.Model.Media;

import java.util.List;

public interface MediaExportStrategy {
     void export(List<Media> medias);
}
