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
public class MonthTimeDetector extends AbstractTimeDetector {
    private static final String TAG = "MonthTimeDetector";
    private static final String MONTH_REGEX = "((1二)|(十2)|(十二)|(12)|(1一)|(十一)|(十1)|(11)|(十)|(10)|([0零])|([0零]?[1-9一二三四五六七八九]))个?月";
    private static final Pattern MONTH_PATTERN = Pattern.compile(MONTH_REGEX);

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Logger.d(TAG, "entry onDetect", new Object[0]);
        Matcher matcher = MONTH_PATTERN.matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            TimeNerInfo timeNerInfo = new TimeNerInfo(group);
            Logger.d(TAG, lda.b("matcher result : ", group), new Object[0]);
            String group2 = matcher.group(1);
            StringBuilder sb = new StringBuilder();
            Map<String, Integer> map = AbstractTimeDetector.CHN_NUM_MAP;
            if (map.containsKey(group2)) {
                Integer num = map.get(group2);
                timeNerInfo.setMonthRange(new Pair<>(num, num));
                timeNerCollection.addTimeNerInfo(timeNerInfo);
            } else {
                int i = 0;
                while (true) {
                    if (i >= group2.length()) {
                        break;
                    }
                    int i2 = i + 1;
                    String substring = group2.substring(i, i2);
                    Map<String, Integer> map2 = AbstractTimeDetector.CHN_NUM_MAP;
                    if (!map2.containsKey(substring)) {
                        Logger.w(TAG, lda.b("now CHN_NUM_MAP do not support matchedMonthStr: ", substring), new Object[0]);
                        break;
                    }
                    sb.append(map2.get(substring));
                    i = i2;
                }
                if (sb.length() == 0) {
                    Logger.w(TAG, "monthNum string is empty", new Object[0]);
                } else {
                    Integer valueOf = Integer.valueOf(sb.toString());
                    if (valueOf != null) {
                        timeNerInfo.setMonthRange(new Pair<>(valueOf, valueOf));
                        timeNerCollection.addTimeNerInfo(timeNerInfo);
                    }
                }
            }
        }
        return matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
    }
}
