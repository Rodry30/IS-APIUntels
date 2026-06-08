package pe.edu.untels.apiuntels.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.untels.apiuntels.dtos.ProviderDTO;
import pe.edu.untels.apiuntels.dtos.ProviderInsertDTO;
import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.servicesinterfaces.IProviderService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proveedores")
public class ProviderController {
    @Autowired
    private IProviderService pS;
    @GetMapping("/lista")
    public ResponseEntity<List<ProviderDTO>>listar(){
        ModelMapper m=new ModelMapper();
        List<ProviderDTO> listaProveedores=pS.list()
                .stream().map(y->m.map(y,ProviderDTO.class))
                .toList();

        return ResponseEntity.ok(listaProveedores);
    }

    @PostMapping("/nuevo")
    public ResponseEntity<ProviderInsertDTO> registrar(@RequestBody ProviderInsertDTO dto){
        ModelMapper m=new ModelMapper();
        Provider c=m.map(dto, Provider.class);
        Provider prov= pS.insert(c);
        ProviderInsertDTO responseDTO=m.map(prov,ProviderInsertDTO.class);
        return  ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ProviderInsertDTO> buscarPorId(@PathVariable int id) {
        ModelMapper m = new ModelMapper();
        Provider proveedor = pS.listId(id); // si no existe, el servicio ya lanzó la excepción
        ProviderInsertDTO dto = m.map(proveedor, ProviderInsertDTO.class);
        return ResponseEntity.ok(dto);
    }





}
