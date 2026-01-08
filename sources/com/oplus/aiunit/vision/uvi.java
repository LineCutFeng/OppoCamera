package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: RescanTaskManager.kt */
/* loaded from: classes9.dex */
public final class uvi {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicInteger f10997a = new AtomicInteger();

    /* compiled from: RescanTaskManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends smb {
        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void g() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(tvi.f10550a, null, null, new vvi(null), 3, null);
        }
    }

    static {
        nt ntVar = nt.f7752a;
        nt.a(new a());
    }
}
