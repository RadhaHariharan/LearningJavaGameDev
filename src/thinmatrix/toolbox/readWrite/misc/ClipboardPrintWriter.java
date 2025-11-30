package thinmatrix.toolbox.readWrite.misc;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.io.OutputStream;
import java.io.PrintWriter;

public class ClipboardPrintWriter extends PrintWriter{
	
	private StringBuilder builder = new StringBuilder();

	public ClipboardPrintWriter(OutputStream out) {
		super(out);
	}

	@Override
	public void print(char c) {
		builder.append(c);
		super.print(c);
	}

	@Override
	public void print(float f) {
		builder.append(f);
		super.print(f);
	}

	@Override
	public void print(int i) {
		builder.append(i);
		super.print(i);
	}

	@Override
	public void print(long l) {
		builder.append(l);
		super.print(l);
	}

	@Override
	public void print(String s) {
		builder.append(s);
		super.print(s);
	}

	@Override
	public void println() {
		builder.append('\n');
		super.println();
	}

	@Override
	public void flush(){
		super.flush();
		builder = new StringBuilder();
	}
	
	public void copyToClipBoard() {
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(builder.toString()), null);
	}

}
