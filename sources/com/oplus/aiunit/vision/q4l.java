package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.SpringFestivalWatermarkStyleAdapter;
import com.oplus.gallery.videoeditorpage.memories.business.music.GalleryMusicTrimView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class q4l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8810a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q4l(Object obj, int i) {
        this.f8810a = i;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        h3a h3a;
        int i = this.f8810a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SpringFestivalWatermarkStyleAdapter.a aVar = (SpringFestivalWatermarkStyleAdapter.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(valueAnimator, "it");
                Drawable drawable = aVar.d;
                if (drawable != null) {
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                    drawable.setAlpha(((Integer) animatedValue).intValue());
                }
                if (aVar.f == null) {
                    aVar.f = aVar.d;
                }
                Drawable drawable2 = aVar.f;
                if (drawable2 != null && (h3a = aVar.b) != null) {
                    h3a.z(drawable2);
                    return;
                }
                return;
            default:
                GalleryMusicTrimView galleryMusicTrimView = (GalleryMusicTrimView) obj;
                int i2 = GalleryMusicTrimView.P;
                galleryMusicTrimView.getClass();
                galleryMusicTrimView.c = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                galleryMusicTrimView.invalidate();
                return;
        }
    }
}
