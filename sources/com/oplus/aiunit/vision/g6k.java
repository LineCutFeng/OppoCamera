package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareAlbumHelper.kt */
/* loaded from: classes9.dex */
public final class g6k extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $countLimit;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6k(int i) {
        super(0);
        this.$countLimit = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getString(R$string.base_select_max_count_limit_toast, Integer.valueOf(this.$countLimit));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        kim.h(string);
    }
}
