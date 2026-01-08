package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q03;
import com.oplus.andes.photos.kit.monitor.DumpStage;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrSemanticResponseFilter.kt */
/* loaded from: classes7.dex */
public final class evd extends Lambda implements Function0<Unit> {
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ dvd $response;
    final /* synthetic */ gvd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public evd(gvd gvd, dvd dvd, bbi bbi) {
        super(0);
        this.this$0 = gvd;
        this.$response = dvd;
        this.$parseData = bbi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gvd gvd = this.this$0;
        dvd dvd = this.$response;
        bbi bbi = this.$parseData;
        gvd.getClass();
        List<String> list = st0.f10066a;
        Lazy<avd> lazy = avd.f;
        float a2 = lazy.getValue().a();
        Lazy<q03> lazy2 = q03.e;
        float b = q03.b.a().b();
        float a3 = lazy.getValue().a();
        int i = ng1.f7584a;
        DumpStage dumpStage = DumpStage.FILTER;
        String a4 = v83.a(dvd.getClass().getSimpleName(), "(", dvd.b, ")");
        StringBuilder a5 = d0f.a("threshold = ", a2, ",captionThreshold = ", b, ",ocrThreshold = ");
        a5.append(a3);
        ng1.b(dumpStage, a4, a5.toString(), new fvd(dvd, bbi, b, a3, gvd, a2));
    }
}
