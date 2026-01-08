package com.oplus.aiunit.vision;

import com.coui.appcompat.progressbar.COUILottieLoadingView;
import com.oplus.aiunit.vision.ntf;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class ytf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateCurrentLoadingStatus, loadingView visible";
        }
    }

    /* compiled from: PhotoFunctionalSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateCurrentLoadingStatus, loadingView gone";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytf(PhotoFunctionalSection photoFunctionalSection) {
        super(1);
        this.this$0 = photoFunctionalSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            PhotoFunctionalSection photoFunctionalSection = this.this$0;
            ntf.c cVar = photoFunctionalSection.h;
            if (cVar != null) {
                photoFunctionalSection.d0(cVar);
            }
            COUILottieLoadingView cOUILottieLoadingView = this.this$0.g;
            if (cOUILottieLoadingView != null) {
                cOUILottieLoadingView.setVisibility(0);
            }
            kg8.c("PhotoFunctionalSection", 3, a.INSTANCE);
            return;
        }
        COUILottieLoadingView cOUILottieLoadingView2 = this.this$0.g;
        if (cOUILottieLoadingView2 != null) {
            cOUILottieLoadingView2.setVisibility(8);
        }
        PhotoFunctionalSection photoFunctionalSection2 = this.this$0;
        ntf.c cVar2 = photoFunctionalSection2.h;
        if (cVar2 != null && photoFunctionalSection2.f0(cVar2)) {
            photoFunctionalSection2.j0(cVar2);
        }
        kg8.c("PhotoFunctionalSection", 3, b.INSTANCE);
    }
}
