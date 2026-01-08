package com.oplus.gallery.photo_page.ui.section.playback.uicontroller;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackThumbnailUIController.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isPlayerChanged;
    final /* synthetic */ boolean $shouldForceInvalidate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(boolean z, boolean z2) {
        super(0);
        this.$isPlayerChanged = z;
        this.$shouldForceInvalidate = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[invalidateThumbnailSeekbarIfNeeded] isPlayerChanged=" + this.$isPlayerChanged + ", shouldForceInvalidate=" + this.$shouldForceInvalidate;
    }
}
