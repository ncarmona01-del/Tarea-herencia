class Perro extends Animal {
    @Override
    public void comer() {
        System.out.println("El Perro comió");
    }

    @Override
    void morder() {
        System.out.println("El Perro mordió");
    }

    public void ladrar() {
        System.out.println("¡Guau!");
    }
}

