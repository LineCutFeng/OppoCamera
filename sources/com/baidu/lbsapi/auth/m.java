package com.baidu.lbsapi.auth;

import java.util.Hashtable;

/* loaded from: classes.dex */
class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ int f557a;
    final /* synthetic */ boolean b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ Hashtable e;
    final /* synthetic */ LBSAuthManager f;

    public m(LBSAuthManager lBSAuthManager, int i, boolean z, String str, String str2, Hashtable hashtable) {
        this.f = lBSAuthManager;
        this.f557a = i;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a("status = " + this.f557a + "; forced = " + this.b + "checkAK = " + LBSAuthManager.a(this.f, this.c, this.d));
        int i = this.f557a;
        if (i == 601 || this.b || i == -1 || LBSAuthManager.a(this.f, this.c, this.d)) {
            b.a("authenticate sendAuthRequest");
            String[] b = d.b(LBSAuthManager.b());
            if (b == null || b.length <= 1) {
                LBSAuthManager.a(this.f, this.b, this.c, this.e, this.d, LBSAuthManager.c(), LBSAuthManager.d(), LBSAuthManager.e(), LBSAuthManager.f());
                return;
            }
            b.a("authStrings.length:" + b.length);
            b.a("more sha1 auth");
            LBSAuthManager.a(this.f, this.b, this.c, this.e, b, this.d, LBSAuthManager.c(), LBSAuthManager.d(), LBSAuthManager.e(), LBSAuthManager.f());
            return;
        }
        if (602 == this.f557a) {
            b.a("authenticate wait ");
            if (LBSAuthManager.g() != null) {
                LBSAuthManager.g().b();
            }
        } else {
            b.a("authenticate else");
        }
        LBSAuthManager.a(this.f, this.c, null, this.d);
    }
}
