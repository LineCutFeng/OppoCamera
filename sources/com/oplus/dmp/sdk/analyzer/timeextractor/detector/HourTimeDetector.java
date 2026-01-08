package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.util.Pair;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerInfo;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* loaded from: classes5.dex */
public final class HourTimeDetector extends AbstractTimeDetector {
    private final TimeNerInfo setTimeNerInfo(String str) {
        Pair<Integer, Integer> pair = (Pair) HourTimeDetectorKt.timeMap.get(str);
        if (pair == null) {
            Logger.e("HourTimeDetector", eq.a(str, " not found in timeMap"), new Object[0]);
            return null;
        }
        TimeNerInfo timeNerInfo = new TimeNerInfo(str);
        timeNerInfo.setHourRange(pair);
        return timeNerInfo;
    }

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        Intrinsics.checkNotNullParameter(timeNerCollection, "timeNerCollection");
        Logger.d("HourTimeDetector", "onDetect", new Object[0]);
        for (MatchResult matchResult : Regex.findAll$default(HourTimeDetectorKt.hourRegex, str, 0, 2, null)) {
            Logger.d("HourTimeDetector", lda.b("matcher result : ", matchResult.getValue()), new Object[0]);
            TimeNerInfo timeNerInfo = setTimeNerInfo(matchResult.getValue());
            if (timeNerInfo != null) {
                timeNerCollection.addTimeNerInfo(timeNerInfo);
            }
        }
        return HourTimeDetectorKt.hourRegex.replace(str, HourTimeDetector$onDetect$1.INSTANCE);
    }
}
