package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformParam.kt */
/* loaded from: classes9.dex */
public final class l1b {

    /* renamed from: a  reason: collision with root package name */
    public final int f6583a;
    public final int b;
    public final boolean c;
    public final Lazy d;

    /* compiled from: TransformParam.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ boolean $gammaEnable;
        final /* synthetic */ boolean $lutEnable;
        final /* synthetic */ boolean $sharpenEnable;
        final /* synthetic */ l1b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2, boolean z3, l1b l1b) {
            super(0);
            this.$gammaEnable = z;
            this.$lutEnable = z2;
            this.$sharpenEnable = z3;
            this.this$0 = l1b;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = 0;
            int i2 = (this.$gammaEnable ? 1 : 0) | (this.$lutEnable ? 2 : 0) | (this.$sharpenEnable ? 4 : 0);
            if (this.this$0.c) {
                i = 8;
            }
            return Integer.valueOf(i2 | i);
        }
    }

    public l1b(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f6583a = i;
        this.b = i2;
        this.c = z4;
        this.d = LazyKt.lazy(new a(z, z2, z3, this));
    }
}
