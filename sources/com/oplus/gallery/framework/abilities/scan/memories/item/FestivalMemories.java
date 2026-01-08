package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.icu.util.Calendar;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nt7;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.xij;
import com.oplus.aiunit.vision.yfa;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import com.oplus.tblplayer.Constants;
import java.io.Closeable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class FestivalMemories extends Memories {
    private static final String ID_LIST_SEPARATOR = ",";
    private static final String STOP_REASON_CURRENT_IN_DATE_RANGE = "_CurrentInDateRange";
    private static final String STOP_REASON_HIGH_PRIORITY = "FestivalMemories_HighPriority";
    private static final String STOP_REASON_NORMAL_PRIORITY = "FestivalMemories_NormalPriority";
    private static final String STOP_REASON_NOT_CURRENT_YEAR = "_NotCurrentYear";
    private static final String STOP_REASON_ROUTER_NOT_FOUND = "FestivalMemories_RouterNotFound";
    private static final String STOP_REASON_SCAN_EMPTY = "FestivalMemories_ScanEmpty";
    private static final String TAG = "FestivalMemories";

    public FestivalMemories(Context context) {
        super(context);
    }

    private boolean allowHighPriorityCreate(List<qlc> list) {
        boolean z;
        this.mStopSubReason = null;
        ovc.b c = ovc.c(list);
        if (c == null) {
            kg8.K(TAG, "allowHighPriorityCreate, dateRange is null!", null);
            this.mStopSubReason = "_DateRangeNull";
            return false;
        }
        Date date = new Date(c.b);
        Calendar instance = Calendar.getInstance();
        int i = instance.get(1);
        instance.setTime(date);
        if (i == instance.get(1)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e(TAG, "allowHighPriorityCreate, items is not in current year!", null);
            this.mStopSubReason = STOP_REASON_NOT_CURRENT_YEAR;
            return false;
        } else if (!gvc.u(c, getMemoriesId())) {
            return true;
        } else {
            kg8.e(TAG, "allowHighPriorityCreate, memories has created in date range:" + c, null);
            this.mStopSubReason = "_CreatedInDateRange";
            return false;
        }
    }

    private boolean allowNormalPriorityCreate(List<qlc> list, long j, nt7.b bVar, String str) {
        boolean z;
        this.mStopSubReason = null;
        ovc.b c = ovc.c(list);
        if (c == null) {
            kg8.K(TAG, "allowNormalPriorityCreate, dateRange is null!", null);
            this.mStopSubReason = "_DateRangeNull";
            return false;
        } else if (ovc.g(c.b, j) <= 0) {
            kg8.e(TAG, "allowNormalPriorityCreate, festival memories is not before today!", null);
            this.mStopSubReason = "_NotBeforeToday";
            return false;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(4006);
            arrayList.add(4007);
            if (gvc.v(c, arrayList)) {
                kg8.e(TAG, "allowNormalPriorityCreate, memories has created in date range:" + c, null);
                this.mStopSubReason = "_CreatedInDateRange";
                return false;
            }
            Date date = new Date(c.b);
            Calendar instance = Calendar.getInstance();
            int i = instance.get(1);
            instance.setTime(date);
            if (i == instance.get(1)) {
                z = true;
            } else {
                z = false;
            }
            if (!z || !bVar.e(str)) {
                return true;
            }
            kg8.e(TAG, "allowNormalPriorityCreate, current time is in festival date range!", null);
            this.mStopSubReason = STOP_REASON_CURRENT_IN_DATE_RANGE;
            return false;
        }
    }

    private ArrayList<Integer> convertStringToIdList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (String str2 : str.split(",")) {
            arrayList.add(Integer.valueOf(str2));
        }
        return arrayList;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x0083 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0000 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.oplus.gallery.framework.abilities.scan.memories.item.FestivalMemories, com.oplus.gallery.framework.abilities.scan.memories.Memories] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    private String getFestivalMediaIds(SearchManager searchManager, SearchableInfo searchableInfo, String str, int i) {
        Throwable th;
        Closeable closeable;
        Exception e;
        Cursor cursor;
        try {
            closeable = null;
        } catch (Throwable th2) {
            th = th2;
            closeable = this;
        }
        try {
            String str2 = amj.s;
            cursor = xij.b(this.mContext, searchableInfo, str2 + Constants.STRING_VALUE_UNSET + amj.T + "=" + Uri.encode(str));
            this = cursor;
            if (cursor != null) {
                try {
                    boolean moveToFirst = cursor.moveToFirst();
                    this = cursor;
                    if (moveToFirst) {
                        String string = cursor.getString(cursor.getColumnIndexOrThrow(amj.j0));
                        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow(amj.m0));
                        int i3 = cursor.getInt(cursor.getColumnIndexOrThrow(amj.p0));
                        String string2 = cursor.getString(cursor.getColumnIndexOrThrow(amj.n0));
                        kg8.B(TAG, String.format("[getFestivalMediaIds] Result = {name:'%s', count:%d, type:%d, idList:'%s'}", string, Integer.valueOf(i2), Integer.valueOf(i3), string2));
                        this = cursor;
                        if (i2 >= i) {
                            yfa.a(cursor);
                            return string2;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    kg8.o(TAG, "query Exception:", e);
                    this = cursor;
                    yfa.a(this);
                    return null;
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(closeable);
            throw th;
        }
        yfa.a(this);
        return null;
    }

    private ArrayList<qlc> getMediaItemById(Context context, ArrayList<Integer> arrayList, int i) {
        Cursor cursor;
        Exception e;
        Cursor cursor2 = null;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList<qlc> arrayList2 = new ArrayList<>();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(gvc.r(context));
            sb.append(" AND ");
            sb.append(gvc.s(context));
            sb.append(" AND media_id IN (");
            Iterator<Integer> it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append(",");
            }
            sb.replace(sb.length() - 1, sb.length(), ")");
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = qwb.h0();
            aVar.g = sb.toString();
            aVar.k = "datetaken DESC";
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th) {
            th = th;
            cursor = cursor2;
            yfa.a(cursor);
            throw th;
        }
        if (cursor != null) {
            try {
            } catch (Exception e3) {
                e = e3;
                try {
                    kg8.K(TAG, "getMediaItemById, exception:" + e, null);
                    yfa.a(cursor);
                    return arrayList2;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    cursor = cursor2;
                    yfa.a(cursor);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                yfa.a(cursor);
                throw th;
            }
            if (cursor.getCount() >= i) {
                int columnIndex = cursor.getColumnIndex("datetaken");
                java.util.Calendar instance = java.util.Calendar.getInstance();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(4006);
                arrayList3.add(4007);
                int i2 = -1;
                while (cursor.moveToNext()) {
                    instance.setTimeInMillis(cursor.getLong(columnIndex));
                    if (i2 < 0) {
                        i2 = instance.get(1);
                    }
                    int i3 = instance.get(1);
                    qwb j0 = qwb.j0(uvb.q0.c(cursor.getInt(0)), cursor);
                    if (i2 != i3) {
                        if (isHighPriorityMemories()) {
                            yfa.a(cursor);
                            return arrayList2;
                        }
                        if (arrayList2.size() > i) {
                            ovc.b c = ovc.c(arrayList2);
                            if (gvc.v(c, arrayList3)) {
                                kg8.e(TAG, "getMediaItemById, memories has created in date range:" + c, null);
                            } else {
                                yfa.a(cursor);
                                return arrayList2;
                            }
                        }
                        arrayList2.clear();
                        i2 = i3;
                    }
                    arrayList2.add(j0);
                }
                yfa.a(cursor);
                return arrayList2;
            }
        }
        yfa.a(cursor);
        return null;
    }

    private ArrayList<String> getRecommendFestivals(SearchManager searchManager, SearchableInfo searchableInfo, boolean z) {
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            Context context = this.mContext;
            cursor = xij.b(context, searchableInfo, amj.q + Constants.STRING_VALUE_UNSET + amj.X + "=" + z);
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex(amj.L);
                while (cursor.moveToNext()) {
                    arrayList.add(cursor.getString(columnIndex));
                }
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    private boolean scanHighPriority(SearchManager searchManager, SearchableInfo searchableInfo, List<nt7.b> list) {
        String str;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        String format = simpleDateFormat.format(new Date());
        ArrayList arrayList = new ArrayList();
        for (int i = -7; i < 0; i++) {
            Date date = new Date();
            Calendar instance = Calendar.getInstance();
            instance.setTime(date);
            instance.add(5, i);
            arrayList.add(simpleDateFormat.format(instance.getTime()));
        }
        for (nt7.b bVar : list) {
            if (bVar.e(format) || !(!Collections.disjoint(arrayList, bVar.f7760a.keySet()))) {
                str = null;
            } else {
                str = bVar.d;
            }
            if (!TextUtils.isEmpty(str)) {
                List<qlc> d = gvc.d(getMediaItemById(this.mContext, convertStringToIdList(getFestivalMediaIds(searchManager, searchableInfo, str, this.mMemoriesPicMin)), this.mMemoriesPicMin), getLabelFilterIdList());
                this.mMediaItemList = d;
                boolean allowHighPriorityCreate = allowHighPriorityCreate(d);
                StringBuilder a2 = ddo.a("scanHighPriority, allowNormalPriorityCreate:", allowHighPriorityCreate, ",mMediaItemList size:");
                a2.append(this.mMediaItemList.size());
                kg8.e(TAG, a2.toString(), null);
                if (allowHighPriorityCreate && this.mMediaItemList.size() > this.mMemoriesPicMin) {
                    setMemoriesName(str);
                    return true;
                } else if (this.mStopSubReason == null) {
                    this.mStopSubReason = "_ScanSizeNotEnough";
                }
            }
        }
        this.mStopReason = STOP_REASON_HIGH_PRIORITY + this.mStopSubReason;
        return false;
    }

    private boolean scanNormalPriority(SearchManager searchManager, SearchableInfo searchableInfo, List<nt7.b> list) {
        long currentTimeMillis = System.currentTimeMillis();
        String format = new SimpleDateFormat("yyyyMMdd").format(new Date());
        for (nt7.b bVar : list) {
            List<qlc> d = gvc.d(getMediaItemById(this.mContext, convertStringToIdList(getFestivalMediaIds(searchManager, searchableInfo, bVar.d, this.mMemoriesPicMin)), this.mMemoriesPicMin), getLabelFilterIdList());
            this.mMediaItemList = d;
            boolean allowNormalPriorityCreate = allowNormalPriorityCreate(d, currentTimeMillis, bVar, format);
            StringBuilder a2 = ddo.a("scanNormalPriority, allowNormalPriorityCreate:", allowNormalPriorityCreate, ",mMediaItemList size:");
            a2.append(this.mMediaItemList.size());
            kg8.d(TAG, a2.toString());
            if (allowNormalPriorityCreate && this.mMediaItemList.size() > this.mMemoriesPicMin) {
                setMemoriesName(bVar.d);
                return true;
            } else if (this.mStopSubReason == null) {
                this.mStopSubReason = "_ScanSizeNotEnough";
            }
        }
        this.mStopReason = STOP_REASON_NORMAL_PRIORITY + this.mStopSubReason;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 4006;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 404;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        String str;
        v6j b = u6j.f10683a.b(new pkh("router://search/search_activity"));
        if (b == null || (str = b.b) == null) {
            this.mStopReason = STOP_REASON_ROUTER_NOT_FOUND;
            return false;
        }
        SearchManager searchManager = (SearchManager) this.mContext.getSystemService("search");
        SearchableInfo searchableInfo = searchManager.getSearchableInfo(new ComponentName(this.mContext, str));
        nt7 nt7 = new nt7();
        nt7.a();
        ArrayList d = nt7.d();
        if (d.isEmpty()) {
            kg8.F(TAG, "scanMemories, festivalInfo is empty!");
            this.mStopReason = STOP_REASON_SCAN_EMPTY;
            return false;
        } else if (isHighPriorityMemories()) {
            boolean scanHighPriority = scanHighPriority(searchManager, searchableInfo, d);
            kg8.F(TAG, "scanMemories, scanHighPriority:" + scanHighPriority);
            return scanHighPriority;
        } else {
            boolean scanNormalPriority = scanNormalPriority(searchManager, searchableInfo, d);
            kg8.F(TAG, "scanMemories, scanNormalPriority:" + scanNormalPriority);
            return scanNormalPriority;
        }
    }
}
