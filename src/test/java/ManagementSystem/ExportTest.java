package ManagementSystem;

import org.example.MediaManagement.Exception.MediaAlreadyExsistsException;
import org.example.MediaManagement.Exception.NoMediaAvailabelException;
import org.example.MediaManagement.Export.*;
import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.Service.Store;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

public class ExportTest {
    List<Media> medias = new ArrayList<>();
    private Store store;

    Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
    Media cd2 = new CD("CD2", "Metallica", "Master Of Puppets", "Thrash Metal", 1986);


    @BeforeMethod
    public void setUp() throws MediaAlreadyExsistsException, NoMediaAvailabelException {
        store = new Store();

        store.addMedia(cd1);
        store.addMedia(cd2);
        medias = store.getAllMedia();
    }

    @Test
    public void testCSVExport(){
        CSVExporter exporter = Mockito.spy(new CSVExporter());
        MediaExporter mediaExporter = new MediaExporter(exporter);
        mediaExporter.export(medias);
        Mockito.verify(exporter, Mockito.times(1)).export(medias);
    }

    @Test
    public void testXMLExport(){
        XMLExporter exporter = Mockito.spy(new XMLExporter());
        MediaExporter mediaExporter = new MediaExporter(exporter);
        mediaExporter.export(medias);
        Mockito.verify(exporter, Mockito.times(1)).export(medias);
    }

    @Test
    public void testJSONExport(){
        JSONExporter exporter = Mockito.spy(new JSONExporter ());
        MediaExporter mediaExporter = new MediaExporter(exporter);
        mediaExporter.export(medias);
        Mockito.verify(exporter, Mockito.times(1)).export(medias);
    }
}


