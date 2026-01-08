package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SolutionDecoder.kt */
/* loaded from: classes8.dex */
public final class wzk extends Lambda implements Function1<Function0<? extends String>, Unit> {
    public static final wzk INSTANCE = new wzk();

    /* compiled from: SolutionDecoder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Function0<String> $msgScope;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<String> function0) {
            super(0);
            this.$msgScope = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return k35.a("[onStartTag] ", this.$msgScope.invoke());
        }
    }

    public wzk() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends String> function0) {
        invoke((Function0<String>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "msgScope");
        cj.d("SolutionDecoder(v2)", null, new a(function0), 2);
    }
}
