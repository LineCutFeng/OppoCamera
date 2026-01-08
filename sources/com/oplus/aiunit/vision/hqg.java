package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$fadeOutView$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1308:1\n262#2,2:1309\n*S KotlinDebug\n*F\n+ 1 PhotoPlaybackSection.kt\ncom/oplus/gallery/photo_page/ui/section/playback/PhotoPlaybackSection$fadeOutView$1\n*L\n671#1:1309,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hqg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hqg(PhotoPlaybackSection photoPlaybackSection) {
        super(1);
        this.this$0 = photoPlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (!z) {
            ViewGroup viewGroup = this.this$0.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.this$0.q0();
        }
        PhotoPlaybackSection photoPlaybackSection = this.this$0;
        photoPlaybackSection.r = null;
        photoPlaybackSection.p0();
    }
}
