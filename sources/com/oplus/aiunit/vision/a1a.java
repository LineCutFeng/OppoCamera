package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* compiled from: HttpDnsEventStub.kt */
/* loaded from: classes6.dex */
public final class a1a implements fp5 {

    /* renamed from: a  reason: collision with root package name */
    public final OkHttpClient f1748a;

    public a1a(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        this.f1748a = okHttpClient;
        CopyOnWriteArrayList copyOnWriteArrayList = k79.f6186a;
        Intrinsics.checkNotNullParameter(this, "listener");
        k79.f6186a.add(new WeakReference(this));
    }

    @Override // com.oplus.aiunit.vision.fp5
    public final void a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "hosts");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f1748a.connectionPool().evictByHost((String) it.next());
        }
    }

    @Override // com.oplus.aiunit.vision.fp5
    public final void b(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(arrayList, "ips");
        this.f1748a.connectionPool().evictByHost(str);
    }
}
