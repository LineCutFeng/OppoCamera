package com.oplus.gallery.photo_page.ui.section.playback;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.playback.PlaybackThumbLineUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(PhotoPlaybackSection photoPlaybackSection) {
        super(0);
        this.this$0 = photoPlaybackSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.d instanceof PlaybackThumbLineUIController);
    }
}
