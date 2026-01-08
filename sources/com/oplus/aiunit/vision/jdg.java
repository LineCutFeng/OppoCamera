package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.m1h;
import com.oplus.aiunit.vision.y6f;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageAnimationEvent;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class jdg extends Lambda implements Function1<PhotoPageAnimationEvent, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jdg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageAnimationEvent photoPageAnimationEvent) {
        invoke(photoPageAnimationEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageAnimationEvent photoPageAnimationEvent) {
        boolean l0 = this.this$0.l0();
        m1h j0 = this.this$0.j0();
        Intrinsics.checkNotNull(photoPageAnimationEvent);
        j0.getClass();
        Intrinsics.checkNotNullParameter(photoPageAnimationEvent, NotificationCompat.CATEGORY_EVENT);
        BottomNavigationView bottomNavigationView = null;
        if (l0) {
            COUIToolbar cOUIToolbar = j0.j;
            ViewParent parent = cOUIToolbar != null ? cOUIToolbar.getParent() : null;
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                kg8.K("[changeMenuColorByEvent] topToolbar is null", "getOrLog:  is null.", null);
                viewGroup = null;
            }
            if (viewGroup != null) {
                int i = m1h.c.f7009a[photoPageAnimationEvent.ordinal()];
                if (i == 1) {
                    viewGroup.setBackgroundColor(0);
                } else if (i == 2) {
                    j0.s(viewGroup);
                }
            }
        }
        y6f g0 = this.this$0.g0();
        g0.getClass();
        Intrinsics.checkNotNullParameter(photoPageAnimationEvent, NotificationCompat.CATEGORY_EVENT);
        if (l0) {
            BottomNavigationView bottomNavigationView2 = g0.f;
            if (bottomNavigationView2 == null) {
                kg8.K("[changeMenuColorByEvent] menuView is null", "getOrLog:  is null.", null);
            } else {
                bottomNavigationView = bottomNavigationView2;
            }
            if (bottomNavigationView != null) {
                int i2 = y6f.a.f12428a[photoPageAnimationEvent.ordinal()];
                if (i2 == 1) {
                    bottomNavigationView.setBackgroundColor(0);
                } else if (i2 == 2) {
                    g0.k(bottomNavigationView);
                }
            }
        }
    }
}
