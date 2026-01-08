package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.aiunit.vision.x8k;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.util.ShareUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ShareAppSortHelper.java */
/* loaded from: classes10.dex */
public final class k6k {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f6179a = new ArrayList();
    public static HashMap b = new HashMap();

    /* compiled from: ShareAppSortHelper.java */
    /* loaded from: classes10.dex */
    public static class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        public final ResolveInfo f6180a;
        public final int b;

        public a(ResolveInfo resolveInfo, int i) {
            this.f6180a = resolveInfo;
            this.b = i;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return Integer.compare(this.b, aVar.b);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (!(obj instanceof a) || Integer.compare(this.b, ((a) obj).b) != 0) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return super.hashCode();
        }
    }

    public static void a(Context context, ArrayList arrayList) {
        HashMap hashMap;
        ResolveInfo resolveInfo;
        String flattenToShortString;
        boolean z;
        List<String> list;
        List<String> list2;
        ComponentInfo componentInfo;
        boolean z2;
        HashMap<String, List<String>> hashMap2;
        boolean z3;
        HashMap<String, List<String>> hashMap3;
        kg8.b("ShareAppSortHelper", 3, "resort: inputList = " + arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList<x8k.a> arrayList3 = x8k.p().m;
        ComponentInfo componentInfo2 = null;
        if (arrayList3 == null) {
            arrayList2 = null;
        } else {
            Iterator<x8k.a> it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().f12012a);
            }
        }
        kg8.e("ShareAppSortHelper", "resort: priority = " + arrayList2, null);
        if (!arrayList.isEmpty()) {
            x8k p = x8k.p();
            p.getClass();
            if (TextUtils.isEmpty("gallery") || (hashMap3 = p.k) == null) {
                list = new ArrayList<>();
            } else {
                list = hashMap3.get("gallery");
            }
            kg8.e("ShareAppSortHelper", "filterBlackApps: blackPackageList = " + list, null);
            if (list != null && !list.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it2.next()).activityInfo;
                    if (activityInfo != null) {
                        String str = activityInfo.packageName;
                        List<String> list3 = list;
                        if (!list3.isEmpty() && str != null && list3.contains(str)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            kg8.e("ShareAppSortHelper", "filterBlackApps: remove black package : " + activityInfo.packageName, null);
                            it2.remove();
                        }
                    }
                }
            }
            x8k p2 = x8k.p();
            p2.getClass();
            if (TextUtils.isEmpty("gallery") || (hashMap2 = p2.l) == null) {
                list2 = new ArrayList<>();
            } else {
                list2 = hashMap2.get("gallery");
            }
            kg8.e("ShareAppSortHelper", "filterBlackApps: blackActivityNameList = " + list2, null);
            if (list2 != null && !list2.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ResolveInfo resolveInfo2 = (ResolveInfo) it3.next();
                    if (resolveInfo2 == null || ((componentInfo = resolveInfo2.activityInfo) == null && (componentInfo = resolveInfo2.serviceInfo) == null && (componentInfo = resolveInfo2.providerInfo) == null)) {
                        componentInfo = null;
                    }
                    if (componentInfo == null) {
                        kg8.e("ShareAppSortHelper", "filterBlackApps: componentInfo is null", null);
                    } else {
                        String flattenToShortString2 = new ComponentName(componentInfo.packageName, componentInfo.name).flattenToShortString();
                        List<String> list4 = list2;
                        if (!list4.isEmpty() && flattenToShortString2 != null && list4.contains(flattenToShortString2)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            kg8.e("ShareAppSortHelper", "filterBlackApps: remove black activityName : " + flattenToShortString2, null);
                            it3.remove();
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            hashMap = new HashMap();
        } else {
            HashMap hashMap4 = new HashMap();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                ResolveInfo resolveInfo3 = (ResolveInfo) it4.next();
                ActivityInfo activityInfo2 = resolveInfo3.activityInfo;
                if (activityInfo2 != null) {
                    String str2 = activityInfo2.packageName;
                    if (!fb5.a(resolveInfo3)) {
                        ((List) hashMap4.computeIfAbsent(str2, new wdc(3))).add(resolveInfo3);
                    }
                }
            }
            hashMap = new HashMap();
            for (Map.Entry entry : hashMap4.entrySet()) {
                List list5 = (List) entry.getValue();
                if (list5.size() > 1) {
                    hashMap.put((String) entry.getKey(), list5);
                }
            }
        }
        b = hashMap;
        if (!arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                ResolveInfo resolveInfo4 = (ResolveInfo) it5.next();
                ActivityInfo activityInfo3 = resolveInfo4.activityInfo;
                if (activityInfo3 != null && !hashSet.add(activityInfo3.packageName) && !fb5.a(resolveInfo4)) {
                    it5.remove();
                }
            }
        }
        if (arrayList.size() != 0) {
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            String string = Settings.Secure.getString(context.getContentResolver(), "gallery_pin_list");
            kg8.e("ShareAppSortHelper", "[startToResort] galleryPinList = " + string, null);
            if (!TextUtils.isEmpty(string)) {
                arrayList7 = new ArrayList(Arrays.asList(string.split(Constants.DataMigration.SPLIT_TAG)));
            }
            ArrayList arrayList8 = f6179a;
            arrayList8.clear();
            arrayList8.addAll(arrayList7);
            HashMap hashMap5 = new HashMap();
            HashMap hashMap6 = new HashMap();
            for (int i = 0; i < arrayList7.size(); i++) {
                hashMap5.put((String) arrayList7.get(i), Integer.valueOf(i));
            }
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    hashMap6.put((String) arrayList2.get(i2), Integer.valueOf(i2));
                }
            }
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            int i3 = 0;
            while (i3 < arrayList.size()) {
                ResolveInfo resolveInfo5 = (ResolveInfo) arrayList.get(i3);
                if (resolveInfo5 != null) {
                    ActivityInfo activityInfo4 = resolveInfo5.activityInfo;
                    if (activityInfo4.exported || activityInfo4.packageName.equals(context.getPackageName())) {
                        ComponentInfo componentInfo3 = resolveInfo5.activityInfo;
                        if (componentInfo3 == null && (componentInfo3 = resolveInfo5.serviceInfo) == null && (componentInfo3 = resolveInfo5.providerInfo) == null) {
                            componentInfo3 = componentInfo2;
                        }
                        if (!(componentInfo3 == null || (flattenToShortString = new ComponentName(componentInfo3.packageName, componentInfo3.name).flattenToShortString()) == null)) {
                            if (arrayList7.size() > 0) {
                                z = hashMap5.containsKey(flattenToShortString);
                            } else {
                                z = false;
                            }
                            if (z) {
                                arrayList9.add(new a(resolveInfo5, ((Integer) hashMap5.get(flattenToShortString)).intValue()));
                            } else if (hashMap6.size() <= 0 || arrayList2 == null || !arrayList2.contains(flattenToShortString)) {
                                arrayList6.add(resolveInfo5);
                            } else {
                                arrayList10.add(new a(resolveInfo5, ((Integer) hashMap6.get(flattenToShortString)).intValue()));
                            }
                        }
                    }
                }
                i3++;
                componentInfo2 = null;
            }
            Collections.sort(arrayList9);
            Collections.sort(arrayList10);
            for (int i4 = 0; i4 < arrayList9.size(); i4++) {
                arrayList4.add(((a) arrayList9.get(i4)).f6180a);
            }
            arrayList.clear();
            if (ShareUtils.h() || !ShareUtils.l()) {
                for (int i5 = 0; i5 < arrayList10.size(); i5++) {
                    arrayList5.add(((a) arrayList10.get(i5)).f6180a);
                }
                arrayList.addAll(arrayList4);
            } else {
                ResolveInfo resolveInfo6 = null;
                for (int i6 = 0; i6 < arrayList10.size(); i6++) {
                    if ("com.google.android.gms".equals(((a) arrayList10.get(i6)).f6180a.activityInfo.packageName)) {
                        resolveInfo6 = ((a) arrayList10.get(i6)).f6180a;
                    } else {
                        arrayList5.add(((a) arrayList10.get(i6)).f6180a);
                    }
                }
                Iterator it6 = arrayList6.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        resolveInfo = null;
                        break;
                    }
                    resolveInfo = (ResolveInfo) it6.next();
                    if (y11.f.d().equals(resolveInfo.activityInfo.packageName)) {
                        arrayList6.remove(resolveInfo);
                        break;
                    }
                }
                if (resolveInfo6 != null) {
                    kg8.e("ShareAppSortHelper", "[startToResort] addNearByResolveInfo : " + resolveInfo6, null);
                    arrayList.add(resolveInfo6);
                }
                arrayList.addAll(arrayList4);
                if (resolveInfo != null) {
                    kg8.e("ShareAppSortHelper", "[startToResort] addOshareResolveInfo : " + resolveInfo, null);
                    arrayList.add(resolveInfo);
                }
            }
            arrayList.addAll(arrayList5);
            arrayList.addAll(arrayList6);
            kg8.e("ShareAppSortHelper", "[startToResort] pinnedList : " + arrayList4 + "[startToResort] priorityList : " + arrayList5 + "[startToResort] otherList : " + arrayList6, null);
        }
    }
}
