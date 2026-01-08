package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class x3g extends Lambda implements Function0<Unit> {
    final /* synthetic */ u0c $flags;
    final /* synthetic */ qlc $this_calcSupportedActions;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $this_calcSupportedActions;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc) {
            super(0);
            this.$this_calcSupportedActions = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldSupportOlivePhoto] olive video not supported by platform, mediaId: " + this.$this_calcSupportedActions.F();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x3g(u0c u0c, PhotoMenuControlViewModel photoMenuControlViewModel, qlc qlc) {
        super(0);
        this.$flags = u0c;
        this.this$0 = photoMenuControlViewModel;
        this.$this_calcSupportedActions = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$flags.b(562949953421312L);
        if (((Boolean) this.this$0.D.getValue()).booleanValue()) {
            Boolean r = this.this$0.r();
            if (!(r != null && !(r.booleanValue() ^ true))) {
                PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
                qlc qlc = this.$this_calcSupportedActions;
                photoMenuControlViewModel.getClass();
                Boolean computeIfAbsent = photoMenuControlViewModel.Y.computeIfAbsent(Integer.valueOf(qlc.F()), new ue0(new u4g(qlc), 1));
                Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
                if (computeIfAbsent.booleanValue()) {
                    this.$flags.b(17592186044416L);
                } else {
                    kg8.c("PhotoMenuControlViewModel", 3, new a(this.$this_calcSupportedActions));
                }
            }
        }
    }
}
