package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.gfi;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SeniorPickedTrackManager.kt */
@SourceDebugExtension({"SMAP\nSeniorPickedTrackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeniorPickedTrackManager.kt\ncom/oplus/gallery/business_lib/helper/SeniorPickedTrackManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,468:1\n1855#2:469\n1855#2,2:470\n1856#2:472\n215#3,2:473\n73#4:475\n*S KotlinDebug\n*F\n+ 1 SeniorPickedTrackManager.kt\ncom/oplus/gallery/business_lib/helper/SeniorPickedTrackManager\n*L\n456#1:469\n457#1:470,2\n456#1:472\n463#1:473,2\n381#1:475\n*E\n"})
/* loaded from: classes8.dex */
public final class ixj {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList<Pair<Float, Float>> f5672a;

    static {
        ArrayList<Pair<Float, Float>> arrayList = new ArrayList<>();
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        arrayList.add(new Pair<>(valueOf, valueOf2));
        Float valueOf3 = Float.valueOf(2.0f);
        arrayList.add(new Pair<>(valueOf2, valueOf3));
        float f = 3.0f;
        arrayList.add(new Pair<>(valueOf3, Float.valueOf(3.0f)));
        while (f < 5.0f) {
            Float valueOf4 = Float.valueOf(f);
            f += 0.1f;
            arrayList.add(new Pair<>(valueOf4, Float.valueOf(f)));
        }
        f5672a = arrayList;
    }

    @JvmStatic
    public static final void a(Cursor cursor, LinkedHashMap linkedHashMap) {
        while (cursor.moveToNext()) {
            linkedHashMap.put(Integer.valueOf(cursor.getInt(0)), Integer.valueOf(cursor.getInt(1)));
        }
    }

    @JvmStatic
    public static final void b(Cursor cursor, StringBuilder sb) {
        boolean contains;
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        tjb f = tjb.f();
        int i2 = 0;
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(0);
            if (i3 != i2) {
                if (i2 > 0) {
                    synchronized (f) {
                        f.e();
                        contains = f.f10374a.contains(Integer.valueOf(i2));
                    }
                    if (contains) {
                        String e = zhb.e(i2);
                        if (e == null || e.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            Intrinsics.checkNotNull(e);
                            sb.append(e);
                            sb.append(EventType.EventAssociationExtra.JOINT);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                float floatValue = ((Number) it.next()).floatValue();
                                Iterator<Pair<Float, Float>> it2 = f5672a.iterator();
                                while (it2.hasNext()) {
                                    Pair<Float, Float> next = it2.next();
                                    if (floatValue >= next.getFirst().floatValue() && floatValue < next.getSecond().floatValue()) {
                                        Integer num = (Integer) linkedHashMap.get(next);
                                        if (num != null) {
                                            i = num.intValue() + 1;
                                        } else {
                                            i = 1;
                                        }
                                        linkedHashMap.put(next, Integer.valueOf(i));
                                    }
                                }
                            }
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                float floatValue2 = ((Number) ((Pair) entry.getKey()).getFirst()).floatValue();
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String b = gg8.b(new Object[]{Float.valueOf(floatValue2)}, 1, "%.1f", "format(...)");
                                int intValue = ((Number) entry.getValue()).intValue();
                                sb.append(b);
                                sb.append("-");
                                sb.append(intValue);
                                sb.append("|");
                            }
                            sb.append(",");
                        }
                    }
                    arrayList.clear();
                }
                i2 = i3;
            }
            arrayList.add(Float.valueOf(cursor.getFloat(1)));
        }
    }

    @JvmStatic
    public static final String c(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = " SELECT scene_id FROM scan_label WHERE " + m65.E("_data", list);
        aVar.h = new gxj(linkedHashMap, 0);
        new gfi(aVar).a();
        return e7c.g(linkedHashMap);
    }

    @JvmStatic
    public static final String d(int i) {
        StringBuilder sb = new StringBuilder(" CASE ");
        Iterator<Pair<Float, Float>> it = f5672a.iterator();
        while (it.hasNext()) {
            Pair<Float, Float> next = it.next();
            float floatValue = next.getFirst().floatValue();
            float floatValue2 = next.getSecond().floatValue();
            StringBuilder a2 = wdo.a(" WHEN ");
            a2.append("senior_score >= " + floatValue);
            a2.append(" AND ");
            a2.append("senior_score < " + floatValue2);
            StringBuilder sb2 = new StringBuilder(" THEN '");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(floatValue)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            sb2.append(format);
            sb2.append('\'');
            a2.append(sb2.toString());
            Intrinsics.checkNotNullExpressionValue(a2, "append(...)");
            sb.append((CharSequence) a2);
        }
        sb.append(" END");
        StringBuilder sb3 = new StringBuilder(" SELECT ");
        sb3.append((CharSequence) sb);
        sb3.append(" AS senior_score,count(*) FROM senior_media INNER JOIN local_media ON senior_media._data = local_media._data");
        sb3.append(" where media_type=" + i + " and senior_score>=0");
        sb3.append(" GROUP BY ");
        sb3.append((CharSequence) sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = sb3.toString();
            aVar.g = null;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        Integer valueOf = Integer.valueOf(cursor3.getInt(1));
                        Intrinsics.checkNotNull(string);
                        linkedHashMap.put(string, valueOf);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
        } catch (Exception e) {
            r6o.a("queryQualityScoreGroup, Exception = ", e, "SeniorPickedTrackManager", null);
        }
        StringBuilder sb4 = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getValue()).intValue();
            sb4.append((String) entry.getKey());
            sb4.append("-");
            sb4.append(intValue);
            sb4.append("|");
        }
        String sb5 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        return sb5;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable, java.lang.String[]] */
    @JvmStatic
    public static final String e(int i) {
        StringBuilder sb = new StringBuilder();
        StringBuilder a2 = be8.a("select scene_id, senior_score from local_media inner join scan_label on scan_label._data = local_media._data inner join senior_media on senior_media._data = local_media._data where local_media.media_type=", i, " and senior_score>=0 and ");
        a2.append(m65.m("local_media"));
        a2.append(" and is_recycled=0 and scene_id>0 order by scene_id asc");
        String sb2 = a2.toString();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb2;
        th = 0;
        aVar.g = th;
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                b(cursor2, sb);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    @JvmStatic
    public static final String f(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = " SELECT senior_score FROM senior_media WHERE " + m65.E("_data", list);
        aVar.h = new hxj(linkedHashMap, 0);
        new gfi(aVar).a();
        return e7c.g(linkedHashMap);
    }
}
