package t1;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
public final class c implements Closeable {
    public static c q(File f, long maxSize) throws IOException { return new c(); }
    public void close() throws IOException {}
}
