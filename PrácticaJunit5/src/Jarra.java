public class Jarra {

    private static final int CANTIDAD_MINIMA_AGUA = 0;
    private int numeroDeJarra;
    private int capacidad;
    private int cantidadAgua;

    private static int totalAguaUtilizada = 0;
    private static int generadorNumerosJarra = 0;

    public Jarra(int capacidad) throws JarraException {
        if (capacidad <= 0) {
            throw new JarraException("La capacidad no puede ser menor o igual a cero");
        }
        this.capacidad = capacidad;
        this.cantidadAgua = CANTIDAD_MINIMA_AGUA;

        generadorNumerosJarra++;
        this.numeroDeJarra = generadorNumerosJarra;
    }

    public int getNumeroDeJarra() {
        return numeroDeJarra;
    }

    public int getCapacidad() {
        return this.capacidad;
    }

    public int getCantidadAgua() {
        return this.cantidadAgua;
    }

    public static int getTotalAguaUtilizada() {
        return totalAguaUtilizada;
    }

    public boolean estaVacia() {
        return cantidadAgua == 0;
    }

    public boolean estaLlena() {
        return cantidadAgua == capacidad;
    }

    public void llenarJarra(int cantidad) throws JarraException {
        if (cantidad <= 0) {
            throw new JarraException("La cantidad debe ser mayor que 0");
        }

        if (this.cantidadAgua + cantidad > capacidad) {
            throw new JarraException("Se supera la capacidad de la jarra");
        }

        this.cantidadAgua += cantidad;
        totalAguaUtilizada += cantidad;
    }

    public void llenar() {
        int cantidadNecesaria = capacidad - cantidadAgua;
        cantidadAgua = capacidad;
        totalAguaUtilizada += cantidadNecesaria;
    }

    public void vaciarJarra(int cantidad) throws JarraException {
        if (cantidad <= 0) {
            throw new JarraException("La cantidad debe ser mayor que 0");
        }

        if (cantidad > this.cantidadAgua) {
            throw new JarraException("No hay suficiente agua para vaciar esa cantidad");
        }

        this.cantidadAgua -= cantidad;
    }

    public void vaciar() {
        this.cantidadAgua = 0;
    }

    public void volcarHacia(Jarra destino, int cantidad) throws JarraException {
        if (destino == null) {
            throw new JarraException("La jarra destino no puede ser null");
        }

        if (destino == this) {
            throw new JarraException("No se puede volcar agua en la misma jarra");
        }

        if (cantidad <= 0) {
            throw new JarraException("La cantidad debe ser mayor que 0");
        }

        if (cantidad > this.cantidadAgua) {
            throw new JarraException("No se puede volcar más agua de la que tiene");
        }

        if (destino.cantidadAgua + cantidad > destino.capacidad) {
            throw new JarraException("La jarra destino no tiene suficiente capacidad");
        }

        this.cantidadAgua -= cantidad;
        destino.cantidadAgua += cantidad;
    }

    @Override
    public String toString() {
        return "Jarra " + numeroDeJarra +
                ": Tiene una cantidad de agua de " + cantidadAgua +
                "L y una capacidad de " + capacidad + "L";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Jarra)) return false;

        Jarra otra = (Jarra) obj;
        return this.capacidad == otra.capacidad &&
               this.cantidadAgua == otra.cantidadAgua;
    }
}