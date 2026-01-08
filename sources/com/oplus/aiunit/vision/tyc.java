package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.google.gson.JsonObject;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataBackupErrorProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataBackupErrorProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataBackupErrorProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupErrorProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n766#2:389\n857#2,2:390\n766#2:393\n857#2,2:394\n1603#2,9:396\n1855#2:405\n1856#2:407\n1612#2:408\n766#2:409\n857#2,2:410\n766#2:412\n857#2,2:413\n1194#2,2:415\n1222#2,4:417\n1855#2,2:421\n1603#2,9:423\n1855#2:432\n1856#2:434\n1612#2:435\n1855#2,2:436\n1855#2,2:438\n1603#2,9:440\n1855#2:449\n1856#2:451\n1612#2:452\n1855#2,2:453\n1#3:392\n1#3:406\n1#3:433\n1#3:450\n*S KotlinDebug\n*F\n+ 1 MetadataBackupErrorProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupErrorProcessor\n*L\n135#1:389\n135#1:390,2\n137#1:393\n137#1:394,2\n234#1:396,9\n234#1:405\n234#1:407\n234#1:408\n240#1:409\n240#1:410,2\n244#1:412\n244#1:413,2\n253#1:415,2\n253#1:417,4\n255#1:421,2\n266#1:423,9\n266#1:432\n266#1:434\n266#1:435\n302#1:436,2\n324#1:438,2\n214#1:440,9\n214#1:449\n214#1:451\n214#1:452\n216#1:453,2\n234#1:406\n266#1:433\n214#1:450\n*E\n"})
/* loaded from: classes9.dex */
public final class tyc {

    /* renamed from: a  reason: collision with root package name */
    public final List<ykc> f10577a;
    public final List<ykc> b;
    public final List<ykc> c;
    public final List<ykc> d;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* compiled from: MetadataBackupErrorProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<ykc> f10578a;
        public final List<String> b;
        public final List<String> c;

        public a(ArrayList arrayList, ArrayList arrayList2, List list) {
            this.f10578a = arrayList;
            this.b = arrayList2;
            this.c = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f10578a, aVar.f10578a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3 = 0;
            List<ykc> list = this.f10578a;
            if (list == null) {
                i = 0;
            } else {
                i = list.hashCode();
            }
            int i4 = i * 31;
            List<String> list2 = this.b;
            if (list2 == null) {
                i2 = 0;
            } else {
                i2 = list2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            List<String> list3 = this.c;
            if (list3 != null) {
                i3 = list3.hashCode();
            }
            return i5 + i3;
        }

        public final String toString() {
            Integer num;
            Integer num2;
            StringBuilder sb = new StringBuilder("FetchResult[successList=");
            Integer num3 = null;
            List<ykc> list = this.f10578a;
            if (list != null) {
                num = Integer.valueOf(list.size());
            } else {
                num = null;
            }
            sb.append(num);
            sb.append(",failedList=");
            List<String> list2 = this.b;
            if (list2 != null) {
                num2 = Integer.valueOf(list2.size());
            } else {
                num2 = null;
            }
            sb.append(num2);
            sb.append(",notFetchList=");
            List<String> list3 = this.c;
            if (list3 != null) {
                num3 = Integer.valueOf(list3.size());
            }
            return wr3.b(sb, num3, ']');
        }
    }

    public tyc(Map<DirtyBackupData.BackupDataErrorType, ? extends List<ykc>> map) {
        Intrinsics.checkNotNullParameter(map, "errorMap");
        List<ykc> list = (List) map.get(DirtyBackupData.BackupDataErrorType.UPDATE_NO_SYS_VERSION);
        this.f10577a = list == null ? new ArrayList<>() : list;
        List<ykc> list2 = (List) map.get(DirtyBackupData.BackupDataErrorType.DELETE_NO_SYS_RECORD_ID);
        this.b = list2 == null ? new ArrayList<>() : list2;
        List<ykc> list3 = (List) map.get(DirtyBackupData.BackupDataErrorType.DELETE_NO_SYS_VERSION);
        this.c = list3 == null ? new ArrayList<>() : list3;
        List<ykc> list4 = (List) map.get(DirtyBackupData.BackupDataErrorType.NEED_FETCH);
        this.d = list4 == null ? new ArrayList<>() : list4;
    }

