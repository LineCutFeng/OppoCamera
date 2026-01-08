package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rhe;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphRequest.kt */
/* loaded from: classes9.dex */
public final class lib extends d<Object, hib> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6783a;
    public final String b;
    public final String c;
    public final int d;
    public final String e = "LabelGraphRequest";
    public final String f = rhe.a("/v1/crypto/config");
    public final sdb g = new sdb(new HashMap());
    public final gib h = new gib();
    public final am4<hib> i = new am4<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lib(Context context, ghd ghd, boolean z, String str, String str2, int i) {
        super(context, ghd);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
        Intrinsics.checkNotNullParameter(str, "cipherInfo");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        this.f6783a = z;
        this.b = str;
        this.c = str2;
        this.d = i;
        boolean z2 = rhe.f9484a;
        rhe.a.f9485a.getClass();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.i;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        LinkedHashMap a2 = f1a.a(this.f6783a);
        a2.put("cipherInfo", this.b);
        a2.put("deviceId", this.c);
        a2.put("label_graph_version", String.valueOf(this.d));
        return a2;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<Object> getRequestParam() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.h;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.f;
    }
}
