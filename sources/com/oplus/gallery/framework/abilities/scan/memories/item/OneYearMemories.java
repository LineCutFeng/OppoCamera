package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import android.database.Cursor;
import android.icu.util.ChineseCalendar;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t0c;
import com.oplus.aiunit.vision.yfa;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes9.dex */
public class OneYearMemories extends Memories {
    private static final String STOP_REASON_CREATED_FAILED = "OneYearMemories_CreatedFailed";
    private static final String STOP_REASON_DATE_RANGE_NOT_EXISTED = "OneYearMemories_DateRangeNotExisted";
    private static final String STOP_REASON_FESTIVAL_NOT_CONTAIN_DATE = "OneYearMemories_FestivalNotContainDate";
    private static final String STOP_REASON_FESTIVAL_NULL = "OneYearMemories_FestivalNull";
    private static final String STOP_REASON_HAS_CREATED = "OneYearMemories_HasCreated";
    private static final String STOP_REASON_HIGH_PRIORITY = "OneYearMemories_HighPriority";
    private static final String STOP_REASON_NOT_JANUARY = "OneYearMemories_NotJanuary";
    private static final String TAG = "OneYearMemories";

    public OneYearMemories(Context context) {
        super(context);
    }

    private boolean hasDateOneYearOptimalCreated(Context context, ovc.b bVar) {
        Throwable th;
        Exception e;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = new String[]{"type", AppUseTimeEvent.BUNDLE_KEY_START_TIME};
                aVar.g = "start_time BETWEEN " + bVar.f8241a + " AND " + bVar.b + " AND type = 1006";
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(aVar.b());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.M(TAG, e);
                    yfa.a(cursor2);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    yfa.a(cursor);
                    return true;
                }
            }
            yfa.a(cursor);
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        long j;
        ovc.b bVar;
        String m = gvc.m(this.mContext);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"datetaken"};
        aVar.g = m;
        aVar.k = "datetaken ASC";
        aVar.m = new t0c("datetaken");
        aVar.l = "0,1";
        Long l = (Long) qci.a(aVar);
        if (l == null) {
            j = 0;
        } else {
            j = l.longValue();
        }
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(j));
        int i = instance.get(1);
        instance.setTime(new Date());
        int i2 = instance.get(1);
        if (i < i2) {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                if (ps7.h()) {
                    int i4 = i3 + 1;
                    bVar = new ovc.b();
                    android.icu.util.Calendar instance2 = android.icu.util.Calendar.getInstance();
                    instance2.set(1, i4);
                    instance2.set(2, 0);
                    instance2.set(5, 1);
                    long f = ovc.f(instance2);
                    ChineseCalendar chineseCalendar = new ChineseCalendar();
                    chineseCalendar.setTimeInMillis(f);
                    chineseCalendar.set(2, 0);
                    chineseCalendar.set(5, 1);
                    bVar.f8241a = chineseCalendar.getTimeInMillis();
                    instance2.set(1, i4 + 1);
                    long f2 = ovc.f(instance2);
                    ChineseCalendar chineseCalendar2 = new ChineseCalendar();
                    chineseCalendar2.setTimeInMillis(f2);
                    chineseCalendar2.set(2, 0);
                    chineseCalendar2.set(5, 1);
                    bVar.b = chineseCalendar2.getTimeInMillis();
                } else {
                    bVar = new ovc.b();
                    android.icu.util.Calendar instance3 = android.icu.util.Calendar.getInstance();
                    instance3.set(1, i3);
                    instance3.set(2, 0);
                    instance3.set(5, 1);
                    bVar.f8241a = ovc.f(instance3);
                    instance3.set(2, 11);
                    instance3.set(5, 31);
                    bVar.b = ovc.e(instance3);
                }
                if (bVar.b > System.currentTimeMillis()) {
                    kg8.e(TAG, "createMemories, itemDateRange not existed", null);
                    if (isHighPriorityMemories()) {
                        this.mStopReason = STOP_REASON_DATE_RANGE_NOT_EXISTED;
                        return false;
                    }
                } else if (hasDateOneYearOptimalCreated(this.mContext, bVar)) {
                    kg8.e(TAG, String.format("createMemories, OneYearMemories of %d year has created already!", Integer.valueOf(i3)), null);
                    if (isHighPriorityMemories()) {
                        this.mStopReason = STOP_REASON_HAS_CREATED;
                        return false;
                    }
                } else {
                    ArrayList<qlc> h = gvc.h(this.mContext, bVar, this.mMemoriesPicMin);
                    kg8.F(TAG, "createMemories itemList size:" + h.size());
                    List<qlc> d = gvc.d(h, getLabelFilterIdList());
                    kg8.F(TAG, "createMemories filteredItemList size:" + d.size());
                    if (d.size() > this.mMemoriesPicMin && createMemories(d)) {
                        return true;
                    }
                    if (isHighPriorityMemories()) {
                        this.mStopReason = STOP_REASON_HIGH_PRIORITY;
                        return false;
                    }
                }
            }
        }
        this.mStopReason = STOP_REASON_CREATED_FAILED;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1006;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 106;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean needShowNotification() {
        return isHighPriorityMemories();
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004e  */
    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean prepareMemories() {
        /*
            r7 = this;
            boolean r0 = r7.isHighPriorityMemories()
            r1 = 1
            if (r0 == 0) goto L_0x00ad
            boolean r0 = com.oplus.aiunit.vision.ps7.h()
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x008a
            com.oplus.aiunit.vision.nt7 r0 = new com.oplus.aiunit.vision.nt7
            r0.<init>()
            r0.a()
            java.lang.String r1 = "春节"
            com.oplus.aiunit.vision.vu8 r0 = r0.f7758a
            r0.getClass()
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 == 0) goto L_0x0026
            goto L_0x0046
        L_0x0026:
            java.util.ArrayList r4 = r0.f11423a
            monitor-enter(r4)
            java.util.ArrayList r0 = r0.f11423a     // Catch: all -> 0x0087
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x0087
        L_0x002f:
            boolean r5 = r0.hasNext()     // Catch: all -> 0x0087
            if (r5 == 0) goto L_0x0045
            java.lang.Object r5 = r0.next()     // Catch: all -> 0x0087
            com.oplus.aiunit.vision.nt7$b r5 = (com.oplus.aiunit.vision.nt7.b) r5     // Catch: all -> 0x0087
            java.lang.String r6 = r5.d     // Catch: all -> 0x0087
            boolean r6 = r1.equals(r6)     // Catch: all -> 0x0087
            if (r6 == 0) goto L_0x002f
            monitor-exit(r4)     // Catch: all -> 0x0087
            goto L_0x0047
        L_0x0045:
            monitor-exit(r4)     // Catch: all -> 0x0087
        L_0x0046:
            r5 = r2
        L_0x0047:
            if (r5 != 0) goto L_0x004e
            java.lang.String r0 = "OneYearMemories_FestivalNull"
            r7.mStopReason = r0
            return r3
        L_0x004e:
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.util.Locale r1 = java.util.Locale.ENGLISH
            java.lang.String r3 = "yyyyMMdd"
            android.icu.text.DateFormat r1 = com.oplus.aiunit.vision.uam.d(r3, r1)
            java.lang.String r0 = r1.format(r0)
            boolean r1 = r5.e(r0)
            java.lang.String r3 = "OneYearMemories"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "prepareMemories result:"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r5 = ", curSolarDateStr="
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.oplus.aiunit.vision.kg8.e(r3, r0, r2)
            if (r1 != 0) goto L_0x0086
            java.lang.String r0 = "OneYearMemories_FestivalNotContainDate"
            r7.mStopReason = r0
        L_0x0086:
            return r1
        L_0x0087:
            r7 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x0087
            throw r7
        L_0x008a:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            r0.setTime(r4)
            r4 = 2
            int r0 = r0.get(r4)
            if (r0 != 0) goto L_0x009e
            goto L_0x009f
        L_0x009e:
            r1 = r3
        L_0x009f:
            java.lang.String r0 = "OneYearMemories"
            java.lang.String r3 = "prepareMemories result:"
            com.oplus.aiunit.vision.nl.f(r3, r1, r0, r2)
            if (r1 != 0) goto L_0x00ad
            java.lang.String r0 = "OneYearMemories_NotJanuary"
            r7.mStopReason = r0
        L_0x00ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.item.OneYearMemories.prepareMemories():boolean");
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        return true;
    }
}
