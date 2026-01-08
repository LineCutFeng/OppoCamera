package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.eraser.BuildConfig;
import com.oplus.aiunit.vision.ibi;
import com.oplus.andes.photos.kit.search.data.SegmentDataDateLocationType;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.foundation.database.provider.GalleryProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryParseData.java */
/* loaded from: classes7.dex */
public final class bbi {
    public static final HashMap e;
    public static final HashMap f;
    public static final HashMap g;
    public static final ArrayList h = new ArrayList();
    public static final ArrayList i = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public String f2293a;
    public ArrayList b;
    public final ArrayList c = new ArrayList();
    public f5l d;

    static {
        int i2;
        int i3;
        HashMap hashMap = new HashMap();
        e = hashMap;
        HashMap hashMap2 = new HashMap();
        f = hashMap2;
        HashMap hashMap3 = new HashMap();
        g = hashMap3;
        String str = pq4.f8611a.L;
        ArrayList arrayList = ot0.f8209a;
        char c = 3;
        boolean z = false;
        if (str == null || str.isEmpty()) {
            yzb.a("AndesDictUtil", "[loadIncompatibleLabelDict] fail, filePath == null or empty.");
        } else {
            File file = new File(str);
            if (!file.exists() || !file.isFile()) {
                yzb.a("AndesDictUtil", "[loadIncompatibleLabelDict] fail, !file.exists() || !file.isFile(), filePath: ".concat(str));
            } else {
                try {
                    for (String str2 : Files.readAllLines(file.toPath())) {
                        String[] split = str2.split("\t");
                        if (split.length != 4) {
                            yzb.a("AndesDictUtil", "[loadIncompatibleLabelDict] split.length != 4.");
                        } else {
                            try {
                                i2 = Integer.parseInt(split[1]);
                            } catch (NumberFormatException e2) {
                                yzb.i("AndesDictUtil", "[getLabelId] fail.", e2);
                                i2 = -1;
                            }
                            try {
                                i3 = Integer.parseInt(split[c]);
                            } catch (NumberFormatException e3) {
                                yzb.i("AndesDictUtil", "[getLabelId] fail.", e3);
                                i3 = -1;
                            }
                            if (!(i2 == -1 || i3 == -1)) {
                                hashMap3.put(split[0], Integer.valueOf(i2));
                                hashMap3.put(split[2], Integer.valueOf(i3));
                                if (i3 != -1) {
                                    List list = (List) hashMap2.get(Integer.valueOf(i2));
                                    if (list == null) {
                                        list = new ArrayList();
                                    }
                                    list.add(Integer.valueOf(i3));
                                    hashMap2.put(Integer.valueOf(i2), list);
                                }
                            }
                            String str3 = split[0];
                            String str4 = split[2];
                            List list2 = (List) hashMap.get(str3);
                            if (list2 == null) {
                                list2 = new ArrayList();
                            }
                            if (!list2.contains(str4)) {
                                list2.add(str4.replace("﻿", ""));
                            }
                            hashMap.put(str3, list2);
                            c = 3;
                        }
                    }
                    yzb.a("AndesDictUtil", "[loadIncompatibleLabelDict] success, filePath: ".concat(str));
                    z = true;
                } catch (IOException e4) {
                    yzb.i("AndesDictUtil", "[loadIncompatibleLabelDict] fail.", e4);
                }
            }
        }
        if (!z) {
            List of = List.of("人", "小孩", "男人", "女人", "儿童");
            List of2 = List.of(85, 100, 207, 168, 254);
            HashMap hashMap4 = e;
            hashMap4.put("猫", of);
            hashMap4.put("狗", of);
            hashMap4.put("犬", of);
            hashMap4.put("狗狗", of);
            hashMap4.put("小狗", of);
            hashMap4.put("宠物狗", of);
            hashMap4.put("泰迪犬", of);
            hashMap4.put("二哈", of);
            hashMap4.put("猪", of);
            HashMap hashMap5 = g;
            hashMap5.put("猫", 4);
            hashMap5.put("狗", 3);
            hashMap5.put("犬", 3);
            hashMap5.put("狗狗", 3);
            hashMap5.put("小狗", 3);
            hashMap5.put("宠物狗", 3);
            hashMap5.put("泰迪犬", 345);
            hashMap5.put("二哈", 567);
            hashMap5.put("猪", 357);
            hashMap5.put("人", 85);
            hashMap5.put("小孩", 100);
            hashMap5.put("男人", 207);
            hashMap5.put("女人", 168);
            hashMap5.put("儿童", 254);
            HashMap hashMap6 = f;
            hashMap6.put(3, of2);
            hashMap6.put(4, of2);
            hashMap6.put(345, of2);
            hashMap6.put(567, of2);
        }
        ArrayList arrayList2 = h;
        arrayList2.add(85);
        arrayList2.add(Integer.valueOf((int) BuildConfig.API_LEVEL));
        arrayList2.add(100);
        arrayList2.add(254);
        arrayList2.add(86);
        arrayList2.add(1443);
        arrayList2.add(Integer.valueOf((int) Const.CODE_INVALID_OUTPUT_MAP_INDEX));
        arrayList2.add(Integer.valueOf((int) EventType.SCENE_MODE_VPN));
        arrayList2.add(207);
        arrayList2.add(168);
        arrayList2.add(653);
        arrayList2.add(101);
        arrayList2.add(501);
        arrayList2.add(159);
        arrayList2.add(Integer.valueOf((int) com.oplus.tbluniformeditor.plugins.transform.Const.TRANSFORM_CODE_INPUT_MAP_HEIGHT_INVALID));
        arrayList2.add(511);
        arrayList2.add(Integer.valueOf((int) Const.CODE_INPUT_MAP_INDEX_NULL));
        arrayList2.add(799);
        arrayList2.add(284);
        arrayList2.add(347);
        arrayList2.add(266);
        arrayList2.add(Integer.valueOf((int) Const.CODE_INVALID_INPUT_MAP_INDEX));
        arrayList2.add(Integer.valueOf((int) Downloads.Impl.STATUS_CANNOT_RESUME));
        arrayList2.add(246);
        arrayList2.add(399);
        arrayList2.add(1435);
        arrayList2.add(637);
        arrayList2.add(Integer.valueOf((int) GalleryProvider.VERSION_1517));
        arrayList2.add(826);
        arrayList2.add(682);
        arrayList2.add(727);
        arrayList2.add(1476);
        arrayList2.add(900);
        arrayList2.add(1423);
        arrayList2.add(222);
        arrayList2.add(630);
        arrayList2.add(624);
        ArrayList arrayList3 = i;
        arrayList3.addAll(arrayList2);
        arrayList3.add(Integer.valueOf((int) Downloads.Impl.STATUS_TOO_MANY_REDIRECTS));
        arrayList3.add(627);
        arrayList3.add(402);
        arrayList3.add(312);
        arrayList3.add(270);
        arrayList3.add(821);
        arrayList3.add(237);
        arrayList3.add(534);
        arrayList3.add(372);
        arrayList3.add(118);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0046, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a() {
        /*
            r5 = this;
            java.util.ArrayList r0 = r5.b
            if (r0 == 0) goto L_0x004a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000b
            goto L_0x004a
        L_0x000b:
            java.util.ArrayList r5 = r5.b
            java.util.Iterator r5 = r5.iterator()
        L_0x0011:
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0049
            java.lang.Object r0 = r5.next()
            com.oplus.aiunit.vision.rqj r0 = (com.oplus.aiunit.vision.rqj) r0
            java.util.ArrayList r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L_0x0046
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x002a
            goto L_0x0046
        L_0x002a:
            java.util.ArrayList r0 = r0.b
            java.util.Iterator r0 = r0.iterator()
        L_0x0030:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0045
            java.lang.Object r2 = r0.next()
            java.util.List r2 = (java.util.List) r2
            r4 = 524288(0x80000, float:7.34684E-40)
            boolean r2 = com.oplus.aiunit.vision.rqj.f(r4, r2)
            if (r2 != 0) goto L_0x0030
            goto L_0x0046
        L_0x0045:
            r1 = r3
        L_0x0046:
            if (r1 == 0) goto L_0x0011
            return r3
        L_0x0049:
            return r1
        L_0x004a:
            java.util.ArrayList r5 = r5.c
            boolean r5 = r5.isEmpty()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bbi.a():boolean");
    }

    public final SegmentDataDateLocationType b() {
        SegmentDataDateLocationType segmentDataDateLocationType;
        boolean z;
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            return SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            rqj rqj = (rqj) it.next();
            boolean anyMatch = ((List) rqj.b.stream().flatMap(new ggc(1)).collect(Collectors.toList())).stream().anyMatch(new pqj(0));
            boolean anyMatch2 = ((List) rqj.b.stream().flatMap(new oec(1)).collect(Collectors.toList())).stream().anyMatch(new qqj());
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < rqj.b.size(); i2++) {
                boolean anyMatch3 = ((List) rqj.b.get(i2)).stream().anyMatch(new hqj());
                upl upl = rqj.g;
                if (upl != null && upl.a() != null) {
                    z = !rqj.h((String) rqj.f9581a.get(i2));
                } else if (rqj.g(15, (List) rqj.b.get(i2)) || rqj.g(3840, (List) rqj.b.get(i2)) || rqj.f(524288, (List) rqj.b.get(i2)) || rqj.f(589824, (List) rqj.b.get(i2))) {
                    z = true;
                } else {
                    z = false;
                }
                if (!anyMatch3 && !z) {
                    arrayList3.add((String) rqj.f9581a.get(i2));
                } else if (!arrayList3.isEmpty()) {
                    arrayList2.add(new ArrayList(arrayList3));
                    arrayList3.clear();
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList2.add(new ArrayList(arrayList3));
            }
            if (!arrayList2.isEmpty() && arrayList2.stream().filter(new eqj(rqj, 0)).count() != 0) {
                segmentDataDateLocationType = SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION;
            } else if (!anyMatch || !anyMatch2) {
                if (anyMatch) {
                    segmentDataDateLocationType = SegmentDataDateLocationType.ONLY_DATE;
                } else if (!anyMatch2) {
                    segmentDataDateLocationType = SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION;
                } else if (rqj.e()) {
                    segmentDataDateLocationType = SegmentDataDateLocationType.ONLY_LOCATION_SPECIAL_LABEL;
                } else {
                    segmentDataDateLocationType = SegmentDataDateLocationType.ONLY_LOCATION;
                }
            } else if (rqj.e()) {
                segmentDataDateLocationType = SegmentDataDateLocationType.DATE_AND_LOCATION_SPECIAL_LABEL;
            } else {
                segmentDataDateLocationType = SegmentDataDateLocationType.DATE_AND_LOCATION;
            }
            if (segmentDataDateLocationType != SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION) {
                return segmentDataDateLocationType;
            }
        }
        return SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION;
    }

    public final String c() {
        boolean z;
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            yzb.a("QueryParseData", "[getMMSearchQuery] mSegments == null || mSegments.isEmpty().");
            return "";
        }
        rqj rqj = (rqj) this.b.get(0);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < rqj.f9581a.size(); i2++) {
            String str = (String) rqj.f9581a.get(i2);
            Iterator it = ((List) rqj.b.get(i2)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Integer num = (Integer) it.next();
                if ((num.intValue() & 15) > 0 || (num.intValue() & 3840) > 0) {
                    if (num.intValue() != 1792) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                HashMap<String, List<Integer>> hashMap = ibi.b;
                if (!ibi.a.a(str)) {
                }
            }
            if (i2 != 0 && cni.b(str)) {
                sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            }
            sb.append(str);
        }
        yzb.a("SegmentData", "[getMMSearchQuery] rawQuery: " + rqj.h + ", mmSearchQuery: " + ((Object) sb));
        return sb.toString();
    }

    public final ArrayList d() {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ibi ibi = ((rqj) it.next()).f;
            if (ibi != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<String, ArrayList<Integer>> entry : ibi.f5419a.entrySet()) {
                    String key = entry.getKey();
                    if (entry.getValue().contains(9)) {
                        arrayList2.add(key);
                    }
                }
                return arrayList2;
            }
        }
        return null;
    }

    public final int e() {
        ArrayList arrayList = this.b;
        int i2 = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                i2 += ((rqj) it.next()).f9581a.size();
            }
        }
        return i2;
    }

    public final boolean f() {
        boolean z;
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                rqj rqj = (rqj) it.next();
                ArrayList arrayList2 = rqj.b;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    z = false;
                    continue;
                } else {
                    z = ((List) rqj.b.stream().flatMap(new xdc(2)).collect(Collectors.toList())).stream().anyMatch(new dqj());
                    continue;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g(int i2) {
        boolean z;
        boolean z2;
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                rqj rqj = (rqj) it.next();
                ArrayList arrayList2 = rqj.b;
                if (!(arrayList2 == null || arrayList2.isEmpty() || i2 == -1)) {
                    for (int i3 = 0; i3 < rqj.b.size(); i3++) {
                        if (rqj.d((List) rqj.b.get(i3))) {
                            Iterator it2 = ((List) rqj.c.get(i3)).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((String) it2.next()).equals(String.valueOf(i2))) {
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                            }
                            if (z2) {
                                z = true;
                                continue;
                                break;
                            }
                        }
                    }
                }
                z = false;
                continue;
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean h() {
        boolean z;
        ArrayList arrayList = this.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                rqj rqj = (rqj) it.next();
                ArrayList arrayList2 = rqj.b;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    z = false;
                    continue;
                } else {
                    z = ((List) rqj.b.stream().flatMap(new aec(1)).collect(Collectors.toList())).stream().anyMatch(new iqj());
                    continue;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(int i2) {
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ibi ibi = ((rqj) it.next()).f;
            if (ibi != null) {
                return ibi.a(i2);
            }
        }
        return false;
    }

    public final boolean j() {
        for (Map.Entry entry : f.entrySet()) {
            if (g(((Integer) entry.getKey()).intValue()) && ((List) entry.getValue()).stream().noneMatch(new yai(this, 0))) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y9i y9i = (y9i) it.next();
            if ((y9i.b & 61440) != 0 && Objects.equals(y9i.f12460a, y9i.d)) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(int i2, String str) {
        List<Integer> list;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((rqj) it.next()).f != null) {
                    Intrinsics.checkNotNullParameter(str, "word");
                    HashMap<String, List<Integer>> hashMap = ibi.b;
                    list = null;
                    List<Integer> orDefault = hashMap.getOrDefault(str, null);
                    if (orDefault == null) {
                        Intrinsics.checkNotNullParameter(str, "word");
                        orDefault = hashMap.getOrDefault(str, null);
                    }
                    if (orDefault != null) {
                        list = orDefault;
                    }
                    if (list != null || !list.contains(Integer.valueOf(i2))) {
                        return false;
                    }
                    return true;
                }
            }
        }
        list = Collections.emptyList();
        if (list != null) {
        }
        return false;
    }

    public final Boolean m() {
        ArrayList arrayList = this.b;
        if (arrayList != null && arrayList.size() == 1 && ((rqj) this.b.get(0)).b.size() == 1 && !((List) ((rqj) this.b.get(0)).b.get(0)).isEmpty()) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                y9i y9i = (y9i) it.next();
                if (((List) ((rqj) this.b.get(0)).b.get(0)).contains(Integer.valueOf(y9i.b))) {
                    return Boolean.TRUE;
                }
                if ((y9i.b & 15) > 0 && (((Integer) ((List) ((rqj) this.b.get(0)).b.get(0)).get(0)).intValue() & 15) > 0) {
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    @NonNull
    public final String toString() {
        return "QueryParseData{mRawQuery='" + this.f2293a + "', mSegments=" + this.b + ", mCompleteQueries=" + this.c + '}';
    }
}
