package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SearchInfoManager.kt */
/* loaded from: classes7.dex */
public final class yjj {
    public static final Lazy<yjj> b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public gg8 f12580a;

    /* compiled from: SearchInfoManager.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<yjj> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final yjj invoke() {
            return new yjj();
        }
    }

    /* compiled from: SearchInfoManager.kt */
    /* loaded from: classes7.dex */
    public static final class b {
        public static yjj a() {
            return yjj.b.getValue();
        }
    }

    public static final yjj a() {
        return b.a();
    }

    public final void b(zlj zlj, y8l y8l, p8l p8l, long j, String str) {
        av0 av0;
        Intrinsics.checkNotNullParameter(zlj, "searchStep");
        Intrinsics.checkNotNullParameter(y8l, "stepStatus");
        Intrinsics.checkNotNullParameter(p8l, "statusInner");
        Intrinsics.checkNotNullParameter(str, "info");
        if (this.f12580a != null) {
            synchronized (q0m.f8771a) {
                av0 = q0m.b.get();
                if (av0 == null) {
                    av0 = new av0(0);
                }
            }
            Intrinsics.checkNotNullParameter(zlj, "searchStep");
            Intrinsics.checkNotNullParameter(y8l, "stepStatus");
            Intrinsics.checkNotNullParameter(p8l, "statusInner");
            av0.f2098a = zlj;
            av0.b = y8l;
            av0.c = p8l;
            av0.d = j;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            av0.e = str;
            Intrinsics.checkNotNullParameter(av0, "searchInfo");
            StringBuilder sb = new StringBuilder("[onSearch] info:");
            sb.append(av0.e);
            sb.append(", step:");
            sb.append(av0.f2098a);
            sb.append(", stepStatus:");
            sb.append(av0.b);
            sb.append(", statusInner:");
            sb.append(av0.c);
            sb.append(", costTime:");
            x63.b(sb, av0.d, "Search.SearchImpl", null);
        }
    }
}
