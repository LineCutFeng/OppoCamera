package com.baidu.mapauto.auth.net;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public Integer f798a;
    public String b;
    public String c;
    public Exception d = null;

    public final String toString() {
        StringBuilder a2 = com.baidu.mapauto.auth.b.a("NetBodyStringResponse{httpCode=");
        a2.append(this.f798a);
        a2.append(", httpMessage='");
        a2.append(this.b);
        a2.append('\'');
        a2.append(", body='");
        a2.append(this.c);
        a2.append('\'');
        a2.append(", httpException=");
        a2.append(this.d);
        a2.append('}');
        return a2.toString();
    }
}
