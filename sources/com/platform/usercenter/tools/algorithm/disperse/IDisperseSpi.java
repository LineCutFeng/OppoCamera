package com.platform.usercenter.tools.algorithm.disperse;

import java.util.Map;

/* loaded from: classes4.dex */
public interface IDisperseSpi {

    /* loaded from: classes4.dex */
    public static class DisperseParam {
        public int batchCount;
        public String deviceId;
        public int escapeHour;
        public long lastTriggerTime;
        public Map<String, String> map;
        public long nextTriggerTime;
        public int triggerRate;

        public DisperseParam(String str) {
            this.deviceId = str;
        }
    }

    DisperseResponse disperse(DisperseParam disperseParam);
}
