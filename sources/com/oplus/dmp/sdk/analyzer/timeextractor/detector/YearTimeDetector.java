package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.text.TextUtils;
import android.util.Pair;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerInfo;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.dmp.sdk.common.utils.StringUtils;
import java.util.Calendar;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class YearTimeDetector extends AbstractTimeDetector {
    private static final int HUNDRED = 100;
    private static final String NUMBER_STR = "[0-9零一二两三四五六七八九十]";
    private static final String TAG = "YearTimeDetector";
    private static final String REGEX = "([0-9零一二两三四五六七八九十]{4})年*|([0-9零一二两三四五六七八九十]{1,3})年|[去前今]年";
    private static final Pattern YEAR_PATTERN = Pattern.compile(REGEX);
    private static final Pattern YEAR_PATTERN_FULL_NUMBER = Pattern.compile("^(\\d{4})$");

    private void dealYear(int i, StringBuilder sb, int i2, int i3) {
        if (i % i3 < i2) {
            sb.insert(0, (i / i3) - 1);
        } else {
            sb.insert(0, i / i3);
        }
    }

    private int getYearNumber(Matcher matcher, int i) {
        StringBuilder sb = new StringBuilder();
        String group = matcher.group(1);
        if (TextUtils.isEmpty(group)) {
            group = matcher.group(2);
        }
        if (TextUtils.isEmpty(group)) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= group.length()) {
                break;
            }
            int i3 = i2 + 1;
            String substring = group.substring(i2, i3);
            Map<String, Integer> map = AbstractTimeDetector.CHN_NUM_MAP;
            if (!map.containsKey(substring)) {
                Logger.w(TAG, lda.b("CHN_NUM_MAP exclude : ", substring), new Object[0]);
                break;
            }
            sb.append(map.get(substring));
            i2 = i3;
        }
        if (sb.length() == 0) {
            Logger.w(TAG, "yearNum string is empty", new Object[0]);
            return -1;
        }
        int parseInt = Integer.parseInt(sb.toString());
        if (sb.length() == 2) {
            dealYear(i, sb, parseInt, 100);
        }
        return Integer.parseInt(sb.toString());
    }

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Matcher matcher;
        Logger.d(TAG, "entry onDetect", new Object[0]);
        if (StringUtils.isNumeric(str)) {
            matcher = YEAR_PATTERN_FULL_NUMBER.matcher(str);
        } else {
            matcher = YEAR_PATTERN.matcher(str);
        }
        Calendar instance = Calendar.getInstance();
        while (matcher.find()) {
            String group = matcher.group();
            Logger.d(TAG, lda.b("matcher result : ", group), new Object[0]);
            TimeNerInfo timeNerInfo = new TimeNerInfo(group);
            int i = instance.get(1);
            group.getClass();
            group.hashCode();
            char c = 65535;
            switch (group.hashCode()) {
                case 649450:
                    if (group.equals("今年")) {
                        c = 0;
                        break;
                    }
                    break;
                case 677319:
                    if (group.equals("前年")) {
                        c = 1;
                        break;
                    }
                    break;
                case 688665:
                    if (group.equals("去年")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    break;
                case 1:
                    i -= 2;
                    break;
                case 2:
                    i--;
                    break;
                default:
                    i = getYearNumber(matcher, i);
                    if (-1 != i) {
                        break;
                    } else {
                        continue;
                    }
            }
            timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(i), Integer.valueOf(i)));
            timeNerCollection.addTimeNerInfo(timeNerInfo);
        }
        return matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
    }
}
