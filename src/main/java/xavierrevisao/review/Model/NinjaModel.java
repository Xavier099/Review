package xavierrevisao.review.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@Table(name = "ninjas")
@AllArgsConstructor
@NoArgsConstructor
@ToString (exclude = "missoes")
public class NinjaModel {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "name")
    private String name;

    @Column (name = "email", unique = true)
    private String email;

    @Column (name = "age")
    private int idade;

    @Column (name = "rank")
    private String rank;

    @ManyToOne
    @JoinColumn (name = "missoes_id") //foreing key
    private MissoesModel missoes;


}
