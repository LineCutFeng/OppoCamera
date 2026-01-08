package com.oplus.gallery.framework.abilities.download.networkrequest;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.v51;
import com.oplus.aiunit.vision.vvd;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.ydb;
import com.oplus.gallery.framework.abilities.download.networkrequest.request.FunctionVariableRequest$responseConvert$1;
import okhttp3.Response;

/* compiled from: OplusAesJsonResponseConvert.java */
/* loaded from: classes9.dex */
public final class b<T> extends vvd<uhe<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f14087a;
    public final TypeToken<T> b;

    /* compiled from: OplusAesJsonResponseConvert.java */
    /* loaded from: classes9.dex */
    public static class a {
        @SerializedName("code")

        /* renamed from: a  reason: collision with root package name */
        private int f14088a;
        @SerializedName("data")
        private String b;
        @SerializedName("message")
        private String c;

        public final int a() {
            return this.f14088a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }
    }

    public b(byte[] bArr, FunctionVariableRequest$responseConvert$1 functionVariableRequest$responseConvert$1) {
        this.f14087a = bArr;
        this.b = functionVariableRequest$responseConvert$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.aiunit.vision.uhe */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        if (response == null || response.body() == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        a aVar = (a) ydb.b(response.body().string(), new TypeToken<a>() { // from class: com.oplus.gallery.framework.abilities.download.networkrequest.OplusAesJsonResponseConvert$1
        });
        if (aVar == null) {
            return null;
        }
        uhe uhe = new uhe();
        uhe.d(aVar.a());
        uhe.f(aVar.c());
        if (!TextUtils.isEmpty(aVar.b())) {
            String a2 = v51.a(aVar.b(), this.f14087a);
            if (a2 == null) {
                a2 = "";
            }
            uhe.e(ydb.b(a2, this.b));
        }
        StringBuilder sb = new StringBuilder("parse time :");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "OplusAesJsonResponseConvert", null);
        return uhe;
    }
}
