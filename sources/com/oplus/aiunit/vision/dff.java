package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.TextView;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class dff extends Lambda implements Function0<TextView> {
    final /* synthetic */ PhotoConcisePlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dff(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        super(0);
        this.this$0 = photoConcisePlaybackSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final TextView invoke() {
        View view = this.this$0.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoRoot");
            view = null;
        }
        return (TextView) view.findViewById(R$id.tv_section_playback_concise_float_msg);
    }
}
