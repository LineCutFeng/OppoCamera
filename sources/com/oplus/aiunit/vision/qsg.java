package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class qsg extends Lambda implements Function1<qch, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qch qch) {
        invoke(qch);
        return Unit.INSTANCE;
    }

    public final void invoke(qch qch) {
        qch value;
        PhotoPlaybackViewModel photoPlaybackViewModel = this.this$0;
        long j = photoPlaybackViewModel.y;
        if (j >= 0 && (value = photoPlaybackViewModel.h.getValue()) != null) {
            long j2 = value.i;
            if (j2 > 0) {
                photoPlaybackViewModel.y = -1;
                if (!(0 <= j && j <= j2)) {
                    kg8.u("PhotoPlaybackViewModel", null, new csg(j, value), 2);
                } else {
                    photoPlaybackViewModel.D.e.a(j, null);
                }
            }
        }
    }
}
