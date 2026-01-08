package com.oplus.gallery.framework.abilities.scan.memories.item;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.jyb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nw8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.puc;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.s7a;
import com.oplus.aiunit.vision.sfc;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings;
import com.oplus.gallery.framework.abilities.scan.R$string;
import com.oplus.gallery.framework.abilities.scan.memories.Memories;
import com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class TravelMemories extends Memories {
    private static final boolean DEBUG;
    private static final String STOP_REASON_CAMERA_TRAVELS_EMPTY;
    private static final String STOP_REASON_CREATE_FAILED;
    private static final String STOP_REASON_IS_ON_TOP;
    private static final String STOP_REASON_NOT_READY_CONTINUE;
    private static final String STOP_REASON_PERMANENT_EMPTY;
    private static final String STOP_REASON_PERMISSION_UNAVAILABLE;
    private static final String STOP_REASON_PROCESS_TRAVEL_FAILED;
    private static final String STOP_REASON_ROUTER_NOT_FOUND;
    private static final String STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
    private static final String STOP_REASON_TRAVEL_LIST_EMPTY;
    private static final String STOP_REASON_UPDATE_PERMANENT_FAILED;
    private static final String STOP_REASON_UPDATE_TRAVEL_FAILED;
    private static final String STOP_REASON_WIFI_DISCONNECTED;
    private static final String TAG;
    private int mNameType = -1;
    private UserProfileSettings.b mPermanent;
    private List<UserProfileSettings.b> mPermanentList;

    /* loaded from: classes9.dex */
    public static class TravelItem {
        private String mCity;
        private String mCountry;
        private long mEndTime;
        private boolean mIsForeign;
        private double mLatitude;
        private double mLongitude;
        private long mStartTime;

        public TravelItem(boolean z, String str, String str2, long j, long j2, double d, double d2) {
            this.mIsForeign = z;
            this.mCity = str2;
            this.mCountry = str;
            this.mStartTime = j;
            this.mEndTime = j2;
            this.mLatitude = d;
            this.mLongitude = d2;
        }

        public String getCity() {
            return this.mCity;
        }

        public String getCountry() {
            return this.mCountry;
        }

        public long getEndTime() {
            return this.mEndTime;
        }

        public double getLatitude() {
            return this.mLatitude;
        }

        public double getLongitude() {
            return this.mLongitude;
        }

        public String getName() {
            if (!TextUtils.isEmpty(this.mCity)) {
                return TravelMemories.getRealCityName(this.mCity);
            }
            return null;
        }

        public long getStartTime() {
            return this.mStartTime;
        }

        public boolean isForeign() {
            return this.mIsForeign;
        }

        public boolean partOfTravel(TravelItem travelItem) {
            boolean z;
            boolean z2;
            if (TextUtils.isEmpty(this.mCity) || !this.mCity.equals(travelItem.mCity)) {
                z = false;
            } else {
                z = true;
            }
            if (TextUtils.isEmpty(this.mCountry) || !this.mCountry.equals(travelItem.mCountry)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if ((z || (z2 && TextUtils.isEmpty(this.mCity) && TextUtils.isEmpty(travelItem.mCity))) && this.mStartTime >= travelItem.mStartTime && this.mEndTime <= travelItem.mEndTime) {
                return true;
            }
            return false;
        }

        public void setCity(String str) {
            this.mCity = str;
        }

        public void setCountry(String str) {
            this.mCountry = str;
        }

        public void setEndTime(long j) {
            this.mEndTime = j;
        }

        public void setForeign(boolean z) {
            this.mIsForeign = z;
        }

        public void setLatitude(double d) {
            this.mLatitude = d;
        }

        public void setLongitude(double d) {
            this.mLongitude = d;
        }

        public void setStartTime(long j) {
            this.mStartTime = j;
        }
    }

    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a */
        public final TravelItem f14234a;
        public List<qlc> b;

        public a(TravelItem travelItem, ArrayList arrayList) {
            this.f14234a = travelItem;
            this.b = arrayList;
        }
    }

    public TravelMemories(Context context) {
        super(context);
    }

    private int createTravelMemories(Context context, int i, TravelItem travelItem) {
        try {
            String name = travelItem.getName();
            if (TextUtils.isEmpty(name)) {
                return -1;
            }
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 0;
            aVar.b = 3;
            aVar.f = new s7a(context, name, i, travelItem) { // from class: com.oplus.aiunit.vision.b0n
                public final /* synthetic */ Context b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ TravelMemories.TravelItem e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    return TravelMemories.this.lambda$createTravelMemories$1(this.b, this.c, this.d, this.e, (Void) obj);
                }
            };
            return (int) ContentUris.parseId(aVar.a().a());
        } catch (Exception e) {
            kg8.K(TAG, "createTravelMemories", e);
            return -1;
        }
    }

    private Map<Long, String[]> getAllAddress(Context context) {
        return new nw8(context).d();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x012b, code lost:
        if (r3.isEmpty() != false) goto L_0x017b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0133, code lost:
        if (r3.size() <= r43.mMemoriesPicMin) goto L_0x016c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0139, code lost:
        if (r5.isEmpty() == false) goto L_0x0141;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x013f, code lost:
        if (isTravelOver(r3, r11) == false) goto L_0x016c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0141, code lost:
        r39 = r11;
        r37 = r13;
        r40 = r10;
        r42 = r14;
        r38 = r15;
        r5.add(new com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.a(new com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.TravelItem(false, r23, r2, r25, r27, r29, r31), r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x016c, code lost:
        r37 = r13;
        r40 = r10;
        r39 = r11;
        r42 = r14;
        r38 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0176, code lost:
        r7 = null;
        r3 = null;
        r9 = -1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0218  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.List<com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.a> getCameraTravels(android.content.Context r44, java.util.Map<java.lang.Long, java.lang.String[]> r45) {
        /*
        // Method dump skipped, instructions count: 650
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.getCameraTravels(android.content.Context, java.util.Map):java.util.List");
    }

    private Map<String, List<a>> getExistTravels(Context context) {
        Cursor cursor;
        Throwable th;
        Exception e;
        boolean z;
        int i;
        ebi.a aVar = new ebi.a();
        boolean z2 = false;
        aVar.f6623a = 0;
        aVar.b = 3;
        aVar.g = "type=2001";
        aVar.m = new e93();
        Cursor cursor2 = (Cursor) j35.b.c(new ebi(aVar));
        if (cursor2 != null) {
            try {
                HashMap hashMap = new HashMap();
                int columnIndex = cursor2.getColumnIndex("country");
                int columnIndex2 = cursor2.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY);
                int columnIndex3 = cursor2.getColumnIndex("is_foreign");
                int columnIndex4 = cursor2.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_START_TIME);
                int columnIndex5 = cursor2.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_END_TIME);
                int columnIndex6 = cursor2.getColumnIndex("latitude");
                int columnIndex7 = cursor2.getColumnIndex("longitude");
                while (cursor2.moveToNext()) {
                    if (cursor2.getInt(columnIndex3) == 1) {
                        z = true;
                    } else {
                        z = z2;
                    }
                    String string = cursor2.getString(columnIndex);
                    String string2 = cursor2.getString(columnIndex2);
                    if (!z && !TextUtils.isEmpty(string2)) {
                        cursor = cursor2;
                        i = columnIndex;
                        try {
                            try {
                                ((List) hashMap.computeIfAbsent(string2, new sfc(2))).add(new a(new TravelItem(z, string, string2, cursor2.getLong(columnIndex4), cursor2.getLong(columnIndex5), (double) columnIndex6, (double) columnIndex7), null));
                                cursor2 = cursor;
                                columnIndex = i;
                                z2 = false;
                            } catch (Exception e2) {
                                e = e2;
                                kg8.e(TAG, "getExistTravels, e=" + e, null);
                                yfa.a(cursor);
                                return null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            yfa.a(cursor);
                            throw th;
                        }
                    }
                    cursor = cursor2;
                    i = columnIndex;
                    cursor2 = cursor;
                    columnIndex = i;
                    z2 = false;
                }
                cursor = cursor2;
                kg8.e(TAG, "getExistTravels, exist travels size=" + hashMap.size(), null);
                yfa.a(cursor);
                return hashMap;
            } catch (Exception e3) {
                e = e3;
                cursor = cursor2;
            } catch (Throwable th3) {
                th = th3;
                cursor = cursor2;
                yfa.a(cursor);
                throw th;
            }
        } else {
            cursor = cursor2;
        }
        yfa.a(cursor);
        return null;
    }

    private long getKey(double d, double d2) {
        return jyb.a(((double) ((int) (d * 1000000.0d))) / 1000000.0d, ((double) ((int) (d2 * 1000000.0d))) / 1000000.0d);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x005d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.b getPermanentByDatetaken(long r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getPermanentByDatetaken, datetaken = "
            r0.<init>(r1)
            java.lang.String r1 = com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.a(r8)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "TravelMemories"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            java.util.List<com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b> r0 = r7.mPermanentList
            if (r0 != 0) goto L_0x0024
            android.content.Context r0 = r7.mContext
            java.util.List r0 = com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.c(r0)
            r7.mPermanentList = r0
        L_0x0024:
            java.util.List<com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b> r0 = r7.mPermanentList
            if (r0 == 0) goto L_0x0065
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x002f
            goto L_0x0065
        L_0x002f:
            java.util.List<com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b> r0 = r7.mPermanentList
            java.util.Iterator r0 = r0.iterator()
        L_0x0035:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005e
            java.lang.Object r1 = r0.next()
            com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b r1 = (com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.b) r1
            long r2 = r1.f
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r5 = 0
            if (r4 >= 0) goto L_0x004d
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0058
        L_0x004d:
            long r2 = r1.g
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x005a
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            r2 = 0
            goto L_0x005b
        L_0x005a:
            r2 = 1
        L_0x005b:
            if (r2 == 0) goto L_0x0035
            return r1
        L_0x005e:
            android.content.Context r7 = r7.mContext
            com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b r7 = com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.b(r7)
            return r7
        L_0x0065:
            android.content.Context r7 = r7.mContext
            com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b r7 = com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.b(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.getPermanentByDatetaken(long):com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings$b");
    }

    public static String getRealCityName(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (str.endsWith(zt4.f13129a.getResources().getString(R$string.scan_memory_city))) {
                return str.substring(0, str.length() - 1);
            }
        } catch (Exception e) {
            kg8.d(TAG, "getRealCityName, e=" + e);
        }
        return str;
    }

    private static String getRealProvinceName(String str) {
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
[155] Method generation error in method: com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories.getSearchRoute(android.content.Context):java.util.Map<java.lang.Long, java.lang.String[]>, file: classes9.dex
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

    private boolean isPermanent(String[] strArr, UserProfileSettings.b bVar) {
        boolean z;
        if (bVar != null && !TextUtils.isEmpty(bVar.f13590a) && bVar.f13590a.equals(strArr[1])) {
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
                if (TextUtils.isEmpty(bVar.b) || TextUtils.isEmpty(str2)) {
                    return true;
                }
                if (bVar.b.equals(str2) || bVar.b.equals(getRealProvinceName(str2))) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private boolean isTravelOver(List<qlc> list, uvb uvb) {
        qlc qlc = list.get(0);
        if (qlc instanceof qwb) {
            long q = ((qwb) qlc).q();
            if ((uvb != null && q < uvb.n) || q < System.currentTimeMillis() - 1209600000) {
                return true;
            }
            kg8.d(TAG, "addToTravelList, The travel is not over.");
        }
        return false;
    }

    public /* synthetic */ ContentValues lambda$createTravelMemories$1(Context context, String str, int i, TravelItem travelItem, Void r6) {
        int nameType = getNameType();
        if (nameType == 201) {
            setMemoriesName(context.getResources().getString(R$string.scan_memory_title_travel_1, str));
        } else if (nameType == 202) {
            setMemoriesName(context.getResources().getString(R$string.scan_memory_title_travel_2, str));
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", getMemoriesName());
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("country", travelItem.getCountry());
        contentValues.put(NearFieldEvent.BUNDLE_KEY_CITY, travelItem.getCity());
        contentValues.put("is_foreign", Integer.valueOf(travelItem.isForeign() ? 1 : 0));
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_START_TIME, Long.valueOf(travelItem.getStartTime()));
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_END_TIME, Long.valueOf(travelItem.getEndTime()));
        contentValues.put("taken", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("latitude", Double.valueOf(travelItem.getLatitude()));
        contentValues.put("longitude", Double.valueOf(travelItem.getLongitude()));
        contentValues.put("name_type", Integer.valueOf(nameType));
        return contentValues;
    }

    public static /* synthetic */ List lambda$getExistTravels$0(String str) {
        return new ArrayList();
    }

    private boolean processTravel(List<a> list, Map<String, List<a>> map) {
        boolean z;
        List<a> list2;
        boolean z2;
        if (list == null || list.isEmpty()) {
            kg8.d(TAG, "processTravel, list is empty.");
            this.mStopReason = STOP_REASON_CAMERA_TRAVELS_EMPTY;
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (map == null || map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        for (a aVar : list) {
            if (!isReadyContinue()) {
                this.mStopReason = STOP_REASON_NOT_READY_CONTINUE;
                return false;
            }
            if (!z || TextUtils.isEmpty(aVar.f14234a.mCity)) {
                list2 = null;
            } else {
                list2 = map.get(aVar.f14234a.mCity);
            }
            if (list2 != null && !list2.isEmpty()) {
                for (a aVar2 : list2) {
                    if (aVar2.f14234a.partOfTravel(aVar.f14234a)) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (!z2) {
                if (createMemories(aVar)) {
                    kg8.d(TAG, "processTravel, this one is successful and returns.");
                    return true;
                } else if (an8.r()) {
                    kg8.d(TAG, "processTravel, gallery is on top, we need give up!");
                    this.mStopReason = STOP_REASON_IS_ON_TOP;
                    return false;
                }
            }
        }
        kg8.d(TAG, "processTravel, end. cost time=" + (System.currentTimeMillis() - currentTimeMillis));
        this.mStopReason = STOP_REASON_PROCESS_TRAVEL_FAILED;
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean createMemories() {
        return true;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getMemoriesId() {
        return 2001;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public int getNameType() {
        if (this.mNameType < 0) {
            this.mNameType = puc.f8691a[puc.f.nextInt(2)];
        }
        return this.mNameType;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean prepareMemories() {
        if (owe.f()) {
            kg8.e(TAG, "prepareMemories, permission unavailable.", null);
            this.mStopReason = STOP_REASON_PERMISSION_UNAVAILABLE;
            return false;
        }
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

    @Override // com.oplus.gallery.framework.abilities.scan.memories.Memories
    public boolean scanMemories() {
        Map<Long, String[]> searchRoute = getSearchRoute(this.mContext);
        if (searchRoute == null || searchRoute.isEmpty()) {
            kg8.e(TAG, "scanMemories, not found search route.", null);
            this.mStopReason = STOP_REASON_ROUTER_NOT_FOUND;
            return false;
        }
        List<a> cameraTravels = getCameraTravels(this.mContext, searchRoute);
        if (cameraTravels == null || cameraTravels.isEmpty()) {
            kg8.e(TAG, "scanMemories, not found camera travel.", null);
            this.mStopReason = STOP_REASON_CAMERA_TRAVELS_EMPTY;
            return false;
        }
        if (ovc.p(this.mContext)) {
            if (ovc.q(this.mContext)) {
                Context context = this.mContext;
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                Intrinsics.checkNotNullParameter(locale, "locale");
                if (context != null) {
                    r8j.l(context, null, "last_travel_locale", locale.toString());
                }
                Context context2 = this.mContext;
                int i = iw8.j.g;
                if (context2 != null) {
                    r8j.j(context2, null, "userprofile_areaListConfigVersion", i);
                }
            } else {
                kg8.e(TAG, "scanMemories, update travel failed.", null);
                this.mStopReason = STOP_REASON_UPDATE_TRAVEL_FAILED;
                return false;
            }
        }
        this.mPermanentList = UserProfileSettings.c(this.mContext);
        return processTravel(cameraTravels, getExistTravels(this.mContext));
    }

    private boolean createMemories(a aVar) {
        List<qlc> list = aVar.b;
        if (list == null || list.isEmpty()) {
            kg8.B(TAG, "createMemories, travel list is empty.");
            this.mStopReason = STOP_REASON_TRAVEL_LIST_EMPTY;
            return false;
        }
        List<qlc> d = gvc.d(list, getLabelFilterIdList());
        aVar.b = d;
        if (d.size() <= this.mMemoriesPicMin) {
            kg8.d(TAG, "createMemories, Image is too little after filtered.");
            this.mStopReason = STOP_REASON_SCAN_SIZE_NOT_ENOUGH;
            return false;
        }
        if (bi8.f2380a) {
            kg8.B(TAG, "createMemories, image count=" + list.size());
        }
        TravelItem travelItem = aVar.f14234a;
        travelItem.setForeign(!travelItem.mCountry.equals(this.mPermanent.f13590a));
        int createTravelMemories = createTravelMemories(this.mContext, 2001, travelItem);
        if (createTravelMemories != -1) {
            return processMemoriesItems(createTravelMemories, aVar.b, travelItem.mStartTime, travelItem.mEndTime);
        }
        kg8.I(TAG, "createMemories, create memories failed!");
        this.mStopReason = STOP_REASON_CREATE_FAILED;
        return false;
    }
}
