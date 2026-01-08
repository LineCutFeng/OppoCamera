package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class agf extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $shouldShow;
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoContainerSection photoContainerSection) {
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
            PhotoContainerSection.c0(this.this$0).L().m(true);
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
            PhotoContainerSection.c0(this.this$0).L().m(false);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public agf(PhotoContainerSection photoContainerSection, boolean z) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$shouldShow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        View view;
        View view2;
        if (!this.this$0.w0()) {
            PhotoContainerSection photoContainerSection = this.this$0;
            View view3 = photoContainerSection.i;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                view3 = null;
            }
            if (!photoContainerSection.J0(view3, this.$shouldShow)) {
                c cVar = new c(this.this$0);
                b bVar = new b(this.this$0);
                if (this.$shouldShow) {
                    this.this$0.O0(false);
                    e.a aVar = new e.a(cVar, bVar, 7);
                    new e.c(aVar, null);
                    PhotoContainerSection photoContainerSection2 = this.this$0;
                    View view4 = photoContainerSection2.i;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                        view2 = null;
                    } else {
                        view2 = view4;
                    }
                    PhotoContainerSection.L0(photoContainerSection2, view2, aVar.f14637a, false, aVar.d, aVar.e, new a(this.this$0), 2);
                    return;
                }
                e.a aVar2 = new e.a(cVar, bVar, 7);
                new e.b(aVar2, true, null, null, 12);
                this.this$0.o0(false);
                PhotoContainerSection photoContainerSection3 = this.this$0;
                View view5 = photoContainerSection3.i;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                    view = null;
                } else {
                    view = view5;
                }
                PhotoContainerSection.u0(photoContainerSection3, view, aVar2.f14637a, false, aVar2.d, aVar2.e, null, 38);
            }
        }
    }
}
