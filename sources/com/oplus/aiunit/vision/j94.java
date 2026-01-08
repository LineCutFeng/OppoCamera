package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.z84;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class j94 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ z84 this$0;

    /* compiled from: CollageExportViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(0);
            this.$progress = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyExporting][exporting] onProgressChanged:" + this.$progress;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j94(z84 z84) {
        super(1);
        this.this$0 = z84;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        kg8.c("CollageExportViewModel", 3, new a(f));
        this.this$0.c.setValue(new z84.a.C0594a((int) (f * ((float) 100))));
    }
}
