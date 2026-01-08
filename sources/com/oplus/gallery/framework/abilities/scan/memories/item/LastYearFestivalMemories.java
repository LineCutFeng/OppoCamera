package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.app.SearchManager;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.icu.util.ChineseCalendar;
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
import com.oplus.gallery.framework.abilities.scan.R$string;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.Constants;
import com.oplus.tbluniformeditor.plugins.transform.Const;
import java.io.Closeable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class LastYearFestivalMemories extends Memories {
    private static final String ID_LIST_SEPARATOR = ",";
    private static final String STOP_REASON_FESTIVAL_DATE_EMPTY = "LastYearFestivalMemories_FestivalDateEmpty";
    private static final String STOP_REASON_FESTIVAL_EMPTY = "LastYearFestivalMemories_FestivalEmpty";
    private static final String STOP_REASON_ROUTER_NOT_FOUND = "LastYearFestivalMemories_RouterNotFound";
    private static final String STOP_REASON_SCAN_FAILED = "LastYearFestivalMemories_ScanFailed";
    private static final String TAG = "LastYearFestivalMemories";
    private String mFestivalName = "";

    public LastYearFestivalMemories(Context context) {
        super(context);
    }

    private boolean allowMemoriesCreate(List<qlc> list) {
        this.mStopSubReason = null;
        ovc.b c = ovc.c(list);
        if (!gvc.u(c, getMemoriesId())) {
            return true;
        }
        kg8.d(TAG, "allowMemoriesCreate, memories has created in date range:" + c);
        this.mStopSubReason = "_CreatedInDateRange";
        return false;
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
    /* JADX WARN: Type inference failed for: r6v0, types: [com.oplus.gallery.framework.abilities.scan.memories.item.LastYearFestivalMemories, com.oplus.gallery.framework.abilities.scan.memories.Memories] */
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
                        int i2 = cursor.getInt(cursor.getColumnIndexOrThrow(amj.l0));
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
        Throwable th;
        Exception e;
        Cursor cursor;
        Cursor cursor2 = null;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList<qlc> arrayList2 = new ArrayList<>();
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(gvc.r(context));
                sb.append(" AND ");
                sb.append(gvc.s(context));
                sb.append(" AND ");
                sb.append(GalleryOpenProvider.COLUMN_MEDIA_ID);
                sb.append(" IN (");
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
                cursor = (Cursor) aVar.b().a();
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    cursor2 = cursor;
                    e = e3;
                    kg8.M(TAG, e);
                    yfa.a(cursor2);
                    return arrayList2;
                } catch (Throwable th2) {
                    cursor2 = cursor;
                    th = th2;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() >= i) {
                    int columnIndex = cursor.getColumnIndex("datetaken");
                    Calendar instance = Calendar.getInstance();
                    int i2 = instance.get(1) - 1;
                    while (cursor.moveToNext()) {
                        instance.setTimeInMillis(cursor.getLong(columnIndex));
                        if (i2 == instance.get(1)) {
                            arrayList2.add(qwb.j0(uvb.q0.c(cursor.getInt(0)), cursor));
                        }
                    }
                    yfa.a(cursor);
                    return arrayList2;
                }
            }
            yfa.a(cursor);
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 4007;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return Const.TRANSFORM_CODE_ROAD_COUNT_INVALID;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        nt7 nt7 = new nt7();
        nt7.a();
        ArrayList d = nt7.d();
        if (d.isEmpty()) {
            kg8.K(TAG, "prepareMemories, no festival", null);
            this.mStopReason = STOP_REASON_FESTIVAL_EMPTY;
            return false;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        ArrayList arrayList = new ArrayList();
        for (int i = -3; i <= 0; i++) {
            Date date = new Date();
            android.icu.util.Calendar instance = android.icu.util.Calendar.getInstance();
            instance.setTime(date);
            instance.add(5, i);
            Date time = instance.getTime();
            android.icu.util.Calendar instance2 = android.icu.util.Calendar.getInstance();
            instance2.setTimeInMillis(time.getTime());
            instance2.add(1, -1);
            String format = simpleDateFormat.format(instance2.getTime());
            ChineseCalendar chineseCalendar = new ChineseCalendar();
            chineseCalendar.setTimeInMillis(time.getTime());
            chineseCalendar.add(1, -1);
            String format2 = simpleDateFormat.format(chineseCalendar.getTime());
            arrayList.add(format);
            arrayList.add(format2);
        }
        Iterator it = d.iterator();
        while (it.hasNext()) {
            nt7.b bVar = (nt7.b) it.next();
            if (!Collections.disjoint(arrayList, bVar.f7760a.keySet())) {
                this.mFestivalName = bVar.d;
                return true;
            }
        }
        this.mStopReason = STOP_REASON_FESTIVAL_DATE_EMPTY;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        String str;
        if (!TextUtils.isEmpty(this.mFestivalName)) {
            v6j b = u6j.f10683a.b(new pkh("router://search/search_activity"));
            if (b == null || (str = b.b) == null) {
                this.mStopReason = STOP_REASON_ROUTER_NOT_FOUND;
                return false;
            }
            SearchManager searchManager = (SearchManager) this.mContext.getSystemService("search");
            List<qlc> d = gvc.d(getMediaItemById(this.mContext, convertStringToIdList(getFestivalMediaIds(searchManager, searchManager.getSearchableInfo(new ComponentName(this.mContext, str)), this.mFestivalName, this.mMemoriesPicMin)), this.mMemoriesPicMin), getLabelFilterIdList());
            this.mMediaItemList = d;
            boolean allowMemoriesCreate = allowMemoriesCreate(d);
            StringBuilder a2 = ddo.a("scanMemories, allowMemoriesCreate:", allowMemoriesCreate, ",mMediaItemList size:");
            a2.append(this.mMediaItemList.size());
            kg8.d(TAG, a2.toString());
            if (allowMemoriesCreate && this.mMediaItemList.size() > this.mMemoriesPicMin) {
                setMemoriesName(this.mContext.getResources().getString(R$string.scan_last_year_festival_memories_name, this.mFestivalName));
                return true;
            } else if (this.mStopSubReason == null) {
                this.mStopSubReason = "_ScanSizeNotEnough";
            }
        }
        this.mStopReason = STOP_REASON_SCAN_FAILED + this.mStopSubReason;
        return false;
    }
}
