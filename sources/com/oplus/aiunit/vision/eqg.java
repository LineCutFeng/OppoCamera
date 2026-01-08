package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$fadeInView$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1308:1\n262#2,2:1309\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$fadeInView$1$1\n*L\n701#1:1309,2\n*E\n"})
/* loaded from: classes9.dex */
public final class eqg extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eqg(PhotoPlaybackSection photoPlaybackSection) {
        super(0);
        this.this$0 = photoPlaybackSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPlaybackSection photoPlaybackSection = this.this$0;
        int i = PhotoPlaybackSection.B;
        photoPlaybackSection.p0();
        ViewGroup viewGroup = this.this$0.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.this$0.h;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(0.0f);
        }
    }
}
