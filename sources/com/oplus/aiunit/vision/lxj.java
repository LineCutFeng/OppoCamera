package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectDBOperation.kt */
/* loaded from: classes9.dex */
public final class lxj extends Lambda implements Function1<StringBuilder, Unit> {
    final /* synthetic */ String $seniorResultVersion;
    final /* synthetic */ int $type;

    /* compiled from: SeniorSelectDBOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<StringBuilder, Unit> {
        final /* synthetic */ String $seniorResultVersion;

        /* compiled from: SeniorSelectDBOperation.kt */
        /* renamed from: com.oplus.aiunit.vision.lxj$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0317a extends Lambda implements Function1<StringBuilder, Unit> {
            final /* synthetic */ String $seniorResultVersion;

            /* compiled from: SeniorSelectDBOperation.kt */
            /* renamed from: com.oplus.aiunit.vision.lxj$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0318a extends Lambda implements Function1<StringBuilder, Unit> {
                final /* synthetic */ String $seniorResultVersion;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0318a(String str) {
                    super(1);
                    this.$seniorResultVersion = str;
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
                    sb.append("senior_result IS NOT NULL");
                    sb.append(" AND ");
                    sb.append("senior_result_version = " + w07.n(this.$seniorResultVersion));
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0317a(String str) {
                super(1);
                this.$seniorResultVersion = str;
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
                sb.append(" SELECT _data FROM senior_media");
                sb.append(" WHERE ");
                w07.a(sb, new C0318a(this.$seniorResultVersion));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.$seniorResultVersion = str;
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
            sb.append("local_media._data");
            sb.append(" NOT IN ");
            w07.a(sb, new C0317a(this.$seniorResultVersion));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lxj(int i, String str) {
        super(1);
        this.$type = i;
        this.$seniorResultVersion = str;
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
        sb.append("media_type = " + this.$type);
        sb.append(" AND ");
        w07.a(sb, new a(this.$seniorResultVersion));
    }
}
