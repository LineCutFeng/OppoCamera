package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BundleExt.kt */
/* loaded from: classes9.dex */
public final class ug2 extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ Bundle $other;
    final /* synthetic */ Bundle $this_isEqualBundle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ug2(Bundle bundle, Bundle bundle2) {
        super(1);
        this.$this_isEqualBundle = bundle;
        this.$other = bundle2;
    }

    public final Boolean invoke(String str) {
        return Boolean.valueOf(Intrinsics.areEqual(this.$this_isEqualBundle.get(str), this.$other.get(str)));
    }
}
