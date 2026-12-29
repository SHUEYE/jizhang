package f8;

import c4.b;
import com.thegrizzlylabs.sardineandroid.model.Response;
import java.io.IOException;
import java.net.URI;
import java.util.logging.Logger;
import o1.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final Logger c = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URI f6280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f6281b;

    public a(Response response) throws java.net.URISyntaxException {
        this.f6280a = new URI(response.getHref());
        String status = response.getStatus();
        if (status != null && !status.isEmpty()) {
            try {
                h.z(response.getStatus());
            } catch (IOException unused) {
                c.warning("Failed to parse status line: ".concat(status));
            }
        }
        this.f6281b = new b(this, response);
    }

    public final String a() {
        String path = this.f6280a.getPath();
        try {
            if (path.endsWith("/")) {
                path = path.substring(0, path.length() - 1);
            }
            return path.substring(path.lastIndexOf(47) + 1);
        } catch (StringIndexOutOfBoundsException unused) {
            c.warning("Failed to parse name from path " + path);
            return null;
        }
    }

    public final String toString() {
        return this.f6280a.getPath();
    }
}
