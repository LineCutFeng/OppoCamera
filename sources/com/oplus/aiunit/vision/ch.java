package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ch implements l7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dh f2792a;

    public /* synthetic */ ch(dh dhVar) {
        this.f2792a = dhVar;
    }

    @Override // com.oplus.aiunit.vision.l7a
    public final void a(String str) {
        long j;
        dh dhVar = this.f2792a;
        Intrinsics.checkNotNullParameter(dhVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "it");
        boolean q1 = dhVar.q1();
        if (q1) {
            j = 300;
        } else {
            j = 0;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new dh.a(j, dhVar, q1, null), 2, null);
    }
}
