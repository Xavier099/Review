package xavierrevisao.review.Service;

import org.springframework.stereotype.Service;
import xavierrevisao.review.Dto.Mapper.NinjaMapper;
import xavierrevisao.review.Dto.NinjaDto;
import xavierrevisao.review.Model.NinjaModel;
import xavierrevisao.review.Repository.NinjaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class NinjaService {

    private final NinjaRepository ninjaRepository;
    private final NinjaMapper ninjaMapper;

    public NinjaService(NinjaRepository ninjaRepository, NinjaMapper ninjaMapper) {
        this.ninjaRepository = ninjaRepository;
        this.ninjaMapper = ninjaMapper;
    }

    //listar
    public List<NinjaDto> listarNinjas(){
        List<NinjaModel> ninja = ninjaRepository.findAll();
        return ninja.stream()
                .map(ninjaMapper::map)
                .collect(Collectors.toList());
    }

    //buscar por Id
    public NinjaDto listarPorId(Long id){
        Optional<NinjaModel> ninja = ninjaRepository.findById(id);
        return ninja.map(ninjaMapper::map).orElse(null);
    }

    //criar
    public NinjaDto criarNinja(NinjaDto ninja){
        NinjaModel ninjaModel = ninjaMapper.map(ninja);
        ninjaModel = ninjaRepository.save(ninjaModel);
        return ninjaMapper.map(ninjaModel);
    }

    //modificar
    public NinjaDto modificar(Long id, NinjaDto ninjaDto){
        Optional<NinjaModel> ninjaQuiExiste = ninjaRepository.findById(id);
        if (ninjaQuiExiste.isPresent()){
            NinjaModel ninjaModel = ninjaMapper.map(ninjaDto);
            ninjaModel.setId(id);
            NinjaModel salvo = ninjaRepository.save(ninjaModel);
            return ninjaMapper.map(salvo);
        }
        return null;
    }

    //deletar
    public void deletar(Long id){
        ninjaRepository.deleteById(id);
    }
}
