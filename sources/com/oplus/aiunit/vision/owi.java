package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolveInfoModel.kt */
/* loaded from: classes10.dex */
public final class owi extends Lambda implements Function1<ResolveInfo, Boolean> {
    final /* synthetic */ nwi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public owi(nwi nwi) {
        super(1);
        this.this$0 = nwi;
    }

    public final Boolean invoke(ResolveInfo resolveInfo) {
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        this.this$0.getClass();
        return Boolean.valueOf(nwi.b(resolveInfo));
    }
}
