package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class dif extends Lambda implements Function0<Unit> {
    final /* synthetic */ e.c $decorationState;
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ e.c $decorationState;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e.c cVar, PhotoContainerSection photoContainerSection) {
            super(0);
            this.$decorationState = cVar;
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$decorationState.b.d.invoke();
            PhotoContainerSection.c0(this.this$0).L().j(true);
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ e.c $decorationState;
        final /* synthetic */ PhotoContainerSection this$0;

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<twc, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            public final Boolean invoke(twc twc) {
                Intrinsics.checkNotNullParameter(twc, "it");
                return Boolean.valueOf(twc.c == 0);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(e.c cVar, PhotoContainerSection photoContainerSection) {
            super(0);
            this.$decorationState = cVar;
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoMenuSection s0;
            this.$decorationState.b.e.invoke();
            Pair<twc, twc> value = PhotoContainerSection.c0(this.this$0).L().q().getValue();
            a aVar = a.INSTANCE;
            Intrinsics.checkNotNullParameter(value, "<this>");
            Intrinsics.checkNotNullParameter(aVar, "predicate");
            if ((aVar.invoke((a) value.getFirst()).booleanValue() || aVar.invoke((a) value.getSecond()).booleanValue()) && (s0 = this.this$0.s0()) != null) {
                s0.s0(Boolean.FALSE);
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoContainerSection photoContainerSection) {
            super(0);
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PhotoMenuSection s0;
            PhotoContainerSection photoContainerSection = this.this$0;
            photoContainerSection.getClass();
            View view = this.this$0.h;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
                view = null;
            }
            PhotoContainerSection.g0(photoContainerSection, view);
            if (Intrinsics.areEqual(PhotoContainerSection.c0(this.this$0).S().U.getValue(), Boolean.TRUE) && (s0 = this.this$0.s0()) != null) {
                s0.s0(null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dif(PhotoContainerSection photoContainerSection, e.c cVar) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$decorationState = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoContainerSection.M0(this.this$0);
        boolean H0 = this.this$0.H0(this.$decorationState.c, true);
        PhotoContainerSection photoContainerSection = this.this$0;
        View view = photoContainerSection.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
            view = null;
        }
        e.c cVar = this.$decorationState;
        photoContainerSection.K0(view, cVar.b.f14637a, H0, new a(cVar, this.this$0), new b(this.$decorationState, this.this$0), new c(this.this$0));
    }
}
