package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseNotionEngine.kt */
/* loaded from: classes4.dex */
public final class js1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ fx2<h5j> $reference;
    final /* synthetic */ ks1 this$0;

    /* compiled from: BaseNotionEngine.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function1<h5j, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h5j h5j) {
            invoke(h5j);
            return Unit.INSTANCE;
        }

        public final void invoke(h5j h5j) {
            if (h5j != null) {
                h5j.a(-1000, o8l.a(-1000));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public js1(fx2<h5j> fx2, ks1 ks1) {
        super(0);
        this.$reference = fx2;
        this.this$0 = ks1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$reference.a(a.INSTANCE, true);
        synchronized (this.this$0) {
        }
    }
}
