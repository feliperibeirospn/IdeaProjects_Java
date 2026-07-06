public class Conta {
    private double Balance;
    private double limiteChequeEspecial;

    public Conta(double balance){
        this.Balance = balance;
    }

    public void setLimite(double limite) {
        if(this.Balance>500){
            this.limiteChequeEspecial = this.Balance * 50 / 100;

        }else
         this.limiteChequeEspecial = this.Balance * 10 / 100;

    }



    public double consultarSaldo(){
        setLimite(this.Balance);
        return this.Balance;
    }

    public String consultarCheque(){
        if(this.Balance <0){
            return "A conta está usando cheque especial "+limiteChequeEspecial;
        }
        return "A conta não está No cheque especial "+limiteChequeEspecial;
    }

    public double deposito(double dep) {
        if (this.Balance < 0) {
            // Se o depósito é maior ou igual à dívida (Ex: deve 50, depositou 100)
            if (dep >= Math.abs(this.Balance)) {
                double resto = dep + this.Balance; // Ex: 100 + (-50) = 50
                this.limiteChequeEspecial += Math.abs(this.Balance); // Repõe o limite usado
                this.Balance = resto; // Saldo agora é o que sobrou
            } else {
                // Se o depósito não quita a dívida toda
                this.Balance += dep;
                this.limiteChequeEspecial += dep; // Repõe parte do limite
            }
        } else {
            // Saldo positivo, apenas soma
            this.Balance += dep;
        }
        return this.Balance;
    }


    public double sacar(double saque) {
        // 1. Verifica se o saque ultrapassa o saldo + cheque especial
        if (saque > (this.Balance + this.limiteChequeEspecial)) {
            System.out.println("Não é possível sacar esse valor acima do limite!");
            return this.Balance + this.limiteChequeEspecial; // Retorna o saldo atual sem alteração
        }

        // 2. Se chegou aqui, o saque é permitido.
        this.Balance -= saque;
        System.out.println("Saque realizado com sucesso!");
        return this.Balance;
    }

    public double getLimiteChequeEspecial() {

        return limiteChequeEspecial;
    }

}
