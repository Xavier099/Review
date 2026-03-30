package xavierrevisao.review.Dto.Mapper;

import org.springframework.stereotype.Component;
import xavierrevisao.review.Dto.MissoesDto;
import xavierrevisao.review.Model.MissoesModel;

@Component
public class MissoesMapper {

    public MissoesModel map(MissoesDto missoesDto){
        MissoesModel missoesModel = new MissoesModel();
        missoesModel.setId(missoesDto.getId());
        missoesModel.setNomeMissao(missoesDto.getNomeMissao());
        missoesModel.setDescricao(missoesDto.getDescricao());
        missoesModel.setDificulty(missoesDto.getDificulty());
        missoesModel.setNinja(missoesDto.getNinja());
        return missoesModel;
    }

    public MissoesDto map(MissoesModel missoesModel){
        MissoesDto missoesDto = new MissoesDto();
        missoesDto.setId(missoesModel.getId());
        missoesDto.setNomeMissao(missoesModel.getNomeMissao());
        missoesDto.setDescricao(missoesModel.getDescricao());
        missoesDto.setDificulty(missoesModel.getDificulty());
        missoesDto.setNinja(missoesModel.getNinja());
        return missoesDto;
    }

}
