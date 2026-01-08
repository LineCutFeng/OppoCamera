package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.os.SystemClock;
import com.heytap.baselib.database.TapDatabase;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventRealTime;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: TrackEventDaoImpl.kt */
/* loaded from: classes11.dex */
public final class mmm implements lmm {

    /* renamed from: a  reason: collision with root package name */
    public final Object f7236a = new Object();
    public final long b;
    public final TapDatabase c;
    public final File d;

    public mmm(long j, TapDatabase tapDatabase, File file) {
        Intrinsics.checkParameterIsNotNull(tapDatabase, "database");
        Intrinsics.checkParameterIsNotNull(file, "databaseFile");
        this.b = j;
        this.c = tapDatabase;
        this.d = file;
    }

    public static LinkedHashMap h(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qoa qoa = (qoa) it.next();
            Class<?> cls = qoa.getClass();
            if (linkedHashMap.containsKey(cls)) {
                Object obj = linkedHashMap.get(cls);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                ((List) obj).add(qoa);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(qoa);
                linkedHashMap.put(cls, arrayList);
            }
        }
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int a(List<Long> list, int i, int i2, Class<? extends qoa> cls) {
        int intValue;
        Intrinsics.checkParameterIsNotNull(list, "ids");
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        synchronized (this.f7236a) {
            try {
                Result.Companion companion = Result.Companion;
                StringBuilder sb = new StringBuilder();
                for (Number number : list) {
                    sb.append(number.longValue());
                    sb.append(",");
                }
                String substring = sb.substring(0, sb.length() - 1);
                TapDatabase tapDatabase = this.c;
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_cache_status", Integer.valueOf(i));
                tapDatabase.h(contentValues, "_id in (" + substring + ')', cls);
                Object r4 = Result.m99constructorimpl(0);
                if (Result.m105isFailureimpl(r4)) {
                    r4 = 0;
                }
                intValue = ((Number) r4).intValue();
                Unit unit = Unit.INSTANCE;
            }
        }
        return intValue;
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int b(List<? extends qoa> list) {
        int intValue;
        Intrinsics.checkParameterIsNotNull(list, "data");
        if (list.isEmpty()) {
            i0c.b(tmm.f10424a, "TrackRecord", tmc.a(new StringBuilder("appId=["), this.b, "], delete event data is null or empty."), null, 12);
            return 0;
        }
        synchronized (this.f7236a) {
            try {
                Result.Companion companion = Result.Companion;
                StringBuilder sb = new StringBuilder();
                for (qoa qoa : list) {
                    sb.append(qoa.get_id());
                    sb.append(",");
                }
                String substring = sb.substring(0, sb.length() - 1);
                this.c.b(list.get(0).getClass(), "_id in (" + substring + ')');
                Object r6 = Result.m99constructorimpl(Integer.valueOf(list.size()));
                if (Result.m105isFailureimpl(r6)) {
                    r6 = 0;
                }
                intValue = ((Number) r6).intValue();
                Unit unit = Unit.INSTANCE;
            }
        }
        return intValue;
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final List<qoa> c(long j, int i, int i2, Class<? extends qoa> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        return d(j, i, -1, i2, cls);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List<com.oplus.aiunit.vision.qoa>, T, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.lmm
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qoa> d(long r14, int r16, int r17, int r18, java.lang.Class<? extends com.oplus.aiunit.vision.qoa> r19) {
        /*
            r13 = this;
            r0 = r13
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r4 = "data_type="
            java.lang.String r5 = "event_cache_status="
            java.lang.String r6 = "_id >= "
            java.lang.String r7 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r7)
            com.oplus.aiunit.vision.i0c r7 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r8 = "Track.TrackEventDaoImpl"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "appId["
            r9.<init>(r10)
            long r10 = r0.b
            r9.append(r10)
            java.lang.String r10 = "]  queryTrackMetaBeanList start, clazz="
            r9.append(r10)
            java.lang.String r10 = r19.getSimpleName()
            r9.append(r10)
            java.lang.String r10 = ", eventCacheStatus:"
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = " , dataType:"
            r9.append(r10)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            r10 = 0
            r11 = 12
            com.oplus.aiunit.vision.i0c.b(r7, r8, r9, r10, r11)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.Object r8 = r0.f7236a
            monitor-enter(r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: all -> 0x00b7
            r9.<init>()     // Catch: all -> 0x00b7
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: all -> 0x00b7
            r10.<init>(r6)     // Catch: all -> 0x00b7
            r11 = r14
            r10.append(r14)     // Catch: all -> 0x00b7
            java.lang.String r6 = r10.toString()     // Catch: all -> 0x00b7
            r9.append(r6)     // Catch: all -> 0x00b7
            java.lang.String r6 = " AND "
            r9.append(r6)     // Catch: all -> 0x00b7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x00b7
            r6.<init>(r5)     // Catch: all -> 0x00b7
            r6.append(r2)     // Catch: all -> 0x00b7
            java.lang.String r2 = r6.toString()     // Catch: all -> 0x00b7
            r9.append(r2)     // Catch: all -> 0x00b7
            r2 = -1
            if (r1 == r2) goto L_0x0090
            java.lang.String r2 = " AND "
            r9.append(r2)     // Catch: all -> 0x00b7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x00b7
            r2.<init>(r4)     // Catch: all -> 0x00b7
            r2.append(r1)     // Catch: all -> 0x00b7
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x00b7
            r9.append(r1)     // Catch: all -> 0x00b7
        L_0x0090:
            com.heytap.baselib.database.TapDatabase r0 = r0.c     // Catch: all -> 0x00b7
            com.oplus.aiunit.vision.xai r1 = new com.oplus.aiunit.vision.xai     // Catch: all -> 0x00b7
            java.lang.String r2 = r9.toString()     // Catch: all -> 0x00b7
            r4 = 0
            java.lang.String r5 = java.lang.String.valueOf(r16)     // Catch: all -> 0x00b7
            java.lang.String r6 = "_id ASC"
            r9 = 59
            r13 = r1
            r14 = r2
            r15 = r4
            r16 = r6
            r17 = r5
            r18 = r9
            r13.<init>(r14, r15, r16, r17, r18)     // Catch: all -> 0x00b7
            java.util.ArrayList r0 = r0.f(r1, r3)     // Catch: all -> 0x00b7
            r7.element = r0     // Catch: all -> 0x00b7
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00b7
            monitor-exit(r8)
            return r0
        L_0x00b7:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mmm.d(long, int, int, int, java.lang.Class):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int e(List<? extends qoa> list) {
        Intrinsics.checkParameterIsNotNull(list, "data");
        i0c.h(tmm.f10424a, "Track.TrackEventDaoImpl", dic.a(list, new StringBuilder("insert ITrackEventList:")), null, 12);
        int i = -1;
        if (list.isEmpty()) {
            return -1;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.f7236a) {
            if (g()) {
                i0c.h(tmm.f10424a, "Track.TrackEventDaoImpl", "There is not enough space left on the device to store events, so will delete 100 oldest events", null, 12);
                if (j(list) > 0) {
                    i = k(list);
                }
            } else {
                i = k(list);
            }
            intRef.element = i;
            Unit unit = Unit.INSTANCE;
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.lmm
    public final int f(int i, Class<? extends qoa> cls) {
        int g;
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.f7236a) {
            TapDatabase tapDatabase = this.c;
            g = tapDatabase.g(cls, "data_type=" + i);
            intRef.element = g;
            Unit unit = Unit.INSTANCE;
        }
        return g;
    }

    public final boolean g() {
        File file = this.d;
        if (file.exists()) {
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "Track.TrackEventDaoImpl", "database size is:" + (((float) file.length()) / 1048576.0f) + 'M', null, 12);
            long length = file.length();
            glm.v.getClass();
            if (length >= glm.b.a(this.b).p) {
                return true;
            }
        }
        return false;
    }

    public final int i(int i, String str, Class cls) {
        Integer num;
        int i2;
        try {
            Result.Companion companion = Result.Companion;
            ArrayList f = this.c.f(new xai(str, null, "event_time ASC", String.valueOf(i), 59), cls);
            if (f != null) {
                i2 = b(f);
            } else {
                i2 = 0;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(num)) {
            num = 0;
        }
        return ((Number) num).intValue();
    }

    public final int j(List<? extends qoa> list) {
        List listOf = CollectionsKt.listOf((Object[]) new Class[]{TrackEventHashWifi.class, TrackEventHashAllNet.class, TrackEventWifi.class, TrackEventAllNet.class, TrackEventRealTime.class});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str = "data_type = " + DataType.TECH.value();
        int i = i(100, str, list.get(0).getClass());
        int i2 = 0;
        while (i < 100 && i2 < listOf.size()) {
            if (!Intrinsics.areEqual((Class) listOf.get(i2), list.get(0).getClass())) {
                i = i(100 - i, str, (Class) listOf.get(i2)) + i;
            }
            i2++;
        }
        i0c i0c = tmm.f10424a;
        StringBuilder sb = new StringBuilder("appId=[");
        long j = this.b;
        sb.append(j);
        sb.append("], deleted [");
        sb.append(i);
        sb.append("] TECH oldest events. 耗时:");
        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
        sb.append(" ms");
        i0c.b(i0c, "TrackRecord", sb.toString(), null, 12);
        if (i < 100) {
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            String str2 = "data_type = " + DataType.BIZ.value();
            int i3 = 0;
            i = i(100 - i, str2, list.get(0).getClass());
            int i4 = 0;
            for (int i5 = 100; i < i5 && i4 < listOf.size(); i5 = 100) {
                if (!Intrinsics.areEqual((Class) listOf.get(i4), list.get(i3).getClass())) {
                    i += i(100 - i, str2, (Class) listOf.get(i4));
                }
                i4++;
                i3 = 0;
            }
            i0c.b(tmm.f10424a, "TrackRecord", "appId=[" + j + "], deleted [" + i + "] BIZ oldest events. 耗时:" + (SystemClock.elapsedRealtime() - elapsedRealtime2) + " ms", null, 12);
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int k(java.util.List<? extends com.oplus.aiunit.vision.qoa> r11) {
        /*
            r10 = this;
            r0 = -1
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0071
            java.util.LinkedHashMap r1 = h(r11)     // Catch: all -> 0x0071
            java.util.Collection r1 = r1.values()     // Catch: all -> 0x0071
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: all -> 0x0071
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x0071
            r2 = 0
            r3 = r2
        L_0x0013:
            boolean r4 = r1.hasNext()     // Catch: all -> 0x0071
            r5 = 0
            if (r4 == 0) goto L_0x0053
            java.lang.Object r3 = r1.next()     // Catch: all -> 0x0071
            java.util.List r3 = (java.util.List) r3     // Catch: all -> 0x0071
            com.heytap.baselib.database.TapDatabase r4 = r10.c     // Catch: all -> 0x0071
            com.heytap.baselib.database.ITapDatabase$InsertType r6 = com.heytap.baselib.database.ITapDatabase$InsertType.TYPE_INSERT_IGNORE_ON_CONFLICT     // Catch: all -> 0x0071
            java.lang.Long[] r3 = r4.e(r3, r6)     // Catch: all -> 0x0071
            com.oplus.aiunit.vision.i0c r4 = com.oplus.aiunit.vision.tmm.f10424a     // Catch: all -> 0x0071
            java.lang.String r6 = "Track.TrackEventDaoImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x0071
            r7.<init>()     // Catch: all -> 0x0071
            java.lang.String r8 = "appId["
            r7.append(r8)     // Catch: all -> 0x0071
            long r8 = r10.b     // Catch: all -> 0x0071
            r7.append(r8)     // Catch: all -> 0x0071
            java.lang.String r8 = "] insertTrackMetaBean array="
            r7.append(r8)     // Catch: all -> 0x0071
            if (r3 == 0) goto L_0x0045
            r5 = r3[r5]     // Catch: all -> 0x0071
            goto L_0x0046
        L_0x0045:
            r5 = r2
        L_0x0046:
            r7.append(r5)     // Catch: all -> 0x0071
            java.lang.String r5 = r7.toString()     // Catch: all -> 0x0071
            r7 = 12
            com.oplus.aiunit.vision.i0c.b(r4, r6, r5, r2, r7)     // Catch: all -> 0x0071
            goto L_0x0013
        L_0x0053:
            if (r3 == 0) goto L_0x0067
            r10 = r3[r5]     // Catch: all -> 0x0071
            long r1 = r10.longValue()     // Catch: all -> 0x0071
            r3 = -1
            int r10 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r10 != 0) goto L_0x0062
            goto L_0x0067
        L_0x0062:
            int r10 = r11.size()     // Catch: all -> 0x0071
            goto L_0x0068
        L_0x0067:
            r10 = r0
        L_0x0068:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x0071
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x0071
            goto L_0x007c
        L_0x0071:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x007c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.Result.m105isFailureimpl(r10)
            if (r0 == 0) goto L_0x0087
            r10 = r11
        L_0x0087:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mmm.k(java.util.List):int");
    }
}
