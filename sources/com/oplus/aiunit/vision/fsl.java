package com.oplus.aiunit.vision;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TableMonitor.kt */
/* loaded from: classes9.dex */
public final class fsl extends Lambda implements Function0<Unit> {
    final /* synthetic */ mrl this$0;

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[registerContentObserver] onchange";
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.k() + ".diffParseHandler.sendEmptyMessage";
        }
    }

    /* compiled from: TableMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ mrl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mrl mrl) {
            super(0);
            this.this$0 = mrl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ((Handler) this.this$0.f.getValue()).removeMessages(0);
            ((Handler) this.this$0.f.getValue()).sendEmptyMessage(0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fsl(mrl mrl) {
        super(0);
        this.this$0 = mrl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.c(this.this$0.k(), 3, a.INSTANCE);
        qi8.c(new b(this.this$0), new c(this.this$0));
    }
}
