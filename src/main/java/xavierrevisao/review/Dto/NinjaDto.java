package xavierrevisao.review.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import xavierrevisao.review.Model.MissoesModel;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NinjaDto {

    private Long id;
    private String name;
    private String email;
    private int idade;
    private String rank;
    private MissoesModel missoes;

}