    public static ArrayList f(List list, List list2) {
        List list3 = list2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(list3, 16));
        for (Object obj : list3) {
            linkedHashMap.put(((ykc) obj).getSysRecordId(), obj);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ykc ykc = (ykc) linkedHashMap.get((String) it.next());
            if (ykc != null) {
                arrayList.add(ykc);
            }
        }
        return arrayList;
    }

    public final a a(ArrayList arrayList) {
        kg8.e("MetadataBackupErrorProcessor", "batchGetMetadataByRecordId, recordIds size=" + arrayList.size(), null);
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        new uyc(arrayList, this, mutableList, arrayList2, arrayList3).a();
        a aVar = new a(arrayList2, arrayList3, mutableList);
        kg8.e("MetadataBackupErrorProcessor", "batchGetMetadataByRecordId, return fetchResult=" + aVar, null);
        return aVar;
    }

    public final void b() {
        boolean z;
        Integer num;
        List<ykc> list = this.d;
        if (!list.isEmpty()) {
            kg8.e("MetadataBackupErrorProcessor", "classifyMixOperationData, cloudErrorNeedFetchDataList=" + list.size(), null);
            List<ykc> list2 = list;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list2.iterator();
            while (true) {
                boolean z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Integer num2 = ((ykc) next).c;
                if (num2 == null || num2.intValue() != 3) {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(next);
                }
            }
            List<ykc> list3 = this.f10577a;
            list3.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                ykc ykc = (ykc) obj;
                Integer num3 = ykc.c;
                if ((num3 != null && num3.intValue() == 2) || ((num = ykc.c) != null && num.intValue() == 6)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList2.add(obj);
                }
            }
            List<ykc> list4 = this.c;
            list4.addAll(arrayList2);
            kg8.e("MetadataBackupErrorProcessor", "classifyMixOperationData, after classify, updateInvalidSysVersionDataList=" + list3.size() + ", deleteInvalidSysVersionDataList=" + list4.size(), null);
        }
    }

    public final void c() {
        List<ykc> list;
        boolean z;
        boolean z2;
        List<ykc> list2 = this.c;
        if (!list2.isEmpty()) {
            list = list2;
        } else {
            list = null;
        }
        ArrayList arrayList = this.f;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (ykc ykc : list) {
                String sysRecordId = ykc.getSysRecordId();
                if (sysRecordId != null) {
                    arrayList2.add(sysRecordId);
                }
            }
            a a2 = a(arrayList2);
            if (a2 != null) {
                kg8.e("MetadataBackupErrorProcessor", "classifyDeleteInvalidSysVersion, fetchResult=" + a2, null);
                List<ykc> list3 = a2.f10578a;
                if (list3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list3) {
                        if (((ykc) obj).getSysStatus() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : list3) {
                        if (((ykc) obj2).getSysStatus() != 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            arrayList4.add(obj2);
                        }
                    }
                    this.e.addAll(arrayList4);
                }
                List<String> list4 = a2.b;
                if (list4 != null) {
                    arrayList.addAll(f(list4, list2));
                }
            }
        }
        arrayList.addAll(this.b);
    }

    public final void d() {
        List<ykc> list;
        List<ykc> list2 = this.f10577a;
        if (!list2.isEmpty()) {
            list = list2;
        } else {
            list = null;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (ykc ykc : list) {
                String sysRecordId = ykc.getSysRecordId();
                if (sysRecordId != null) {
                    arrayList.add(sysRecordId);
                }
            }
            a a2 = a(arrayList);
            if (a2 != null) {
                kg8.e("MetadataBackupErrorProcessor", "classifyResolutionForUpdate, fetchResult=" + a2, null);
                List<ykc> list3 = a2.f10578a;
                if (list3 != null) {
                    this.e.addAll(list3);
                }
                List<String> list4 = a2.b;
                if (list4 != null) {
                    this.g.addAll(f(list4, list2));
                }
            }
        }
    }

    public final void e() {
        String str;
        String d;
        Integer num;
        String str2;
        StringBuilder sb = new StringBuilder("executeSolution");
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            str = z53.b(arrayList, new StringBuilder(", needUpdateSysVersionList="));
        } else {
            str = "";
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            str = z53.b(arrayList2, zm7.b(str, ", needDeleteLocalDataList="));
        }
        ArrayList arrayList3 = this.g;
        if (!arrayList3.isEmpty()) {
            str = z53.b(arrayList3, zm7.b(str, ", needReUploadFileDataList="));
        }
        ArrayList arrayList4 = this.h;
        if (!arrayList4.isEmpty()) {
            str = z53.b(arrayList4, zm7.b(str, ", needRecoveryDataList="));
        }
        sb.append(str);
        kg8.e("MetadataBackupErrorProcessor", sb.toString(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ykc ykc = (ykc) it.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_sys_version", Long.valueOf(ykc.getSysVersion()));
            if (ut1.f(0, 2, contentValues, "_global_id = ? ", new String[]{ykc.getSysRecordId().toString()}) < 1) {
                StringBuilder sb2 = new StringBuilder("updateSysVersion, failed, data=");
                que que = que.b;
                xkc xkc = (xkc) ykc.f11770a;
                if (xkc != null) {
                    str2 = xkc.d();
                } else {
                    str2 = null;
                }
                sb2.append(que.a(str2));
                sb2.append(", recordId=");
                sb2.append(ykc.getSysRecordId());
                kg8.e("MetadataBackupErrorProcessor", sb2.toString(), null);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ykc ykc2 = (ykc) it2.next();
            xkc xkc2 = (xkc) ykc2.f11770a;
            if (!(xkc2 == null || (d = xkc2.d()) == null)) {
                if (j5i.a(d)) {
                    boolean h = qt3.h("_id = " + ykc2.b, null);
                    if (!h) {
                        arrayList5.add(ykc2);
                    }
                    kg8.H("MetadataBackupErrorProcessor", 3, new vyc(ykc2, h));
                } else {
                    Integer num2 = ykc2.b;
                    if (num2 != null) {
                        num = Integer.valueOf(ixb.f5668a.f(num2.intValue()));
                    } else {
                        num = null;
                    }
                    if (num == null || num.intValue() <= 0) {
                        arrayList6.add(ykc2);
                    }
                    kg8.H("MetadataBackupErrorProcessor", 3, new wyc(ykc2, num));
                }
            }
        }
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter(arrayList5, "deleteExistLocalDataFailList");
        Intrinsics.checkNotNullParameter(arrayList6, "deleteNotExistLocalDataFailList");
        if (!arrayList5.isEmpty() || !arrayList6.isEmpty()) {
            JsonObject jsonObject = new JsonObject();
            if (!arrayList5.isEmpty()) {
                String h2 = ydb.h(CloudSyncTrackHelper.f(arrayList5));
                if (h2 == null) {
                    h2 = "";
                } else {
                    Intrinsics.checkNotNull(h2);
                }
                jsonObject.addProperty("delete_exist_local_data_fail_list", h2);
            }
            if (!arrayList6.isEmpty()) {
                String h3 = ydb.h(CloudSyncTrackHelper.f(arrayList6));
                if (h3 == null) {
                    h3 = "";
                } else {
                    Intrinsics.checkNotNull(h3);
                }
                jsonObject.addProperty("delete_not_exist_local_data_fail_list", h3);
            }
            String jsonElement = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
            CloudSyncTrackHelper.u(0, "delete_local_data_fail", "backup_metadata", jsonElement);
        }
        if (!(!arrayList3.isEmpty())) {
            arrayList3 = null;
        }
        if (arrayList3 != null) {
            GallerySyncAgent.INSTANCE.cleanFileId(arrayList3, true);
            CloudSyncTrackHelper.n(0, Integer.valueOf(arrayList3.size()), "");
            kg8.e("MetadataBackupErrorProcessor", "resetCloudColumnsForReUploadFile, size=" + arrayList3.size(), null);
        }
    }
}
