package Module_3.Proxy;

public class ImageProxy implements Displayable  {
    private final String path;
    private Image image;
    public ImageProxy(String path) {
        this.path = path;
    }

    private void setImage() {
        if ( this.image == null ) image = new Image(path);
    }

    @Override
    public void display() {
        setImage();
        image.display();
    }
}
