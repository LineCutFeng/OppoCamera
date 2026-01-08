package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelKt;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class k4g extends Lambda implements Function0<Unit> {
    final /* synthetic */ u0c $flags;
    final /* synthetic */ qlc $this_calcSupportedActions;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ u0c $flags;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(u0c u0c) {
            super(0);
            this.$flags = u0c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$flags.b(17592186044416L);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k4g(u0c u0c, PhotoMenuControlViewModel photoMenuControlViewModel, qlc qlc) {
        super(0);
        this.$flags = u0c;
        this.this$0 = photoMenuControlViewModel;
        this.$this_calcSupportedActions = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z = true;
        this.$flags.b(NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS);
        PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
        qlc qlc = this.$this_calcSupportedActions;
        a aVar = new a(this.$flags);
        photoMenuControlViewModel.getClass();
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(aVar, "supports");
        if (((Boolean) photoMenuControlViewModel.D.getValue()).booleanValue()) {
            Boolean r = photoMenuControlViewModel.r();
            if (r == null || (!r.booleanValue())) {
                z = false;
            }
            if (!z) {
                GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
                CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(photoMenuControlViewModel.c);
                long n = qlc.n();
                p5g p5g = p5g.INSTANCE;
                q5g q5g = new q5g(aVar);
                gifSynthesisSpecificationChecker.getClass();
                GifSynthesisSpecificationChecker.b(viewModelScope, n, p5g, q5g);
            }
        }
    }
}
