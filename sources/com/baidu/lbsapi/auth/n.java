package com.baidu.lbsapi.auth;

import com.baidu.lbsapi.auth.e;

/* loaded from: classes.dex */
class n implements e.a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f558a;
    final /* synthetic */ String b;
    final /* synthetic */ LBSAuthManager c;

    public n(LBSAuthManager lBSAuthManager, String str, String str2) {
        this.c = lBSAuthManager;
        this.f558a = str;
        this.b = str2;
    }

    public void a(String str) {
        LBSAuthManager.a(this.c, this.f558a, str, this.b);
    }
}
