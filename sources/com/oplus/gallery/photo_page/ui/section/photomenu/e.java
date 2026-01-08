package com.oplus.gallery.photo_page.ui.section.photomenu;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.x4a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function1<com.oplus.gallery.photo_page.viewmodel.pagemanagement.e, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeLiveDataFromViewModel] photoDecorationVisibility update will show decoration.";
        }
    }

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[subscribeLiveDataFromViewModel] photoDecorationVisibility update should hide decoration.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.e eVar) {
        invoke(eVar);
        return Unit.INSTANCE;
    }

    public final void invoke(com.oplus.gallery.photo_page.viewmodel.pagemanagement.e eVar) {
        if (eVar.f14636a) {
            kg8.i("PhotoMenuSection", a.INSTANCE, 2);
            boolean z = true;
            this.this$0.q0("decoration_show", true, null);
            if (this.this$0.D().S().C.getValue() != PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                z = false;
            }
            if (z) {
                this.this$0.i0().c();
            }
            this.this$0.m0();
        } else {
            kg8.i("PhotoMenuSection", b.INSTANCE, 2);
            ((x4a) this.this$0.h.getValue()).dismiss();
            this.this$0.i0().b();
        }
        this.this$0.p0();
    }
}
