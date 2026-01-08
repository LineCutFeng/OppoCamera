package com.oplus.dmp.sdk.analyzer.timeextractor;

import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes5.dex */
public class TimeEntity {
    private static final int LAST_HOUR_OF_DAY = 23;
    private static final int MAX_MINUTE = 59;
    private static final int MAX_SECOND = 59;
    private static final String TAG = "TimeEntity";
    private final boolean mIsTimePeriod = false;
    private final String mSubStr;
    private final List<TimeNerInfo> mTimeNerInfos;

    public TimeEntity(String str, TimeNerInfo timeNerInfo) {
        this.mSubStr = str;
        ArrayList arrayList = new ArrayList();
        this.mTimeNerInfos = arrayList;
        arrayList.add(timeNerInfo);
    }

    public Calendar getEndCalendar() {
        TimeNerInfo timeNerInfo;
        String str = TAG;
        Logger.d(str, "entry getEndCalendar", new Object[0]);
        if (!this.mIsTimePeriod || this.mTimeNerInfos.size() <= 1 || (timeNerInfo = this.mTimeNerInfos.get(1)) == null || timeNerInfo.getYearRange() == null || timeNerInfo.getMonthRange() == null || timeNerInfo.getDayRange() == null) {
            StringBuilder sb = new StringBuilder("mIsTimePeriod：");
            sb.append(this.mIsTimePeriod);
            sb.append("mTimeNerInfos size ：");
            Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
            return null;
        }
        Logger.d(str, "timeNerInfo:" + timeNerInfo.toString(), new Object[0]);
        Calendar instance = Calendar.getInstance();
        instance.set(((Integer) timeNerInfo.getYearRange().first).intValue(), ((Integer) timeNerInfo.getMonthRange().first).intValue() + -1, ((Integer) timeNerInfo.getDayRange().first).intValue(), 23, 59, 59);
        return instance;
    }

    public TimeNerInfo getEndTimeNerInfo() {
        String str = TAG;
        Logger.d(str, "entry getEndTimeNerInfo", new Object[0]);
        if (this.mIsTimePeriod && this.mTimeNerInfos.size() > 1) {
            return this.mTimeNerInfos.get(1);
        }
        StringBuilder sb = new StringBuilder("mIsTimePeriod：");
        sb.append(this.mIsTimePeriod);
        sb.append("mTimeNerInfos size ：");
        Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
        return null;
    }

    public Calendar getStartCalendar() {
        TimeNerInfo timeNerInfo;
        String str = TAG;
        Logger.d(str, "entry getEndCalendar", new Object[0]);
        if (!this.mIsTimePeriod || this.mTimeNerInfos.size() <= 1 || (timeNerInfo = this.mTimeNerInfos.get(0)) == null || timeNerInfo.getYearRange() == null || timeNerInfo.getMonthRange() == null || timeNerInfo.getDayRange() == null) {
            StringBuilder sb = new StringBuilder("mIsTimePeriod：");
            sb.append(this.mIsTimePeriod);
            sb.append("mTimeNerInfos size ：");
            Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
            return null;
        }
        Logger.d(str, "timeNerInfo:" + timeNerInfo.toString(), new Object[0]);
        Calendar instance = Calendar.getInstance();
        instance.set(((Integer) timeNerInfo.getYearRange().first).intValue(), ((Integer) timeNerInfo.getMonthRange().first).intValue() + -1, ((Integer) timeNerInfo.getDayRange().first).intValue(), 0, 0, 0);
        return instance;
    }

    public TimeNerInfo getStartTimeNerInfo() {
        String str = TAG;
        Logger.d(str, "entry getStartTimeNerInfo", new Object[0]);
        if (this.mIsTimePeriod && this.mTimeNerInfos.size() > 1) {
            return this.mTimeNerInfos.get(0);
        }
        StringBuilder sb = new StringBuilder("mIsTimePeriod：");
        sb.append(this.mIsTimePeriod);
        sb.append("mTimeNerInfos size ：");
        Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
        return null;
    }

    public String getSubStr() {
        return this.mSubStr;
    }

    public TimeNerInfo getTimeNerInfo() {
        String str = TAG;
        Logger.d(str, "entry getTimeNerInfo", new Object[0]);
        if (!this.mIsTimePeriod && this.mTimeNerInfos.size() > 0) {
            return this.mTimeNerInfos.get(0);
        }
        StringBuilder sb = new StringBuilder("mIsTimePeriod：");
        sb.append(this.mIsTimePeriod);
        sb.append("mTimeNerInfos size ：");
        Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
        return null;
    }

    public List<TimeNerInfo> getTimeNerInfos() {
        return this.mTimeNerInfos;
    }

    public boolean isTimePeriod() {
        return this.mIsTimePeriod;
    }

    public boolean isValid() {
        String str = TAG;
        Logger.d(str, "entry isValid", new Object[0]);
        StringBuilder sb = new StringBuilder("mIsTimePeriod：");
        sb.append(this.mIsTimePeriod);
        sb.append("mTimeNerInfos size ：");
        Logger.d(str, dic.a(this.mTimeNerInfos, sb), new Object[0]);
        if (this.mIsTimePeriod) {
            if (this.mTimeNerInfos.size() >= 2) {
                return true;
            }
            return false;
        } else if (this.mTimeNerInfos.size() >= 1) {
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TimeEntity{mTimeNerInfos=");
        sb.append(this.mTimeNerInfos);
        sb.append(", mIsTimePeriod=");
        sb.append(this.mIsTimePeriod);
        sb.append(", mSubStr='");
        return vdo.a(sb, this.mSubStr, "'}");
    }

    public TimeEntity(String str, TimeNerInfo timeNerInfo, TimeNerInfo timeNerInfo2) {
        this.mSubStr = str;
        ArrayList arrayList = new ArrayList();
        this.mTimeNerInfos = arrayList;
        arrayList.add(timeNerInfo);
        arrayList.add(timeNerInfo2);
    }
}
