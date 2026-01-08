package com.oua.util;

import com.oplus.aiunit.vision.ark;
import com.oplus.aiunit.vision.brk;
import com.oplus.aiunit.vision.crk;
import com.oplus.aiunit.vision.sdc;
import com.oplus.aiunit.vision.udc;
import com.oplus.aiunit.vision.vdc;
import com.oplus.aiunit.vision.wdc;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.stream.Collectors;

/* loaded from: classes4.dex */
public class SimpleTrace {
    public static final /* synthetic */ boolean $assertionsDisabled;
    private static SimpleTrace instance;
    private a currentSection;
    private Stack<a> sectionStack = new Stack<>();
    private TraceData traceData = new TraceData();
    private String TAG = SimpleTrace.class.getName();

    /* loaded from: classes4.dex */
    public static class TraceData {
        public static final /* synthetic */ boolean $assertionsDisabled;
        public Map<String, Map<String, List<Long>>> data = new HashMap();

        public void addEvent(String str, String str2, long j) {
            Map<String, List<Long>> map = this.data.get(str);
            if (map.containsKey(str2)) {
                map.get(str2).add(Long.valueOf(j));
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(j));
            map.put(str2, arrayList);
        }

        public void addSection(String str) {
            if (!this.data.containsKey(str)) {
                this.data.put(str, new HashMap());
            }
        }

        public static /* synthetic */ Map lambda$parseResult$2(Map.Entry entry) {
            return parseSection((Map) entry.getValue());
        }

        public static /* synthetic */ double lambda$parseSection$3(Long l) {
            return (double) l.longValue();
        }

        public static /* synthetic */ DoubleSummaryStatistics lambda$parseSection$4(Map.Entry entry) {
            return ((List) entry.getValue()).stream().mapToDouble(new ark()).summaryStatistics();
        }

        public static /* synthetic */ double lambda$toSummaryString$0(Map.Entry entry) {
            return -((DoubleSummaryStatistics) entry.getValue()).getAverage();
        }

        public static /* synthetic */ String lambda$toSummaryString$1(Map.Entry entry) {
            DoubleSummaryStatistics doubleSummaryStatistics = (DoubleSummaryStatistics) entry.getValue();
            int i = (doubleSummaryStatistics.getCount() > 1 ? 1 : (doubleSummaryStatistics.getCount() == 1 ? 0 : -1));
            Object key = entry.getKey();
            if (i == 0) {
                return String.format("%s: %d", key, Integer.valueOf((int) doubleSummaryStatistics.getAverage()));
            }
            return String.format("%s: %d (%d -> %d)", key, Integer.valueOf((int) doubleSummaryStatistics.getAverage()), Integer.valueOf((int) doubleSummaryStatistics.getMin()), Integer.valueOf((int) doubleSummaryStatistics.getMax()));
        }

        public static Map<String, DoubleSummaryStatistics> parseSection(Map<String, List<Long>> map) {
            return (Map) map.entrySet().stream().collect(Collectors.toMap(new brk(), new sdc(2)));
        }

        public static String toSummaryString(Map<String, DoubleSummaryStatistics> map) {
            return (String) map.entrySet().stream().sorted(Comparator.comparingDouble(new crk())).map(new udc(2)).collect(Collectors.joining("\n"));
        }

        public String getSummaryString(String str) {
            return toSummaryString(parseSection(this.data.get(str)));
        }

        public Map<String, Map<String, DoubleSummaryStatistics>> parseResult() {
            return (Map) this.data.entrySet().stream().collect(Collectors.toMap(new vdc(1), new wdc(4)));
        }
    }

    /* loaded from: classes4.dex */
    public static class a {
        public String TAG;
        public long lastTime;
        public String name;
        public long startTime;
        public TraceData traceData;

        public a(String str, TraceData traceData, String str2) {
            this.name = str;
            this.traceData = traceData;
            traceData.addSection(str);
            long currentTimeMillis = System.currentTimeMillis();
            this.startTime = currentTimeMillis;
            this.lastTime = currentTimeMillis;
            this.TAG = str2;
        }

        public final void a(String str, long j) {
            this.traceData.addEvent(this.name, str, j);
            DebugConfig.logi(this.TAG, String.format("%s/%s, %d", this.name, str, Long.valueOf(j)));
        }
    }

    private SimpleTrace() {
    }

    private void endSection() {
        a aVar = this.currentSection;
        aVar.getClass();
        aVar.a("total", System.currentTimeMillis() - aVar.startTime);
        this.currentSection = this.sectionStack.isEmpty() ? null : this.sectionStack.pop();
    }

    public static synchronized SimpleTrace getTrace() {
        SimpleTrace simpleTrace;
        synchronized (SimpleTrace.class) {
            if (instance == null) {
                instance = new SimpleTrace();
            }
            simpleTrace = instance;
        }
        return simpleTrace;
    }

    public void addEvent(String str) {
        a aVar = this.currentSection;
        long j = aVar.lastTime;
        long currentTimeMillis = System.currentTimeMillis();
        aVar.lastTime = currentTimeMillis;
        aVar.a(str, currentTimeMillis - j);
    }

    public String getCurrentSection(String str) {
        return this.currentSection.name;
    }

    public Map<String, List<Long>> getSectionData(String str) {
        return this.traceData.data.get(str);
    }

    public long getSectionRunTime(String str) {
        List<Long> sectionRunTimes = getSectionRunTimes(str);
        if (sectionRunTimes == null || sectionRunTimes.isEmpty()) {
            return 0;
        }
        return sectionRunTimes.get(0).longValue();
    }

    public List<Long> getSectionRunTimes(String str) {
        return getSectionData(str).get("total");
    }

    public TraceData getTraceData() {
        return this.traceData;
    }

    public void startSection(String str, String str2) {
        DebugConfig.logi(str2, String.format("%s/start", str));
        a aVar = this.currentSection;
        if (aVar != null) {
            this.sectionStack.push(aVar);
        }
        TraceData traceData = this.traceData;
        if (str2 == null) {
            str2 = SimpleTrace.class.getName();
        }
        this.currentSection = new a(str, traceData, str2);
    }

    public void endSection(String str) {
        endSection();
    }
}
