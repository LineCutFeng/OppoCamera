package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.text.TextUtils;
import android.util.Pair;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerInfo;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class YearMonthTimeDetector extends AbstractTimeDetector {
    private static final String TAG = "YearMonthTimeDetector";
    private static final String REGEX = "(?<!\\d)(\\d{4})\\s*[-./年]?\\s*((10|11|12)|(0?(1|2|3|4|5|6|7|8|9)))\\s*月?(?!\\d)";
    private static final Pattern YEAR_MONTH_DAY_BY_SEPARATOR_PATTERN = Pattern.compile(REGEX);

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Matcher matcher = YEAR_MONTH_DAY_BY_SEPARATOR_PATTERN.matcher(str);
        while (matcher.find()) {
            if (matcher.groupCount() > 1) {
                try {
                    String group = matcher.group(1);
                    if (!TextUtils.isEmpty(group)) {
                        int parseInt = Integer.parseInt(group);
                        String group2 = matcher.group(2);
                        if (!TextUtils.isEmpty(group2)) {
                            int parseInt2 = Integer.parseInt(group2);
                            TimeNerInfo timeNerInfo = new TimeNerInfo(matcher.group());
                            timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(parseInt), Integer.valueOf(parseInt)));
                            timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(parseInt2), Integer.valueOf(parseInt2)));
                            timeNerCollection.addTimeNerInfo(timeNerInfo);
                        }
                    }
                } catch (NumberFormatException unused) {
                    Logger.i(TAG, "Parse yearMonthDayWithSeparatorPattern to Integer failed", new Object[0]);
                }
            }
        }
        return matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
    }
}
