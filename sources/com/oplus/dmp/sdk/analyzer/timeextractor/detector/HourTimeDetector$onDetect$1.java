package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;

/* loaded from: classes5.dex */
public final class HourTimeDetector$onDetect$1 extends Lambda implements Function1<MatchResult, CharSequence> {
    public static final HourTimeDetector$onDetect$1 INSTANCE = new HourTimeDetector$onDetect$1();

    public HourTimeDetector$onDetect$1() {
        super(1);
    }

    public final CharSequence invoke(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return TimeNerCollection.TIME_SPLIT_SYMBOL;
    }
}
