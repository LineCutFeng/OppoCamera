package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveParamManager.kt */
/* loaded from: classes8.dex */
public final class v0e {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11058a = LazyKt.lazy(new b(this));
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: OliveParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Long> {
        final /* synthetic */ v0e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(v0e v0e) {
            super(0);
            this.this$0 = v0e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(v0e.a(this.this$0, "int_olive_clip_play_position_max_limit_in_ms"));
        }
    }

    /* compiled from: OliveParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Long> {
        final /* synthetic */ v0e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v0e v0e) {
            super(0);
            this.this$0 = v0e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(v0e.a(this.this$0, "int_normal_olive_played_threshold_time_for_lns_show_ms"));
        }
    }

    public static final long a(v0e v0e, String str) {
        long j;
        v0e.getClass();
        Integer num = null;
        Object c = po3.c(po3.f8587a, "module_olive", str, null, 12);
        if (c instanceof Integer) {
            num = (Integer) c;
        }
        if (num != null) {
            j = (long) num.intValue();
        } else {
            j = 700;
        }
        return Math.max(j, 700L);
    }
}
