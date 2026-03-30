package xavierrevisao.review.Dto.Mapper;

import org.springframework.stereotype.Component;
import xavierrevisao.review.Dto.NinjaDto;
import xavierrevisao.review.Model.NinjaModel;

@Component
public class NinjaMapper {

    public NinjaModel map(NinjaDto ninjaDto){
        NinjaModel ninjaModel = new NinjaModel();
        ninjaModel.setId(ninjaDto.getId());
        ninjaModel.setName(ninjaDto.getName());
        ninjaModel.setEmail(ninjaDto.getEmail());
        ninjaModel.setIdade(ninjaDto.getIdade());
        ninjaModel.setRank(ninjaDto.getRank());
        ninjaModel.setMissoes(ninjaDto.getMissoes());
        return ninjaModel;
    }

    public NinjaDto map(NinjaModel ninjaModel){
        NinjaDto ninjaDto = new NinjaDto();
        ninjaDto.setId(ninjaModel.getId());
        ninjaDto.setName(ninjaModel.getName());
        ninjaDto.setEmail(ninjaModel.getEmail());
        ninjaDto.setIdade(ninjaModel.getIdade());
        ninjaDto.setRank(ninjaModel.getRank());
        ninjaDto.setMissoes(ninjaModel.getMissoes());
        return ninjaDto;
    }
}
