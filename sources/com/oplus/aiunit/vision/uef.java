package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class uef extends Lambda implements Function0<ViewGroup> {
    final /* synthetic */ PhotoConcisePlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uef(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        super(0);
        this.this$0 = photoConcisePlaybackSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ViewGroup invoke() {
        View view = this.this$0.d;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoRoot");
            view = null;
        }
        return (ViewGroup) view.findViewById(R$id.pager_container);
    }
}
