package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class xrg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xrg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(0);
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.c.O().m());
    }
}
