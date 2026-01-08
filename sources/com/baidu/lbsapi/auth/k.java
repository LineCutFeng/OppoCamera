package com.baidu.lbsapi.auth;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k implements HostnameVerifier {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ i f555a;

    public k(i iVar) {
        this.f555a = iVar;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        if ("api.map.baidu.com".equals(str)) {
            return true;
        }
        return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
    }
}
