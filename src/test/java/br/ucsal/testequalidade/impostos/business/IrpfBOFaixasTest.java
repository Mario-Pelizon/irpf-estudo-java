package br.ucsal.testequalidade.impostos.business;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import br.ucsal.testequalidade.impostos.domain.Funcionario;
import br.ucsal.testequalidade.impostos.domain.FichaFinanceira;

class IrpfBOFaixasTest {
    private FichaFinanceira ficha(String salario, boolean doenca) {
        Funcionario funcionario = new Funcionario();
        funcionario.setIsPossuiDoencaGrave(doenca);
        FichaFinanceira ficha = new FichaFinanceira();
        ficha.setFuncionario(funcionario);
        ficha.setSalarioBruto(new BigDecimal(salario));
        return ficha;
    }

    // Characterization of the historical exercise, not validation of current law.
    @ParameterizedTest
    @CsvSource({"0,0.00", "1903.98,0.00", "1903.99,0.00", "2800,67.20",
        "2826.65,69.20", "3751.05,207.86", "4664.68,413.43", "5000,505.64"})
    void preservaComportamentoHistorico(String salario, String esperado) {
        assertEquals(new BigDecimal(esperado), IrpfBO.calcularIr(ficha(salario, false)));
    }

    @Test
    void documentaIsencaoSimplificadaDoExercicio() {
        assertEquals(new BigDecimal("0.00"), IrpfBO.calcularIr(ficha("5000", true)));
    }
}
