package congenial.engine.locations;

import java.util.HashMap;
import java.util.Map;

public class LocationRepository {
    private static LocationRepository instance = null;
    public static LocationRepository get() {
        if (instance == null)
            instance = new LocationRepository();

        return instance;
    }

    private static final int ID_NUM_LENGTH = 4;
    private static final String ID_TAG = "LOC";
    private static final int ID_LENGTH = ID_TAG.length() + ID_NUM_LENGTH;

    private int locationCount;
    private Map<String, LocationImpl> locations;

    public LocationRepository() {
        loadRepository();
    }

    public String createLocationId() {
        String num = String.valueOf(++locationCount);
        String zeroes = "";
        for (int i = 0; i < ID_NUM_LENGTH - num.length(); i++) {
            zeroes += "0";
        }

        return ID_TAG + zeroes + num;
    }

    private void loadRepository() {
        initRepository();

        String[] names = {"Aren", "Hissar", "Malaz City", "Darujhistan", "Bastion"};
        for (int i = 0; i < 5; i++) {
            String id = createLocationId();
            LocationImpl loc = new LocationImpl(id, names[i]);
            locations.put(id, loc);
        }
    }

    private void initRepository() {
        locationCount = 0;
        locations = new HashMap<>();
    }

    public void printAllLocations() {
        for (LocationImpl location : locations.values()) {
            String id = location.getId();
            String name = location.getName();

            System.out.println(id + ": " + name);
        }
    }
}