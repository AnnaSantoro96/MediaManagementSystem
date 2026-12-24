package ManagementSystem;

import org.example.MediaManagement.Model.CD;
import org.example.MediaManagement.Model.Media;
import org.example.MediaManagement.View.FakeOutputWriter;
import org.example.MediaManagement.View.MediaView;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;

public class MediaViewTest {
    private MediaView mediaView;
    private FakeOutputWriter fakeOutput;

    @BeforeMethod
    public void setUp(){
        fakeOutput = new FakeOutputWriter();
        mediaView = new MediaView(fakeOutput);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testMediaViewWithNullList(){
        mediaView.printMedia(null);
    }

    @Test
    public void testMediaViewWithEmptyList(){
        List<Media> result = new ArrayList<>();
        mediaView.printMedia(result);

        Assert.assertTrue(result.isEmpty());
        Assert.assertEquals(fakeOutput.getMessages().size(), 1);
        Assert.assertEquals(fakeOutput.getMessages().get(0), "No media available");
    }

    @Test
    public void testMediaViewList(){
        Media cd1 = new CD("CD1", "Metallica", "Black Album", "Thrash Metal", 1991);
        Media cd2 = new CD("CD2", "Metallica", "Master Of Puppets", "Thrash Metal", 1986);

        List<Media> result = new ArrayList<>();
        result.add(cd1);
        result.add(cd2);

        mediaView.printMedia(result);
        Assert.assertEquals(fakeOutput.getMessages().size(), 2);
        Assert.assertEquals(fakeOutput.getMessages().get(0), cd1.toString());
        Assert.assertEquals(fakeOutput.getMessages().get(1), cd2.toString());

    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testMediaViewWithNullOutputWriter(){
        MediaView mediaView1 = new MediaView(null);
    }
}
