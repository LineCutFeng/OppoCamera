package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: TextLayoutResult.java */
/* loaded from: classes5.dex */
public final class kwl {

    /* renamed from: a  reason: collision with root package name */
    public final lud[] f6502a;
    public boolean b = false;
    public ArrayList c;
    public HashMap d;
    public HashMap e;
    public HashMap f;

    public kwl(OCRResult oCRResult) {
        if (oCRResult == null || oCRResult.items == null) {
            this.f6502a = new lud[0];
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                OCRItem[] oCRItemArr = oCRResult.items;
                if (i >= oCRItemArr.length) {
                    break;
                }
                if (oCRItemArr[i] != null) {
                    i2++;
                }
                i++;
            } catch (Exception unused) {
                c0c.b("TextLayoutResult", Const.MSG_BEAUTY_INIT_ERROR);
                this.f6502a = new lud[0];
                return;
            }
        }
        this.f6502a = new lud[i2];
        int i3 = 0;
        while (true) {
            OCRItem[] oCRItemArr2 = oCRResult.items;
            if (i3 < oCRItemArr2.length) {
                OCRItem oCRItem = oCRItemArr2[i3];
                if (oCRItem != null) {
                    this.f6502a[i3] = new lud(oCRItem);
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public static TreeMap a(ArrayList arrayList, TreeSet treeSet) {
        TreeMap treeMap = new TreeMap();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) ((Map.Entry) it.next()).getKey()).intValue();
            if (!hashSet.contains(Integer.valueOf(intValue))) {
                hashSet.add(Integer.valueOf(intValue));
                HashSet hashSet2 = new HashSet();
                hashSet2.add(Integer.valueOf(intValue));
                for (int i = 1; i <= 3; i++) {
                    int i2 = intValue + i;
                    if (i2 > 90) {
                        i2 -= 180;
                    }
                    if (treeSet.contains(Integer.valueOf(i2)) && !hashSet.contains(Integer.valueOf(i2))) {
                        hashSet2.add(Integer.valueOf(i2));
                        hashSet.add(Integer.valueOf(i2));
                    }
                    int i3 = intValue - i;
                    if (i3 <= -90) {
                        i3 += 180;
                    }
                    if (treeSet.contains(Integer.valueOf(i3)) && !hashSet.contains(Integer.valueOf(i3))) {
                        hashSet2.add(Integer.valueOf(i3));
                        hashSet.add(Integer.valueOf(i3));
                    }
                }
                treeMap.put(Integer.valueOf(intValue), hashSet2);
            }
        }
        return treeMap;
    }

