package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdjustVM.kt */
@SourceDebugExtension({"SMAP\nAdjustVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM$videoFrameRetriever$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,685:1\n1#2:686\n*E\n"})
/* loaded from: classes11.dex */
public final class vv extends Lambda implements Function0<opa> {
    final /* synthetic */ AdjustVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vv(AdjustVM adjustVM) {
        super(0);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.jvm.functions.Function0
    public final opa invoke() {
        AdjustVM adjustVM = this.this$0;
        Lazy<String> lazy = AdjustVM.n;
        ipa C = adjustVM.C();
        if (C == null) {
            return null;
        }
        if (C.b0()) {
            C = null;
        }
        if (C != null) {
            return this.this$0.f15704a.l(C.O0());
        }
        return null;
    }
}
