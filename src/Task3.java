import java.util.*;

class Rectangle {
    int width;
    int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int area() {
        return width * height;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Rectangle[] rectangles = new Rectangle[n];

        for (int i = 0; i < n; i++) {
            int w = sc.nextInt();
            int h = sc.nextInt();
            rectangles[i] = new Rectangle(w, h);
        }

        for (Rectangle r : rectangles) {
            System.out.println(r.area());
        }
        sc.close();
    }
}