package o9;

import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CompressionMethod f8011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CompressionLevel f8012b;
    public boolean c;
    public EncryptionMethod d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AesKeyStrength f8014f;
    public AesVersion g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f8017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8018k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f8019l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f8020m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8021n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8022o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object f8023p;

    public l() {
        this.f8011a = CompressionMethod.DEFLATE;
        this.f8012b = CompressionLevel.NORMAL;
        this.c = false;
        this.d = EncryptionMethod.NONE;
        this.f8013e = true;
        this.f8014f = AesKeyStrength.KEY_STRENGTH_256;
        this.g = AesVersion.TWO;
        this.f8015h = true;
        this.f8019l = 0L;
        this.f8020m = -1L;
        this.f8021n = true;
        this.f8022o = true;
        this.f8023p = null;
    }

    public l(l lVar) {
        this.f8011a = CompressionMethod.DEFLATE;
        this.f8012b = CompressionLevel.NORMAL;
        this.c = false;
        this.d = EncryptionMethod.NONE;
        this.f8013e = true;
        this.f8014f = AesKeyStrength.KEY_STRENGTH_256;
        this.g = AesVersion.TWO;
        this.f8015h = true;
        this.f8019l = 0L;
        this.f8020m = -1L;
        this.f8021n = true;
        this.f8022o = true;
        this.f8023p = null;
        this.f8011a = lVar.f8011a;
        this.f8012b = lVar.f8012b;
        this.c = lVar.c;
        this.d = lVar.d;
        this.f8013e = lVar.f8013e;
        this.f8014f = lVar.f8014f;
        this.g = lVar.g;
        this.f8015h = lVar.f8015h;
        this.f8016i = lVar.f8016i;
        this.f8017j = lVar.f8017j;
        this.f8018k = lVar.f8018k;
        this.f8019l = lVar.f8019l;
        this.f8020m = lVar.f8020m;
        this.f8021n = lVar.f8021n;
        this.f8022o = lVar.f8022o;
        this.f8023p = lVar.f8023p;
    }
}
