package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DnsNearX.kt */
/* loaded from: classes6.dex */
public final class ip5 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f5585a = LazyKt.lazy(new a(this));
    public final qx9 b;

    /* compiled from: DnsNearX.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<j0c> {
        final /* synthetic */ ip5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ip5 ip5) {
            super(0);
            this.this$0 = ip5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.b.h;
        }
    }

    public ip5(qx9 qx9) {
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        this.b = qx9;
    }
}
