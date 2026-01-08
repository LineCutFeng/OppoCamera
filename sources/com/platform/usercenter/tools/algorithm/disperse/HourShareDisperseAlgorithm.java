package com.platform.usercenter.tools.algorithm.disperse;

import com.platform.usercenter.tools.algorithm.RandomFactory;
import com.platform.usercenter.tools.algorithm.disperse.IDisperseSpi;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Calendar;

/* loaded from: classes4.dex */
public class HourShareDisperseAlgorithm implements IDisperseSpi {
    private static final String TAG = "HourShareDisperseAlgorithm";

    private int getHitHourPoint(IDisperseSpi.DisperseParam disperseParam) {
        return Math.abs(disperseParam.deviceId.hashCode()) % disperseParam.batchCount;
    }

    private int getHourOfDayByTime(long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        return instance.get(11);
    }

    private int hour2Millis(int i) {
        return i * 60 * 60 * 1000;
    }

    @Override // com.platform.usercenter.tools.algorithm.disperse.IDisperseSpi
    public DisperseResponse disperse(IDisperseSpi.DisperseParam disperseParam) {
        if (disperseParam == null) {
            throw new NullPointerException("HourShareDisperseAlgorithm param is null");
        } else if (StringUtil.isEmpty(disperseParam.deviceId)) {
            UCLogUtil.e(TAG, "deviceId is null");
            return DisperseResponse.create(false, 0);
        } else if (disperseParam.batchCount > 0 && disperseParam.triggerRate > 0 && disperseParam.escapeHour > 0) {
            return disperseInner(disperseParam);
        } else {
            throw new RuntimeException("HourShareDisperseAlgorithm param exception, hourCount or triggerRate or escapeHour must be positive number");
        }
    }

    public DisperseResponse disperseInner(IDisperseSpi.DisperseParam disperseParam) {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - disperseParam.lastTriggerTime;
        if (j <= 0) {
            return DisperseResponse.create(false, disperseParam.nextTriggerTime);
        }
        int hour2Millis = hour2Millis(disperseParam.triggerRate);
        long j2 = disperseParam.nextTriggerTime;
        long hour2Millis2 = (long) (hour2Millis(disperseParam.escapeHour) + hour2Millis);
        if (j2 - currentTimeMillis > hour2Millis2) {
            return DisperseResponse.create(false, 0);
        }
        if (j < ((long) hour2Millis)) {
            return DisperseResponse.create(false, j2);
        }
        if (disperseParam.lastTriggerTime == 0 || j <= hour2Millis2) {
            return enterDisperseProcess(disperseParam, currentTimeMillis);
        }
        UCLogUtil.d(TAG, "escape trigger");
        return DisperseResponse.create(true, disperseParam.nextTriggerTime);
    }

    public DisperseResponse enterDisperseProcess(IDisperseSpi.DisperseParam disperseParam, long j) {
        long j2 = disperseParam.lastTriggerTime;
        if (j < j2) {
            return enterHourPointHit(disperseParam, j);
        }
        if (j2 == 0 && disperseParam.nextTriggerTime == 0) {
            return enterHourPointHit(disperseParam, j);
        }
        if (disperseParam.nextTriggerTime <= j2) {
            return enterHourPointHit(disperseParam, j);
        }
        return enterTimeCompare(disperseParam, j);
    }

    public DisperseResponse enterHourPointHit(IDisperseSpi.DisperseParam disperseParam, long j) {
        int hitHourPoint = getHitHourPoint(disperseParam);
        int hourOfDayByTime = getHourOfDayByTime(j);
        int i = hitHourPoint;
        while (i < 24) {
            if (i == hourOfDayByTime) {
                UCLogUtil.d(TAG, "enterHourPointHit hourPoint:" + hitHourPoint);
                return DisperseResponse.create(false, (((long) RandomFactory.generateRandom().nextInt(VideoUtils.SIX_MINUTES_3600)) * 1000) + j);
            }
            i += disperseParam.batchCount;
        }
        return DisperseResponse.create(false, disperseParam.nextTriggerTime);
    }

    public DisperseResponse enterTimeCompare(IDisperseSpi.DisperseParam disperseParam, long j) {
        if (j >= disperseParam.nextTriggerTime) {
            int i = disperseParam.batchCount;
            int hourOfDayByTime = getHourOfDayByTime(j);
            for (int hitHourPoint = getHitHourPoint(disperseParam); hitHourPoint < 24; hitHourPoint += i) {
                int i2 = hitHourPoint + 2;
                if (i2 >= 24 && hourOfDayByTime <= i2 - 24) {
                    return DisperseResponse.create(true, disperseParam.nextTriggerTime);
                }
                if (hourOfDayByTime >= hitHourPoint && hourOfDayByTime <= i2) {
                    return DisperseResponse.create(true, disperseParam.nextTriggerTime);
                }
            }
        }
        return DisperseResponse.create(false, disperseParam.nextTriggerTime);
    }
}
