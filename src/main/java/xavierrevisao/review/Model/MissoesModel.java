package xavierrevisao.review.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@Table (name = "missoes")
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MissoesModel {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "name")
    private String nomeMissao;

    @Column (name = "description")
    private String descricao;

    @Column (name = "difficulty")
    private String dificulty;

    @OneToMany (mappedBy = "missoes")
    @JsonIgnore
    private List<NinjaModel> ninja;

}
