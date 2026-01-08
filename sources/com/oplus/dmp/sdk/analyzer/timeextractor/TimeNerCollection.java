package com.oplus.dmp.sdk.analyzer.timeextractor;

import android.text.TextUtils;
import android.util.Pair;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.u61;
import com.oplus.dmp.sdk.analyzer.timeextractor.TimeNerCollection;
import com.oplus.dmp.sdk.common.log.Logger;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes5.dex */
public class TimeNerCollection {
    private static final String TAG = "TimeNerCollection";
    public static final char TIME_SPLIT_CHAR = 31;
    public static final String TIME_SPLIT_SYMBOL = "\u001f";
    private String mMatchedQuery;
    private final String mOriQuery;
    private final List<TimeEntity> mTimeNerInfos = new ArrayList();
    private List<Pair<String, Boolean>> mExtractedQuery = new ArrayList();

    public TimeNerCollection(String str) {
        this.mOriQuery = str;
        this.mMatchedQuery = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int lambda$dealWith$0(Pair pair, Pair pair2) {
        return this.mOriQuery.indexOf((String) pair.first) - this.mOriQuery.indexOf((String) pair2.first);
    }

    public void addTimeNerInfo(TimeNerInfo timeNerInfo) {
        String str = TAG;
        Logger.d(str, "entry addTimeNerInfo=" + timeNerInfo.toString(), new Object[0]);
        if (timeNerInfo.isValid()) {
            this.mTimeNerInfos.add(new TimeEntity(timeNerInfo.getEntity(), timeNerInfo));
        } else {
            Logger.d(str, "timeNerInfo is invalid", new Object[0]);
        }
    }

    public void dealWith() {
        this.mExtractedQuery.clear();
        String[] split = this.mMatchedQuery.split(TIME_SPLIT_SYMBOL);
        if (split != null) {
            for (String str : split) {
                if (!TextUtils.equals(str, TIME_SPLIT_SYMBOL) && !TextUtils.isEmpty(str)) {
                    this.mExtractedQuery.add(new Pair<>(str, Boolean.FALSE));
                }
            }
        }
        for (TimeEntity timeEntity : this.mTimeNerInfos) {
            this.mExtractedQuery.add(new Pair<>(timeEntity.getSubStr(), Boolean.TRUE));
        }
        Collections.sort(this.mExtractedQuery, new Comparator() { // from class: com.oplus.aiunit.vision.fam
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TimeNerCollection.this.lambda$dealWith$0((Pair) obj, (Pair) obj2);
            }
        });
        this.mMatchedQuery = this.mMatchedQuery.replaceAll(TIME_SPLIT_SYMBOL, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
    }

    public List<Pair<String, Boolean>> getExtractedQuery() {
        return this.mExtractedQuery;
    }

    public String getMatchedQuery() {
        return this.mMatchedQuery;
    }

    public String getOriQuery() {
        return this.mOriQuery;
    }

    public List<TimeEntity> getTimeNerInfos() {
        return this.mTimeNerInfos;
    }

    public void refreshMatchedQuery(String str) {
        Logger.d(TAG, "entry refreshMatchedQuery new mMatchedQuery:%s", Logger.pii(str));
        this.mMatchedQuery = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TimeNerCollection{mTimeNerInfos=");
        sb.append(this.mTimeNerInfos);
        sb.append(", mOriQuery='");
        sb.append(this.mOriQuery);
        sb.append("', mMatchedQuery='");
        sb.append(this.mMatchedQuery);
        sb.append("', mExtractedQuery=");
        return irl.a(sb, this.mExtractedQuery, '}');
    }

    public void addTimeNerInfo(TimeNerInfo timeNerInfo, TimeNerInfo timeNerInfo2) {
        String str = TAG;
        Logger.d(str, "entry addTimeNerInfo include startTimeNerInfo=" + timeNerInfo + " and endTimeNerInfo =" + timeNerInfo2, new Object[0]);
        if (timeNerInfo.isValid() && timeNerInfo2.isValid()) {
            this.mTimeNerInfos.add(new TimeEntity(timeNerInfo.getEntity(), timeNerInfo, timeNerInfo2));
        }
        Logger.d(str, "valid of startTimeNerInfo is ：" + timeNerInfo.isValid() + "，valid of endTimeNerInfo is ：" + timeNerInfo2.isValid(), new Object[0]);
    }

    public void addTimeNerInfo(String str, Calendar calendar, Calendar calendar2) {
        String str2 = TAG;
        Logger.d(str2, "entry addTimeNerInfo", new Object[0]);
        if (calendar.after(calendar2)) {
            Logger.e(str2, "startCalendar  is  after endCalendar", new Object[0]);
            calendar2 = calendar;
            calendar = calendar2;
        }
        TimeNerInfo timeNerInfo = new TimeNerInfo(str);
        int i = calendar.get(5);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(1);
        timeNerInfo.setDayRange(new Pair<>(Integer.valueOf(i), Integer.valueOf(i)));
        timeNerInfo.setMonthRange(new Pair<>(Integer.valueOf(i2), Integer.valueOf(i2)));
        timeNerInfo.setYearRange(new Pair<>(Integer.valueOf(i3), Integer.valueOf(i3)));
        TimeNerInfo timeNerInfo2 = new TimeNerInfo(str);
        int i4 = calendar2.get(5);
        int i5 = calendar2.get(2) + 1;
        int i6 = calendar2.get(1);
        timeNerInfo2.setDayRange(new Pair<>(Integer.valueOf(i4), Integer.valueOf(i4)));
        timeNerInfo2.setMonthRange(new Pair<>(Integer.valueOf(i5), Integer.valueOf(i5)));
        timeNerInfo2.setYearRange(new Pair<>(Integer.valueOf(i6), Integer.valueOf(i6)));
        StringBuilder sb = new StringBuilder("startCalendar，startYear：");
        sb.append(i3);
        sb.append(",startMonth:");
        u61.b(sb, i2, ",startDay:", i, "endCalendar，endYear：");
        u61.b(sb, i6, ",endMonth:", i5, ",endDay:");
        sb.append(i4);
        Logger.e(str2, sb.toString(), new Object[0]);
        addTimeNerInfo(timeNerInfo, timeNerInfo2);
    }
}
