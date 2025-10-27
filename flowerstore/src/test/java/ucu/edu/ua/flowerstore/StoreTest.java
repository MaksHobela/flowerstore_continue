package ucu.edu.ua.flowerstore;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class StoreTest {

    @Test
    void searchByTypeColorAndPriceRange() {
        Store store = new Store();

        Flower tulipWhite = new Tulip();
        tulipWhite.setColor(FlowerColor.WHITE);
        tulipWhite.setPrice(12);
        store.addToInventory(new FlowerPack(tulipWhite, 5));

        Flower roseWhite = new Rose();
        roseWhite.setColor(FlowerColor.WHITE);
        roseWhite.setPrice(12);
        store.addToInventory(new FlowerPack(roseWhite, 3));

        Flower tulipRed = new Tulip();
        tulipRed.setColor(FlowerColor.RED);
        tulipRed.setPrice(8);
        store.addToInventory(new FlowerPack(tulipRed, 7));

        List<FlowerPack> res1 = store.search(FlowerType.TULIP, FlowerColor.WHITE, null, null);
        assertEquals(1, res1.size());
        assertEquals(FlowerType.TULIP, res1.get(0).getFlower().getType());

        List<FlowerPack> res2 = store.search(null, FlowerColor.WHITE, 9.0, 13.0);
        assertEquals(2, res2.size());
        assertEquals(12.0, res2.get(0).getFlower().getPrice());

        List<FlowerPack> res3 = store.search(FlowerType.TULIP, null, 7.5, 8.5);
        assertEquals(1, res3.size());
        assertEquals(FlowerType.TULIP, res3.get(0).getFlower().getType());

        List<FlowerPack> res4 = store.search(FlowerType.CHAMOMILE, null, null, null);
        assertTrue(res4.isEmpty());
    }
}