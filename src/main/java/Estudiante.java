
    // Clase principal
    public class Main {
        public static void main(String[] args) {

            // Crear objetos
            Estudiante est = new Estudiante("Juan", 20, "Sistemas");
            Profesor prof = new Profesor("Ana", 40, "Programación");

            // Uso de métodos
            est.mostrarDatos();
            est.estudiar();

            System.out.println("-------------");

            prof.mostrarDatos();
            prof.enseñar();

            System.out.println("-------------");

            // Polimorfismo
            Persona p1 = new Estudiante("Carlos", 22, "Ingeniería");
            Persona p2 = new Profesor("Laura", 35, "Matemáticas");

            p1.mostrarDatos();
            p2.mostrarDatos();

            System.out.println("-------------");

            // Estructura de control
            if (est.getEdad() >= 18) {
                System.out.println(est.getNombre() + " es mayor de edad");
            } else {
                System.out.println(est.getNombre() + " es menor de edad");
            }

            // Ciclo
            for (int i = 1; i <= 3; i++) {
                System.out.println("Iteración: " + i);
            }
        }
    }

    // Clase base (POO)
    class Persona {
        // Atributos (Encapsulamiento)
        private String nombre;
        private int edad;

        // Constructor
        public Persona(String nombre, int edad) {
            this.nombre = nombre;
            this.edad = edad;
        }

        // Métodos Getter y Setter (Encapsulamiento)
        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public int getEdad() {
            return edad;
        }

        public void setEdad(int edad) {
            this.edad = edad;
        }

        // Método
        public void mostrarDatos() {
            System.out.println("Nombre: " + nombre + ", Edad: " + edad);
        }
    }

    // Herencia
    class Estudiante extends Persona {
        private String carrera;

        public Estudiante(String nombre, int edad, String carrera) {
            super(nombre, edad);
            this.carrera = carrera;
        }

        public void estudiar() {
            System.out.println(getNombre() + " está estudiando " + carrera);
        }

        // Polimorfismo (sobrescritura)
        @Override
        public void mostrarDatos() {
            System.out.println("Estudiante: " + getNombre() + ", Edad: " + getEdad() + ", Carrera: " + carrera);
        }
    }

    // Herencia
    class Profesor extends Persona {
        private String materia;

        public Profesor(String nombre, int edad, String materia) {
            super(nombre, edad);
            this.materia = materia;
        }

        public void enseñar() {
            System.out.println(getNombre() + " está enseñando " + materia);
        }

        // Polimorfismo
        @Override
        public void mostrarDatos() {
            System.out.println("Profesor: " + getNombre() + ", Edad: " + getEdad() + ", Materia: " + materia);
        }
    }

