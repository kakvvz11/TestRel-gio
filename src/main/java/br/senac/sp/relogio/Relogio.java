package br.senac.sp.relogio;

public class Relogio {

    private Numero horas;
    private Numero minutos;
    private Numero segundos;
    private boolean regressivo;
    private boolean pausado;

    public Relogio(int horas, int minutos, int segundos) {
        this.horas = new Numero(horas, 0, 23);
        this.minutos = new Numero(minutos, 0, 59);
        this.segundos = new Numero(segundos, 0, 59);
    }

    public void pausar() {
        pausado = true;
    }

    public void continuar() {
        pausado = false;
    }

    public void reverter() {
        regressivo = !regressivo;
    }

    public void setTempo(int horas, int minutos, int segundos) {
        this.horas.setValor(horas);
        this.minutos.setValor(minutos);
        this.segundos.setValor(segundos);
    }

    public String getTempo() {
        return String.format("%s:%s:%s", horas.formatar(), minutos.formatar(), segundos.formatar());
    }

    public void tic() {
        if (pausado) return;

        if (regressivo) {
            ticRegressivo();
        } else {
            ticProgressivo();
        }
    }

    private void ticProgressivo() {
        segundos.incrementar();
        if (segundos.getValor() == 0) {
            minutos.incrementar();
            if (minutos.getValor() == 0) {
                horas.incrementar();
            }
        }
    }

    private void ticRegressivo() {
        segundos.decrementar();
        if (segundos.getValor() == 59) {
            minutos.decrementar();
            if (minutos.getValor() == 59) {
                horas.decrementar();
            }
        }
        pausado = horas.getValor() == 0 && minutos.getValor() == 0 && segundos.getValor() == 0;
    }
}
    
