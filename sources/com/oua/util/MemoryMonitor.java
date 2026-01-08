package com.oua.util;

import android.os.Debug;
import android.os.Handler;
import com.oplus.aiunit.vision.b21;
import com.oplus.aiunit.vision.bdc;
import com.oplus.aiunit.vision.edc;
import com.oplus.aiunit.vision.fdc;
import com.oplus.aiunit.vision.hwc;
import com.oplus.aiunit.vision.mfc;
import com.oplus.aiunit.vision.ofc;
import com.oplus.aiunit.vision.pfc;
import com.oplus.aiunit.vision.xcc;
import com.oplus.aiunit.vision.ycc;
import com.oua.util.MemoryMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class MemoryMonitor {
    private Handler handler;
    private static MemoryMonitor memoryMonitor = new MemoryMonitor();
    private static final String TAG = MemoryMonitor.class.getName();
    public Map<String, List<Long>> memoryData = new HashMap();
    public String[] SUMMARY_KEYS = {"summary.java-heap", "summary.native-heap", "summary.total-pss"};

    public static MemoryMonitor currentInstance() {
        return memoryMonitor;
    }

    public static Map<String, Long> getMemoryUsage() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return (Map) memoryInfo.getMemoryStats().entrySet().stream().collect(Collectors.toMap(new fdc(4), new pfc(4)));
    }

    public static /* synthetic */ List lambda$checkMemoryUsage$7(String str) {
        return new ArrayList();
    }

    public /* synthetic */ void lambda$checkMemoryUsage$8(Map.Entry entry) {
        this.memoryData.computeIfAbsent((String) entry.getKey(), new mfc(3)).add((Long) entry.getValue());
    }

    public static /* synthetic */ Long lambda$getMemoryUsage$5(Map.Entry entry) {
        return Long.valueOf((String) entry.getValue());
    }

    public static /* synthetic */ List lambda$mergeMemoryData$2(Map map, Map.Entry entry) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) entry.getValue());
        arrayList.addAll((Collection) map.get(entry.getKey()));
        return arrayList;
    }

    public static /* synthetic */ double lambda$parseMemoryData$3(long j, Long l) {
        if (l == null) {
            return 0.0d;
        }
        return (double) (l.longValue() - j);
    }

    public static /* synthetic */ DoubleSummaryStatistics lambda$parseMemoryData$4(Map.Entry entry) {
        long j;
        List list = (List) entry.getValue();
        if (!list.isEmpty()) {
            j = ((Long) list.get(0)).longValue();
        } else {
            j = 0;
        }
        return ((List) entry.getValue()).stream().mapToDouble(new ToDoubleFunction(j) { // from class: com.oplus.aiunit.vision.gwc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f4818a;

            {
                this.f4818a = r1;
            }

            @Override // java.util.function.ToDoubleFunction
            public final double applyAsDouble(Object obj) {
                return MemoryMonitor.lambda$parseMemoryData$3(this.f4818a, (Long) obj);
            }
        }).summaryStatistics();
    }

    public static /* synthetic */ double lambda$toSummaryString$0(Map.Entry entry) {
        return ((DoubleSummaryStatistics) entry.getValue()).getMin() - ((DoubleSummaryStatistics) entry.getValue()).getMax();
    }

    public static /* synthetic */ String lambda$toSummaryString$1(Map.Entry entry) {
        DoubleSummaryStatistics doubleSummaryStatistics = (DoubleSummaryStatistics) entry.getValue();
        DebugConfig.logd(TAG, String.format("memory summary %s: %s", entry.getKey(), ((DoubleSummaryStatistics) entry.getValue()).toString()));
        return String.format("%s:%.2fM -> %.2fM", entry.getKey(), Double.valueOf(doubleSummaryStatistics.getMin() / 1024.0d), Double.valueOf(doubleSummaryStatistics.getMax() / 1024.0d));
    }

    public static Map<String, List<Long>> mergeMemoryData(Map<String, List<Long>> map, Map<String, List<Long>> map2) {
        return (Map) map.entrySet().stream().collect(Collectors.toMap(new xcc(2), new ycc(map2, 3)));
    }

    /* renamed from: onCheckMemoryUsage */
    public void lambda$onCheckMemoryUsage$6() {
        if (this.handler != null) {
            checkMemoryUsage();
            this.handler.postDelayed(new b21(this, 8), 1);
        }
    }

    public static Map<String, DoubleSummaryStatistics> parseMemoryData(Map<String, List<Long>> map) {
        return (Map) map.entrySet().stream().collect(Collectors.toMap(new ofc(2), new edc(4)));
    }

    public static MemoryMonitor startMonitor() {
        MemoryMonitor memoryMonitor2 = new MemoryMonitor();
        memoryMonitor = memoryMonitor2;
        memoryMonitor2.start();
        return memoryMonitor;
    }

    public static String toSummaryString(Map<String, DoubleSummaryStatistics> map) {
        return toSummaryString(map, map.size());
    }

    public void checkMemoryUsage() {
        getMemoryUsage().entrySet().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.fwc
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                MemoryMonitor.this.lambda$checkMemoryUsage$8((Map.Entry) obj);
            }
        });
    }

    public void start() {
        this.memoryData.clear();
        this.handler = new Handler();
        lambda$onCheckMemoryUsage$6();
    }

    public void stop() {
        this.handler = null;
    }

    public static String toSummaryString(Map<String, DoubleSummaryStatistics> map, int i) {
        return (String) map.entrySet().stream().sorted(Comparator.comparingDouble(new hwc())).limit((long) i).map(new bdc(2)).collect(Collectors.joining("\n"));
    }
}
