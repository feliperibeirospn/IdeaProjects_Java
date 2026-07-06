public class User {
    private int Accnumber;
    private String ACCname;

    private double Saldo;

    public User(int accnumber, String accname, double inicialDeposito) {
        this.Accnumber = accnumber;
        this.ACCname = accname;
        deposit(inicialDeposito);
        this.Saldo = inicialDeposito;           // Define o saldo inicial
    }

    public int getAccnumber() {
        return Accnumber;
    }

    public void setAccnumber(int accnumber) {
        Accnumber = accnumber;
    }

    public String getACCname() {
        return ACCname;
    }

    public void setACCname(String ACCname) {
        this.ACCname = ACCname;
    }

    public double getSaldo() {
        return Saldo;
    }

    public void deposit(double amount){
        Saldo +=amount;
    }

    public void withdraw(double amount ){
        Saldo -=amount + 5;
    }

    @Override
    public String toString() {
        return "Account number: " + this.Accnumber
                + ", Account holder: " + this.ACCname
                + ", Balance: $" + String.format("%.2f", this.Saldo);
    }


}
