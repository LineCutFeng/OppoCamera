package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.jyb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nw8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import com.oplus.gallery.framework.abilities.scan.R$string;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class OneDayMemories extends Memories {
    private static final boolean DEBUG = false;
    private static final String STOP_REASON_CREATED_THIS_WEEK = "OneDayMemories_CreatedThisWeek";
    private static final String STOP_REASON_PERMANENT_EMPTY = "OneDayMemories_PermanentEmpty";
    private static final String STOP_REASON_PERMISSION_UNAVAILABLE = "OneDayMemories_PermissionUnavailable";
    private static final String STOP_REASON_ROUTER_NOT_FOUND = "OneDayMemories_RouterNotFound";
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH = "OneDayMemories_ScanSizeNotEnough";
    private static final String STOP_REASON_UPDATE_PERMANENT_FAILED = "OneDayMemories_UpdatePermanentFailed";
    private static final String STOP_REASON_WIFI_DISCONNECTED = "OneDayMemories_WifiDisconnected";
    private static final String TAG = "OneDayMemories";
    private UserProfileSettings.b mPermanent;

    public OneDayMemories(Context context) {
        super(context);
    }

    private Map<Long, String[]> getAllAddress(Context context) {
        return new nw8(context).d();
    }

    private long getDayStartTime(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private long getKey(double d, double d2) {
        return jyb.a(((double) ((int) (d * 1000000.0d))) / 1000000.0d, ((double) ((int) (d2 * 1000000.0d))) / 1000000.0d);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x016e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0170 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.util.Calendar */
    /* JADX WARN: Multi-variable type inference failed */
    private List<qlc> getOneDayMediaItems(Map<Long, String[]> map, int i) {
        Cursor cursor;
        Throwable th;
        Exception e;
        Cursor cursor2;
        long j;
        try {
            ArrayList arrayList = new ArrayList();
            Cursor cursor3 = null;
            try {
                String m = gvc.m(this.mContext);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = qwb.h0();
                aVar.g = m;
                aVar.k = "datetaken DESC";
                aVar.m = new e93();
                cursor2 = (Cursor) aVar.b().a();
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor2 != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor3 = cursor2;
                    kg8.M(TAG, e);
                    yfa.a(cursor3);
                    cursor = cursor3;
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursor2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor2.getCount() >= i) {
                    Calendar instance = Calendar.getInstance();
                    long timeInMillis = instance.getTimeInMillis();
                    ovc.b bVar = new ovc.b();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(1007);
                    arrayList2.add(4005);
                    arrayList2.add(4004);
                    arrayList2.add(4006);
                    arrayList2.add(4007);
                    arrayList2.add(4001);
                    int columnIndex = cursor2.getColumnIndex("_id");
                    int columnIndex2 = cursor2.getColumnIndex("datetaken");
                    int columnIndex3 = cursor2.getColumnIndex("latitude");
                    int columnIndex4 = cursor2.getColumnIndex("longitude");
                    long j2 = 0;
                    while (cursor2.moveToNext()) {
                        long j3 = cursor2.getLong(columnIndex2);
                        if (ovc.g(j3, timeInMillis) <= 0) {
                            j = timeInMillis;
                        } else {
                            j = timeInMillis;
                            if (j3 < bVar.f8241a || j3 > bVar.b) {
                                if (hasMemoriesCreated(this.mContext, j3, arrayList2)) {
                                    bVar = ovc.m(j3);
                                }
                                int i2 = cursor2.getInt(columnIndex);
                                String[] strArr = map.get(Long.valueOf(getKey(cursor2.getDouble(columnIndex3), cursor2.getDouble(columnIndex4))));
                                if (strArr != null && strArr.length >= 4) {
                                    String str = strArr[1];
                                    String str2 = strArr[3];
                                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                                        instance.setTimeInMillis(j3);
                                        if (j2 <= 0) {
                                            j2 = getDayStartTime(instance);
                                        }
                                        long dayStartTime = getDayStartTime(instance);
                                        if (isPermanent(strArr, this.mPermanent)) {
                                            qwb j0 = qwb.j0(uvb.q0.c(i2), cursor2);
                                            if (j2 != dayStartTime) {
                                                if (arrayList.size() > i) {
                                                    yfa.a(cursor2);
                                                    return arrayList;
                                                }
                                                arrayList.clear();
                                                j2 = dayStartTime;
                                            }
                                            arrayList.add(j0);
                                        }
                                    }
                                    kg8.d(TAG, "getOneDayMediaItems, empty country or city.");
                                }
                                timeInMillis = j;
                                bVar = bVar;
                                arrayList2 = arrayList2;
                                columnIndex = columnIndex;
                            }
                        }
                        timeInMillis = j;
                    }
                    yfa.a(cursor2);
                    cursor = instance;
                    return arrayList;
                }
            }
            kg8.I(TAG, "getOneDayMediaItems, cursor is null.");
            yfa.a(cursor2);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private String getRealCityName(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (str.endsWith(zt4.f13129a.getString(R$string.scan_memory_city))) {
                return str.substring(0, str.length() - 1);
            }
        } catch (Exception e) {
            kg8.d(TAG, "getRealCityName, e=" + e);
        }
        return str;
    }

    private String getRealProvinceName(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (str.endsWith(zt4.f13129a.getResources().getString(R$string.scan_memory_province))) {
                return str.substring(0, str.length() - 1);
            }
        } catch (Exception e) {
            kg8.d(TAG, "getRealProvinceName, e=" + e);
        }
        return str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0096: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:31:0x0096
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    private java.util.Map<java.lang.Long, java.lang.String[]> getSearchRoute(
/*
[155] Method generation error in method: com.oplus.gallery.framework.abilities.scan.memories.item.OneDayMemories.getSearchRoute(android.content.Context):java.util.Map<java.lang.Long, java.lang.String[]>, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    private boolean hasMemoriesCreated(Context context, long j, List<Integer> list) {
        Throwable th;
        Exception e;
        Cursor cursor;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Cursor cursor2 = null;
        try {
            try {
                String[] strArr = {"type"};
                StringBuilder sb = new StringBuilder();
                sb.append("type IN (");
                for (Integer num : list) {
                    sb.append(num);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(") AND start_time <= ");
                sb.append(j);
                sb.append(" AND end_time >= ");
                sb.append(j);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = strArr;
                aVar.g = sb.toString();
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
                    kg8.I(TAG, "hasMemoriesCreated exception:" + e);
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

    private boolean isPermanent(String[] strArr, UserProfileSettings.b bVar) {
        boolean z;
        boolean z2;
        if (bVar.f13590a.equals(strArr[1])) {
            String str = strArr[3];
            if (TextUtils.isEmpty(bVar.c)) {
                return true;
            }
            if (bVar.c.equals(str) || bVar.c.equals(getRealCityName(str))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String str2 = strArr[2];
                if (!TextUtils.isEmpty(bVar.b) && !TextUtils.isEmpty(str2)) {
                    if (bVar.b.equals(str2) || bVar.b.equals(getRealProvinceName(str2))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return createMemories(this.mMediaItemList);
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 1007;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        return 107;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        if (gvc.w(getMemoriesGroupType())) {
            kg8.F(TAG, "prepareMemories, optimal date memories has created in this week!");
            this.mStopReason = STOP_REASON_CREATED_THIS_WEEK;
            return false;
        } else if (owe.f()) {
            kg8.e(TAG, "prepareMemories, permission unavailable.", null);
            this.mStopReason = STOP_REASON_PERMISSION_UNAVAILABLE;
            return false;
        } else {
            if (UserProfileSettings.d(this.mContext, false)) {
                if (!NetworkMonitor.d()) {
                    kg8.e(TAG, "prepareMemories, wifi is not connected.", null);
                    this.mStopReason = STOP_REASON_WIFI_DISCONNECTED;
                    return false;
                } else if (!UserProfileSettings.e(this.mContext)) {
                    kg8.e(TAG, "prepareMemories, updatePermanent failed.", null);
                    this.mStopReason = STOP_REASON_UPDATE_PERMANENT_FAILED;
                    return false;
                }
            }
            UserProfileSettings.b b = UserProfileSettings.b(this.mContext);
            this.mPermanent = b;
            if (b != null && !TextUtils.isEmpty(b.f13590a)) {
                return true;
            }
            kg8.o(TAG, "prepareMemories, There is no permanent place.", null);
            this.mStopReason = STOP_REASON_PERMANENT_EMPTY;
            return false;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        Map<Long, String[]> searchRoute = getSearchRoute(this.mContext);
        if (searchRoute == null || searchRoute.isEmpty()) {
            kg8.e(TAG, "scanMemories, not found search route.", null);
            this.mStopReason = STOP_REASON_ROUTER_NOT_FOUND;
            return false;
        }
        this.mMediaItemList = gvc.d(getOneDayMediaItems(searchRoute, this.mMemoriesPicMin), getLabelFilterIdList());
        kg8.F(TAG, "scanMemories, filteredItemList size:" + this.mMediaItemList.size());
        if (this.mMediaItemList.size() <= this.mMemoriesPicMin) {
            this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
            return false;
        }
        Context context = this.mContext;
        Date date = new Date(this.mMediaItemList.get(0).q());
        uam.k kVar = uam.f10726a;
        setMemoriesName(DateUtils.formatDateTime(context, date.getTime(), 524288));
        return true;
    }
}
