package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d1l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SortBitmapGeneratorManager.kt */
/* loaded from: classes11.dex */
public final class e1l extends Lambda implements Function1<d1l.a, Boolean> {
    final /* synthetic */ long $taskId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1l(long j) {
        super(1);
        this.$taskId = j;
    }

    public final Boolean invoke(d1l.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "callbackInfo");
        Long l = aVar.f3086a;
        return Boolean.valueOf(l != null && l.longValue() == this.$taskId);
    }
}
