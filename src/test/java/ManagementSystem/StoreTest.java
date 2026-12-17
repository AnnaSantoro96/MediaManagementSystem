package ManagementSystem;

import org.example.MediaManagement.Exception.MediaAlreadyExsistsException;
import org.example.MediaManagement.Exception.NoMediaAvailabelException;
import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.Service.Store;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class StoreTest {
    private Store store;

    @BeforeMethod
   public void setUp(){
        store = new Store();
    }

    @Test
    public void testAddMedia() throws MediaAlreadyExsistsException, NoMediaAvailabelException {
        //Create CD
        Media cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        //ADD CD TO THE STORE
        store.addMedia(cd);

        //VERIFY THAT THE CD IS ADDED
        Media result = store.findMediaById(cd.getId());

        Assert.assertNotNull(result);
        Assert.assertEquals(result.getId(), cd.getId());
    }

    @Test(expectedExceptions = MediaAlreadyExsistsException.class)
    public void testAddDuplicateMedia() throws MediaAlreadyExsistsException {
        //CREATE CD
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD1", "Metallica", "Master Of Puppets", "Thrash Metal", 1986);

        //ADD CDs TO THE STORE
        store.addMedia(cd1);
        store.addMedia(cd2);
    }

    @Test
    public void testRemoveMedia() throws NoMediaAvailabelException, MediaAlreadyExsistsException {
        //CREATE CD
        Media cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        //ADD CD TO THE STORE
        store.addMedia(cd);

        //REMOVE CD TO THE STORE
        store.removeMedia(cd.getId());

        //VERIFY THAT CD IS REMOVE
        Media find = store.findMediaById(cd.getId());
        Assert.assertNull(find, "The media should have been removed");
    }

    @Test(expectedExceptions = NoMediaAvailabelException.class)
    public void testRemoveNonExistingMedia() throws NoMediaAvailabelException {
        store.removeMedia("CD2");
    }

    @Test
    public void testFindMediaById() throws MediaAlreadyExsistsException, NoMediaAvailabelException {
        //CREATE CD
        Media cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        //ADD CD TO THE STORE
        store.addMedia(cd);

        //VERIFY THAT THE CD IS PRESENT
        Media result = store.findMediaById(cd.getId());
        Assert.assertEquals(result.getId(), cd.getId());
        Assert.assertNotNull(result);
    }

    @Test
    public void testFindNonExistingMediaById() throws NoMediaAvailabelException {
        Media result = store.findMediaById("CD99");
        Assert.assertNull(result);
    }

    @Test
    public void testFindMediaByTitle() throws MediaAlreadyExsistsException {
        Media cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        store.addMedia(cd);

        List<Media> result = store.findAllMediaByTitle(cd.getTitle());
        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 1);
       Assert.assertEquals(result.get(0).getTitle(), cd.getTitle());

    }
}
