package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.IconTipType;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoBottomMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoBottomMenuDecoration\n*L\n1#1,432:1\n807#2,10:433\n*E\n"})
/* loaded from: classes9.dex */
public final class k7f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6202a;
    public final /* synthetic */ NavigationBarItemView b;
    public final /* synthetic */ y6f c;
    public final /* synthetic */ e.a d;

    public k7f(NavigationBarItemView navigationBarItemView, NavigationBarItemView navigationBarItemView2, y6f y6f, e.a aVar) {
        this.f6202a = navigationBarItemView;
        this.b = navigationBarItemView2;
        this.c = y6f;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView;
        Context P;
        Drawable drawable;
        int i = y6f.D;
        NavigationBarItemView navigationBarItemView = this.b;
        if (((ImageView) navigationBarItemView.findViewById(i)) == null) {
            y6f y6f = this.c;
            y6f.getClass();
            e.a aVar = this.d;
            IconTipType iconTipType = aVar.f14622a;
            IconTipType iconTipType2 = IconTipType.RESTRICT_WATERMARK;
            if (iconTipType != iconTipType2 || (P = y6f.f12427a.P()) == null || (drawable = aVar.b) == null) {
                imageView = null;
            } else {
                ImageView imageView2 = new ImageView(P);
                imageView2.setId(i);
                int dimensionPixelSize = P.getResources().getDimensionPixelSize(R$dimen.photopage_bottom_menu_icon_tips_height);
                int intValue = ((Number) y6f.v.getValue()).intValue() - (dimensionPixelSize / 2);
                int dimensionPixelSize2 = P.getResources().getDimensionPixelSize(R$dimen.photopage_bottom_menu_icon_tips_margin_right);
                imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, dimensionPixelSize));
                zln.o(imageView2, dimensionPixelSize2, intValue, dimensionPixelSize2, 0);
                imageView2.setScaleType(ImageView.ScaleType.FIT_END);
                imageView2.setImageDrawable(drawable);
                imageView = imageView2;
            }
            if (imageView != null) {
                navigationBarItemView.addView(imageView);
                if (aVar.f14622a == iconTipType2) {
                    y6f.q = imageView;
                }
            }
        }
    }
}
