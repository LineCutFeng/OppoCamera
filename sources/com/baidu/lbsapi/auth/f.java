package com.baidu.lbsapi.auth;

/* loaded from: classes.dex */
class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f550a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ e e;

    public f(e eVar, String str, int i, String str2, String str3) {
        this.e = eVar;
        this.f550a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        e.a(this.e, new i(e.a(this.e)).a(e.b(this.e), this.f550a, this.b, this.c, this.d));
    }
}
