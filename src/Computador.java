/**
 * Modelo que representa as configurações de um computador
 * e processa regras de upgrade de memória RAM.
 */
public class Computador {
    private String processador;
    private int memoriaRam;
    private double precoTotal;

    public Computador() {
    }

    public Computador(String processador, int memoriaRam, double precoTotal) {
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.precoTotal = precoTotal;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public double getPrecoTotal() {
        return precoTotal;
    }

    public void setPrecoTotal(double precoTotal) {
        this.precoTotal = precoTotal;
    }

    /**
     * Valida se a quantidade de RAM é uma potência de 2 válida a partir de 4 GB.
     */
    public boolean isRamValida(int quantidadeRam) {
        int limite = 4;
        while (limite < quantidadeRam) {
            limite *= 2;
        }
        return limite == quantidadeRam;
    }

    /**
     * Aplica o upgrade de memória e atualiza o preço total com base nos blocos de 4 GB adicionados.
     */
    public boolean aplicarUpgradeRam(int novaRam) {
        if (isRamValida(novaRam) && novaRam > this.memoriaRam) {
            int diferencaRam = novaRam - this.memoriaRam;
            int blocosAdicionais = diferencaRam / 4;
            double custoAdicional = blocosAdicionais * 150.00;

            this.memoriaRam = novaRam;
            this.precoTotal += custoAdicional;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("[Processador: %s | Memória RAM: %d GB | Preço Total: R$ %.2f]",
                processador != null ? processador : "Não informado",
                memoriaRam,
                precoTotal);
    }
}