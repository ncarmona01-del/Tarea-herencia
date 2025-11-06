public class Main {
    public static void main(String[] args) {

        // ======== CASO 1: Sofía, Pablo, Pedro y los animales ========

        // Crear mascotas
        Perro firulais = new Perro();
        firulais.nombre = "Firulais";
        firulais.color = "Café";

        Gato misifus = new Gato();
        misifus.nombre = "Misifus";
        misifus.color = "Gris";

        // Crear personas (niños)
        Niño sofia = new Niño();
        sofia.nombre = "Sofía";
        sofia.edad = 6;
        sofia.mascota = firulais;

        Niño pablo = new Niño();
        pablo.nombre = "Pablo";
        pablo.edad = 10;
        pablo.mascota = firulais; // comparte perro con Sofía

        Niño pedro = new Niño();
        pedro.nombre = "Pedro";
        pedro.edad = 10;
        pedro.mascota = misifus;

        // Mostrar relaciones
        System.out.println("===== CASO 1 =====");
        System.out.println(sofia.nombre + " y " + pablo.nombre + " son hermanos.");
        System.out.println("Ambos tienen un perro llamado " + sofia.mascota.nombre + " de color " + sofia.mascota.color + ".");
        System.out.println(pablo.nombre + " es amigo de " + pedro.nombre + ", quien tiene un gato llamado " + pedro.mascota.nombre + ".");

        // Acciones de animales
        firulais.ladrar();
        firulais.comer();
        misifus.rasguñar();
        misifus.comer();


        // ======== CASO 2: Empresa, empleados, casas y motos ========

        // Crear empresa
        Empresa empresa = new Empresa();
        empresa.nombre = "Tesoros del Mar S.A.";

        // Crear departamentos
        Departamento adquisiciones = new Departamento();
        adquisiciones.nombre = "Adquisiciones";

        Departamento ventas = new Departamento();
        ventas.nombre = "Ventas";

        // Agregar departamentos a la empresa
        empresa.departamentos = new java.util.ArrayList<>();
        empresa.departamentos.add(adquisiciones);
        empresa.departamentos.add(ventas);

        // Crear empleados
        Empleado agustin = new Empleado();
        agustin.nombre = "Agustín";
        agustin.edad = 30;
        agustin.departamento = adquisiciones;

        Empleado francisco = new Empleado();
        francisco.nombre = "Francisco";
        francisco.edad = 28;
        francisco.departamento = ventas;

        // Crear amiga Andrea (no empleada)
        Amigo andrea = new Amigo();
        andrea.nombre = "Andrea";
        andrea.edad = 27;

        // Crear propiedades
        Casa casaCompartida = new Casa();
        casaCompartida.direccion = "Condominio Nuevo Amanecer, Casa 4";
        casaCompartida.habitaciones = 3;

        Moto motoAndrea = new Moto();
        motoAndrea.modelo = "Kawasaki Ninja ZX 6R";

        // Mostrar información
        System.out.println("\n===== CASO 2 =====");
        System.out.println(agustin.nombre + " trabaja en el departamento de " + agustin.departamento.nombre + " de la empresa " + empresa.nombre + ".");
        System.out.println(francisco.nombre + " trabaja en el departamento de " + francisco.departamento.nombre + ".");
        System.out.println(agustin.nombre + " y " + francisco.nombre + " arriendan una casa en el " + casaCompartida.direccion + ".");
        System.out.println(francisco.nombre + " tiene una amiga llamada " + andrea.nombre + ".");
        System.out.println(andrea.nombre + " tiene una moto modelo " + motoAndrea.modelo + ".");
    }
}

