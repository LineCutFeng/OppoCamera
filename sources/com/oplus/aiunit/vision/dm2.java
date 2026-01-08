package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import com.coui.appcompat.tablayout.COUITabView;
import com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider;
import com.oplus.gallery.photopager.e;
import com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView;
import com.oplus.gallery.pictureeditorpage.app.enhance.correct.a;
import com.oplus.gallery.settingpage.SettingsAboutActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorExtractorView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class dm2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3327a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dm2(Object obj, int i) {
        this.f3327a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3327a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUITabView) obj).lambda$updateTextAndIcon$0();
                return;
            case 1:
                BaseInterfaceLayerProvider.a((BaseInterfaceLayerProvider) obj);
                return;
            case 2:
                xth xth = (xth) obj;
                Intrinsics.checkNotNullParameter(xth, "this$0");
                if (xth.f != -1) {
                    xth.c.setImageDrawable(null);
                    xth.h = xth.f;
                }
                xth.s(false);
                return;
            case 3:
                ((e) obj).c();
                return;
            case 4:
                a aVar = ((eh6) obj).q;
                zd6 zd6 = aVar.p;
                if (!zd6.k) {
                    CorrectView correctView = new CorrectView(aVar.c);
                    aVar.A = correctView;
                    cy8 cy8 = zd6.b.O;
                    if (cy8 != null) {
                        correctView.setGestureAnimator(cy8);
                        cy8.d(zd6.c);
                    } else {
                        kg8.K("EnhanceTextCorrect", "addCorrectView, gestureAnimator is null", null);
                    }
                    aVar.A.setForceDarkAllowed(false);
                    aVar.A.setRestoreChangeListener(aVar);
                    pil pil = ((eh6) zd6).p;
                    if (pil != null) {
                        aVar.A.setImagePack(pil);
                        aVar.x(aVar.A, false, true);
                        ObjectAnimator b = ld6.b(aVar.A, true, 100, null, 0);
                        aVar.B = b;
                        b.start();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                SettingsAboutActivity.SettingsAboutFragment settingsAboutFragment = (SettingsAboutActivity.SettingsAboutFragment) obj;
                int i2 = SettingsAboutActivity.SettingsAboutFragment.l;
                Intrinsics.checkNotNullParameter(settingsAboutFragment, "this$0");
                settingsAboutFragment.j = 0;
                return;
            case 6:
                SharedAlbumSetFragment sharedAlbumSetFragment = (SharedAlbumSetFragment) obj;
                int i3 = SharedAlbumSetFragment.d0;
                Intrinsics.checkNotNullParameter(sharedAlbumSetFragment, "this$0");
                sharedAlbumSetFragment.d3();
                return;
            default:
                Toolkit.c cVar = (Toolkit.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                Bitmap bitmap = cVar.f;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                cVar.f = null;
                DeToolkitColorExtractorView deToolkitColorExtractorView = cVar.c;
                if (deToolkitColorExtractorView != null) {
                    deToolkitColorExtractorView.setSimpleBitmap(null);
                    return;
                }
                return;
        }
    }
}
