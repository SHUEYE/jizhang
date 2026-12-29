package o9;

import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ZipHeaderBase {
    public int c;
    public AesVersion d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AesKeyStrength f7968f;
    public CompressionMethod g;

    public a() {
        super(4);
        this.f799b = HeaderSignature.AES_EXTRA_DATA_RECORD;
        this.c = 7;
        this.d = AesVersion.TWO;
        this.f7967e = "AE";
        this.f7968f = AesKeyStrength.KEY_STRENGTH_256;
        this.g = CompressionMethod.DEFLATE;
    }
}
