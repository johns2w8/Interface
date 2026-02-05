import java.awt.*;
import java.util.ArrayList;


public class BigRectLister
{
    public static void  main(String[] args)
    {
        ArrayList<Rectangle> rects = new ArrayList<Rectangle>();
        rects.add(new Rectangle(1, 2)); // p=6
        rects.add(new Rectangle(2, 3)); // p=10
        rects.add(new Rectangle(3, 3)); // p=12
        rects.add(new Rectangle(4, 1)); // p=10
        rects.add(new Rectangle(1, 1)); // p=4
        rects.add(new Rectangle(1, 3)); // p=8
        rects.add(new Rectangle(9, 7)); // p=32
        rects.add(new Rectangle(2, 7)); // p=18
        rects.add(new Rectangle(9, 6)); // p=30
        rects.add(new Rectangle(10, 10)); // p=40

        int counter = 0;

        BigRectangleFilter filter = new BigRectangleFilter();

        for (Rectangle rec:rects)
        {
            if (filter.accept(rec))
            {
                counter++;
                System.out.printf("Rectangle #%3d Accepted: %5.2f\t%5.2f\n", counter, rec.getWidth(), rec.getHeight());
            }
        }
        System.out.println("\n" + counter + " accepted out of " + rects.size());
    }

}
