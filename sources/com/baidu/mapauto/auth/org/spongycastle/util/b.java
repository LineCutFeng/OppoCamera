package com.baidu.mapauto.auth.org.spongycastle.util;

import java.security.PrivilegedAction;
import java.util.Map;

/* loaded from: classes.dex */
public final class b implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f854a = "org.spongycastle.asn1.allow_unsafe_integer";

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Map map = (Map) c.f855a.get();
        String str = this.f854a;
        if (map != null) {
            return map.get(str);
        }
        return System.getProperty(str);
    }
}
