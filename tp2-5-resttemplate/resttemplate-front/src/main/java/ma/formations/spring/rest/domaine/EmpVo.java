package ma.formations.spring.rest.domaine;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

// Same fields as the back-end's EmpVo: Jackson fills it from the JSON the back-end sends
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmpVo implements Serializable {
    private Long id;
    private String firstName;
    private Double salaire;
    private String fonction;
    private Date dateAnniversaire;
}
