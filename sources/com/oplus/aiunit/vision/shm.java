package com.oplus.aiunit.vision;

import android.content.Context;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.R$color;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintMenuButtonTextElement.kt */
/* loaded from: classes8.dex */
public final class shm extends dk5 {
    public final MenuButton f;
    public final Function0<Boolean> g;
    public final int h;
    public final int i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public shm(Context context, MenuButton menuButton, gnb gnb, Function0 function0) {
        super(gnb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuButton, "cancelMenuButton");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        Intrinsics.checkNotNullParameter(function0, "onGetImmersive");
        this.f = menuButton;
        this.g = function0;
        this.h = COUIThemeUtils.getThemeAttrColor(context, R$attr.gColorPrimaryText);
        this.i = context.getColor(R$color.common_custom_LoadingViewDefaultColor);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        this.f.setTextColor(this.h);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        int i;
        if (this.g.invoke().booleanValue()) {
            i = this.i;
        } else {
            i = this.h;
        }
        this.f.setTextColor(i);
    }
}
