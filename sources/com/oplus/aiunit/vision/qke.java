package com.oplus.aiunit.vision;

import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OriginalDownloadProxy.kt */
/* loaded from: classes7.dex */
public final class qke implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y18 f9035a;

    public qke(y18 y18) {
        this.f9035a = y18;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.f9035a.a(i, str, z);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new pke(this.f9035a, z, i, str, null), 2, null);
        }
    }
}
