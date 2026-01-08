package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class yrg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yrg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(0);
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(Intrinsics.areEqual(this.this$0.c.I().l.getValue(), Boolean.TRUE));
    }
}
