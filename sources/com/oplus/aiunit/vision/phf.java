package com.oplus.aiunit.vision;

import android.view.Choreographer;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class phf extends Lambda implements Function1<PanelContractEffectState, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PanelContractEffectState $state;
        final /* synthetic */ PhotoContainerSection this$0;

        /* compiled from: PhotoContainerSection.kt */
        /* renamed from: com.oplus.aiunit.vision.phf$a$a */
        /* loaded from: classes9.dex */
        public static final class C0387a extends Lambda implements Function0<Unit> {
            final /* synthetic */ PhotoContainerSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0387a(PhotoContainerSection photoContainerSection) {
                super(0);
                this.this$0 = photoContainerSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoContainerSection.c0(this.this$0).S().E(this.this$0.i0());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection, PanelContractEffectState panelContractEffectState) {
            super(0);
            this.this$0 = photoContainerSection;
            this.$state = panelContractEffectState;
        }

        public static final void invoke$lambda$0(PhotoContainerSection photoContainerSection) {
            Intrinsics.checkNotNullParameter(photoContainerSection, "this$0");
            qi8.b("PhotoContainerSection-notifyPhotoPageThemeUpdate", new C0387a(photoContainerSection));
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.z0(this.$state);
            PhotoContainerSection photoContainerSection = this.this$0;
            tji tji = new tji(photoContainerSection, 5);
            photoContainerSection.getClass();
            Choreographer.getInstance().postFrameCallback(new tff(tji));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public phf(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PanelContractEffectState panelContractEffectState) {
        invoke(panelContractEffectState);
        return Unit.INSTANCE;
    }

    public final void invoke(PanelContractEffectState panelContractEffectState) {
        qi8.b("PhotoContainerSection-transitionPanelEffectState(" + panelContractEffectState + ')', new a(this.this$0, panelContractEffectState));
    }
}
