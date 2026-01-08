package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;

/* compiled from: OkhttpResponse.java */
/* loaded from: classes9.dex */
public final class uvd {

    /* renamed from: a  reason: collision with root package name */
    public final Object f10994a;

    public uvd(Response response) {
        this.f10994a = response;
    }

    /* JADX INFO: finally extract failed */
    public final pyi a(vvd vvd) {
        pyi pyi;
        Object obj;
        kg8.e("OkhttpResponse", "dealResult, connect network", null);
        Object obj2 = this.f10994a;
        if (obj2 == null) {
            pyi d = pyi.d(3, "");
            kg8.o("OkhttpResponse", "mResponse is null.", null);
            return d;
        }
        try {
            boolean z = false;
            if (((Response) obj2).isSuccessful()) {
                pyi = pyi.d(0, ((Response) obj2).message());
                if (vvd != null) {
                    obj = vvd.a((Response) obj2);
                } else {
                    obj = null;
                }
                if (obj == null) {
                    pyi.e();
                }
                pyi.f(obj);
            } else {
                String message = ((Response) obj2).message();
                ResponseBody body = ((Response) obj2).body();
                if (body != null && body.contentLength() > 0) {
                    message = body.string();
                }
                if (TextUtils.isEmpty(message)) {
                    message = ((Response) obj2).message();
                }
                pyi = pyi.d(((Response) obj2).code(), message);
            }
            Util.closeQuietly((Closeable) obj2);
            if (bi8.f2380a) {
                z = ((Boolean) ci8.K2.getValue()).booleanValue();
            }
            if (z) {
                kg8.e("OkhttpResponse", "request:" + ((Response) obj2).request().url().fragment() + ",\nresponseBean.code:" + pyi.a() + ",\n msg :" + pyi.b(), null);
            }
            return pyi;
        } catch (Throwable th) {
            Util.closeQuietly((Closeable) obj2);
            throw th;
        }
    }

    public final Object b(int i) {
        return ((Function1) this.f10994a).invoke(Integer.valueOf(i));
    }

    public uvd(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "onRead");
        this.f10994a = function1;
    }
}
