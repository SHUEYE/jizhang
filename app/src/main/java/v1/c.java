package v1;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface c {
    ImageHeaderParser.ImageType a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, Object gVar);

    int c(ByteBuffer byteBuffer, Object gVar);

    ImageHeaderParser.ImageType d(InputStream inputStream);
}
