package com.baidu.xclient.gdid.jni;

import com.baidu.xclient.gdid.j.f;
import com.oplus.backup.sdk.common.utils.Constants;

/* loaded from: classes5.dex */
public class Native {

    /* renamed from: a  reason: collision with root package name */
    public static String f1245a = "";

    static {
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th) {
            f1245a = f.b(th).replaceAll("\t", Constants.DataMigration.SPLIT_TAG).replaceAll("\n", Constants.DataMigration.SPLIT_TAG);
            throw th;
        }
    }

    public String a() {
        return f1245a;
    }

    public native byte[] ac(byte[] bArr, byte[] bArr2);

    public native byte[] acn(byte[] bArr, byte[] bArr2);

    public native byte[] dc(byte[] bArr, byte[] bArr2);

    public native byte[] dcn(byte[] bArr, byte[] bArr2);

    public native Object jnictl(int i, Object obj, Object obj2, Object obj3);
}
