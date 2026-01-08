package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class o4g extends Lambda implements Function0<Unit> {
    final /* synthetic */ u0c $notSupportFlags;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o4g(u0c u0c) {
        super(0);
        this.$notSupportFlags = u0c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!bq4.e("feature_is_support_quick_photo_delete", false, 6)) {
            this.$notSupportFlags.b(1);
        }
    }
}
