package com.oplus.aiunit.vision;

import java.util.Map;
import okhttp3.Request;

/* compiled from: BaseOkhttpRequest.java */
/* loaded from: classes9.dex */
public abstract class ns1<ParamT> {

    /* renamed from: a  reason: collision with root package name */
    public String f7739a;
    public final tu1<Object> b;
    public final Map<String, String> c;
    public final String d;

    public ns1(String str, String str2, Map<String, String> map, tu1<ParamT> tu1) {
        this.f7739a = str;
        this.c = map;
        this.b = tu1;
        this.d = str2;
    }

    public abstract Request a();
}
