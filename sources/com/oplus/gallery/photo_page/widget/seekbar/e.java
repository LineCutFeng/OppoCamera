package com.oplus.gallery.photo_page.widget.seekbar;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailSeekBar.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ ThumbnailSeekBar this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(ThumbnailSeekBar thumbnailSeekBar) {
        super(0);
        this.this$0 = thumbnailSeekBar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupProgressBitmapSpec] update thumbnailSeekBarLoader.bitmapSpec measureMode=" + this.this$0.getMeasureMode();
    }
}
