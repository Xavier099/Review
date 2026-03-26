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
    public NinjaDto searchById(@PathVariable Long id){
       return ninjaService.listarPorId(id);
    }
    //show ninja(READ)
    @GetMapping ("/mostrar")
    public List<NinjaDto> showNinjas(){
        return ninjaService.listarNinjas();
    }
    //alter ninja(UPDATE)
    @PutMapping("/alterar/{id}")
    public NinjaDto modificar(@PathVariable Long id, @RequestBody NinjaDto ninjaDto){
        return ninjaService.modificar(id,ninjaDto);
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
