package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

/* compiled from: QuerySceneData.kt */
/* loaded from: classes7.dex */
public final class jbi extends Lambda implements Function1<MatchResult, String> {
    public static final jbi INSTANCE = new jbi();

    public jbi() {
        super(1);
    }

    public final String invoke(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return matchResult.getValue();
    }
}
