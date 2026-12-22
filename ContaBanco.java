public class ContaBanco {
    public int numConta;
    protected String tipo;
    private String dono;
    private float saldo;
    private boolean status;

    public void estadoAtual(){
        System.out.println("Conta: " + this.getNumConta());
        System.out.println("Tipo: " + this.getTipo());
        System.out.println("Dono: " + this.getDono());
        System.out.println("Saldo: " + this.getSaldo());
        System.out.println("status: " + this.getStatus());

    }

    public void abrirConta(String t) {
        this.setTipo(t);
        this.setStatus(true);
        if (this.getTipo() == "CC"){
            this.setSaldo(getSaldo() + 50);
            System.out.println("Sua conta é corrente!");
        }else if (this.getTipo() == "CP"){
            this.setSaldo(getSaldo() + 150);
            System.out.println("Sua conta é poupança!");
        }else {
            System.out.println("Tipo de conta invalido!");
        }
        System.out.println("Conta aberta com sucesso!");
    }

    public void fecharConta() {
        if (getSaldo() > 0){
            System.out.println("Você precisa sacar o dinheiro pertencente em sua conta!");
        } else if (getSaldo() < 0) {
            System.out.println("Seu saldo está em debito! Pague o valor que você deve!");
        }else {
            this.setStatus(false);
            System.out.println("Conta fechada com sucesso!");
        }
    }

    public void depositar(float v) {
        if (getStatus() == true){
         this.setSaldo(this.getSaldo() + v);
         System.out.println("Deposito realizado com sucesso");
        }else {
            System.out.println("Impossivel depositar essa quantia!");
        }
    }

    public void sacar(float v) {
        if (getStatus() == true){
            if (getSaldo() >= v){
                this.setSaldo(this.getSaldo() - v);
                System.out.println("Valor sacado com sucesso!");
            }else {
                System.out.println("O valor no saldo é insuficiente!");
            }
        }else {
            System.out.println("Impossivel sacar de uma conta fechada!");
        }
    }

    public void pagarMensal() {
        int v;
        if (getStatus() == true){
            if (getTipo() == "CC"){
                setSaldo(getSaldo() - 12);
            } else if (getTipo() == "CP") {
                setSaldo(getSaldo() - 20);
            }
        }else{
            System.out.println("Impossivel pagar com uma conta fechada!");
        }
    }

    public void ContaBanco(){
        this.setSaldo(0);
        this.setStatus(false);
    }

    public void setNumConta(int NC){
        this.numConta = NC;
    }

    public int getNumConta(){
        return this.numConta;
    }

    public void setTipo(String t){
        this.tipo = t;
    }

    public String getTipo(){
        return this.tipo;
    }

    public void setDono(String d){
        this.dono = d;
    }

    public String getDono(){
        return this.dono;
    }

    public void setSaldo(float s){
        this.saldo = s;
    }

    public float getSaldo(){
        return this.saldo;
    }

    public void setStatus(boolean sS){
        this.status = sS;
    }

    public boolean getStatus(){
        return this.status;
    }

}