    public static void d(ArrayList arrayList, ArrayList arrayList2, TreeMap treeMap, Map map) {
        List list;
        for (Integer num : treeMap.keySet()) {
            if (treeMap.containsKey(num)) {
                list = (List) treeMap.get(num);
            } else {
                list = null;
            }
            if (list != null) {
                HashSet hashSet = new HashSet();
                int[] iArr = new int[8];
                int i = 0;
                if (list.size() == 1) {
                    arrayList.add(new HashSet(list));
                    arrayList2.add((int[]) map.get(list.get(0)));
                } else {
                    boolean z = false;
                    while (i < list.size() - 1) {
                        int intValue = ((Integer) list.get(i)).intValue();
                        i++;
                        int intValue2 = ((Integer) list.get(i)).intValue();
                        hashSet.add(Integer.valueOf(intValue));
                        if (!z) {
                            iArr = (int[]) map.get(Integer.valueOf(intValue));
                        }
                        if (lwl.h((int[]) map.get(Integer.valueOf(intValue)), (int[]) map.get(Integer.valueOf(intValue2)))) {
                            hashSet.add(Integer.valueOf(intValue2));
                            if (z) {
                                iArr = lwl.f(iArr, (int[]) map.get(Integer.valueOf(intValue2)));
                            } else {
                                iArr = lwl.f((int[]) map.get(Integer.valueOf(intValue)), (int[]) map.get(Integer.valueOf(intValue2)));
                                z = true;
                            }
                        } else {
                            arrayList.add(hashSet);
                            arrayList2.add(iArr);
                            hashSet = new HashSet();
                            iArr = new int[8];
                            z = false;
                        }
                    }
                    if (z) {
                        c0c.a("DoLayout", "not null");
                        arrayList.add(hashSet);
                        arrayList2.add(iArr);
                    } else {
                        hashSet.add((Integer) k73.a(list, 1));
                        arrayList.add(hashSet);
                        arrayList2.add((int[]) map.get(list.get(list.size() - 1)));
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void e(ArrayList arrayList, TreeMap treeMap) {
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = false;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (!zArr[i3]) {
                ArrayList arrayList2 = new ArrayList(10);
                treeMap.put(Integer.valueOf(i2), arrayList2);
                Map.Entry entry = (Map.Entry) arrayList.get(i3);
                arrayList2.add((Integer) entry.getKey());
                zArr[i3] = true;
                for (int i4 = i3 + 1; i4 < arrayList.size(); i4++) {
                    if (!zArr[i4]) {
                        Map.Entry entry2 = (Map.Entry) arrayList.get(i4);
                        if (lwl.j((int[]) entry.getValue(), (int[]) entry2.getValue())) {
                            arrayList2.add((Integer) entry2.getKey());
                            zArr[i4] = true;
                        }
                    }
                }
                i2++;
            }
        }
    }

    public static HashMap g(TreeSet treeSet, HashMap hashMap) {
        HashMap hashMap2 = new HashMap();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            int intValue2 = ((Integer) hashMap.get(Integer.valueOf(intValue))).intValue();
            for (int i = 1; i <= 3; i++) {
                int i2 = intValue + i;
                if (i2 > 90) {
                    i2 -= 180;
                }
                int intValue3 = ((Integer) hashMap.getOrDefault(Integer.valueOf(i2), 0)).intValue() + intValue2;
                int i3 = intValue - i;
                if (i3 <= -90) {
                    i3 += 180;
                }
                intValue2 = ((Integer) hashMap.getOrDefault(Integer.valueOf(i3), 0)).intValue() + intValue3;
            }
            hashMap2.put(Integer.valueOf(intValue), Integer.valueOf(intValue2));
        }
        return hashMap2;
    }

    public final TreeSet<Integer> b() {
        double d;
        TreeSet<Integer> treeSet = new TreeSet<>();
        lud[] ludArr = this.f6502a;
        for (lud lud : ludArr) {
            double[] dArr = lud.f6926a.rect;
            double[] dArr2 = {dArr[0], dArr[1]};
            double[] dArr3 = {dArr[2], dArr[3]};
            double[] dArr4 = {dArr[4], dArr[5]};
            if (lwl.b(dArr2, dArr3) > lwl.b(dArr3, dArr4)) {
                d = lwl.a(dArr2, dArr3);
            } else {
                d = lwl.a(dArr3, dArr4);
            }
            int round = (int) Math.round(d);
            if (round == -90) {
                lud.d = 90;
            } else {
                lud.d = round;
            }
            treeSet.add(Integer.valueOf(lud.d));
        }
        return treeSet;
    }

    public final void c(HashMap hashMap, HashMap hashMap2, TreeMap treeMap) {
        boolean[] zArr;
        Iterator it;
        lud[] ludArr;
        int i;
        int i2;
        int i3;
        lud[] ludArr2 = this.f6502a;
        boolean[] zArr2 = new boolean[ludArr2.length];
        int i4 = 0;
        for (int i5 = 0; i5 < ludArr2.length; i5++) {
            zArr2[i5] = false;
        }
        Iterator it2 = treeMap.keySet().iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            HashSet hashSet = new HashSet();
            int i6 = i4;
            while (i6 < ludArr2.length) {
                if (!zArr2[i6]) {
                    lud lud = ludArr2[i6];
                    int i7 = lud.d;
                    double[] dArr = lud.f6926a.rect;
                    if (dArr != null) {
                        Set set = (Set) treeMap.get(num);
                        if (set != null) {
                            int intValue = num.intValue();
                            if (i7 * intValue >= 0) {
                                i2 = Math.abs(i7 - intValue);
                            } else {
                                if (i7 >= 0) {
                                    i3 = (180 - i7) + intValue;
                                } else {
                                    i3 = (180 - intValue) + i7;
                                }
                                i2 = Math.min(Math.abs(i7 - intValue), i3);
                            }
                            if (i2 <= 3 && set.contains(Integer.valueOf(i7))) {
                                hashSet.add(Integer.valueOf(i6));
                                zArr2[i6] = true;
                                int[] iArr = new int[8];
                                int i8 = i4;
                                while (i8 < dArr.length / 2) {
                                    int i9 = i8 * 2;
                                    double d = dArr[i9];
                                    int i10 = i9 + 1;
                                    double d2 = dArr[i10];
                                    double radians = Math.toRadians((double) num.intValue());
                                    double d3 = d - 0.0d;
                                    double d4 = d2 - 0.0d;
                                    int[] iArr2 = {(int) (((Math.cos(radians) * d3) - (Math.sin(radians) * d4)) + 0.0d), (int) ((Math.cos(radians) * d4) + (Math.sin(radians) * d3) + 0.0d)};
                                    iArr[i9] = iArr2[0];
                                    iArr[i10] = iArr2[1];
                                    i8++;
                                    ludArr2 = ludArr2;
                                    it2 = it2;
                                    i4 = 0;
                                    zArr2 = zArr2;
                                }
                                ludArr = ludArr2;
                                zArr = zArr2;
                                i = i4;
                                it = it2;
                                hashMap2.put(Integer.valueOf(i6), iArr);
                                i6++;
                                i4 = i;
                                ludArr2 = ludArr;
                                it2 = it;
                                zArr2 = zArr;
                            }
                        }
                        ludArr = ludArr2;
                        zArr = zArr2;
                        i = i4;
                        it = it2;
                        i6++;
                        i4 = i;
                        ludArr2 = ludArr;
                        it2 = it;
                        zArr2 = zArr;
                    }
                }
                ludArr = ludArr2;
                zArr = zArr2;
                i = i4;
                it = it2;
                i6++;
                i4 = i;
                ludArr2 = ludArr;
                it2 = it;
                zArr2 = zArr;
            }
            hashMap.put(num, hashSet);
            i4 = i4;
            ludArr2 = ludArr2;
            zArr2 = zArr2;
        }
    }

    public final HashMap f() {
        HashMap hashMap = new HashMap();
        for (lud lud : this.f6502a) {
            int i = lud.d;
            if (!hashMap.containsKey(Integer.valueOf(i))) {
                hashMap.put(Integer.valueOf(i), 1);
            } else {
                hashMap.replace(Integer.valueOf(i), Integer.valueOf(((Integer) hashMap.get(Integer.valueOf(i))).intValue() + 1));
            }
        }
        return hashMap;
    }
}
