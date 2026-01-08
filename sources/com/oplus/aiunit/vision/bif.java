package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class bif extends Lambda implements Function0<Unit> {
    final /* synthetic */ e.c $decorationState;
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ e.c $decorationState;
        final /* synthetic */ PhotoContainerSection this$0;

        /* compiled from: PhotoContainerSection.kt */
        /* renamed from: com.oplus.aiunit.vision.bif$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0112a extends Lambda implements Function0<Unit> {
            final /* synthetic */ PhotoContainerSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0112a(PhotoContainerSection photoContainerSection) {
                super(0);
                this.this$0 = photoContainerSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoContainerSection.c0(this.this$0).L().m(true);
            }
        }

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ PhotoContainerSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(PhotoContainerSection photoContainerSection) {
                super(0);
                this.this$0 = photoContainerSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                PhotoContainerSection photoContainerSection = this.this$0;
                photoContainerSection.getClass();
                View view = this.this$0.i;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                    view = null;
                }
                PhotoContainerSection.g0(photoContainerSection, view);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection, e.c cVar) {
            super(0);
            this.this$0 = photoContainerSection;
            this.$decorationState = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.O0(true);
            boolean H0 = this.this$0.H0(this.$decorationState.c, true);
            PhotoContainerSection photoContainerSection = this.this$0;
            View view = photoContainerSection.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                view = null;
            }
            PhotoContainerSection.L0(photoContainerSection, view, this.$decorationState.b.f14637a, H0, new C0112a(this.this$0), null, new b(this.this$0), 8);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bif(PhotoContainerSection photoContainerSection, e.c cVar) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$decorationState = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPageManagementViewModel.PageTransitionState value = PhotoContainerSection.c0(this.this$0).S().C.getValue();
        if (value == null) {
            value = PhotoPageManagementViewModel.PageTransitionState.NEW;
        }
        Intrinsics.checkNotNull(value);
        if (value.compareTo(PhotoPageManagementViewModel.PageTransitionState.PRESENTED) <= 0) {
            qi8.b("PhotoContainerSection.showDecoration.top.topMenuPrepared", new a(this.this$0, this.$decorationState));
        }
    }
}
