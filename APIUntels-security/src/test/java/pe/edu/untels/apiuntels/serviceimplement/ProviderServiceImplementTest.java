package pe.edu.untels.apiuntels.serviceimplement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.repositories.IProviderRepository;
import pe.edu.untels.apiuntels.servicesimplements.ProviderServiceImplement;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProviderServiceImplementTest {

    @Mock
    private IProviderRepository provR;

    @InjectMocks
    private ProviderServiceImplement providerService;

    // ─── datos reutilizables ───────────────────────────────────────────────
    private Provider buildProvider(int id) {
        return new Provider(
                id,
                "Proveedor Test",
                "Av. Lima 123",
                "987654321",
                true,
                LocalDate.of(2024, 1, 15),
                500.00f
        );
    }

    // ─── list() ───────────────────────────────────────────────────────────

    @Test
    void list_debeRetornarListaDeProveedores() {
        // Arrange
        //Se modifica el uso del repositorio en el servicio, cuando providerService llame a ProviderRepository, va a urilizar el mock que se crea a continuación
        //el mock simula una lista de proveedores con 2 registros.
        List<Provider> mockLista = List.of(buildProvider(1), buildProvider(2));
        when(provR.findAll()).thenReturn(mockLista);

        // Accion, se ejecuta el servicio original donde esta la logica de negocio.
        List<Provider> resultado = providerService.list();

        // Assert
        assertNotNull(resultado); // el resultado no debe ser nulo
        assertEquals(2, resultado.size()); //la lista debe contener 2 registros
        verify(provR, times(1)).findAll(); //el repositorio debe ser llamado 1 sola vez, estrictamente
    }

    @Test
    void list_debeRetornarListaVaciaSiNoHayProveedores() {
        // Arrange, se crea una una lista vacia que simula la lista de proveedores vacia
        when(provR.findAll()).thenReturn(List.of());

        // Act
        List<Provider> resultado = providerService.list();

        // Validacion:
        assertNotNull(resultado); // el resultado no debe ser nulo, debe ser una lista vacia "[]"
        assertTrue(resultado.isEmpty()); // la lista debe estar vacia
        verify(provR, times(1)).findAll(); // el repositorio debe ser llamado solamente 1 vez
    }



    //-----------------------------------------------------------------------------------------------
    //-----------------------------------------------------------------------------------------------
    //-----------CASO LIST BY ID (con validation en el service, no en el controller)----------------
    //-----------------------------------------------------------------------------------------------
    //-----------------------------------------------------------------------------------------------
    // ─── listId() ─────────────────────────────────────────────────────────

    // ────── el proveedor existe ────────────────────────────────
    @Test
    void listId_debeRetornarProveedorCuandoExiste() {
        // Arrange
        Provider provider = buildProvider(1);
        when(provR.findById(1)).thenReturn(Optional.of(provider));

        // Act
        Provider resultado = providerService.listId(1);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.getIdProvider());
        assertEquals("Proveedor Test", resultado.getNameProvider());
        verify(provR, times(1)).findById(1);
    }

    // ────── el proveedor NO existe ────────────────────────────────

    @Test
    void listId_debeLanzarExcepcionCuandoNoExiste() {
        // Arrange
        when(provR.findById(99)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException excepcion = assertThrows(
                RuntimeException.class,
                () -> providerService.listId(99) // debe lanzar excepción
        );

        assertEquals("Proveedor no encontrado con id: 99", excepcion.getMessage());
        verify(provR, times(1)).findById(99);
    }

    // ─── insert() ─────────────────────────────────────────────────────────

    @Test
    void insert_debeGuardarYRetornarProveedor() {
        // Arrange
        Provider provider = buildProvider(0); // id 0 porque aún no fue persistido
        Provider proveedorGuardado = buildProvider(1); // BD asigna id = 1
        when(provR.save(provider)).thenReturn(proveedorGuardado);

        // Act
        Provider resultado = providerService.insert(provider);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.getIdProvider()); //comprobar id del proveedor asignado
        assertEquals("Proveedor Test", resultado.getNameProvider()); //comprobar el nombre del proveedor asignado
        verify(provR, times(1)).save(provider); //verificar si se llamo al respositorio 1 sola vez
    }

    @Test
    void insert_debeRetornarProveedorConDatosCompletos() {
        // Arrange
        Provider provider = buildProvider(0);
        Provider proveedorGuardado = buildProvider(5);
        when(provR.save(provider)).thenReturn(proveedorGuardado);

        // Act
        Provider resultado = providerService.insert(provider);

        // Assert
        assertEquals(5, resultado.getIdProvider());
        assertEquals("Av. Lima 123", resultado.getAdressProvider());
        assertEquals(500.00f, resultado.getAmountWarrantyProvider());
        assertTrue(resultado.isStatusProvider());
        verify(provR, times(1)).save(provider);
    }
}
