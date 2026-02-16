package aplicacion.repository.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Evento {
    private String ubicacion;
    private Estado estado;
    private String timestamp;

    @Override
    public String toString() {
        return String.format("Evento [ubicacion=%s, estado=%s, timestamp=%s]",
                ubicacion, estado, timestamp);
    }
}

