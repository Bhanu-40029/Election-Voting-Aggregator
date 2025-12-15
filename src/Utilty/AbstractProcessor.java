package Utilty;
import java.util.List;
import Exceptions.DuplicateBoothEntryException;
public abstract class AbstractProcessor {
	 protected Validator validator;

	    public AbstractProcessor(Validator validator) {
	        this.validator = validator;
	    }

	    public abstract List<BoothResult> loadData(String filePath) throws Exception;

	    public abstract List<ConstituencySummary> aggregate(List<BoothResult> booths);
	    public abstract void display(List<ConstituencySummary> list);
}
