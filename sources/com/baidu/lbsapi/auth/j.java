package com.baidu.lbsapi.auth;

import android.text.TextUtils;
import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends Authenticator {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ i f554a;

    public j(i iVar) {
        this.f554a = iVar;
    }

    @Override // java.net.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        if (!TextUtils.isEmpty(this.f554a.g) && !TextUtils.isEmpty(this.f554a.h)) {
            return new PasswordAuthentication(this.f554a.g, this.f554a.h.toCharArray());
        }
        b.a("Proxy Username or Password is null");
        return null;
    }
}
