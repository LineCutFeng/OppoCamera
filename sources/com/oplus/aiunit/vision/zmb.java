package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: LiftAndShiftParamManager.kt */
/* loaded from: classes8.dex */
public final class zmb {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13057a = LazyKt.lazy(new a(this));

    /* compiled from: LiftAndShiftParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Long> {
        final /* synthetic */ zmb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zmb zmb) {
            super(0);
            this.this$0 = zmb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            this.this$0.getClass();
            Integer num = null;
            Object c = po3.c(po3.f8587a, "module_lift_and_shift", "int_normal_short_long_press_time_out_ms", null, 12);
            if (c instanceof Integer) {
                num = (Integer) c;
            }
            long j = 200;
            if (num != null) {
                j = RangesKt.coerceAtLeast((long) num.intValue(), 200L);
            }
            return Long.valueOf(j);
        }
    }
}
