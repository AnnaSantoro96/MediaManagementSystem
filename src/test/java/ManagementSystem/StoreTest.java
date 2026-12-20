package ManagementSystem;

import com.sun.source.tree.AssertTree;
import org.example.MediaManagement.Exception.MediaAlreadyExsistsException;
import org.example.MediaManagement.Exception.NoMediaAvailabelException;
import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.Service.Store;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import javax.print.attribute.standard.NumberUp;
import java.util.ArrayList;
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
        Media cd = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        store.addMedia(cd);
        store.removeMedia(cd.getId());

        Assert.expectThrows(
                NoMediaAvailabelException.class,
                () -> store.findMediaById(cd.getId())
        );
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
        Assert.assertNotNull(result);
        Assert.assertEquals(result.getId(), cd.getId());
        Assert.assertNotNull(result);
    }

    @Test(expectedExceptions = NoMediaAvailabelException.class)
    public void testFindNonExistingMediaById() throws NoMediaAvailabelException {
        store.findMediaById("CD99");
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

    @Test
    public void testFindMediaByArtist() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Metallica", "Master Of Puppets", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Slayer", "Raining Blood", "Thrash Metal", 1986);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByArtist("Metallica");
        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 2);

        for(Media media : result){
            Assert.assertEquals(media.getArtist(), "Metallica");
        }
    }

    @Test
    public void testFindMediaByGenre() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByGenre("Thrash Metal");
        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 2);

        for(Media media : result){
            Assert.assertEquals(media.getGenre(), "Thrash Metal");
        }
    }

    @Test
    public void testUpdateMedia() throws MediaAlreadyExsistsException, NoMediaAvailabelException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        store.addMedia(cd1);

        store.updateMedia("CD1", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

        Media media = store.findMediaById(cd1.getId());
        Assert.assertNotNull(media);
        Assert.assertEquals(media.getArtist(), "Iron Maiden");
        Assert.assertEquals(media.getTitle(), "Fear Of The Dark");
        Assert.assertEquals(media.getGenre(), "Heavy Metal");
        Assert.assertEquals(media.getYear(), 1992);
    }

    @Test(expectedExceptions = NoMediaAvailabelException.class)
    public void testUpdateNonExistingMedia() throws NoMediaAvailabelException {
        store.updateMedia("CD99", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithNullId() throws NoMediaAvailabelException {
        store.updateMedia(null,"Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithEmptyId() throws NoMediaAvailabelException {
        store.updateMedia("","Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithNullArtist() throws NoMediaAvailabelException {
        store.updateMedia("CD1", null, "Fear Of The Dark", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithEmptyArtist() throws NoMediaAvailabelException {
        store.updateMedia("CD1","", "Fear Of The Dark", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithNullTitle() throws NoMediaAvailabelException {
        store.updateMedia("CD1", "Iron Maiden", null, "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithEmptyTitle() throws NoMediaAvailabelException {
        store.updateMedia("CD1","Iron Maiden", "", "Heavy Metal", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithNullGenre() throws NoMediaAvailabelException {
        store.updateMedia("CD1", "Iron Maiden", "Fear Of The Dark", null, 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithEmptyGenre() throws NoMediaAvailabelException {
        store.updateMedia("CD1","Iron Maiden", "Fear Of The Dark", "", 1992);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithMinYear() throws NoMediaAvailabelException {
        store.updateMedia("CD1", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1700);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testUpdateMediaWithSupYear() throws NoMediaAvailabelException {
        store.updateMedia("CD1", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 3000);
    }

    @Test
    public void testUpdateMediaWithYear() throws NoMediaAvailabelException, MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);

        store.addMedia(cd1);

        store.updateMedia("CD1", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1993);
        Media media = store.findMediaById(cd1.getId());
        Assert.assertNotNull(media);
        Assert.assertEquals(media.getYear(), 1993);
    }

     @Test
     public void testGetMediaSortedByTitle() throws MediaAlreadyExsistsException {
         Media cd1 = new CD("CD1", "Metallica",  "Master Of Puppets", "Thrash Metal", 1986);
         Media cd2 = new CD("CD2", "Metallica",  "Black Album", "Thrash Metal", 1990);
         Media cd3 = new CD("CD3", "Metallica", "Ride The Lightning", "Heavy Metal", 1984);

         store.addMedia(cd1);
         store.addMedia(cd2);
         store.addMedia(cd3);

        List<Media> result = store.getMediaSortedByTitle();

         Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 3);
        Assert.assertEquals(result.get(0).getTitle(), "Black Album");
        Assert.assertEquals(result.get(1).getTitle(), "Master Of Puppets");
        Assert.assertEquals(result.get(2).getTitle(), "Ride The Lightning");
     }

     @Test
    public void testGetMediaSortedByYear() throws MediaAlreadyExsistsException {
         Media cd1 = new CD("CD1", "Metallica",  "Master Of Puppets", "Thrash Metal", 1986);
         Media cd2 = new CD("CD2", "Metallica",  "Black Album", "Thrash Metal", 1990);
         Media cd3 = new CD("CD3", "Metallica", "Ride The Lightning", "Heavy Metal", 1984);

         store.addMedia(cd1);
         store.addMedia(cd2);
         store.addMedia(cd3);

         List<Media> result = store.getMediaSortedByYear();

         Assert.assertNotNull(result);
         Assert.assertEquals(result.size(), 3);
         Assert.assertEquals(result.get(0).getYear(), 1990);
         Assert.assertEquals(result.get(1).getYear(), 1986);
         Assert.assertEquals(result.get(2).getYear(), 1984);
     }

     @Test
    public void testGetMediaSortedByArtist() throws MediaAlreadyExsistsException {
         Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
         Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
         Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

         store.addMedia(cd1);
         store.addMedia(cd2);
         store.addMedia(cd3);

         List<Media> result = store.getMediaSortedByArtist();

         Assert.assertNotNull(result);
         Assert.assertEquals(result.size(), 3);
         Assert.assertEquals(result.get(0).getArtist(), "Iron Maiden");
         Assert.assertEquals(result.get(1).getArtist(), "Metallica");
         Assert.assertEquals(result.get(2).getArtist(), "Slayer");
     }

     @Test
    public void testGetMediaSortedByArtistAndTitle() throws MediaAlreadyExsistsException {
         Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
         Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
         Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);
         Media cd4 = new CD("CD4", "Metallica", "Ride The Lightning", "Heavy Metal", 1984);

         store.addMedia(cd1);
         store.addMedia(cd2);
         store.addMedia(cd3);
         store.addMedia(cd4);

         List<Media> result = store.getMediaSortedByArtistAndTitle();

         Assert.assertNotNull(result);
         Assert.assertEquals(result.size(), 4);
         Assert.assertEquals(result.get(0).getArtist(), "Iron Maiden");
         Assert.assertEquals(result.get(0).getTitle(), "Fear Of The Dark");
         Assert.assertEquals(result.get(1).getArtist(), "Metallica");
         Assert.assertEquals(result.get(1).getTitle(), "Black Album");
         Assert.assertEquals(result.get(2).getArtist(), "Metallica");
         Assert.assertEquals(result.get(2).getTitle(), "Ride The Lightning");
         Assert.assertEquals(result.get(3).getArtist(), "Slayer");
         Assert.assertEquals(result.get(3).getTitle(), "Raining Blood");
     }

     @Test
    public void testGetMediaSortedByArtistYearTitle() throws MediaAlreadyExsistsException {
         Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
         Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
         Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);
         Media cd4 = new CD("CD4", "Metallica", "Ride The Lightning", "Heavy Metal", 1984);
         Media cd5 = new CD("CD5", "Iron Maiden", "Brave New World", "Heavy Metal", 1992);

         store.addMedia(cd1);
         store.addMedia(cd2);
         store.addMedia(cd3);
         store.addMedia(cd4);
         store.addMedia(cd5);

         List<Media> result = store.getMediaSortedByArtistYearTitle();

         Assert.assertNotNull(result);
         Assert.assertEquals(result.size(), 5);

         Assert.assertEquals(result.get(0).getArtist(), "Iron Maiden");
         Assert.assertEquals(result.get(0).getYear(), 1992);
         Assert.assertEquals(result.get(0).getTitle(), "Brave New World");

         Assert.assertEquals(result.get(1).getArtist(), "Iron Maiden");
         Assert.assertEquals(result.get(1).getYear(), 1992);
         Assert.assertEquals(result.get(1).getTitle(), "Fear Of The Dark");

         Assert.assertEquals(result.get(2).getArtist(), "Metallica");
         Assert.assertEquals(result.get(2).getYear(), 1991);
         Assert.assertEquals(result.get(2).getTitle(), "Black Album");

         Assert.assertEquals(result.get(3).getArtist(), "Metallica");
         Assert.assertEquals(result.get(3).getYear(), 1984);
         Assert.assertEquals(result.get(3).getTitle(), "Ride The Lightning");

         Assert.assertEquals(result.get(4).getArtist(), "Slayer");
         Assert.assertEquals(result.get(4).getYear(), 1986);
         Assert.assertEquals(result.get(4).getTitle(), "Raining Blood");
     }

     @Test
     public void testGetMediaSortedByTitleWithEmptyStore(){
        List<Media> result = store.getMediaSortedByTitle();

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
     }

     @Test
    public void testGetMediaSortedByYearWithEmptyStore(){
        List<Media> result = store.getMediaSortedByYear();

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
     }

     @Test
    public void testGetMediaSortedByArtistWithEmptyStore(){
        List<Media> result = store.getMediaSortedByArtist();

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
     }

     @Test
    public void testGetMediaSortedByArtistAndTitleWithEmptyStore(){
        List<Media> result = store.getMediaSortedByArtistAndTitle();

         Assert.assertNotNull(result);
         Assert.assertEquals(result.size(), 0);
     }

    @Test
    public void testGetMediaSortedByArtistYearTitleWithEmptyStore(){
        List<Media> result = store.getMediaSortedByArtistYearTitle();

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByTitleWithEmptyStore(){
        List<Media> result = store.findAllMediaByTitle("Invalid title");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByArtistWithEmptyStore(){
        List<Media> result = store.findAllMediaByArtist("Invalid Artist");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByGenreWithEmptyStore(){
        List<Media> result = store.findAllMediaByGenre("Invalid Genre");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByTitleWithNoMatches() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByTitle("Invalid Title");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByArtistWithNoMatches() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByArtist("Invalid Artist");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test
    public void testFindAllMediaByGenreWithNoMatches() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1992);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByGenre("Invalid Genre");

        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByNullTitle(){
        store.findAllMediaByTitle(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByEmptyTitle(){
        store.findAllMediaByTitle("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByNullArtist(){
        store.findAllMediaByArtist(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByEmptyArtist(){
        store.findAllMediaByArtist("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByNullGenre(){
        store.findAllMediaByGenre(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByEmptyGenre(){
        store.findAllMediaByGenre("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByBlankArtist() {
        store.findAllMediaByArtist("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByBlankGenre() {
        store.findAllMediaByGenre("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByBlankTitle() {
        store.findAllMediaByTitle("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindMediaByNullID() throws NoMediaAvailabelException {
        store.findMediaById(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindMediaByEmptyID() throws NoMediaAvailabelException {
        store.findMediaById("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindMediaByBlankID() throws NoMediaAvailabelException {
        store.findMediaById("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testRemoveMediaWithNullID() throws NoMediaAvailabelException {
        store.removeMedia(null);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testRemoveMediaWithEmptyID() throws NoMediaAvailabelException {
        store.removeMedia("");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testRemoveMediaWithBlankID() throws NoMediaAvailabelException {
        store.removeMedia("   ");
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testAddNullMedia() throws MediaAlreadyExsistsException {
        store.addMedia(null);
    }

    @Test
    public void testFindAllMediaByYear() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1991);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByYear(1991);
        Assert.assertNotNull(result);
        Assert.assertEquals(result.size(), 2);

        for(Media media : result){
            Assert.assertEquals(media.getYear(), 1991);
        }
    }

    @Test
    public void testFindAllMediaByYearWithNoResults() throws MediaAlreadyExsistsException {
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Slayer", "Raining Blood", "Thrash Metal", 1986);
        Media cd3 = new CD("CD3", "Iron Maiden", "Fear Of The Dark", "Heavy Metal", 1991);

        store.addMedia(cd1);
        store.addMedia(cd2);
        store.addMedia(cd3);

        List<Media> result = store.findAllMediaByYear(1990);
        Assert.assertTrue(result.isEmpty());
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFindAllMediaByYearWithInvalidYear(){
        store.findAllMediaByYear(1000);
    }
}
