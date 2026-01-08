package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class zpf extends Lambda implements Function1<a0, Boolean> {
    final /* synthetic */ gqf this$0;

    /* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ a0 $slideUpEvent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a0 a0Var) {
            super(0);
            this.$slideUpEvent = a0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<overlayThumbnailSlideUpListener> slideUpEvent=" + this.$slideUpEvent;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zpf(gqf gqf) {
        super(1);
        this.this$0 = gqf;
    }

    public final Boolean invoke(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "slideUpEvent");
        if (bi8.Q()) {
            kg8.c("PhotoDetailsPanelTouchEventHandler", 5, new a(a0Var));
        }
        return this.this$0.d.invoke(a0Var);
    }
}
