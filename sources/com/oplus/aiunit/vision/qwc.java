package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuActionView.kt */
/* loaded from: classes8.dex */
public final class qwc extends Lambda implements Function0<View> {
    final /* synthetic */ Drawable $icon;
    final /* synthetic */ MenuActionView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qwc(MenuActionView menuActionView, Drawable drawable) {
        super(0);
        this.this$0 = menuActionView;
        this.$icon = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        AppCompatImageView appCompatImageView = new AppCompatImageView(this.this$0.getContext());
        appCompatImageView.setImageDrawable(this.$icon);
        return appCompatImageView;
    }
}
