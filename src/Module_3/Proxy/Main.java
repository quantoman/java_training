package Module_3.Proxy;

public class Main {

    public static void main(String[] args) {
        Displayable image = new ImageProxy("image.jpg");

        image.display();
    }
}
