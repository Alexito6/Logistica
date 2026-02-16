package aplicacion.repository.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "logistica")
public class Envio {

    @Id
    private String ID;
    private String codigoSeguimiento;
    private String destinatario;
    private double peso;

}
