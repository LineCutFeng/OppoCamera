package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.widget.FrameLayout;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class wwf extends Lambda implements Function1<BottomNavigationView, Unit> {
    final /* synthetic */ zwf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwf(zwf zwf) {
        super(1);
        this.this$0 = zwf;
    }

    public static final boolean invoke$lambda$0(zwf zwf, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(zwf, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        dia dia = zwf.b;
        if (dia == null) {
            return true;
        }
        dia.c(menuItem);
        return true;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BottomNavigationView bottomNavigationView) {
        invoke(bottomNavigationView);
        return Unit.INSTANCE;
    }

    public final void invoke(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "it");
        FrameLayout b = this.this$0.b();
        if (b != null && b.getChildCount() == 0) {
            dia dia = this.this$0.b;
            if (dia != null) {
                dia.b(bottomNavigationView);
            }
            FrameLayout b2 = this.this$0.b();
            if (b2 != null) {
                b2.addView(bottomNavigationView, -1, -2);
            }
            bottomNavigationView.setOnNavigationItemSelectedListener(new mok(this.this$0, 5));
            bottomNavigationView.getDividerView().setVisibility(0);
            bottomNavigationView.getDividerView().setBackgroundColor(bottomNavigationView.getContext().getColor(R$color.photopage_menu_diver_background_color));
            dia dia2 = this.this$0.b;
            if (dia2 != null) {
                dia2.e(bottomNavigationView);
                dia2.g(bottomNavigationView);
                dia2.d();
            }
        }
    }
}
