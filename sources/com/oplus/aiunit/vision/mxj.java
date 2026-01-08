package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectDBOperation.kt */
/* loaded from: classes9.dex */
public final class mxj extends Lambda implements Function1<StringBuilder, Unit> {
    public static final mxj INSTANCE = new mxj();

    /* compiled from: SeniorSelectDBOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<StringBuilder, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
            invoke(sb);
            return Unit.INSTANCE;
        }

        public final void invoke(StringBuilder sb) {
            Intrinsics.checkNotNullParameter(sb, "$this$appendBracket");
            sb.append("media_type = 3");
            sb.append(" AND ");
            sb.append("senior_result IS NOT NULL");
            sb.append(" AND ");
            StringBuilder sb2 = new StringBuilder("senior_result_version = ");
            qxj.f9206a.getClass();
            sb2.append(w07.n(qxj.c()));
            sb.append(sb2.toString());
        }
    }

    /* compiled from: SeniorSelectDBOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<StringBuilder, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
            invoke(sb);
            return Unit.INSTANCE;
        }

        public final void invoke(StringBuilder sb) {
            Intrinsics.checkNotNullParameter(sb, "$this$appendBracket");
            sb.append("media_type = 1");
            sb.append(" AND ");
            sb.append("senior_result IS NOT NULL");
            sb.append(" AND ");
            StringBuilder sb2 = new StringBuilder("senior_result_version = ");
            qxj.f9206a.getClass();
            sb2.append(w07.n(qxj.a()));
            sb.append(sb2.toString());
        }
    }

    public mxj() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(StringBuilder sb) {
        invoke(sb);
        return Unit.INSTANCE;
    }

    public final void invoke(StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "$this$bracket");
        w07.a(sb, a.INSTANCE);
        sb.append(" OR ");
        w07.a(sb, b.INSTANCE);
    }
}
