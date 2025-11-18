package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.badlogic.gdx.math.Rectangle;

class CollisionTest {
    @Test
    void testNoCollision() {
        FakeMap map = new FakeMap();
        Rectangle hitbox = new Rectangle(0, 0, 10, 10);

        map.moveWithCollisions(hitbox, 5, 0);

        assertEquals(5, hitbox.x);
        assertEquals(0, hitbox.y);
    }

}
