package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.coloros.gallery3d.app.tab.TabFragment;
import com.oplus.gallery.basebiz.R$dimen;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class rql implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f9583a;
    public final /* synthetic */ TabFragment b;

    public rql(ImageView imageView, TabFragment tabFragment) {
        this.f9583a = imageView;
        this.b = tabFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageView = this.f9583a;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R$dimen.main_timeline_margin_top);
            int dimensionPixelSize2 = imageView.getResources().getDimensionPixelSize(R$dimen.main_tab_toolbar_min_height);
            layoutParams.height = this.b.B(true) + dimensionPixelSize + dimensionPixelSize2 + imageView.getResources().getDimensionPixelSize(R$dimen.main_tab_top_blur_mask_extra_height);
        } else {
            layoutParams = null;
        }
        imageView.setLayoutParams(layoutParams);
        imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
