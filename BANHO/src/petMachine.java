public class petMachine {

    private boolean clean;

    private  int water;

    private int shampoo;

    private pet pet;

    public void takeAShower(){
        if(this.pet ==null){
            System.out.println("Coloque o pet na maquina para iniciar o banho");
            return;
        }
        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet"+pet.getName() + "Está limpo");
    }

    public void addWater(){
        if(water == 30){
            System.out.println("A capacidade de agua da maquina está no maximo");
            return;
        }

        water += 2;
    }

    public void addShampoo(){
        if(shampoo == 10){
            System.out.println("A capacidade de shampoo da maquina está no maximo");
            return;
        }

        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet(){
        return pet != null;
    }

    public void setPet(pet pet) {
        if(this.clean){
            System.out.println("A máquina está suja, para colocar pet é necessario limpar");
            return;
        }

        if(hasPet()){
            System.out.println("o pet "+ this.pet.getName() + " está na máquina nesse momento!");
            return;
        }

        this.pet = pet;
    }

    public void removePet(){
        this.clean = this.pet.isClean();

        this.pet = null;

    }
}
