package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class r0g extends Lambda implements Function1<String, Boolean> {
    final /* synthetic */ Function1<Function0<String>, Unit> $debugLog;
    final /* synthetic */ h0g this$0;

    /* compiled from: PhotoLnSTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[processShortLongEvent] shouldIgnoreVideo true : res is not prepared.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<java.lang.String>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0g(h0g h0g, Function1<? super Function0<String>, Unit> function1) {
        super(1);
        this.this$0 = h0g;
        this.$debugLog = function1;
    }

    public final Boolean invoke(String str) {
        if (!t0d.n(str)) {
            return Boolean.FALSE;
        }
        qch value = this.this$0.b.U().h.getValue();
        boolean z = false;
        if (value != null && value.g) {
            z = true;
        }
        if (z || this.this$0.b.U().D.e.o()) {
            return Boolean.TRUE;
        }
        if (this.this$0.b.U().p()) {
            return Boolean.FALSE;
        }
        this.$debugLog.invoke(a.INSTANCE);
        return Boolean.TRUE;
    }
}
