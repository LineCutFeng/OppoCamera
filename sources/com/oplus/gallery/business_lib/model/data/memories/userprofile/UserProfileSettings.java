package com.oplus.gallery.business_lib.model.data.memories.userprofile;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.ai8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m51;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.videoeditor.requestconverter.utils.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes8.dex */
public final class UserProfileSettings {

    /* renamed from: a  reason: collision with root package name */
    public static long f13589a;

    /* loaded from: classes8.dex */
    public static class a implements r0m.b<Void> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Void a(r0m.c cVar) {
            Context context = zt4.f13129a;
            if (bi8.f2380a && context != null) {
                CharSequence a2 = m51.a(context);
                kg8.d("UserProfileSettings", "printVersionInfo, versionInfo:" + ((Object) a2));
                if (a2 != null) {
                    kg8.d("UserProfileSettings", "printVersionInfo, versionInfoHash:".concat(f87.c(a2.toString())));
                }
            }
            if (!ps7.l()) {
                kg8.d("UserProfileSettings", "checkUpdatePermanent, not support update permanent.");
                return null;
            } else if (owe.f()) {
                kg8.d("UserProfileSettings", "checkUpdatePermanent, permission unavailable.");
                return null;
            } else if (!NetworkMonitor.d() || !UserProfileSettings.d(context, true)) {
                return null;
            } else {
                UserProfileSettings.e(context);
                return null;
            }
        }
    }

    public static String a(long j) {
        return new SimpleDateFormat(TimeUtil.FULL_FORMAT).format(new Date(j));
    }

    public static b b(Context context) {
        String g = r8j.g(context, null, "commute_user_profile", null);
        if (!TextUtils.isEmpty(g)) {
            try {
                b bVar = (b) ydb.b(g, new TypeToken<b>() { // from class: com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.2
                });
                if (bVar == null) {
                    bVar = new b();
                }
                double d = bVar.d;
                double d2 = bVar.e;
                if (ai8.c(d, d2)) {
                    kg8.d("UserProfileSettings", "getPermanent, invalid latitude and longitude.");
                    return null;
                }
                String[] a2 = hh2.a(d, d2);
                if (a2 != null && a2.length == 3) {
                    bVar.f13590a = a2[0];
                    bVar.b = a2[1];
                    bVar.c = a2[2];
                    return bVar;
                }
            } catch (Exception e) {
                kg8.o("UserProfileSettings", "getPermanent, e=", e);
            }
        } else {
            kg8.I("UserProfileSettings", "getPermanent, permanentJsonStr is empty.");
        }
        return null;
    }

    public static List<b> c(Context context) {
        List<b> list;
        String g = r8j.g(context, null, "commute_user_profile_history", null);
        if (TextUtils.isEmpty(g)) {
            ArrayList arrayList = new ArrayList();
            b b2 = b(context);
            if (b2 != null && !TextUtils.isEmpty(b2.f13590a)) {
                arrayList.add(b2);
                r8j.l(context, null, "commute_user_profile_history", ydb.h(arrayList));
            }
            return arrayList;
        }
        try {
            list = (List) ydb.d(g, new TypeToken<ArrayList<b>>() { // from class: com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.1
            }.getType());
        } catch (Exception e) {
            kg8.o("UserProfileSettings", "getPermanentHistory, Exception = ", e);
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        for (b bVar : list) {
            String[] a2 = hh2.a(bVar.d, bVar.e);
            if (a2 == null || a2.length != 3) {
                kg8.e("UserProfileSettings", "getPermanentHistory, address get failed.", null);
            } else {
                bVar.f13590a = a2[0];
                bVar.b = a2[1];
                bVar.c = a2[2];
                kg8.e("UserProfileSettings", "getPermanentHistoryList, permanent = " + bVar, null);
            }
        }
        return list;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0050  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean d(android.content.Context r13, boolean r14) {
        /*
            boolean r0 = com.oplus.aiunit.vision.ps7.l()
            r1 = 0
            java.lang.String r2 = "UserProfileSettings"
            if (r0 != 0) goto L_0x0010
            java.lang.String r13 = "needUpdatePermanentInfo, not support update permanent."
            com.oplus.aiunit.vision.kg8.d(r2, r13)
            return r1
        L_0x0010:
            r0 = 1
            r3 = 0
            if (r14 == 0) goto L_0x0025
            java.lang.String r4 = "commute_update_address_state"
            int r4 = com.oplus.aiunit.vision.r8j.d(r13, r3, r4, r1)
            if (r4 != r0) goto L_0x001e
            r4 = r0
            goto L_0x001f
        L_0x001e:
            r4 = r1
        L_0x001f:
            if (r4 != 0) goto L_0x0025
            r4 = 21600000(0x1499700, double:1.0671818E-316)
            goto L_0x0028
        L_0x0025:
            r4 = 259200000(0xf731400, double:1.280618154E-315)
        L_0x0028:
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = "needUpdatePermanentInfo, not need updated."
            r9 = 0
            if (r14 == 0) goto L_0x0047
            long r11 = com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.f13589a
            int r14 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r14 <= 0) goto L_0x0047
            int r14 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x0047
            long r11 = r6 - r11
            int r14 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r14 >= 0) goto L_0x0047
            com.oplus.aiunit.vision.kg8.d(r2, r8)
            return r1
        L_0x0047:
            if (r13 != 0) goto L_0x0050
            java.lang.String r13 = "needUpdatePermanentInfo, mContext is null."
            com.oplus.aiunit.vision.kg8.n(r2, r13)
            return r1
        L_0x0050:
            java.lang.String r14 = "commute_update_address_date"
            long r13 = com.oplus.aiunit.vision.r8j.e(r13, r3, r14, r9)
            int r3 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r3 <= 0) goto L_0x0066
            long r9 = r6 - r13
            int r3 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x0066
            com.oplus.aiunit.vision.kg8.d(r2, r8)
            com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.f13589a = r13
            return r1
        L_0x0066:
            java.lang.String r13 = "needUpdatePermanentInfo, need update."
            com.oplus.aiunit.vision.kg8.d(r2, r13)
            com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.f13589a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.d(android.content.Context, boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:115:0x02ed A[Catch: Exception -> 0x0354, TryCatch #4 {Exception -> 0x0354, blocks: (B:91:0x027b, B:93:0x0288, B:94:0x0290, B:96:0x029a, B:97:0x02a2, B:100:0x02ae, B:102:0x02c3, B:105:0x02cc, B:107:0x02d4, B:109:0x02dc, B:115:0x02ed, B:116:0x0316, B:118:0x0323, B:119:0x034c), top: B:145:0x027b }] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0316 A[Catch: Exception -> 0x0354, TryCatch #4 {Exception -> 0x0354, blocks: (B:91:0x027b, B:93:0x0288, B:94:0x0290, B:96:0x029a, B:97:0x02a2, B:100:0x02ae, B:102:0x02c3, B:105:0x02cc, B:107:0x02d4, B:109:0x02dc, B:115:0x02ed, B:116:0x0316, B:118:0x0323, B:119:0x034c), top: B:145:0x027b }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0377  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(android.content.Context r24) {
        /*
        // Method dump skipped, instructions count: 916
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.memories.userprofile.UserProfileSettings.e(android.content.Context):boolean");
    }

    /* loaded from: classes8.dex */
    public static class b {
        @SerializedName("country")

        /* renamed from: a  reason: collision with root package name */
        public String f13590a;
        @SerializedName(NearFieldEvent.BUNDLE_KEY_PROVINCE)
        public String b;
        @SerializedName(NearFieldEvent.BUNDLE_KEY_CITY)
        public String c;
        @SerializedName("latitude")
        public double d;
        @SerializedName("longitude")
        public double e;
        @Expose(deserialize = false, serialize = false)
        public final long f;
        @Expose(deserialize = false, serialize = false)
        public long g;

        public b() {
            this.d = 0.0d;
            this.e = 0.0d;
            this.f = 0;
            this.g = 0;
        }

        @NonNull
        public final String toString() {
            if (!bi8.f2380a) {
                return "Permanent no print";
            }
            StringBuilder sb = new StringBuilder("getLatlng ");
            sb.append(!ai8.c(this.d, this.e));
            sb.append(", mStartTime: ");
            sb.append(UserProfileSettings.a(this.f));
            sb.append(", mEndTime: ");
            sb.append(UserProfileSettings.a(this.g));
            return sb.toString();
        }

        public b(String str, String str2, String str3, double d, double d2, long j) {
            this.f = 0;
            this.f13590a = str;
            this.b = str2;
            this.c = str3;
            this.d = d;
            this.e = d2;
            this.f = j;
            this.g = 0;
        }
    }
}
