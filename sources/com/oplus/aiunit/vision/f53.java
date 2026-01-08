package com.oplus.aiunit.vision;

import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class f53 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3994a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f53(Object obj, int i) {
        this.f3994a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3994a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CardCaseAlbumFragment cardCaseAlbumFragment = (CardCaseAlbumFragment) obj;
                int i2 = CardCaseAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
                cardCaseAlbumFragment.O3().notifyItemChanged(0);
                return;
            case 1:
                Function0 function0 = (Function0) obj;
                Lazy<Long> lazy = b.k;
                Intrinsics.checkNotNullParameter(function0, "$todoCallBack");
                function0.invoke();
                return;
            case 2:
                hdm hdm = (hdm) obj;
                Intrinsics.checkNotNullParameter(hdm, "this$0");
                kg8.i("TimelineSlidingSelectProcessor", new fdm(hdm), 2);
                hdm.l(hdm.F);
                return;
            case 3:
                COUIPopupListWindow cOUIPopupListWindow = (COUIPopupListWindow) obj;
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "$this_apply");
                cOUIPopupListWindow.dismiss();
                return;
            case 4:
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) obj;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
                PhotoPager photoPager = photoPagerSection.d;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPagerSection.q0(photoPager.getCurrentSelection(), false);
                return;
            case 5:
                AIEliminateEffectView aIEliminateEffectView = (AIEliminateEffectView) obj;
                Intrinsics.checkNotNullParameter(aIEliminateEffectView, "this$0");
                r07 eliminateEffectListener = aIEliminateEffectView.getEliminateEffectListener();
                if (eliminateEffectListener != null) {
                    eliminateEffectListener.c();
                }
                aIEliminateEffectView.s = AIEliminateEffectView.EliminateAnimationState.MOSAIC;
                return;
            case 6:
                at6 at6 = (at6) obj;
                Intrinsics.checkNotNullParameter(at6, "this$0");
                dt6 dt6 = at6.p;
                if (dt6 != null) {
                    dt6.q0(2);
                    return;
                }
                return;
            case 7:
                BottomNavigationView bottomNavigationView = (BottomNavigationView) obj;
                int i3 = BottomNavigationView.e;
                Intrinsics.checkNotNullParameter(bottomNavigationView, "this$0");
                ViewPropertyAnimator animate = bottomNavigationView.animate();
                animate.translationY((float) bottomNavigationView.getHeight());
                animate.setDuration(300);
                animate.setInterpolator(bottomNavigationView.b);
                animate.setListener(new xb2(bottomNavigationView));
                animate.start();
                return;
            default:
                ((xo6) obj).f12208a.e();
                return;
        }
    }
}
