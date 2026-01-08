package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.util.Pair;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerInfo;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RecentDayTimeDetector extends AbstractTimeDetector {
    private static final int MONTH_DAYS = 30;
    private static final Pattern RECENT_DAY_PATTERN;
    private static final int THREE = 3;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "RecentDayTimeDetector";

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("RecentDayTimeDetector", "getSimpleName(...)");
        Pattern compile = Pattern.compile("([前昨今明后]|大后|大前)天|最近");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        RECENT_DAY_PATTERN = compile;
    }

    private final TimeNerInfo processRecentMatch(String str) {
        TimeNerInfo timeNerInfo = new TimeNerInfo(str);
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.add(6, -30);
        timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance2.get(5)), Integer.valueOf(instance.get(5))));
        timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance2.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
        timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance2.get(1)), Integer.valueOf(instance.get(1))));
        return timeNerInfo;
    }

    @Override // com.oplus.dmp.sdk.analyzer.timeextractor.detector.AbstractTimeDetector
    public String onDetect(String str, TimeNerCollection timeNerCollection) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        Intrinsics.checkNotNullParameter(timeNerCollection, "timeNerCollection");
        Logger.d(TAG, "entry onDetect", new Object[0]);
        Matcher matcher = RECENT_DAY_PATTERN.matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            String str2 = TAG;
            Logger.d(str2, lda.b("matcher result : ", group), new Object[0]);
            if (Intrinsics.areEqual(group, "最近")) {
                Intrinsics.checkNotNull(group);
                timeNerCollection.addTimeNerInfo(processRecentMatch(group));
            } else {
                TimeNerInfo timeNerInfo = new TimeNerInfo(group);
                Calendar instance = Calendar.getInstance();
                if (group != null) {
                    switch (group.hashCode()) {
                        case 648095:
                            if (group.equals("今天")) {
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 675964:
                            if (group.equals("前天")) {
                                instance.add(5, -2);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 689883:
                            if (group.equals("后天")) {
                                instance.add(5, 2);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 832731:
                            if (group.equals("明天")) {
                                instance.add(5, 1);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 833537:
                            if (group.equals("昨天")) {
                                instance.add(5, -1);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 22608867:
                            if (group.equals("大前天")) {
                                instance.add(5, -3);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                        case 22622786:
                            if (group.equals("大后天")) {
                                instance.add(5, 3);
                                timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(5))));
                                timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(2) + 1)));
                                timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(1))));
                                timeNerCollection.addTimeNerInfo(timeNerInfo);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                Logger.w(str2, lda.b("now do not support matchedDayStr: ", group), new Object[0]);
            }
        }
        String replaceAll = matcher.replaceAll(TimeNerCollection.TIME_SPLIT_SYMBOL);
        Intrinsics.checkNotNullExpressionValue(replaceAll, "replaceAll(...)");
        return replaceAll;
    }
}
