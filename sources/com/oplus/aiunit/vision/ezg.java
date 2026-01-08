package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.p8b;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.j;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.k;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.l;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.m;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ezg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3903a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ezg(int i, Object obj, Object obj2) {
        this.f3903a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3903a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                List<PhotoThumbLineAnimator.c> list = (List) obj2;
                PhotoThumbLineAnimator photoThumbLineAnimator = (PhotoThumbLineAnimator) obj;
                Lazy<COUISpringInterpolator> lazy = PhotoThumbLineAnimator.s;
                Intrinsics.checkNotNullParameter(list, "$layoutInfos");
                Intrinsics.checkNotNullParameter(photoThumbLineAnimator, "this$0");
                for (PhotoThumbLineAnimator.c cVar : list) {
                    xx0 xx0 = new xx0(photoThumbLineAnimator.getMoveDuration(), 0, new Rect[]{cVar.b, cVar.c}, null, PhotoThumbLineAnimator.s.getValue(), null, null, 0.0f, 0.0f, 0, 1002);
                    vii vii = new vii(new m(cVar));
                    p8b.a.a(vii, xx0, new yii(), new j(photoThumbLineAnimator, cVar), new k(photoThumbLineAnimator, cVar), new l(cVar), 32);
                    cVar.e = vii;
                    photoThumbLineAnimator.f().add(cVar);
                }
                list.clear();
                photoThumbLineAnimator.g().remove(list);
                return;
            default:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmKeysLoaded$1((DrmSessionEventListener) obj);
                return;
        }
    }
}
