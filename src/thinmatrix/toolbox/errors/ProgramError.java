package thinmatrix.toolbox.errors;

public class ProgramError extends RuntimeException{
	
	private static final long serialVersionUID = -442199237466286544L;
	
	private String errorMessage = "An error has occurred";
	
	public ProgramError() {	
	}
	
	public ProgramError(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	public ProgramError(Throwable exception) {
		super(exception);
	}

	@Override
	public String getMessage() {
		return errorMessage;
	}
	
}
