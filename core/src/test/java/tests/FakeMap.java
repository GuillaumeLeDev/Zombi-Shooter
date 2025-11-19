package tests;

import com.badlogic.gdx.math.Rectangle;
import java.util.*;

public class FakeMap {

    // Rectangles
    private final List<Rectangle> collisions = new ArrayList<>();

    public FakeMap(Rectangle... rects) {
        collisions.addAll(Arrays.asList(rects));
    }

    public void moveWithCollisions(Rectangle hitbox, float dx, float dy) {
        Rectangle tempX = new Rectangle(hitbox);
        tempX.x += dx;

        boolean collideX = false;
        for (Rectangle r : collisions) {
            if (tempX.overlaps(r)) {
                collideX = true;
                break;
            }
        }

        // Move on X
        if (!collideX) {
            hitbox.x += dx;
        }

        Rectangle tempY = new Rectangle(hitbox);
        tempY.y += dy;

        boolean collideY = false;
        for (Rectangle r : collisions) {
            if (tempY.overlaps(r)) {
                collideY = true;
                break;
            }
        }

        // Move on Y
        if (!collideY) {
            hitbox.y += dy;
        }
    }


}
