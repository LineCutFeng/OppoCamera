package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.text.TextUtils;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class RecentWeekDetector extends AbstractTimeDetector {
    private static final Pattern LAST_WEEK_PATTERN = Pattern.compile("([上这下])+个?((礼拜)|(周)|(星期))");
    private static final int SEX_DAY = 6;
    private static final String TAG = "RecentWeekDetector";

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        boolean z;
        Matcher matcher = LAST_WEEK_PATTERN.matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            Logger.d(TAG, lda.b("matcher result : ", group), new Object[0]);
            int i = 1;
            String group2 = matcher.group(1);
            if (!TextUtils.isEmpty(group2)) {
                Logger.d(TAG, lda.b("matchedDayStr = ", group2), new Object[0]);
                group2.getClass();
                switch (group2.hashCode()) {
                    case 19978:
                        if (group2.equals("上")) {
                            z = false;
                            break;
                        }
                        z = true;
                        break;
                    case 19979:
                        if (group2.equals("下")) {
                            z = true;
                            break;
                        }
                        z = true;
                        break;
                    case 36825:
                        if (group2.equals("这")) {
                            z = true;
                            break;
                        }
                        z = true;
                        break;
                    default:
                        z = true;
                        break;
                }
                switch (z) {
                    case false:
                        i = -1;
                        break;
                    case true:
                        break;
                    default:
                        i = 0;
                        break;
                }
                Logger.d(TAG, bic.a("weekNumber = ", i), new Object[0]);
                Calendar instance = Calendar.getInstance();
                instance.add(3, i);
                if (instance.getFirstDayOfWeek() != 2) {
                    Logger.d(TAG, "current calendar , first day of week is not monday", new Object[0]);
                    instance.setFirstDayOfWeek(2);
                }
                instance.set(7, 2);
                Calendar calendar = (Calendar) instance.clone();
                calendar.add(6, 6);
                timeNerCollection.addTimeNerInfo(group, instance, calendar);
            }
        }
        return matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
    }
}
