public class AlgarismoConcreto extends Algarismo{
    private String simbolo; // Estado Imutável
    
    public AlgarismoConcreto (int id) {
        super(id);
        this.setSimbolo(Integer.toString(id));
    }

    @Override
    public void operacao() {
        System.out.println(this.getSimbolo());
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return this.simbolo;
    }
}
