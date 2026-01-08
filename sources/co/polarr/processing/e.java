package co.polarr.processing;

import co.polarr.processing.entities.GroupingResultItem;
import co.polarr.processing.entities.ResultItem;
import com.oplus.gallery.framework.abilities.scan.memories.FeatureResult;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f393a = {"book", "desktop computer", "hand-held computer", "laptop", "keyboard", "brass", "microwave", "parking meter", NveFxParam.NVE_PARAM_TYPE_MENU, "comb", BuildHeader.SIGN, "magazine", "refrigerator", "pay-phone", "blackboard", "document", "tv", "scoreboard", "web site", "screen, CRT screen", "monitor"};

    /* loaded from: classes.dex */
    public static class a implements Comparator<List<Integer>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f394a;

        public a(List list) {
            this.f394a = list;
        }

        public final float a(List<Integer> list, String str) {
            Map map = (Map) this.f394a.get(list.get(0).intValue());
            if (map.containsKey(str)) {
                return ((Float) map.get(str)).floatValue();
            }
            return 0.0f;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(List<Integer> list, List<Integer> list2) {
            List<Integer> list3 = list;
            List<Integer> list4 = list2;
            float a2 = a(list3, "metric_faces");
            float a3 = a(list3, FeatureResult.KEY_CLARITY);
            float a4 = ((a(list3, FeatureResult.KEY_COLORFULNESS) + a(list3, FeatureResult.KEY_EXPOSURE) + a3) * 0.05f) + a2;
            float a5 = a(list4, "metric_faces");
            float a6 = a(list4, FeatureResult.KEY_CLARITY);
            float a7 = ((a(list4, FeatureResult.KEY_COLORFULNESS) + a(list4, FeatureResult.KEY_EXPOSURE) + a6) * 0.05f) + a5;
            if (a4 > a7) {
                return -1;
            }
            if (a4 < a7) {
                return 1;
            }
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Comparator<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f395a;

        public b(List list) {
            this.f395a = list;
        }

        public final float a(Integer num, String str) {
            Map map = (Map) this.f395a.get(num.intValue());
            if (map.containsKey(str)) {
                return ((Float) map.get(str)).floatValue();
            }
            return 0.0f;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Integer num, Integer num2) {
            Integer num3 = num;
            Integer num4 = num2;
            float a2 = a(num3, FeatureResult.KEY_CLARITY);
            float a3 = a(num3, FeatureResult.KEY_EXPOSURE);
            float a4 = a(num3, FeatureResult.KEY_COLORFULNESS) + a3 + (a(num3, FeatureResult.KEY_EMOTION) * 3.0f) + a2;
            float a5 = (a(num4, FeatureResult.KEY_EMOTION) * 3.0f) + a(num4, FeatureResult.KEY_CLARITY);
            float a6 = a(num4, FeatureResult.KEY_COLORFULNESS) + a(num4, FeatureResult.KEY_EXPOSURE) + a5;
            if (a4 > a6) {
                return -1;
            }
            if (a4 < a6) {
                return 1;
            }
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class c implements Comparator<List<ResultItem>> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x005b, code lost:
            if (r7.size() < r8.size()) goto L_0x0046;
         */
        @Override // java.util.Comparator
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final int compare(java.util.List<co.polarr.processing.entities.ResultItem> r7, java.util.List<co.polarr.processing.entities.ResultItem> r8) {
            /*
                r6 = this;
                java.util.List r7 = (java.util.List) r7
                java.util.List r8 = (java.util.List) r8
                if (r7 == 0) goto L_0x005e
                if (r8 != 0) goto L_0x0009
                goto L_0x005e
            L_0x0009:
                java.lang.String r6 = "metric_clarity"
                float r0 = co.polarr.processing.e.a(r7, r6)
                java.lang.String r1 = "metric_emotion"
                float r2 = co.polarr.processing.e.a(r7, r1)
                r3 = 1073741824(0x40000000, float:2.0)
                float r2 = r2 / r3
                float r2 = r2 + r0
                java.lang.String r0 = "metric_exposure"
                float r4 = co.polarr.processing.e.a(r7, r0)
                float r4 = r4 + r2
                java.lang.String r2 = "metric_colorfulness"
                float r5 = co.polarr.processing.e.a(r7, r2)
                float r5 = r5 + r4
                float r6 = co.polarr.processing.e.a(r8, r6)
                float r1 = co.polarr.processing.e.a(r8, r1)
                float r1 = r1 / r3
                float r1 = r1 + r6
                float r6 = co.polarr.processing.e.a(r8, r0)
                float r6 = r6 + r1
                float r0 = co.polarr.processing.e.a(r8, r2)
                float r0 = r0 + r6
                int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                r1 = -1
                if (r6 <= 0) goto L_0x0041
                goto L_0x005f
            L_0x0041:
                int r6 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                r0 = 1
                if (r6 >= 0) goto L_0x0048
            L_0x0046:
                r1 = r0
                goto L_0x005f
            L_0x0048:
                int r6 = r7.size()
                int r2 = r8.size()
                if (r6 <= r2) goto L_0x0053
                goto L_0x005f
            L_0x0053:
                int r6 = r7.size()
                int r7 = r8.size()
                if (r6 >= r7) goto L_0x005e
                goto L_0x0046
            L_0x005e:
                r1 = 0
            L_0x005f:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: co.polarr.processing.e.c.compare(java.lang.Object, java.lang.Object):int");
        }
    }

    /* loaded from: classes.dex */
    public static class d implements Comparator<List<ResultItem>> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(List<ResultItem> list, List<ResultItem> list2) {
            long j;
            List<ResultItem> list3 = list;
            List<ResultItem> list4 = list2;
            long j2 = 0;
            if (list3.isEmpty() || list3.get(0) == null || list3.get(0).filePath == null) {
                j = 0;
            } else {
                j = new File(list3.get(0).filePath).lastModified();
            }
            if (!(list4.isEmpty() || list4.get(0) == null || list4.get(0).filePath == null)) {
                j2 = new File(list4.get(0).filePath).lastModified();
            }
            int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i < 0) {
                return -1;
            }
            if (i == 0) {
                return 0;
            }
            return 1;
        }
    }

    /* renamed from: co.polarr.processing.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0001e {

        /* renamed from: a  reason: collision with root package name */
        public boolean f396a = true;
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f397a;

        public f(int i) {
            this.f397a = 0;
            this.f397a = i;
        }
    }

    /* loaded from: classes.dex */
    public static class g {
        public static HashMap b;

        /* renamed from: a  reason: collision with root package name */
        public int f398a;

        public static g a(String str) {
            if (b == null) {
                b = new HashMap();
            }
            g gVar = (g) b.get(str);
            if (gVar != null) {
                return gVar;
            }
            g gVar2 = new g();
            gVar2.f398a = 1;
            b.put(str, gVar2);
            return gVar2;
        }
    }

    /* access modifiers changed from: private */
    public static float b(List<ResultItem> list, String str) {
        Map<String, Object> map;
        if (!(list == null || list.isEmpty() || list.get(0) == null || (map = list.get(0).features) == null || !map.containsKey(str))) {
            try {
                return ((Float) map.get(str)).floatValue();
            } catch (Exception unused) {
            }
        }
        return 0.0f;
    }

    public static void c(List<List<ResultItem>> list) {
        Collections.sort(list, new d());
    }

    public static ResultItem d(List<List<ResultItem>> list) {
        if (list.isEmpty() || list.get(0).isEmpty()) {
            return null;
        }
        b(list);
        return list.get(0).get(0);
    }

    private static float a(List<Double> list, List<Double> list2) {
        if (list.size() != list2.size()) {
            return 1.0f;
        }
        double d2 = 0.0d;
        for (int i = 0; i < list.size(); i++) {
            d2 += Math.pow(list.get(i).doubleValue() - list2.get(i).doubleValue(), 2.0d);
        }
        return Math.min(1.0f, (float) Math.sqrt(d2));
    }

    private static float b(List<Boolean> list, List<Boolean> list2) {
        int size = list.size();
        int size2 = list2.size();
        if (size > size2) {
            size = size2;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 10; i6 < size; i6++) {
            i += list.get(i6).booleanValue() ^ list2.get(i6).booleanValue();
            int i7 = i6 - 7;
            i5 += list.get(i7).booleanValue() ^ list2.get(i6).booleanValue();
            int i8 = i6 - 3;
            i2 += list.get(i8).booleanValue() ^ list2.get(i6).booleanValue();
            i3 += list2.get(i7).booleanValue() ^ list.get(i6).booleanValue();
            i4 += list.get(i6).booleanValue() ^ list2.get(i8).booleanValue();
        }
        return ((float) Math.min(Math.min(i, Math.min(i5, i2)), Math.min(i3, i4))) / ((float) size);
    }

    private static void c(List<Integer> list, List<Map<String, Object>> list2) {
        Collections.sort(list, new b(list2));
    }

    public static int a(String str) {
        int i = g.a(str).f398a;
        if (i > 0) {
            return i;
        }
        return 1;
    }

    private static String b(String str) {
        String[] strArr = f393a;
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return str2;
            }
        }
        return null;
    }

    public static GroupingResultItem a(List<Map<String, Object>> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
        }
        Collections.sort(arrayList, new a(list));
        GroupingResultItem groupingResultItem = new GroupingResultItem();
        HashMap hashMap = new HashMap();
        groupingResultItem.groups = hashMap;
        hashMap.put(0, arrayList);
        groupingResultItem.optimalGroupIndex = 0;
        return groupingResultItem;
    }

    public static void b(List<List<ResultItem>> list) {
        Collections.sort(list, new c());
    }

    private static List a(int i, List<Map> list, List list2) {
        ArrayList arrayList = new ArrayList();
        LinkedList<f> linkedList = new LinkedList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            linkedList.add(new f(i2));
        }
        while (!linkedList.isEmpty()) {
            int i3 = Integer.MAX_VALUE;
            f fVar = null;
            for (f fVar2 : linkedList) {
                int longValue = (int) ((Long) list.get(fVar2.f397a).get("time")).longValue();
                if (longValue < i3) {
                    fVar = fVar2;
                    i3 = longValue;
                }
            }
            linkedList.remove(fVar);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll((List) list2.get(fVar.f397a));
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:192:0x073b, code lost:
        if (r43 < 0) goto L_0x0772;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x0749, code lost:
        if (r9 < (r4 * 0.175d)) goto L_0x0772;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0752, code lost:
        if (r14 < (0.175d * r4)) goto L_0x0772;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0765, code lost:
        if (((double) (r1 + r12)) < (0.32d * r4)) goto L_0x0772;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0770, code lost:
        if (((r38 + r14) + r2) < (r4 * 0.4d)) goto L_0x0772;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.Map a(java.lang.String r56, java.util.List<java.util.Map<java.lang.String, java.lang.Object>> r57, boolean r58, float r59, co.polarr.processing.POGenerateHClusterCallbackFunction r60) {
        /*
        // Method dump skipped, instructions count: 2224
        */
        throw new UnsupportedOperationException("Method not decompiled: co.polarr.processing.e.a(java.lang.String, java.util.List, boolean, float, co.polarr.processing.POGenerateHClusterCallbackFunction):java.util.Map");
    }

    private static boolean a(Map<Integer, Float> map, int i, List<Map> list, float[] fArr, int[] iArr, List list2, List<List<Integer>> list3, List<List<Integer>> list4, C0001e eVar, float f2) {
        int i2 = 0;
        float f3 = Float.MAX_VALUE;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int intValue = ((Integer) list.get(i3).get("key")).intValue();
            float f4 = fArr[(intValue * i) + iArr[intValue]];
            if (f4 < f3) {
                i2 = intValue;
                f3 = f4;
            }
        }
        if (f3 >= Float.MAX_VALUE) {
            return false;
        }
        if (f3 > f2 && eVar.f396a) {
            eVar.f396a = false;
        }
        Map map2 = (Map) list2.get(i2);
        Map map3 = (Map) list2.get(iArr[i2]);
        HashMap hashMap = new HashMap();
        hashMap.put("left", map2);
        hashMap.put("right", map3);
        hashMap.put("key", map2.get("key"));
        hashMap.put("size", Integer.valueOf(((int) co.polarr.processing.a.d.a(map2.get("size"))) + ((int) co.polarr.processing.a.d.a(map3.get("size")))));
        hashMap.put("time", Long.valueOf(Math.min(((Long) map2.get("time")).longValue(), ((Long) map3.get("time")).longValue())));
        list.set((int) co.polarr.processing.a.d.a(map2.get("index")), hashMap);
        list.remove((int) co.polarr.processing.a.d.a(map3.get("index")));
        list2.set((int) co.polarr.processing.a.d.a(map2.get("key")), hashMap);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list3.get(i2));
        arrayList.addAll(list3.get(iArr[i2]));
        list4.set(((Integer) map2.get("index")).intValue(), arrayList);
        list4.remove(((Integer) map3.get("index")).intValue());
        list3.set(((Integer) map2.get("key")).intValue(), arrayList);
        for (int i4 = 0; i4 < list.size(); i4++) {
            Map map4 = list.get(i4);
            float a2 = ((Integer) map2.get("key")).intValue() == ((Integer) map4.get("key")).intValue() ? Float.MAX_VALUE : ((co.polarr.processing.a.d.a(map3.get("size")) * fArr[((Integer) map4.get("key")).intValue() + (((Integer) map3.get("key")).intValue() * i)]) + (co.polarr.processing.a.d.a(map2.get("size")) * fArr[((Integer) map4.get("key")).intValue() + (((Integer) map2.get("key")).intValue() * i)])) / (co.polarr.processing.a.d.a(map3.get("size")) + co.polarr.processing.a.d.a(map2.get("size")));
            fArr[((Integer) map4.get("key")).intValue() + (((Integer) map2.get("key")).intValue() * i)] = a2;
            fArr[((Integer) map2.get("key")).intValue() + (((Integer) map4.get("key")).intValue() * i)] = a2;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            int intValue2 = ((Integer) list.get(i5).get("key")).intValue();
            if (iArr[intValue2] == ((Integer) map2.get("key")).intValue() || iArr[intValue2] == ((Integer) map3.get("key")).intValue()) {
                int i6 = intValue2;
                for (int i7 = 0; i7 < list.size(); i7++) {
                    int intValue3 = ((Integer) list.get(i7).get("key")).intValue();
                    int i8 = intValue2 * i;
                    if (fArr[i8 + intValue3] < fArr[i8 + i6]) {
                        i6 = intValue3;
                    }
                }
                iArr[intValue2] = i6;
            }
            list.get(i5).put("index", Integer.valueOf(i5));
        }
        map2.remove("key");
        map3.remove("key");
        map2.remove("index");
        map3.remove("index");
        return true;
    }
}
