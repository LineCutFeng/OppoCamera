package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oua.util.SimpleMemoryMonitor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y5i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12416a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y5i(Object obj, int i) {
        this.f12416a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3 = this.f12416a;
        PhotoPager photoPager = null;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ProfileInstallerInitializer.writeInBackground((Context) obj);
                return;
            case 1:
                hdm hdm = (hdm) obj;
                Intrinsics.checkNotNullParameter(hdm, "this$0");
                MotionEvent motionEvent = hdm.E;
                if (motionEvent != null) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    TimelineView timelineView = hdm.y;
                    if (timelineView instanceof TimelineView) {
                        photoPager = timelineView;
                    }
                    if (photoPager != null) {
                        i2 = photoPager.getScrollY();
                    } else {
                        i2 = 0;
                    }
                    i = jt1.g(hdm.z.d, (int) x, ((int) y) + i2, false, 20);
                } else {
                    i = -1;
                }
                hdm.F = i;
                kg8.i("TimelineSlidingSelectProcessor", new gdm(i), 2);
                if (i != -1) {
                    hdm.l(i);
                    return;
                }
                return;
            case 2:
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) obj;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
                PhotoPager photoPager2 = photoPagerSection.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                photoPager.post(new f53(photoPagerSection, 4));
                return;
            case 3:
                AILogoSection aILogoSection = (AILogoSection) obj;
                doj doj = AILogoSection.u;
                Intrinsics.checkNotNullParameter(aILogoSection, "this$0");
                aILogoSection.y0();
                return;
            case 4:
                AIEliminateEffectView aIEliminateEffectView = (AIEliminateEffectView) obj;
                int i4 = AIEliminateEffectView.y;
                Intrinsics.checkNotNullParameter(aIEliminateEffectView, "this$0");
                aIEliminateEffectView.M();
                return;
            case 5:
                BottomNavigationView bottomNavigationView = (BottomNavigationView) obj;
                int i5 = BottomNavigationView.e;
                Intrinsics.checkNotNullParameter(bottomNavigationView, "this$0");
                bottomNavigationView.setTranslationY((float) bottomNavigationView.getHeight());
                ViewPropertyAnimator animate = bottomNavigationView.animate();
                animate.translationY(0.0f);
                animate.setDuration(300);
                animate.setInterpolator(bottomNavigationView.b);
                animate.setListener(new yb2(bottomNavigationView));
                animate.start();
                return;
            case 6:
                Toolkit toolkit = (Toolkit) obj;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                toolkit.canRemoveColorExtractorView = true;
                Log.d(Toolkit.TAG, "colorExtractorView can be remove now!");
                return;
            default:
                SimpleMemoryMonitor.a((SimpleMemoryMonitor) obj);
                return;
        }
    }
}
