package com.oplus.gallery.videoeditorpage.video.business.wallpaper;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorWallpaperTrimUIController.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ float $pos;
    final /* synthetic */ EditorWallpaperTrimUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(float f, EditorWallpaperTrimUIController editorWallpaperTrimUIController) {
        super(0);
        this.$pos = f;
        this.this$0 = editorWallpaperTrimUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSeek] pos:" + this.$pos + " mGalleryVideoEngine.videoDuration:" + this.this$0.G;
    }
}
