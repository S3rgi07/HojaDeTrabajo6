package hoja6;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapFactory<K, V> {
    public Map<K, V> getMap(int mapType) {
        switch (mapType) {
            case 1:
                return new HashMap<>(); // [cite: 20]
            case 2:
                return new TreeMap<>(); // [cite: 21]
            case 3:
                return new LinkedHashMap<>(); // [cite: 22]
            default:
                throw new IllegalArgumentException("Opción de mapa no válida");
        }
    }
}