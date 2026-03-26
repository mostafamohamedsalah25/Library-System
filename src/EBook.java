public class EBook extends AbstractBook{
    public EBook(String title){
        super(title);
    }


    @Override
    public String getBookType() {
        return "EBook Book";
    }
}
