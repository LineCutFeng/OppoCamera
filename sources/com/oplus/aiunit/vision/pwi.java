package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolveInfoModel.kt */
/* loaded from: classes10.dex */
public final class pwi extends Lambda implements Function1<ResolveInfo, Boolean> {
    final /* synthetic */ ResolveInfo $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pwi(ResolveInfo resolveInfo) {
        super(1);
        this.$it = resolveInfo;
    }

    public final Boolean invoke(ResolveInfo resolveInfo) {
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        return Boolean.valueOf(Intrinsics.areEqual(this.$it.activityInfo.name, resolveInfo.activityInfo.name));
    }
}
