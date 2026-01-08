package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintMenuButtonDrawableElement.kt */
/* loaded from: classes8.dex */
public final class rhm extends dk5 {
    public final MenuButton f;
    public final Function0<Boolean> g;
    public final int h;
    public final int i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rhm(Context context, MenuButton menuButton, gnb gnb, Function0 function0) {
        super(gnb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuButton, "cancelMenuButton");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        Intrinsics.checkNotNullParameter(function0, "onGetImmersive");
        this.f = menuButton;
        this.g = function0;
        this.h = context.getColor(17170445);
        this.i = context.getColor(R$color.common_toolbar_item_button_background_color);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        this.f.setDrawableColor(this.h);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        int i;
        if (this.g.invoke().booleanValue()) {
            i = this.i;
        } else {
            i = this.h;
        }
        this.f.setDrawableColor(i);
    }
}
