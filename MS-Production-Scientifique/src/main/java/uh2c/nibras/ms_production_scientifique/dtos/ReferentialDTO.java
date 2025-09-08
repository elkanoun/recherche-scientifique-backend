package uh2c.nibras.ms_production_scientifique.dtos;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class ReferentialDTO {
	
	private Long id;
    private String code;
    private String label;
    private Map<String, String> extras;

}
