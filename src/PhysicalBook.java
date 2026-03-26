public class PhysicalBook extends AbstractBook{
    public PhysicalBook(String title){
        super(title);
    }


    @Override
    public String getBookType() {
        return "Physical Book";
    }
}
