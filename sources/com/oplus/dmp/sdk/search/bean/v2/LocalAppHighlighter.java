package com.oplus.dmp.sdk.search.bean.v2;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LocalAppHighlighter extends Highlighter {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LocalAppHighlighter(String str) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "field");
        super.setField(str);
    }
}
