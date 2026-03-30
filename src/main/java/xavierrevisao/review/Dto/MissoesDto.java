package xavierrevisao.review.Dto;

import lombok.*;
import xavierrevisao.review.Model.MissoesModel;
import xavierrevisao.review.Model.NinjaModel;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class MissoesDto {
    private Long id;
    private String nomeMissao;
    private String descricao;
    private String dificulty;
    private List<NinjaModel> ninja;
}
