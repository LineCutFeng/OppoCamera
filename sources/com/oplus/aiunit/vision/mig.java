package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOutputChannelsViewModel.kt */
/* loaded from: classes8.dex */
public final class mig extends Lambda implements Function0<vkg> {
    final /* synthetic */ nig this$0;

    /* compiled from: PhotoOutputChannelsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<gea> {
        final /* synthetic */ nig this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(nig nig) {
            super(0);
            this.this$0 = nig;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gea invoke() {
            ema ema = (ema) this.this$0.j.getValue();
            if (ema != null) {
                return ema.c4();
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mig(nig nig) {
        super(0);
        this.this$0 = nig;
    }

    @Override // kotlin.jvm.functions.Function0
    public final vkg invoke() {
        nig nig = this.this$0;
        return new vkg(nig.c, new a(nig));
    }
}
