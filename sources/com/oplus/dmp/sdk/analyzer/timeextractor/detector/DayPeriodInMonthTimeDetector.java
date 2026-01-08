package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class DayPeriodInMonthTimeDetector extends AbstractTimeDetector {
    private static final Pattern DAY_PERIOD_IN_MONTH_PATTERN = Pattern.compile("(十[一二]|1[0-2]|[1-9一二三四五六七八九十])月份*([上中下]旬|[初末])");
    private static final int ONE = 1;
    private static final String TAG = "DayPeriodInMonthTimeDetector";
    private static final int TEN = 10;
    private static final int THIRTY_ONE = 31;
    private static final int TWENTY = 20;

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008d, code lost:
        if (r5.equals("中") == false) goto L_0x00a8;
     */
    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String onDetect(java.lang.String r8, com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection r9) {
        /*
        // Method dump skipped, instructions count: 302
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.dmp.sdk.analyzer.timeextractor.detector.DayPeriodInMonthTimeDetector.onDetect(java.lang.String, com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection):java.lang.String");
    }
}
