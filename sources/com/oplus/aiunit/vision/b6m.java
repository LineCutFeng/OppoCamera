package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class b6m implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThumbnailSeekBar f2231a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ b6m(ThumbnailSeekBar thumbnailSeekBar, Bitmap bitmap) {
        this.f2231a = thumbnailSeekBar;
        this.b = bitmap;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        ThumbnailSeekBar thumbnailSeekBar = this.f2231a;
        Intrinsics.checkNotNullParameter(thumbnailSeekBar, "this$0");
        Bitmap bitmap = this.b;
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        if (thumbnailSeekBar.D == bitmap) {
            thumbnailSeekBar.D = null;
        }
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter("startExpiredProgressAnimator", "reason");
        if (bi8.i0() || bi8.h0()) {
            kg8.s("ThumbnailSeekBarLoader", 3, null, new ThumbnailSeekBarLoader.d.a("startExpiredProgressAnimator", bitmap), 4);
            new Exception().printStackTrace();
        }
        w42.g(bitmap);
    }
}
