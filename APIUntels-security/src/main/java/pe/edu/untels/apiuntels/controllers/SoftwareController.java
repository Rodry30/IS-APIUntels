package pe.edu.untels.apiuntels.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.config.Task;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.untels.apiuntels.dtos.SoftwareDTO;
import pe.edu.untels.apiuntels.entities.Provider;
import pe.edu.untels.apiuntels.entities.Software;
import pe.edu.untels.apiuntels.servicesinterfaces.IProviderService;
import pe.edu.untels.apiuntels.servicesinterfaces.iSoftwareService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api-softwares")
public class SoftwareController {
    @Autowired
    private iSoftwareService sS;
    @Autowired
    private IProviderService pS;

    @GetMapping("/lista")
    @PreAuthorize("hasAuthority('TEST')")
    public ResponseEntity<?> list(){
        ModelMapper m=new ModelMapper();
        List<SoftwareDTO> lista=sS.list()
                .stream().map(sof->m.map(sof,SoftwareDTO.class))
                .collect(Collectors.toList());
        if(lista.isEmpty()){
            return ResponseEntity.ok("No hay softwares registrados");
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/nuevo")
    public ResponseEntity<?> registrar(@RequestBody SoftwareDTO dto) {
        ModelMapper m = new ModelMapper();
        Provider proveedor = pS.listId(dto.getIdProvider());

        Software f = m.map(dto, Software.class);
        f.setProvider(proveedor);

        Software w = sS.insert(f);
        SoftwareDTO responseDTO = m.map(w, SoftwareDTO.class);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseDTO);
    }

    @PutMapping("/actualiza")
    public ResponseEntity<String> actualizar(@RequestBody SoftwareDTO dto) {

        Optional<Software> existente = sS.listId(dto.getIdSoftware());

        if (existente.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Software no encontrado");
        }

        Provider proveedor = pS.listId(dto.getIdProvider());

        Software sof = existente.get();

       sof.setNameSoftware(dto.getNameSoftware());
       sof.setLicenseSoftware(dto.getLicenseSoftware());
       sof.setTypeSoftware(dto.getTypeSoftware());
        sof.setLicenseSoftware(dto.getLicenseSoftware());
       sof.setPurchaseDateSoftware(dto.getPurchaseDateSoftware());
        sof.setStatusSoftware(dto.isStatusSoftware());
        sof.setProvider(proveedor);

        sS.edit(sof);

        return ResponseEntity.ok("Software actualizado correctamente");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        Optional<Software> software = sS.listId(id);

        if (software.isPresent()) {
            sS.delete(id);
            return ResponseEntity.ok("Software eliminado correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Software no encontrada");
        }
    }
}
