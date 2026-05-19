import java.util.HashMap;
import java.util.Map;

public class AlgarismoFactory {
    private static Map<Integer, Algarismo> algarismoPool;

    public AlgarismoFactory() {}

    public Algarismo getAlgarismo(int id) {
        if (algarismoPool == null) {
            algarismoPool = new HashMap<>();
        }

        // Busca pelo algarismo na Algarismos FlyweightPool
        if (algarismoPool.containsKey(id)) {
            System.out.println("Algarismo " + algarismoPool.get(id).getId() + ", id = " + id);
            return algarismoPool.get(id);
        }
        else {
            System.out.println("Algarismo do tipo " + id + " não existe, construindo esse objeto na AlgarismoFactory...");
            Algarismo a = new AlgarismoConcreto(id);
            algarismoPool.put(a.getId(), a);
            System.out.println("Algarismo " + id + " criado, id desse novo objeto id = " + id);
            return a;
        }
    }
}