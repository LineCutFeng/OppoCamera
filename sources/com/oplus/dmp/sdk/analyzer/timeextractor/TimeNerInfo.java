package com.oplus.dmp.sdk.analyzer.timeextractor;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes5.dex */
public class TimeNerInfo {
    private Pair<Integer, Integer> mDayRange;
    private String mEntity;
    private List<String> mEntityTerms;
    private Pair<Integer, Integer> mHourRange;
    private Pair<Integer, Integer> mMonthRange;
    private Pair<Integer, Integer> mYearRange;

    public TimeNerInfo(String str) {
        this.mEntity = str;
    }

    public Pair<Integer, Integer> getDayRange() {
        return this.mDayRange;
    }

    public String getEntity() {
        return this.mEntity;
    }

    public List<String> getEntityTerms() {
        return this.mEntityTerms;
    }

    public Pair<Integer, Integer> getHourRange() {
        return this.mHourRange;
    }

    public Pair<Integer, Integer> getMonthRange() {
        return this.mMonthRange;
    }

    public Pair<Integer, Integer> getYearRange() {
        return this.mYearRange;
    }

    public boolean isTimePeriod() {
        if (!isValid()) {
            return false;
        }
        Pair<Integer, Integer> pair = this.mYearRange;
        if (pair == null) {
            Pair<Integer, Integer> pair2 = this.mMonthRange;
            if (pair2 == null) {
                Pair<Integer, Integer> pair3 = this.mDayRange;
                if (pair3 == null || pair3.first == pair3.second) {
                    return false;
                }
                return true;
            } else if (pair2.first != pair2.second) {
                return true;
            } else {
                return false;
            }
        } else if (pair.first != pair.second) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isValid() {
        if (this.mYearRange == null && this.mMonthRange == null && this.mDayRange == null && this.mHourRange == null) {
            return false;
        }
        return true;
    }

    public void setDayRange(Pair<Integer, Integer> pair) {
        if (pair == null || ((Integer) pair.first).intValue() <= 0 || ((Integer) pair.second).intValue() <= 0) {
            this.mDayRange = null;
        } else {
            this.mDayRange = pair;
        }
    }

    public void setEntity(String str) {
        this.mEntity = str;
    }

    public void setEntityTerms(List<String> list) {
        this.mEntityTerms = list;
    }

    public void setHourRange(Pair<Integer, Integer> pair) {
        if (pair == null || ((Integer) pair.first).intValue() < 0 || ((Integer) pair.second).intValue() < 0) {
            this.mHourRange = null;
        } else {
            this.mHourRange = pair;
        }
    }

    public void setMonthRange(Pair<Integer, Integer> pair) {
        if (pair == null || ((Integer) pair.first).intValue() <= 0 || ((Integer) pair.second).intValue() <= 0) {
            this.mMonthRange = null;
        } else {
            this.mMonthRange = pair;
        }
    }

    public void setYearRange(Pair<Integer, Integer> pair) {
        if (pair == null || ((Integer) pair.first).intValue() <= 0 || ((Integer) pair.second).intValue() <= 0) {
            this.mYearRange = null;
        } else {
            this.mYearRange = pair;
        }
    }

    @NonNull
    public String toString() {
        return "TimeNerInfo{entity='" + this.mEntity + "', entityTerms=" + this.mEntityTerms + ", yearRange=" + this.mYearRange + ", monthRange=" + this.mMonthRange + ", dayRange=" + this.mDayRange + ", hourRange=" + this.mHourRange + '}';
    }
}
