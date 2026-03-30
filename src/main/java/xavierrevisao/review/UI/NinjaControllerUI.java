package xavierrevisao.review.UI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import xavierrevisao.review.Dto.NinjaDto;
import xavierrevisao.review.Service.NinjaService;

import java.util.List;

@Controller
@RequestMapping("/ninja/ui")
public class NinjaControllerUI {

    private final NinjaService ninjaService;

    public NinjaControllerUI(NinjaService ninjaService) {
        this.ninjaService = ninjaService;
    }

    @GetMapping("/mostrar")
    public String showNinjas(Model model){
        List<NinjaDto> ninjas = ninjaService.listarNinjas();
        model.addAttribute("ninjas", ninjas);
        return "index"; // tem que retornar o nome da pagina que renderiza
    }

    @GetMapping("/delete/{id}")
    public String deleteNinjaById(@PathVariable Long id){
        ninjaService.deletar(id);
        return "redirect:/ninja/ui/mostrar";
    }

    @GetMapping ("/mostrarId/{id}")
    public String searchById(@PathVariable Long id, Model model){
        NinjaDto ninja = ninjaService.listarPorId(id);
        if (ninja != null){
            model.addAttribute("ninjas", ninja);
            return "detalhesnininja";
        }else{
            model.addAttribute("mensagem","Ninja nao encontrado");
            return "index";
        }
    }

    @GetMapping ("/create")
    public String mostrarFormulario(Model model){
        model.addAttribute("ninja", new NinjaDto());
        return "adicionarninja";
    }

    @PostMapping ("/salvar")
    public String salvarNinja(@ModelAttribute NinjaDto ninja, RedirectAttributes redirectAttributes){
        ninjaService.criarNinja(ninja);
        redirectAttributes.addFlashAttribute("mensagem", "Ninja cadastrado");
        return "redirect:/ninja/ui/mostrar";
    }


}
