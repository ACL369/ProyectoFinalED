package instituto;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PersonaTest {

//	@BeforeAll
//	static void setUpBeforeClass() throws Exception {
//	}
//
//	@AfterAll
//	static void tearDownAfterClass() throws Exception {
//	}
//
//	@BeforeEach
//	void setUp() throws Exception {
//	}
//
//	@AfterEach
//	void tearDown() throws Exception {
//	}
//
//	@Test
//	void test() {
//		fail("Not yet implemented");
//	}
	
	void getEdad() {
		// Creamos una persona nacida el 1 de enero de 2000
        Persona p = new Persona(12345678, "Juan Perez", 'H', 1, 1, 2000);
        
        // Comprobamos que el NIF se ha creado bien (la letra de 12345678 es Z)
        assertEquals("12345678-Z", p.getNif().toString());
        
        // Calculamos la edad esperada restando su año de nacimiento al año actual
        int edadEsperada = LocalDate.now().getYear() - 2000;
        
        // Comprobamos que el método getEdad() devuelve lo correcto
        assertEquals(edadEsperada, p.getEdad());
    }

	private void assertEquals(int edadEsperada, int edad) {
		// TODO Auto-generated method stub
		
	}

	private void assertEquals(String string, String string2) {
		// TODO Auto-generated method stub
		
	}

}
