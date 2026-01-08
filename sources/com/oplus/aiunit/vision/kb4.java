package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.core.widget.TextViewCompat;
import com.coui.appcompat.button.COUIButton;
import com.oplus.gallery.collagepage.R$drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageLivePhotoToolViewBinder.kt */
/* loaded from: classes8.dex */
public final class kb4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ COUIButton $btnLivePlayMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kb4(COUIButton cOUIButton) {
        super(0);
        this.$btnLivePlayMode = cOUIButton;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        COUIButton cOUIButton = this.$btnLivePlayMode;
        TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(cOUIButton, (Drawable) null, (Drawable) null, cOUIButton.getContext().getResources().getDrawable(R$drawable.collage_menu_live_play_mode_expand_icon), (Drawable) null);
    }
}
