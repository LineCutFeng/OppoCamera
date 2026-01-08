package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Metadata.kt */
/* loaded from: classes8.dex */
public final class pyc extends Lambda implements Function1<String, CharSequence> {
    final /* synthetic */ qyc $this_contentToString;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pyc(qyc qyc) {
        super(1);
        this.$this_contentToString = qyc;
    }

    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        Object a2 = this.$this_contentToString.a(str);
        return str + "=" + a2;
    }
}
