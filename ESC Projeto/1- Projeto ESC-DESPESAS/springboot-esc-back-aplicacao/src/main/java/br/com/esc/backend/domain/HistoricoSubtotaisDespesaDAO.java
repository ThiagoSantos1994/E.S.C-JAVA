package br.com.esc.backend.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HistoricoSubtotaisDespesaDAO {
    private Integer mes;
    private Integer ano;
    private BigDecimal valorTotalDespesa;
}

