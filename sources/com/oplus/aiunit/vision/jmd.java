package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.notify.FileManagerProviderNotifier$updateDataCache$1;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: NotifyExternalAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class jmd extends fl implements iea {
    public final jmd b = this;
    public final cv7 c = new cv7();

    @Override // com.oplus.aiunit.vision.iea
    public final void c7() {
        this.c.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new FileManagerProviderNotifier$updateDataCache$1(null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.iea
    public final void g7(HashMap hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "data");
        this.c.getClass();
        Intrinsics.checkNotNullParameter(hashMap, "data");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new bv7(hashMap, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
