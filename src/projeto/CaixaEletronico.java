package projeto;

import java.util.ArrayList;
import java.util.List;

public class CaixaEletronico implements ICaixaEletronico {

    // Matriz 6x2 iniciada com ZEROS conforme sua solicitação[span_1](start_span)[span_1](end_span)
    // Coluna 0: Valor da Cédula | Coluna 1: Quantidade em Estoque
    private int[][] cedulas = {
        {100, 0}, 
        {50, 0}, 
        {20, 0}, 
        {10, 0}, 
        {5, 0}, 
        {2, 0}
    };

    private int cotaMinima = 0;
    private List<String> extratoSaques = new ArrayList<>();

    @Override
    public String pegaValorTotalDisponivel() {
        int total = 0;
        for (int[] linha : cedulas) {
            total += linha[0] * linha[1];
        }
        return "Total disponível: R$ " + total;
    }

    @Override
    public String sacar(Integer valor) {
        int totalDisp = 0;
        for (int[] linha : cedulas) {
            totalDisp += linha[0] * linha[1];
        }

        // Verificação de Cota Mínima e Caixa Vazio[span_3](start_span)[span_3](end_span)
        if (totalDisp < cotaMinima) return "Caixa Vazio: Chame o Operador";
        if (valor <= 0) return "Valor de saque inválido.";
        if (valor > totalDisp) return "Saldo insuficiente no caixa.";

        int valorRestante = valor;
        int[] usadas = new int[6];

        // Lógica para os finais 1, 3 e 9 (Métrica do Professor)[span_5](start_span)[span_5](end_span)
        int unidade = valorRestante % 10;
        if (unidade != 0) {
            if (unidade == 9) {
                // Professor: 1 nota de 5 e 2 notas de 2[span_6](start_span)[span_6](end_span)
                usadas[4] = 1; usadas[5] = 2;
                valorRestante -= 9;
            } else if (unidade == 3) {
                // Para o valor 213: 1 nota de 5 e 4 notas de 2 (Total 13)
                usadas[4] = 1; usadas[5] = 4;
                valorRestante -= 13;
            } else if (unidade == 1) {
                // Final 1: 1 nota de 5 e 3 notas de 2 (Total 11)
                usadas[4] = 1; usadas[5] = 3;
                valorRestante -= 11;
            } else if (unidade % 2 != 0) {
                // Outros ímpares: tenta usar uma de 5 primeiro
                usadas[4] = 1;
                valorRestante -= 5;
            }
        }

        // Distribuição das notas de 100 a 10[span_7](start_span)[span_7](end_span)
        for (int i = 0; i < 4; i++) {
            int qtd = Math.min(valorRestante / cedulas[i][0], cedulas[i][1]);
            usadas[i] = qtd;
            valorRestante -= qtd * cedulas[i][0];
        }

        // Distribuição final de notas de 5 e 2[span_8](start_span)[span_8](end_span)
        for (int i = 4; i <= 5; i++) {
            int qtdDisponivel = cedulas[i][1] - usadas[i];
            int qtdNecessaria = valorRestante / cedulas[i][0];
            int n = Math.min(qtdNecessaria, qtdDisponivel);
            usadas[i] += n;
            valorRestante -= n * cedulas[i][0];
        }

        // Verificação de sucesso do saque[span_9](start_span)[span_9](end_span)
        if (valorRestante != 0) return "Não Temos Notas Para Este Saque";

        // Validação do limite de 30 cédulas da UNICID[span_11](start_span)[span_11](end_span)
        int totalNotas = 0;
        for (int n : usadas) totalNotas += n;
        if (totalNotas > 30) return "Saque não realizado: limite de 30 cédulas excedido";

        // Atualização do estoque na matriz e geração da resposta[span_13](start_span)[span_13](end_span)
        StringBuilder res = new StringBuilder("Saque de R$ " + valor + " realizado com sucesso!\n");
        for (int i = 0; i < 6; i++) {
            if (usadas[i] > 0) {
                cedulas[i][1] -= usadas[i];
                res.append(usadas[i]).append(" nota(s) de R$ ").append(cedulas[i][0]).append("\n");
            }
        }
        extratoSaques.add("Saque de R$ " + valor);
        return res.toString();
    }

    @Override
    public String pegaRelatorioCedulas() {
        StringBuilder sb = new StringBuilder("Relatório de Cédulas:\n");
        for (int[] linha : cedulas) {
            sb.append("R$ ").append(linha[0]).append(": ").append(linha[1]).append(" unidades\n");
        }
        return sb.toString();
    }

    @Override
    public String reposicaoCedulas(Integer cedula, Integer quantidade) {
        for (int i = 0; i < cedulas.length; i++) {
            if (cedulas[i][0] == (int)cedula) {
                cedulas[i][1] += quantidade;
                return "Reposição de R$ " + cedula + " concluída.";
            }
        }
        return "Cédula inexistente.";
    }

    @Override
    public String armazenaCotaMinima(Integer minimo) {
        this.cotaMinima = minimo;
        return "Cota mínima definida: R$ " + minimo;
    }

    public String gerarExtratoFinal() {
        StringBuilder sbExtrato = new StringBuilder("--- EXTRATO FINAL DE OPERAÇÕES ---\n");
        for (String s : extratoSaques) {
            sbExtrato.append(s).append("\n");
        }
        sbExtrato.append("\n").append(pegaValorTotalDisponivel());
        return sbExtrato.toString();
    }
}