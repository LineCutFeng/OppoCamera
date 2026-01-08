package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class zzg extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    public static final void invoke$lambda$0(PhotoThumbLineSection photoThumbLineSection) {
        Intrinsics.checkNotNullParameter(photoThumbLineSection, "this$0");
        PhotoThumbLineSection.k0(photoThumbLineSection, FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, false, false, 6);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.this$0.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        thumbLineRecyclerView.post(new ski(this.this$0, 4));
    }
}
