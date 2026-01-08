package com.oplus.dmp.sdk.analyzer.bean;

import android.util.Pair;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes5.dex */
public class TimeRange implements Serializable {
    private static final long serialVersionUID = 1;
    private String entity;
    private String timeType = "";
    private Pair<Integer, Integer> dayRange = new Pair<>(-1, -1);
    private Pair<Integer, Integer> monthRange = new Pair<>(-1, -1);
    private Pair<Integer, Integer> yearRange = new Pair<>(-1, -1);
    private Pair<Integer, Integer> hourRange = new Pair<>(0, 23);
    private boolean dayHasSet = false;
    private boolean monthHasSet = false;
    private boolean yearHasSet = false;
    private boolean hourHasSet = false;

    public void clear() {
        this.dayHasSet = false;
        this.monthHasSet = false;
        this.yearHasSet = false;
        this.hourHasSet = false;
    }

    public Pair<Integer, Integer> getDayRange() {
        return this.dayRange;
    }

    public String getEntity() {
        return this.entity;
    }

    public Pair<Integer, Integer> getHourRange() {
        return this.hourRange;
    }

    public Pair<Integer, Integer> getMonthRange() {
        return this.monthRange;
    }

    public String getTimeType() {
        return this.timeType;
    }

    public Pair<Integer, Integer> getYearRange() {
        return this.yearRange;
    }

    public boolean isDaySet() {
        return this.dayHasSet;
    }

    public boolean isHourHasSet() {
        return this.hourHasSet;
    }

    public boolean isMonthSet() {
        return this.monthHasSet;
    }

    public boolean isSameDay() {
        if (!Objects.equals(getYearRange().first, getYearRange().second) || !Objects.equals(getMonthRange().first, getMonthRange().second) || !Objects.equals(getDayRange().first, getDayRange().second)) {
            return false;
        }
        return true;
    }

    public boolean isValid() {
        if (this.dayHasSet || this.monthHasSet || this.yearHasSet || this.hourHasSet) {
            return true;
        }
        return false;
    }

    public boolean isYearSet() {
        return this.yearHasSet;
    }

    public void setDayRange(Pair<Integer, Integer> pair) {
        this.dayHasSet = true;
        this.dayRange = pair;
    }

    public void setEntity(String str) {
        this.entity = str;
    }

    public void setHourRange(Pair<Integer, Integer> pair) {
        this.hourHasSet = true;
        this.hourRange = pair;
    }

    public void setMatchType(String str) {
        this.timeType = str;
    }

    public void setMonthRange(Pair<Integer, Integer> pair) {
        this.monthHasSet = true;
        this.monthRange = pair;
    }

    public void setTimeType(String str) {
        this.timeType = str;
    }

    public void setYearRange(Pair<Integer, Integer> pair) {
        this.yearHasSet = true;
        this.yearRange = pair;
    }

    public void setDayRange(Integer num, Integer num2) {
        setDayRange(new Pair<>(num, num2));
    }

    public void setHourRange(Integer num, Integer num2) {
        setHourRange(new Pair<>(num, num2));
    }

    public void setMonthRange(Integer num, Integer num2) {
        setMonthRange(new Pair<>(num, num2));
    }

    public void setYearRange(Integer num, Integer num2) {
        setYearRange(new Pair<>(num, num2));
    }
}
