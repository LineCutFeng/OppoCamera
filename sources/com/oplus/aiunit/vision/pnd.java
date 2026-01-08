package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: OCarEngine.kt */
/* loaded from: classes4.dex */
public final class pnd extends Lambda implements Function0<Unit> {
    final /* synthetic */ fx2<t3j> $reference;

    /* compiled from: OCarEngine.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function1<t3j, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t3j t3j) {
            invoke(t3j);
            return Unit.INSTANCE;
        }

        public final void invoke(t3j t3j) {
            if (t3j != null) {
                new Bundle();
                t3j.a(-1, "");
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pnd(fx2<t3j> fx2) {
        super(0);
        this.$reference = fx2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$reference.a(a.INSTANCE, true);
        synchronized (qnd.j) {
        }
    }
}
