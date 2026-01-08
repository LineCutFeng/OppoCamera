package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncAbandonDataVisitor.kt */
@SourceDebugExtension({"SMAP\nCloudSyncAbandonDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncAbandonDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/CloudSyncAbandonDataVisitor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,135:1\n1855#2,2:136\n37#3,2:138\n*S KotlinDebug\n*F\n+ 1 CloudSyncAbandonDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/CloudSyncAbandonDataVisitor\n*L\n111#1:136,2\n114#1:138,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zr3 {
    @JvmStatic
    public static final int a(ArrayList arrayList) {
        Object obj;
        Intrinsics.checkNotNullParameter(arrayList, "imageFileList");
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((a) it.next()).s());
            }
            int a2 = ut1.a(51, (ContentValues[]) arrayList2.toArray(new ContentValues[0]));
            long currentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            sb.append("batchInsertAbandonList, success count = ");
            sb.append(a2);
            sb.append(", cost = ");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.A("CloudSyncAbandonDataVisitor", sb.toString());
            if (a2 < arrayList.size()) {
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.v(arrayList);
            }
            return a2;
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            n4c.b(r8, new StringBuilder("batchInsertAbandonList, error: "), "CloudSyncAbandonDataVisitor", null);
        }
        return 0;
    }

    @JvmStatic
    public static final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 51;
        aVar.f = new String[]{"_global_id", "_sys_version", "sys_unique_id", "sys_protocol_version", "sys_record_type", "sys_datatype", "operator_type", "_sys_status", "fileds"};
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                Result.Companion companion = Result.Companion;
                int columnIndex = cursor3.getColumnIndex("_global_id");
                int columnIndex2 = cursor3.getColumnIndex("_sys_version");
                int columnIndex3 = cursor3.getColumnIndex("sys_unique_id");
                int columnIndex4 = cursor3.getColumnIndex("sys_protocol_version");
                int columnIndex5 = cursor3.getColumnIndex("sys_record_type");
                int columnIndex6 = cursor3.getColumnIndex("sys_datatype");
                int columnIndex7 = cursor3.getColumnIndex("operator_type");
                int columnIndex8 = cursor3.getColumnIndex("_sys_status");
                int columnIndex9 = cursor3.getColumnIndex("fileds");
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(columnIndex9);
                    CloudMetaDataRecord cloudMetaDataRecord = new CloudMetaDataRecord();
                    cloudMetaDataRecord.setSysRecordId(cursor3.getString(columnIndex));
                    cloudMetaDataRecord.setSysUniqueId(cursor3.getString(columnIndex3));
                    cloudMetaDataRecord.setSysVersion(cursor3.getLong(columnIndex2));
                    cloudMetaDataRecord.setSysStatus(cursor3.getInt(columnIndex8));
                    cloudMetaDataRecord.setSysRecordType(cursor3.getString(columnIndex5));
                    cloudMetaDataRecord.setSysDataType(cursor3.getInt(columnIndex6));
                    cloudMetaDataRecord.setSysProtocolVersion((long) cursor3.getInt(columnIndex4));
                    cloudMetaDataRecord.setOperatorType(cursor3.getString(columnIndex7));
                    Object c = ydb.c(string, xkc.class);
                    Intrinsics.checkNotNullExpressionValue(c, "fromJson(...)");
                    arrayList.add(new ykc(cloudMetaDataRecord, (xkc) c));
                }
                Object r2 = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r3 = Result.m102exceptionOrNullimpl(r2);
                th = null;
                if (r3 != null) {
                    kg8.o("CloudSyncAbandonDataVisitor", "getAbandonDirtyData, error:" + r3.getMessage(), th);
                }
                Result.m98boximpl(r2);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }
}
