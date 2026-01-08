package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class kf4 extends Lambda implements Function1<vhh, Boolean> {
    final /* synthetic */ int $assetSlot;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kf4(Uri uri, int i) {
        super(1);
        this.$uri = uri;
        this.$assetSlot = i;
    }

    public final Boolean invoke(vhh vhh) {
        Intrinsics.checkNotNullParameter(vhh, "it");
        return Boolean.valueOf(Intrinsics.areEqual(vhh.a(), this.$uri) && vhh.e() == this.$assetSlot);
    }
}
