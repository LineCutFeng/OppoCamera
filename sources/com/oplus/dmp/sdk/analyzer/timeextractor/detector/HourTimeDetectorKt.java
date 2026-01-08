package com.oplus.dmp.sdk.analyzer.timeextractor.detector;

import android.util.Pair;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.text.Regex;

/* loaded from: classes5.dex */
public final class HourTimeDetectorKt {
    private static final String TAG = "HourTimeDetector";
    private static final String MATCH_HOUR_PATTERN = "早上|上午|中午|下午|晚上|夜里|凌晨";
    private static final Regex hourRegex = new Regex(MATCH_HOUR_PATTERN);
    private static final Map<String, Pair<Integer, Integer>> timeMap = MapsKt.mapOf(TuplesKt.to("早上", new Pair(6, 9)), TuplesKt.to("上午", new Pair(9, 12)), TuplesKt.to("中午", new Pair(12, 13)), TuplesKt.to("下午", new Pair(13, 18)), TuplesKt.to("晚上", new Pair(18, 21)), TuplesKt.to("夜里", new Pair(21, 24)), TuplesKt.to("凌晨", new Pair(0, 6)));
}
