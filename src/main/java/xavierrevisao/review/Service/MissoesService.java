package xavierrevisao.review.Service;

import org.springframework.stereotype.Service;
import xavierrevisao.review.Dto.Mapper.MissoesMapper;
import xavierrevisao.review.Dto.MissoesDto;
import xavierrevisao.review.Model.MissoesModel;
import xavierrevisao.review.Repository.MissoesRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class MissoesService {

    private final MissoesRepository missoesRepository;
    private final MissoesMapper missoesMapper;

    public MissoesService(MissoesRepository missoesRepository, MissoesMapper missoesMapper) {
        this.missoesRepository = missoesRepository;
        this.missoesMapper = missoesMapper;
    }

    //criar
    public MissoesDto criarMissao(MissoesDto missoesDto){
        MissoesModel missoesModel = missoesMapper.map(missoesDto);
        missoesModel = missoesRepository.save(missoesModel);
        return missoesMapper.map(missoesModel);
    }

    //listar
    public List<MissoesDto> listarMissoes(){
        List<MissoesModel> missoes = missoesRepository.findAll();
        return missoes.stream()
                .map(missoesMapper::map)
                .collect(Collectors.toList());
    }

    public MissoesDto listarPorId(Long id){
        Optional<MissoesModel> missoes = missoesRepository.findById(id);
        return missoes.map(missoesMapper::map).orElse(null);
    }

    public MissoesDto modificarMissao(MissoesDto missoesDto, Long id){
        Optional<MissoesModel> missoes = missoesRepository.findById(id);
        if (missoes.isPresent()){
            MissoesModel missoesModel = missoesMapper.map(missoesDto);
            missoesModel.setId(id);
            MissoesModel missaoSalva = missoesRepository.save(missoesModel);
            return missoesMapper.map(missaoSalva);

        }
        return null;
    }

    public void deletarMissao(Long id){
        missoesRepository.deleteById(id);
    }
}
