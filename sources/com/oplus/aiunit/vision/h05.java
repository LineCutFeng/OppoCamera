package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* compiled from: CryptoengNative.java */
/* loaded from: classes7.dex */
public final class h05 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4873a;

    static {
        if (kbn.a()) {
            f4873a = "com.oplus.appplatform.CryptoengProvider";
        } else {
            f4873a = "com.heytap.appplatform.CryptoengProvider";
        }
    }

    @RequiresApi(api = 28)
    public static byte[] a(byte[] bArr) {
        int i = kbn.f6254a;
        Bundle bundle = new Bundle();
        String str = f4873a;
        bundle.putByteArray("PARAMS_KEY", bArr);
        Response a2 = xb7.c(new Request(str, null, bundle, null, null)).a();
        if (a2.isSuccessful()) {
            return a2.getBundle().getByteArray("result");
        }
        return null;
    }
}
