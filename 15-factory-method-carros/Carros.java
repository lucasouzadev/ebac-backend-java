interface Carro {
    String modelo();
}

class Sedan implements Carro {
    public String modelo() {
        return "Sedan";
    }
}

class Esportivo implements Carro {
    public String modelo() {
        return "Esportivo";
    }
}

abstract class Fabrica {
    protected abstract Carro criar();

    public Carro disponibilizar() {
        return criar();
    }
}

class FabricaSedan extends Fabrica {
    protected Carro criar() {
        return new Sedan();
    }
}

class FabricaEsportivo extends Fabrica {
    protected Carro criar() {
        return new Esportivo();
    }
}

public class Carros {
    public static void main(String[] args) {
        for (Fabrica fabrica : new Fabrica[]{new FabricaSedan(), new FabricaEsportivo()}) {
            System.out.println(fabrica.disponibilizar().modelo());
        }
    }
}
