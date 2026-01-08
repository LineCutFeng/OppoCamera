package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class sgg extends Lambda implements Function1<OLiveState, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "PhotoOliveSection.focusSlotOLiveState";
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ OLiveState $oliveState;
        final /* synthetic */ PhotoOliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoOliveSection photoOliveSection, OLiveState oLiveState) {
            super(0);
            this.this$0 = photoOliveSection;
            this.$oliveState = oLiveState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoOliveSection.c0(this.this$0, this.$oliveState, "focusSlotOLiveState");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sgg(PhotoOliveSection photoOliveSection) {
        super(1);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OLiveState oLiveState) {
        invoke(oLiveState);
        return Unit.INSTANCE;
    }

    public final void invoke(OLiveState oLiveState) {
        qi8.c(a.INSTANCE, new b(this.this$0, oLiveState));
    }
}
