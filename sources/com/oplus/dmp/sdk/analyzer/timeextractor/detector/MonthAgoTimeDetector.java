package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.util.Pair;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerInfo;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class MonthAgoTimeDetector extends AbstractTimeDetector {
    private static final Pattern MONTH_AGO_PATTERN = Pattern.compile("(十[一二]|1[0-2]|[1-9一二三四五六七八九十])月前");
    private static final String TAG = "MonthAgoTimeDetector";

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Logger.d(TAG, "entry onDetect", new Object[0]);
        Matcher matcher = MONTH_AGO_PATTERN.matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            TimeNerInfo timeNerInfo = new TimeNerInfo(group);
            String str2 = TAG;
            Logger.d(str2, lda.b("matcher result : ", group), new Object[0]);
            String group2 = matcher.group(1);
            Map<String, Integer> map = AbstractTimeDetector.CHN_NUM_MAP;
            if (!map.containsKey(group2)) {
                Logger.w(str2, "wrong regex pattern in processPastedMonthPattern! just skip and return original query", new Object[0]);
            } else {
                timeNerInfo.setMonthRange(new Pair<>(1, Integer.valueOf(map.get(group2).intValue())));
                timeNerCollection.addTimeNerInfo(timeNerInfo);
            }
        }
        return matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
    }
}
