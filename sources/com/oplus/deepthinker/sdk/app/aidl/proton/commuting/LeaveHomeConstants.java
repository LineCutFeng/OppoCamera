package com.oplus.deepthinker.sdk.app.aidl.proton.commuting;

import android.util.ArrayMap;
import com.oplus.aiunit.vision.c21;
import java.util.Map;

/* loaded from: classes7.dex */
public class LeaveHomeConstants {
    public static final int INDEX_10_PERCENT = 1;
    public static final int INDEX_20_PERCENT = 2;
    public static final int INDEX_30_PERCENT = 3;
    public static final int INDEX_40_PERCENT = 4;
    public static final int INDEX_50_PERCENT = 5;
    public static final int INDEX_60_PERCENT = 6;
    public static final int INDEX_70_PERCENT = 7;
    public static final int INDEX_80_PERCENT = 8;
    public static final int INDEX_90_PERCENT = 9;
    public static final int INDEX_MAX_VALUE = 10;
    public static final int INDEX_MIN_VALUE = 0;
    private static final double PERCENTILE_0 = 0.0d;
    private static final double PERCENTILE_10 = 0.1d;
    private static final double PERCENTILE_100 = 1.0d;
    private static final double PERCENTILE_20 = 0.2d;
    private static final double PERCENTILE_30 = 0.3d;
    private static final double PERCENTILE_40 = 0.4d;
    private static final double PERCENTILE_50 = 0.5d;
    private static final double PERCENTILE_60 = 0.6d;
    private static final double PERCENTILE_70 = 0.7d;
    private static final double PERCENTILE_80 = 0.8d;
    private static final double PERCENTILE_90 = 0.9d;
    private static final Map<Integer, Double> PERCENTILE_MAP;

    static {
        ArrayMap arrayMap = new ArrayMap();
        PERCENTILE_MAP = arrayMap;
        arrayMap.put(c21.a(PERCENTILE_90, arrayMap, c21.a(PERCENTILE_80, arrayMap, c21.a(PERCENTILE_70, arrayMap, c21.a(0.6d, arrayMap, c21.a(PERCENTILE_50, arrayMap, c21.a(PERCENTILE_40, arrayMap, c21.a(PERCENTILE_30, arrayMap, c21.a(PERCENTILE_20, arrayMap, c21.a(PERCENTILE_10, arrayMap, c21.a(PERCENTILE_0, arrayMap, 0, 1), 2), 3), 4), 5), 6), 7), 8), 9), 10), Double.valueOf(1.0d));
    }

    public static Map<Integer, Double> getPercentileMap() {
        return PERCENTILE_MAP;
    }
}
