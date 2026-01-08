package com.oplus.gallery.framework.abilities.download.networkrequest;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.vvd;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.ydb;
import okhttp3.Response;

/* compiled from: OplusJsonResponseConvert.java */
/* loaded from: classes9.dex */
public final class c<T> extends vvd<uhe<T>> {

    /* renamed from: a  reason: collision with root package name */
    public final TypeToken<T> f14089a;

    /* compiled from: OplusJsonResponseConvert.java */
    /* loaded from: classes9.dex */
    public static class a {
        @SerializedName("code")

        /* renamed from: a  reason: collision with root package name */
        private int f14090a;
        @SerializedName("data")
        private String b;
        @SerializedName("message")
        private String c;

        public final int a() {
            return this.f14090a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }
    }

    public c(TypeToken<T> typeToken) {
        this.f14089a = typeToken;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: com.oplus.aiunit.vision.uhe */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.fka
    public final Object a(Response response) {
        String str;
        if (response.body() == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        a aVar = (a) ydb.b(response.body().string(), new TypeToken<a>() { // from class: com.oplus.gallery.framework.abilities.download.networkrequest.OplusJsonResponseConvert$1
        });
        if (aVar == null) {
            return null;
        }
        uhe uhe = new uhe();
        uhe.d(aVar.a());
        uhe.f(aVar.c());
        if (!TextUtils.isEmpty(aVar.b())) {
            try {
                String[] split = aVar.b().split("*LUO1*".replace(ProxyConfig.MATCH_ALL_SCHEMES, "\\*"));
                str = f87.b(split[0], split[1]);
            } catch (Exception e) {
                kg8.o("EncryptUtils", "decryptData: ", e);
                str = null;
            }
            if (str == null) {
                str = "";
            }
            uhe.e(ydb.b(str, this.f14089a));
        }
        StringBuilder sb = new StringBuilder("parse time :");
        kg8 kg8 = kg8.f6299a;
        xn.c(currentTimeMillis, sb, "OplusJsonResponseConvert", null);
        return uhe;
    }
}
