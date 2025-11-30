package thinmatrix.toolbox.math3d;

import thinmatrix.toolbox.readWrite.Exportable;
import thinmatrix.toolbox.readWrite.Reader;
import thinmatrix.toolbox.readWrite.Serializer;
import thinmatrix.toolbox.readWrite.Writer;

public class Coords implements Exportable{
	
	public final int x, z;
	
	public Coords(int x, int z) {
		this.x = x;
		this.z = z;
	}

	public boolean isEqualTo(int x, int z) {
		return this.x == x && this.z == z;
	}
	
	//***********SERIALIZING**************

	@Override
	public Serializer getSerializer() {
		return new CoordsSerializer(this);
	}
	
	public static class CoordsSerializer implements Serializer{

		private final Coords coords;
		
		private CoordsSerializer(Coords coords) {
			this.coords = coords;
		}
		
		@Override
		public void export(Writer writer) throws Exception {
			writer.writeInt(coords.x);
			writer.writeInt(coords.z);
		}
		
		public static Coords load(Reader reader) throws Exception{
			int x = reader.readInt();
			int z = reader.readInt();
			return new Coords(x, z);
		}
		
		
	}

}
