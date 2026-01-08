package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class ypf extends Lambda implements Function1<z, Boolean> {
    final /* synthetic */ gqf this$0;

    /* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ z $slideDownEvent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z zVar) {
            super(0);
            this.$slideDownEvent = zVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<overlayThumbnailSlideDownListener> slideDownEvent=" + this.$slideDownEvent;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ypf(gqf gqf) {
        super(1);
        this.this$0 = gqf;
    }

    public final Boolean invoke(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "slideDownEvent");
        if (bi8.Q()) {
            kg8.c("PhotoDetailsPanelTouchEventHandler", 5, new a(zVar));
        }
        return this.this$0.e.invoke(zVar);
    }
}
