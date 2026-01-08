package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlobalDnsEventDispatcher.kt */
/* loaded from: classes6.dex */
public final class k79 implements fp5 {
    public static final k79 b = new k79();

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList f6186a = new CopyOnWriteArrayList();

    @Override // com.oplus.aiunit.vision.fp5
    public final void a(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "hosts");
        Iterator it = f6186a.iterator();
        while (it.hasNext()) {
            fp5 fp5 = (fp5) ((WeakReference) it.next()).get();
            if (fp5 != null) {
                fp5.a(arrayList);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fp5
    public final void b(String str, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(arrayList, "ips");
        Iterator it = f6186a.iterator();
        while (it.hasNext()) {
            fp5 fp5 = (fp5) ((WeakReference) it.next()).get();
            if (fp5 != null) {
                fp5.b(str, arrayList);
            }
        }
    }
}
