package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllnetDnsSub.kt */
/* loaded from: classes6.dex */
public final class up0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ tp0 f10918a;
    public final /* synthetic */ List b;

    public up0(tp0 tp0, List list) {
        this.f10918a = tp0;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w0a w0a = this.f10918a.n;
        w0a.getClass();
        List list = this.b;
        Intrinsics.checkNotNullParameter(list, "ipList");
        try {
            w0a.a().c(new x0a(list));
        } catch (Exception unused) {
            j0c j0c = w0a.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "insertOrReplaceIpInfo sqlite error", null, new Object[0]);
            }
        }
    }
}
