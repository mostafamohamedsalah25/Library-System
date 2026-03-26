public class HistoricalBook extends AbstractBook{
    public HistoricalBook(String title){
        super(title);
    }


    @Override
    public String getBookType() {
        return "Historical Book";
    }
}
