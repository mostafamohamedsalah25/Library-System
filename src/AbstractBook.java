public abstract class AbstractBook implements Borrowable{
    private String title;
    private boolean isAvailable;

    public AbstractBook(String title){
        this.title= title;
        this.isAvailable =true;
    }


    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public void setAvailable(boolean available) {
        this.isAvailable= available;
    }

    public abstract String getBookType();
}
