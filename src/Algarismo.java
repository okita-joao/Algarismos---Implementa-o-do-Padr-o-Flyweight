public abstract class Algarismo {
    private int id;

    public Algarismo(int id) {
        this.setId(id);
    }

    public abstract void operacao();

    private void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }
}
