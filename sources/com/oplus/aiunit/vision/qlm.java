package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackBalanceManager.kt */
/* loaded from: classes11.dex */
public final class qlm extends Lambda implements Function2<Long, Integer, Unit> {
    final /* synthetic */ tlm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qlm(tlm tlm) {
        super(2);
        this.this$0 = tlm;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
        invoke(l.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, int i) {
        tlm tlm = this.this$0;
        if (tlm.b <= 0) {
            tlm.b = l8k.c(tlm.c).getLong("balance_last_upload_time");
        }
        long abs = Math.abs(j - tlm.b);
        boolean z = abs > this.this$0.e.g();
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        sb.append(this.this$0.c);
        sb.append("] checkBalanceUpload lastUploadTime=");
        tlm tlm2 = this.this$0;
        if (tlm2.b <= 0) {
            tlm2.b = l8k.c(tlm2.c).getLong("balance_last_upload_time");
        }
        sb.append(tlm2.b);
        ogc.b(sb, ", interval =", abs, ", isTimeToUpload=");
        sb.append(z);
        i0c.b(i0c, "TrackBalanceContext", sb.toString(), null, 12);
        if (z) {
            tlm tlm3 = this.this$0;
            long j2 = tlm3.c;
            new kk1(j2, tlm3.d, tlm3.e, new ik1(j2)).run();
        }
    }
}
