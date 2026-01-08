package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DnsServerHostGet.kt */
/* loaded from: classes6.dex */
public final class wp5 extends Lambda implements Function0<List<? extends String>> {
    final /* synthetic */ wb7 $env;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wp5(wb7 wb7) {
        super(0);
        this.$env = wb7;
    }

    /* Return type fixed from 'java.util.List<java.lang.String>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends String> invoke() {
        String str = syj.f10138a;
        wb7 wb7 = this.$env;
        Intrinsics.checkNotNullParameter(wb7, "env");
        if (wb7.b && wb7.f11631a) {
            try {
                return StringsKt__StringsKt.split$default(jl7.b, new String[]{","}, false, 0, 6, (Object) null);
            } catch (Throwable unused) {
            }
        }
        return new ArrayList();
    }
}
