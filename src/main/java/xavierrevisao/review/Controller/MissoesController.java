package xavierrevisao.review.Controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import xavierrevisao.review.Dto.MissoesDto;
import xavierrevisao.review.Service.MissoesService;

import java.util.List;

@RestController
@RequestMapping ("/missoes")
public class MissoesController {

    private final MissoesService missoesService;

    public MissoesController(MissoesService missoesService) {
        this.missoesService = missoesService;
    }

    //add missao(CREATE)
    @PostMapping("/create")
    public ResponseEntity<String> createMissao(@RequestBody MissoesDto missoesDto){
        MissoesDto missoes = missoesService.criarMissao(missoesDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Missao criada com sucesso" + missoes);
    }
    //search missao by id(READ)
    @GetMapping ("/mostrarId/{id}")
    public ResponseEntity<String> searchById(@PathVariable Long id){
        MissoesDto missoesId = missoesService.listarPorId(id);
        if (missoesId != null){
            return ResponseEntity.ok("Missao com id: " + id + " encontrado em nossos registros");
        }else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Missao com id: " + id + " nao encontrada em nossos registros");
        }
    }
    //show missao(READ)
    @GetMapping ("/mostrar")
    public ResponseEntity<List<MissoesDto>> showMissao(){
        List<MissoesDto> missoes = missoesService.listarMissoes();
        return ResponseEntity.ok(missoes);
    }
    //alter missao(UPDATE)
    @PutMapping("/alterar/{id}")
    public ResponseEntity<?> alterarMissao(@PathVariable Long id, @RequestBody MissoesDto missoesDto){
        MissoesDto missoes = missoesService.modificarMissao(missoesDto, id);
        if (missoes != null){
            return ResponseEntity.ok("Missao alterada com sucesso\n" + missoes);
        }else{
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Missao com id: " + id + " nao encontrado em nossos registros");
        }
    }
    //delete missao(DELETE)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMissaoById(@PathVariable Long id){
        if (missoesService.listarPorId(id) != null){
            missoesService.deletarMissao(id);
            return ResponseEntity.ok("Missao com id: " + id + " deletado com sucesso");
        }else{
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Missao com id: \" + id + \" nao encontrado em nossos registros");
        }
    }
}
