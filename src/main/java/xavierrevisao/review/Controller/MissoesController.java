package xavierrevisao.review.Controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/missoes")
public class MissoesController {

    @GetMapping ("/boas-vindas-missoes")
    public String missoes(){
        return "Bem vindo as missoes";
    }

    //add missao(CREATE)
    @PostMapping("/create")
    public String createMissao(){
        return "Missao criada";
    }
    //search missao by id(READ)
    @GetMapping ("/mostrarId")
    public String searchById(){
        return "Missao por id";
    }
    //show missao(READ)
    @GetMapping ("/mostrar")
    public String showMissao(){
        return "Todas as missoes";
    }
    //alter missao(UPDATE)
    @PutMapping("/alterar")
    public String alterarMissao(){
        return "Missao alterada";
    }
    //delete missao(DELETE)
    @DeleteMapping("/delete")
    public String deleteMissaoById(){
        return "missao deletada";
    }
}
