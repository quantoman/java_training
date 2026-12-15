package Module_3.Proxy;

public class Image implements Displayable {
    public Image(String path) {
    }

    @Override
    public void display() {
        System.out.println("Вывели изображение!");
    }


}
