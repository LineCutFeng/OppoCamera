package com.oplus.aiunit.vision;

import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.phf;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.basebiz.sidepane.ForegroundViewsVisibilityAdjuster;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.gl.widget.GLRootView;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoResolutionGuidePagerAdapter;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.tblplayer.managers.SlowMotionManager;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tji implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10384a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tji(Object obj, int i) {
        this.f10384a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10384a;
        Object obj = this.b;
        switch (i) {
            case 0:
                RecycleAlbumFragment recycleAlbumFragment = (RecycleAlbumFragment) obj;
                PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(recycleAlbumFragment, "this$0");
                recycleAlbumFragment.j5();
                return;
            case 1:
                u48.a((ForegroundViewsVisibilityAdjuster) obj);
                return;
            case 2:
                fyc fyc = (fyc) obj;
                Intrinsics.checkNotNullParameter(fyc, "this$0");
                gxc.m(fyc, null, null, null, false, 15);
                return;
            case 3:
                v9j v9j = (v9j) obj;
                Intrinsics.checkNotNullParameter(v9j, "this$0");
                if (v9j.c()) {
                    z8j z8j = v9j.b;
                    if (z8j != null) {
                        z8j.k();
                    }
                } else {
                    h6i h6i = v9j.f11155a;
                    if (h6i != null) {
                        h6i.k();
                    }
                }
                v9j.f = true;
                return;
            case 4:
                avg.a((yug) obj);
                return;
            case 5:
                phf.a.a((PhotoContainerSection) obj);
                return;
            case 6:
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) obj;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                Toolkit toolkit = aIGraffitiSection.t;
                if (toolkit != null) {
                    toolkit.setPadding(toolkit.getPaddingLeft(), 0, toolkit.getPaddingRight(), 0);
                    return;
                }
                return;
            case 7:
                r86 r86 = (r86) obj;
                View view = r86.e0;
                if (view != null) {
                    ((GLRootView) view).getHolder().setFixedSize(1, 1);
                    r86.e0.setVisibility(4);
                    return;
                }
                return;
            case 8:
                ((zg6) obj).E0();
                return;
            case 9:
                int i2 = GroupPhotoResolutionGuidePagerAdapter.ViewHolder.b;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 10:
            default:
                SlowMotionManager.a((SlowMotionManager) obj);
                return;
            case 11:
                luk luk = (luk) obj;
                Intrinsics.checkNotNullParameter(luk, "this$0");
                PhotoPager photoPager = luk.d;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPager.o(luk.a().B3().e, false);
                return;
            case 12:
                SuperTextView superTextView = (SuperTextView) obj;
                int i3 = SuperTextView.V;
                Intrinsics.checkNotNullParameter(superTextView, "this$0");
                superTextView.F = false;
                superTextView.y.dismiss();
                return;
        }
    }
}
