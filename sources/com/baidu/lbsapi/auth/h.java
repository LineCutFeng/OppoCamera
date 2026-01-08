package com.baidu.lbsapi.auth;

/* loaded from: classes.dex */
class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f552a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ g e;

    public h(g gVar, String str, int i, String str2, String str3) {
        this.e = gVar;
        this.f552a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.e;
        g.a(gVar, g.a(gVar), this.f552a, this.b, this.c, this.d);
    }
}
