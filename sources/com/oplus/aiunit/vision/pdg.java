package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class pdg extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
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
            return "[subscribeLiveDataFromViewModel] menuInflate need postpone. photoPageTransitionState.invalidateMenu cancel! ";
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
            return "[subscribeLiveDataFromViewModel] no need invalidate menu when exiting";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pdg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        if (PhotoMenuSection.a0(this.this$0)) {
            kg8.H("PhotoMenuSection", 3, a.INSTANCE);
        } else if (pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.EXITING) {
            kg8.H("PhotoMenuSection", 3, b.INSTANCE);
        } else {
            PhotoMenuSection photoMenuSection = this.this$0;
            PhotoMenuSection.c0(photoMenuSection, "photoPageTransitionState-" + pageTransitionState);
        }
    }
}
