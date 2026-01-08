package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.g;

/* loaded from: classes.dex */
class o implements g.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f559a;
    final /* synthetic */ String b;
    final /* synthetic */ LBSAuthManager c;

    public o(LBSAuthManager lBSAuthManager, String str, String str2) {
        this.c = lBSAuthManager;
        this.f559a = str;
        this.b = str2;
    }

    public void a(String str) {
        LBSAuthManager.a(this.c, this.f559a, str, this.b);
    }
}
