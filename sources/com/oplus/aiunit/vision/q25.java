package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* compiled from: DSLCoder.kt */
/* loaded from: classes11.dex */
public final class q25 {

    /* renamed from: a  reason: collision with root package name */
    public final JSONObject f8786a;

    public q25(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        this.f8786a = new JSONObject(new String(bArr, Charsets.UTF_8));
    }

    public final byte[] a() {
        String jSONObject = this.f8786a.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject.toString()");
        Charset charset = Charsets.UTF_8;
        if (jSONObject != null) {
            byte[] bytes = jSONObject.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "id");
        r25.a(this.f8786a, str, "visibility", 0);
    }
}
