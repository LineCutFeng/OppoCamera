package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConcisePlaybackSection.kt */
/* loaded from: classes8.dex */
public final class aff extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoConcisePlaybackSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aff(PhotoConcisePlaybackSection photoConcisePlaybackSection) {
        super(1);
        this.this$0 = photoConcisePlaybackSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        boolean z;
        PhotoConcisePlaybackSection photoConcisePlaybackSection = this.this$0;
        Intrinsics.checkNotNull(bool);
        boolean booleanValue = bool.booleanValue();
        COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
        if (!booleanValue) {
            PhotoItemViewData f = e7j.f(photoConcisePlaybackSection.D().H());
            if (t0d.n(f != null ? f.h : null)) {
                z = true;
                photoConcisePlaybackSection.i0(z, true);
            }
        }
        z = false;
        photoConcisePlaybackSection.i0(z, true);
    }
}
