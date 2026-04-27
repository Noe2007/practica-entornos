import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JarraTest {

    private Jarra jarra;

    @BeforeEach
    void setUp() throws JarraException {
        jarra = new Jarra(10);
    }

    @AfterEach
    void tearDown() {
        jarra = null;
    }
    
    @Test
    void testCrearJarra() throws JarraException {

        Jarra nuevaJarra = new Jarra(5);

        assertNotNull(nuevaJarra, "La jarra creada no debería ser null");
    }
    
    @Test
    void testEstaVaciaAlCrearse() {

        assertTrue(jarra.estaVacia(), 
            "La jarra debería estar vacía al crearse");
    }

    @Test
    void testLlenarJarra() throws JarraException {

        jarra.llenarJarra(5);

        assertEquals(5, jarra.getCantidadAgua(),
            "La jarra debería contener 5 litros después de llenarla");
    }
    
    @Test
    void testVaciarJarra() throws JarraException {

        jarra.llenarJarra(8);
        jarra.vaciarJarra(3);

        assertEquals(5, jarra.getCantidadAgua(),
            "La jarra debería tener 5 litros después de vaciar 3");
    }
    
    @Test
    void testLlenarCompletamente() {

        jarra.llenar();

        assertTrue(jarra.estaLlena(),
            "La jarra debería estar llena después de usar llenar()");
    }
    
    @Test
    void testVolcarEntreJarras() throws JarraException {

        Jarra jarraDestino = new Jarra(10);

        jarra.llenarJarra(5);

        jarra.volcarHacia(jarraDestino, 3);

        assertEquals(2, jarra.getCantidadAgua(),
            "La jarra origen debería tener 2 litros");

        assertEquals(3, jarraDestino.getCantidadAgua(),
            "La jarra destino debería tener 3 litros");
    }
    
    @Test
    void testExcepcionCapacidadInvalida() {

        assertThrows(JarraException.class, () -> {
            new Jarra(0);
        }, "Crear una jarra con capacidad 0 debería lanzar una excepción");
    }
    
    @Test
    void testExcepcionLlenarCantidadNegativa() {

        assertThrows(JarraException.class, () -> {
            jarra.llenarJarra(-5);
        }, "No se debería permitir llenar con cantidad negativa");
    }
    
    
}
