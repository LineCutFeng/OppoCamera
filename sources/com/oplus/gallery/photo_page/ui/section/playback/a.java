package com.oplus.gallery.photo_page.ui.section.playback;

import android.view.View;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar;
import kotlin.ranges.RangesKt;

/* compiled from: AlterPlaybackThumbProgressController.kt */
/* loaded from: classes9.dex */
public final class a implements View.OnScrollChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlterPlaybackThumbProgressController f14463a;

    public a(AlterPlaybackThumbProgressController alterPlaybackThumbProgressController) {
        this.f14463a = alterPlaybackThumbProgressController;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        AlterPlaybackThumbProgressController alterPlaybackThumbProgressController = this.f14463a;
        if (alterPlaybackThumbProgressController.j != 0) {
            ThumbnailSeekBar thumbnailSeekBar = alterPlaybackThumbProgressController.c;
            int coerceIn = RangesKt.coerceIn(i, 0, thumbnailSeekBar.getWidth());
            if (zln.g(thumbnailSeekBar)) {
                coerceIn = thumbnailSeekBar.getWidth() - coerceIn;
            }
            alterPlaybackThumbProgressController.d.c(new PhotoPlaybackSection.e.b(((double) coerceIn) / ((double) thumbnailSeekBar.getWidth())));
            thumbnailSeekBar.setProgress(coerceIn, true);
        }
    }
}
