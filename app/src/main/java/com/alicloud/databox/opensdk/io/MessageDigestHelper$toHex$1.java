package com.alicloud.databox.opensdk.io;

import java.util.Arrays;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
final class MessageDigestHelper$toHex$1 extends Lambda implements b9.b {
    public static final MessageDigestHelper$toHex$1 INSTANCE = new MessageDigestHelper$toHex$1();

    public MessageDigestHelper$toHex$1() {
        super(1);
    }

    public final CharSequence invoke(byte b10) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).byteValue());
    }
}
