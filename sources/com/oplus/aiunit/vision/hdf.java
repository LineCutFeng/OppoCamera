package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class hdf extends Lambda implements Function0<String> {
    final /* synthetic */ z $slideDownEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hdf(z zVar) {
        super(0);
        this.$slideDownEvent = zVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPagerSlideDownEvent] slideEvent=" + this.$slideDownEvent;
    }
}
