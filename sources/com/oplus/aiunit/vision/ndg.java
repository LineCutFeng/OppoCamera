package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.coui.appcompat.bottomnavigation.COUINavigationMenuView;
import com.coui.appcompat.material.navigation.NavigationBarItemView;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class ndg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ndg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        BottomNavigationView bottomNavigationView;
        COUINavigationMenuView cOUINavigationMenuView;
        NavigationBarItemView findItemView;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            y6f g0 = this.this$0.g0();
            View view = g0.q;
            if (!(view == null || (bottomNavigationView = g0.f) == null || (cOUINavigationMenuView = bottomNavigationView.getCOUINavigationMenuView()) == null || (findItemView = cOUINavigationMenuView.findItemView(R$id.action_edit)) == null)) {
                if (findItemView.indexOfChild(view) != -1) {
                    findItemView.removeView(view);
                    g0.q = null;
                }
            }
            m1h j0 = this.this$0.j0();
            MenuItem menuItem = j0.v;
            if (menuItem != null) {
                m1h.m(menuItem);
                j0.v = null;
            }
        }
    }
}
