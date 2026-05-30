package javacheatsheet.patterns.template;

public sealed abstract class DocumentProcessor permits PDFProcessor {
	public final void processDocument() {
		loadDocument();
		interpretContent();
		saveInterpretation();
	}
	
	protected abstract void loadDocument();
	protected abstract void interpretContent();
	protected abstract void saveInterpretation();
	
	public static void main(String[] args) {
		DocumentProcessor proc = new PDFProcessor(); //use type casting, since you should program towards an abstraction (e.g. interface), not an implementation
		proc.processDocument();
		proc.interpretContent(); //you could theoretically call this method from the subclass out of order, but it wouldn't make sense, so use the algorithm
	}
}

final class PDFProcessor extends DocumentProcessor {

	@Override
	protected void loadDocument() {	System.out.println(1);}

	@Override
	protected void interpretContent() {System.out.println(2);	}

	@Override
	protected void saveInterpretation() {System.out.println(3);	}
	
}


