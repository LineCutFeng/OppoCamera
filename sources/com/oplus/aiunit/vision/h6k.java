package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareAlbumHelper.kt */
/* loaded from: classes9.dex */
public final class h6k extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $sizeLimit;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h6k(long j) {
        super(0);
        this.$sizeLimit = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String A = a.A(this.$sizeLimit, context);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String string = context2.getString(R$string.base_select_max_size_limit_toast, A);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        kim.h(string);
    }
}
