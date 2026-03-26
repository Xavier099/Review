package xavierrevisao.review.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xavierrevisao.review.Dto.NinjaDto;
import xavierrevisao.review.Model.NinjaModel;
import xavierrevisao.review.Service.NinjaService;

import java.util.List;

@RestController
@RequestMapping("/ninjas")
public class UserController {

    private final NinjaService ninjaService;

    public UserController(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }
    //add ninja(CREATE)
    @PostMapping ("/create")
    public ResponseEntity<String> createNinja(@RequestBody NinjaDto ninjaDto){
        NinjaDto ninja = ninjaService.criarNinja(ninjaDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Ninja criado com sucesso. Nome: " + ninja.getName());
    }
    //search ninja by id(READ)
    @GetMapping ("/mostrarId/{id}")
    public ResponseEntity<String> searchById(@PathVariable Long id){
       NinjaDto ninja = ninjaService.listarPorId(id);
       if (ninja != null){
           return ResponseEntity.ok("Ninja com id: " + id + " encontrado");
       }else{
           return ResponseEntity
                   .status(HttpStatus.NOT_FOUND)
                   .body("Ninja com id: " + id + " nao encontrado");
       }
    }
    //show ninja(READ)
    @GetMapping ("/mostrar")
    public ResponseEntity<List<NinjaDto>> showNinjas(){
        List<NinjaDto> ninja = ninjaService.listarNinjas();
        return ResponseEntity.ok(ninja);
    }
    //alter ninja(UPDATE)
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> modificar(@PathVariable Long id, @RequestBody NinjaDto ninjaDto){
        NinjaDto ninja = ninjaService.modificar(id,ninjaDto);
        if(ninja != null){
            return ResponseEntity.ok("Ninja alterado sucesso\n" + ninja);
        }else{
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Ninja com id: " + id + " nao encontrado");
        }
    }
    //delete ninja(DELETE)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteNinjaById(@PathVariable Long id){
        if (ninjaService.listarPorId(id) != null){
            ninjaService.deletar(id);
            return ResponseEntity.ok("Ninja deletado com sucesso. Id: " + id);
        }else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Ninja com id: " + id + " não encontrado");
        }
    }
}
