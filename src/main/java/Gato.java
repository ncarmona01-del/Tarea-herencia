class Gato extends Animal {
    @Override
    public void comer() {
        System.out.println("El Gato comió");
    }

    @Override
    void morder() {
        System.out.println("El Gato Mordió");
    }

    public void maullar() {
        System.out.println("¡Miau!");
    }

    public void rasguñar() {
        System.out.println("El gato ha rasguñado");
    }
}