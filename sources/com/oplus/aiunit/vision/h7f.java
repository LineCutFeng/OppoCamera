package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photo_page.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBottomMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class h7f extends Lambda implements Function0<Integer> {
    final /* synthetic */ y6f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7f(y6f y6f) {
        super(0);
        this.this$0 = y6f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Resources resources;
        Context P = this.this$0.f12427a.P();
        return Integer.valueOf((P == null || (resources = P.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R$dimen.photopage_bottom_menu_icon_top_space));
    }
}
