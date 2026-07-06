public class Book {
    public int id;
    public String title;
    public String author;
    public int totalCopies;
    public int availableCopies;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public borrowBook(){
        if(this.availableCopies > 0){
            this.availableCopies -= 1;
            return true;
        } else return false;
    }

   public returnBook(int aumentaAvaliable){
        if(this.totalCopies > aumentaAvaliable){
            this.availableCopies += aumentaAvaliable;
        }else return false;
   }
}



