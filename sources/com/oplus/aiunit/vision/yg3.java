package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.baidu.mapapi.SDKInitializer;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CloudIOFileRoomDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class yg3 implements dg3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f12545a;
    public final og3 b;
    public final qg3 c;
    public final rg3 d;
    public final sg3 e;
    public final tg3 f;
    public final ug3 g;
    public final vg3 h;
    public final wg3 i;
    public final xg3 j;
    public final eg3 k;
    public final fg3 l;
    public final gg3 m;
    public final hg3 n;
    public final ig3 o;
    public final jg3 p;
    public final kg3 q;
    public final lg3 r;
    public final mg3 s;
    public final ng3 t;
    public final pg3 u;

    public yg3(CloudDataBase cloudDataBase) {
        this.f12545a = cloudDataBase;
        this.b = new og3(cloudDataBase);
        this.c = new qg3(cloudDataBase);
        this.d = new rg3(cloudDataBase);
        this.e = new sg3(cloudDataBase);
        this.f = new tg3(cloudDataBase);
        this.g = new ug3(cloudDataBase);
        this.h = new vg3(cloudDataBase);
        this.i = new wg3(cloudDataBase);
        this.j = new xg3(cloudDataBase);
        this.k = new eg3(cloudDataBase);
        this.l = new fg3(cloudDataBase);
        this.m = new gg3(cloudDataBase);
        this.n = new hg3(cloudDataBase);
        this.o = new ig3(cloudDataBase);
        this.p = new jg3(cloudDataBase);
        this.q = new kg3(cloudDataBase);
        this.r = new lg3(cloudDataBase);
        this.s = new mg3(cloudDataBase);
        this.t = new ng3(cloudDataBase);
        this.u = new pg3(cloudDataBase);
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final long A(CloudIOFile cloudIOFile) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(cloudIOFile);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int B(String str, long j, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        jg3 jg3 = this.p;
        SupportSQLiteStatement acquire = jg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        acquire.bindLong(2, j);
        if (str2 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str2);
        }
        if (str3 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str3);
        }
        acquire.bindLong(5, (long) i);
        if (str4 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str4);
        }
        if (str5 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str5);
        }
        if (str6 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str6);
        }
        if (str7 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str7);
        }
        if (str8 == null) {
            acquire.bindNull(10);
        } else {
            acquire.bindString(10, str8);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            jg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x0373 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r35v0, types: [int] */
    /* JADX WARN: Type inference failed for: r35v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r35v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList C(int i, String str, String str2, String str3, String str4, String str5) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        int i3;
        String str17;
        String str18;
        int i4;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int i5;
        String str24;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=? and zone=? and type=? and file_uri=? and md5=? and share_info=?", 6);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        acquire.bindLong(3, (long) i);
        if (str3 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str3);
        }
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i6 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i2 = columnIndexOrThrow;
                                    str6 = null;
                                } else {
                                    i2 = columnIndexOrThrow;
                                    str6 = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str6);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str7);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str8);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str9);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str10);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str11);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str12 = null;
                                } else {
                                    str12 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str12);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str13 = null;
                                } else {
                                    str13 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str13);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str14 = null;
                                } else {
                                    str14 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str14);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str15 = null;
                                } else {
                                    str15 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str15);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str16 = null;
                                } else {
                                    str16 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str16);
                                if (query.isNull(i6)) {
                                    i3 = columnIndexOrThrow13;
                                    str17 = null;
                                } else {
                                    i3 = columnIndexOrThrow13;
                                    str17 = query.getString(i6);
                                }
                                cloudIOFile.setServerExtra(str17);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str18 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str18 = string;
                                }
                                cloudIOFile.setCheckPayload(str18);
                                i6 = i6;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i4 = columnIndexOrThrow16;
                                    str19 = null;
                                } else {
                                    i4 = columnIndexOrThrow16;
                                    str19 = query.getString(columnIndexOrThrow20);
                                }
                                cloudIOFile.setSliceRuleId(str19);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str20 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str20 = string2;
                                }
                                cloudIOFile.setSpaceId(str20);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str21 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str21 = string3;
                                }
                                cloudIOFile.setIoUrl(str21);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str22 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str22 = string4;
                                }
                                cloudIOFile.setCompleteUrl(str22);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str23 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str23 = string5;
                                }
                                cloudIOFile.setErrorMsg(str23);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i5 = columnIndexOrThrow27;
                                    str24 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow29);
                                    i5 = columnIndexOrThrow27;
                                    str24 = string6;
                                }
                                cloudIOFile.setServerMd5(str24);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = i3;
                                columnIndexOrThrow = i2;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow16 = i4;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i5;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i = roomDatabase;
            i.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int D(String str, String str2) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        ng3 ng3 = this.t;
        SupportSQLiteStatement acquire = ng3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            ng3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int E(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        gg3 gg3 = this.m;
        SupportSQLiteStatement acquire = gg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        if (str4 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str4);
        }
        if (str5 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str5);
        }
        if (str6 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str6);
        }
        if (str7 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str7);
        }
        acquire.bindLong(8, (long) i);
        if (str8 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str8);
        }
        if (str9 == null) {
            acquire.bindNull(10);
        } else {
            acquire.bindString(10, str9);
        }
        if (str10 == null) {
            acquire.bindNull(11);
        } else {
            acquire.bindString(11, str10);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            gg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int a() {
        int i = 0;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select count(*) from CloudIOFile", 0);
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            if (query.moveToFirst()) {
                i = query.getInt(0);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return i;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int b() {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        pg3 pg3 = this.u;
        SupportSQLiteStatement acquire = pg3.acquire();
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            pg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int c(List list) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("UPDATE cloudIOFile SET space_id=");
        newStringBuilder.append(com.oplus.tblplayer.Constants.STRING_VALUE_UNSET);
        newStringBuilder.append(" WHERE space_id in (");
        StringUtil.appendPlaceholders(newStringBuilder, list.size());
        newStringBuilder.append(")");
        SupportSQLiteStatement compileStatement = roomDatabase.compileStatement(newStringBuilder.toString());
        compileStatement.bindString(1, "");
        Iterator it = list.iterator();
        int i = 2;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str == null) {
                compileStatement.bindNull(i);
            } else {
                compileStatement.bindString(i, str);
            }
            i++;
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int d(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        eg3 eg3 = this.k;
        SupportSQLiteStatement acquire = eg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        acquire.bindLong(4, (long) i);
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            eg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int e(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        xg3 xg3 = this.j;
        SupportSQLiteStatement acquire = xg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        if (str4 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str4);
        }
        acquire.bindLong(5, (long) i);
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            xg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:0x0343 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r39v0, types: [int] */
    /* JADX WARN: Type inference failed for: r39v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r39v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList f(int i, int i2) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i4;
        String str12;
        String str13;
        int i5;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i6;
        String str19;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where status !=? and type=? and space_id !=?", 3);
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindString(3, "");
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i7 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i3 = columnIndexOrThrow;
                                    str = null;
                                } else {
                                    i3 = columnIndexOrThrow;
                                    str = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str2 = null;
                                } else {
                                    str2 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str2);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str3 = null;
                                } else {
                                    str3 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str3);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str4 = null;
                                } else {
                                    str4 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str4);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str5 = null;
                                } else {
                                    str5 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str5);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str6 = null;
                                } else {
                                    str6 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str6);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str7);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str8);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str9);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str10);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str11);
                                if (query.isNull(i7)) {
                                    i4 = columnIndexOrThrow13;
                                    str12 = null;
                                } else {
                                    i4 = columnIndexOrThrow13;
                                    str12 = query.getString(i7);
                                }
                                cloudIOFile.setServerExtra(str12);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str13 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str13 = string;
                                }
                                cloudIOFile.setCheckPayload(str13);
                                i7 = i7;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i5 = columnIndexOrThrow16;
                                    str14 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow20);
                                    i5 = columnIndexOrThrow16;
                                    str14 = string2;
                                }
                                cloudIOFile.setSliceRuleId(str14);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str15 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str15 = string3;
                                }
                                cloudIOFile.setSpaceId(str15);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str16 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str16 = string4;
                                }
                                cloudIOFile.setIoUrl(str16);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str17 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str17 = string5;
                                }
                                cloudIOFile.setCompleteUrl(str17);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str18 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str18 = string6;
                                }
                                cloudIOFile.setErrorMsg(str18);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i6 = columnIndexOrThrow27;
                                    str19 = null;
                                } else {
                                    String string7 = query.getString(columnIndexOrThrow29);
                                    i6 = columnIndexOrThrow27;
                                    str19 = string7;
                                }
                                cloudIOFile.setServerMd5(str19);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = i4;
                                columnIndexOrThrow = i3;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow16 = i5;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i6;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i = roomDatabase;
            i.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int g(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        lg3 lg3 = this.r;
        SupportSQLiteStatement acquire = lg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        acquire.bindLong(3, (long) i);
        if (str3 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str3);
        }
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            lg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int h(int i, int i2, int i3, String str, long j, String str2, String str3, int i4, String str4, String str5, String str6) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        qg3 qg3 = this.c;
        SupportSQLiteStatement acquire = qg3.acquire();
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindLong(3, (long) i3);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        acquire.bindLong(5, j);
        if (str2 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str2);
        }
        if (str3 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str3);
        }
        acquire.bindLong(8, (long) i4);
        if (str4 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str4);
        }
        if (str5 == null) {
            acquire.bindNull(10);
        } else {
            acquire.bindString(10, str5);
        }
        if (str6 == null) {
            acquire.bindNull(11);
        } else {
            acquire.bindString(11, str6);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            qg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int i(int i, int i2, int i3, String str, long j, String str2, String str3, int i4, String str4, String str5, String str6, String str7, String str8) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        sg3 sg3 = this.e;
        SupportSQLiteStatement acquire = sg3.acquire();
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindLong(3, (long) i3);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        acquire.bindLong(5, j);
        if (str2 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str2);
        }
        if (str3 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str3);
        }
        acquire.bindLong(8, (long) i4);
        if (str4 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str4);
        }
        if (str5 == null) {
            acquire.bindNull(10);
        } else {
            acquire.bindString(10, str5);
        }
        if (str6 == null) {
            acquire.bindNull(11);
        } else {
            acquire.bindString(11, str6);
        }
        if (str7 == null) {
            acquire.bindNull(12);
        } else {
            acquire.bindString(12, str7);
        }
        if (str8 == null) {
            acquire.bindNull(13);
        } else {
            acquire.bindString(13, str8);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            sg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int j(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        hg3 hg3 = this.n;
        SupportSQLiteStatement acquire = hg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        acquire.bindLong(4, (long) i);
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        if (str8 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str8);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            hg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x034e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [int] */
    /* JADX WARN: Type inference failed for: r38v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r38v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList k(int i, int i2, String str) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int i3;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i4;
        String str13;
        String str14;
        int i5;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        int i6;
        String str20;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=? and status !=? and type=? and space_id !=?", 4);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        acquire.bindLong(2, (long) i);
        acquire.bindLong(3, (long) i2);
        acquire.bindString(4, "");
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                } catch (Throwable th3) {
                    th2 = th3;
                    roomSQLiteQuery = acquire;
                }
                try {
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                    try {
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                        int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                        int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                        int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                        int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                        int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                        int i7 = columnIndexOrThrow14;
                        ArrayList arrayList = new ArrayList(query.getCount());
                        while (query.moveToNext()) {
                            CloudIOFile cloudIOFile = new CloudIOFile();
                            if (query.isNull(columnIndexOrThrow)) {
                                i3 = columnIndexOrThrow;
                                str2 = null;
                            } else {
                                i3 = columnIndexOrThrow;
                                str2 = query.getString(columnIndexOrThrow);
                            }
                            cloudIOFile.setRecordId(str2);
                            if (query.isNull(columnIndexOrThrow2)) {
                                str3 = null;
                            } else {
                                str3 = query.getString(columnIndexOrThrow2);
                            }
                            cloudIOFile.setModule(str3);
                            if (query.isNull(columnIndexOrThrow3)) {
                                str4 = null;
                            } else {
                                str4 = query.getString(columnIndexOrThrow3);
                            }
                            cloudIOFile.setZone(str4);
                            cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                            if (query.isNull(columnIndexOrThrow5)) {
                                str5 = null;
                            } else {
                                str5 = query.getString(columnIndexOrThrow5);
                            }
                            cloudIOFile.setFileUri(str5);
                            if (query.isNull(columnIndexOrThrow6)) {
                                str6 = null;
                            } else {
                                str6 = query.getString(columnIndexOrThrow6);
                            }
                            cloudIOFile.setMd5(str6);
                            if (query.isNull(columnIndexOrThrow7)) {
                                str7 = null;
                            } else {
                                str7 = query.getString(columnIndexOrThrow7);
                            }
                            cloudIOFile.setCloudId(str7);
                            if (query.isNull(columnIndexOrThrow8)) {
                                str8 = null;
                            } else {
                                str8 = query.getString(columnIndexOrThrow8);
                            }
                            cloudIOFile.setFilePath(str8);
                            if (query.isNull(columnIndexOrThrow9)) {
                                str9 = null;
                            } else {
                                str9 = query.getString(columnIndexOrThrow9);
                            }
                            cloudIOFile.setShareInfo(str9);
                            if (query.isNull(columnIndexOrThrow10)) {
                                str10 = null;
                            } else {
                                str10 = query.getString(columnIndexOrThrow10);
                            }
                            cloudIOFile.setCacheUri(str10);
                            if (query.isNull(columnIndexOrThrow11)) {
                                str11 = null;
                            } else {
                                str11 = query.getString(columnIndexOrThrow11);
                            }
                            cloudIOFile.setCloudThumbInfo(str11);
                            cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                            if (query.isNull(columnIndexOrThrow13)) {
                                str12 = null;
                            } else {
                                str12 = query.getString(columnIndexOrThrow13);
                            }
                            cloudIOFile.setExtra(str12);
                            if (query.isNull(i7)) {
                                i4 = columnIndexOrThrow13;
                                str13 = null;
                            } else {
                                i4 = columnIndexOrThrow13;
                                str13 = query.getString(i7);
                            }
                            cloudIOFile.setServerExtra(str13);
                            if (query.isNull(columnIndexOrThrow15)) {
                                columnIndexOrThrow15 = columnIndexOrThrow15;
                                str14 = null;
                            } else {
                                String string = query.getString(columnIndexOrThrow15);
                                columnIndexOrThrow15 = columnIndexOrThrow15;
                                str14 = string;
                            }
                            cloudIOFile.setCheckPayload(str14);
                            i7 = i7;
                            cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                            cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                            cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                            cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                            if (query.isNull(columnIndexOrThrow20)) {
                                i5 = columnIndexOrThrow16;
                                str15 = null;
                            } else {
                                String string2 = query.getString(columnIndexOrThrow20);
                                i5 = columnIndexOrThrow16;
                                str15 = string2;
                            }
                            cloudIOFile.setSliceRuleId(str15);
                            if (query.isNull(columnIndexOrThrow21)) {
                                columnIndexOrThrow21 = columnIndexOrThrow21;
                                str16 = null;
                            } else {
                                String string3 = query.getString(columnIndexOrThrow21);
                                columnIndexOrThrow21 = columnIndexOrThrow21;
                                str16 = string3;
                            }
                            cloudIOFile.setSpaceId(str16);
                            if (query.isNull(columnIndexOrThrow22)) {
                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                str17 = null;
                            } else {
                                String string4 = query.getString(columnIndexOrThrow22);
                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                str17 = string4;
                            }
                            cloudIOFile.setIoUrl(str17);
                            if (query.isNull(columnIndexOrThrow23)) {
                                columnIndexOrThrow23 = columnIndexOrThrow23;
                                str18 = null;
                            } else {
                                String string5 = query.getString(columnIndexOrThrow23);
                                columnIndexOrThrow23 = columnIndexOrThrow23;
                                str18 = string5;
                            }
                            cloudIOFile.setCompleteUrl(str18);
                            cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                            columnIndexOrThrow24 = columnIndexOrThrow24;
                            cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                            if (query.isNull(columnIndexOrThrow26)) {
                                columnIndexOrThrow26 = columnIndexOrThrow26;
                                str19 = null;
                            } else {
                                String string6 = query.getString(columnIndexOrThrow26);
                                columnIndexOrThrow26 = columnIndexOrThrow26;
                                str19 = string6;
                            }
                            cloudIOFile.setErrorMsg(str19);
                            cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                            cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                            if (query.isNull(columnIndexOrThrow29)) {
                                i6 = columnIndexOrThrow27;
                                str20 = null;
                            } else {
                                String string7 = query.getString(columnIndexOrThrow29);
                                i6 = columnIndexOrThrow27;
                                str20 = string7;
                            }
                            cloudIOFile.setServerMd5(str20);
                            columnIndexOrThrow28 = columnIndexOrThrow28;
                            cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                            columnIndexOrThrow30 = columnIndexOrThrow30;
                            cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                            arrayList.add(cloudIOFile);
                            columnIndexOrThrow31 = columnIndexOrThrow31;
                            columnIndexOrThrow13 = i4;
                            columnIndexOrThrow = i3;
                            columnIndexOrThrow2 = columnIndexOrThrow2;
                            columnIndexOrThrow16 = i5;
                            columnIndexOrThrow20 = columnIndexOrThrow20;
                            columnIndexOrThrow4 = columnIndexOrThrow4;
                            columnIndexOrThrow18 = columnIndexOrThrow18;
                            columnIndexOrThrow25 = columnIndexOrThrow25;
                            columnIndexOrThrow27 = i6;
                            columnIndexOrThrow29 = columnIndexOrThrow29;
                            columnIndexOrThrow19 = columnIndexOrThrow19;
                            columnIndexOrThrow3 = columnIndexOrThrow3;
                            columnIndexOrThrow17 = columnIndexOrThrow17;
                        }
                        roomDatabase.setTransactionSuccessful();
                        query.close();
                        roomSQLiteQuery.release();
                        roomDatabase.endTransaction();
                        return arrayList;
                    } catch (Throwable th4) {
                        th2 = th4;
                        query.close();
                        roomSQLiteQuery.release();
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    query.close();
                    roomSQLiteQuery.release();
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                i = roomDatabase;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int l(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, String str4, int i5, int i6, String str5, String str6, int i7, String str7, String str8, String str9) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        rg3 rg3 = this.d;
        SupportSQLiteStatement acquire = rg3.acquire();
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindLong(3, (long) i3);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        acquire.bindLong(5, j);
        acquire.bindLong(6, (long) i4);
        if (str2 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str2);
        }
        if (str3 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str3);
        }
        if (str4 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str4);
        }
        acquire.bindLong(10, (long) i5);
        acquire.bindLong(11, (long) i6);
        if (str5 == null) {
            acquire.bindNull(12);
        } else {
            acquire.bindString(12, str5);
        }
        if (str6 == null) {
            acquire.bindNull(13);
        } else {
            acquire.bindString(13, str6);
        }
        acquire.bindLong(14, (long) i7);
        if (str7 == null) {
            acquire.bindNull(15);
        } else {
            acquire.bindString(15, str7);
        }
        if (str8 == null) {
            acquire.bindNull(16);
        } else {
            acquire.bindString(16, str8);
        }
        if (str9 == null) {
            acquire.bindNull(17);
        } else {
            acquire.bindString(17, str9);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            rg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int m(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        fg3 fg3 = this.l;
        SupportSQLiteStatement acquire = fg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        if (str4 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str4);
        }
        acquire.bindLong(5, (long) i);
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            fg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x035b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0, types: [int] */
    /* JADX WARN: Type inference failed for: r37v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r37v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList n(int i, int i2, String str, String str2) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i4;
        String str14;
        String str15;
        int i5;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        int i6;
        String str21;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=? and zone=? and status !=? and type=? and space_id !=?", 5);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        acquire.bindLong(3, (long) i);
        acquire.bindLong(4, (long) i2);
        acquire.bindString(5, "");
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i7 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i3 = columnIndexOrThrow;
                                    str3 = null;
                                } else {
                                    i3 = columnIndexOrThrow;
                                    str3 = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str3);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str4 = null;
                                } else {
                                    str4 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str4);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str5 = null;
                                } else {
                                    str5 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str5);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str6 = null;
                                } else {
                                    str6 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str6);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str7);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str8);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str9);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str10);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str11);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str12 = null;
                                } else {
                                    str12 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str12);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str13 = null;
                                } else {
                                    str13 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str13);
                                if (query.isNull(i7)) {
                                    i4 = columnIndexOrThrow13;
                                    str14 = null;
                                } else {
                                    i4 = columnIndexOrThrow13;
                                    str14 = query.getString(i7);
                                }
                                cloudIOFile.setServerExtra(str14);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str15 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str15 = string;
                                }
                                cloudIOFile.setCheckPayload(str15);
                                i7 = i7;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i5 = columnIndexOrThrow16;
                                    str16 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow20);
                                    i5 = columnIndexOrThrow16;
                                    str16 = string2;
                                }
                                cloudIOFile.setSliceRuleId(str16);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str17 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str17 = string3;
                                }
                                cloudIOFile.setSpaceId(str17);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str18 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str18 = string4;
                                }
                                cloudIOFile.setIoUrl(str18);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str19 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str19 = string5;
                                }
                                cloudIOFile.setCompleteUrl(str19);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str20 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str20 = string6;
                                }
                                cloudIOFile.setErrorMsg(str20);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i6 = columnIndexOrThrow27;
                                    str21 = null;
                                } else {
                                    String string7 = query.getString(columnIndexOrThrow29);
                                    i6 = columnIndexOrThrow27;
                                    str21 = string7;
                                }
                                cloudIOFile.setServerMd5(str21);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = i4;
                                columnIndexOrThrow = i3;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow16 = i5;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i6;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i = roomDatabase;
            i.endTransaction();
            throw th;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0341 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r39v0, types: [int] */
    /* JADX WARN: Type inference failed for: r39v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r39v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList o(int i, String str) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i3;
        String str13;
        String str14;
        int i4;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        int i5;
        String str20;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudIOFile WHERE module =? limit ?", 2);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        acquire.bindLong(2, (long) i);
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i6 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i2 = columnIndexOrThrow;
                                    str2 = null;
                                } else {
                                    i2 = columnIndexOrThrow;
                                    str2 = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str2);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str3 = null;
                                } else {
                                    str3 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str3);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str4 = null;
                                } else {
                                    str4 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str4);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str5 = null;
                                } else {
                                    str5 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str5);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str6 = null;
                                } else {
                                    str6 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str6);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str7);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str8);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str9);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str10);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str11);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str12 = null;
                                } else {
                                    str12 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str12);
                                if (query.isNull(i6)) {
                                    i3 = columnIndexOrThrow13;
                                    str13 = null;
                                } else {
                                    i3 = columnIndexOrThrow13;
                                    str13 = query.getString(i6);
                                }
                                cloudIOFile.setServerExtra(str13);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str14 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str14 = string;
                                }
                                cloudIOFile.setCheckPayload(str14);
                                i6 = i6;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i4 = columnIndexOrThrow16;
                                    str15 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow20);
                                    i4 = columnIndexOrThrow16;
                                    str15 = string2;
                                }
                                cloudIOFile.setSliceRuleId(str15);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str16 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str16 = string3;
                                }
                                cloudIOFile.setSpaceId(str16);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str17 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str17 = string4;
                                }
                                cloudIOFile.setIoUrl(str17);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str18 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str18 = string5;
                                }
                                cloudIOFile.setCompleteUrl(str18);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str19 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str19 = string6;
                                }
                                cloudIOFile.setErrorMsg(str19);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i5 = columnIndexOrThrow27;
                                    str20 = null;
                                } else {
                                    String string7 = query.getString(columnIndexOrThrow29);
                                    i5 = columnIndexOrThrow27;
                                    str20 = string7;
                                }
                                cloudIOFile.setServerMd5(str20);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = i3;
                                columnIndexOrThrow = i2;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow16 = i4;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i5;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        query.close();
                        roomSQLiteQuery.release();
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i = roomDatabase;
            i.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int p(int i, String str, String str2, String str3, String str4, String str5) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        kg3 kg3 = this.q;
        SupportSQLiteStatement acquire = kg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        acquire.bindLong(3, (long) i);
        if (str3 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str3);
        }
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            kg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:106:0x0347 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r39v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r39v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r39v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList q(String str, String str2) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i2;
        String str14;
        String str15;
        int i3;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        int i4;
        String str21;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=? and zone=?", 2);
        if (str == 0) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i5 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i = columnIndexOrThrow;
                                    str3 = null;
                                } else {
                                    i = columnIndexOrThrow;
                                    str3 = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str3);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str4 = null;
                                } else {
                                    str4 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str4);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str5 = null;
                                } else {
                                    str5 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str5);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str6 = null;
                                } else {
                                    str6 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str6);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str7);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str8);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str9);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str10);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str11);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str12 = null;
                                } else {
                                    str12 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str12);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str13 = null;
                                } else {
                                    str13 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str13);
                                if (query.isNull(i5)) {
                                    i2 = columnIndexOrThrow13;
                                    str14 = null;
                                } else {
                                    i2 = columnIndexOrThrow13;
                                    str14 = query.getString(i5);
                                }
                                cloudIOFile.setServerExtra(str14);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str15 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str15 = string;
                                }
                                cloudIOFile.setCheckPayload(str15);
                                i5 = i5;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i3 = columnIndexOrThrow16;
                                    str16 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow20);
                                    i3 = columnIndexOrThrow16;
                                    str16 = string2;
                                }
                                cloudIOFile.setSliceRuleId(str16);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str17 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str17 = string3;
                                }
                                cloudIOFile.setSpaceId(str17);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str18 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str18 = string4;
                                }
                                cloudIOFile.setIoUrl(str18);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str19 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str19 = string5;
                                }
                                cloudIOFile.setCompleteUrl(str19);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str20 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str20 = string6;
                                }
                                cloudIOFile.setErrorMsg(str20);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i4 = columnIndexOrThrow27;
                                    str21 = null;
                                } else {
                                    String string7 = query.getString(columnIndexOrThrow29);
                                    i4 = columnIndexOrThrow27;
                                    str21 = string7;
                                }
                                cloudIOFile.setServerMd5(str21);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = i2;
                                columnIndexOrThrow = i;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow16 = i3;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i4;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                str.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            str = roomDatabase;
            str.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int r(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, int i5, long j2, String str4, String str5, int i6, String str6, String str7, String str8, String str9, String str10) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        ug3 ug3 = this.g;
        SupportSQLiteStatement acquire = ug3.acquire();
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindLong(3, (long) i3);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        acquire.bindLong(5, j);
        acquire.bindLong(6, (long) i4);
        if (str2 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str2);
        }
        if (str3 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str3);
        }
        acquire.bindLong(9, (long) i5);
        acquire.bindLong(10, j2);
        if (str4 == null) {
            acquire.bindNull(11);
        } else {
            acquire.bindString(11, str4);
        }
        if (str5 == null) {
            acquire.bindNull(12);
        } else {
            acquire.bindString(12, str5);
        }
        acquire.bindLong(13, (long) i6);
        if (str6 == null) {
            acquire.bindNull(14);
        } else {
            acquire.bindString(14, str6);
        }
        if (str7 == null) {
            acquire.bindNull(15);
        } else {
            acquire.bindString(15, str7);
        }
        if (str8 == null) {
            acquire.bindNull(16);
        } else {
            acquire.bindString(16, str8);
        }
        if (str9 == null) {
            acquire.bindNull(17);
        } else {
            acquire.bindString(17, str9);
        }
        if (str10 == null) {
            acquire.bindNull(18);
        } else {
            acquire.bindString(18, str10);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            ug3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int s(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        vg3 vg3 = this.h;
        SupportSQLiteStatement acquire = vg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        acquire.bindLong(4, (long) i);
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            vg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x0340 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r41v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r41v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList t(String str) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i2;
        String str13;
        int i3;
        String str14;
        int i4;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        int i5;
        String str20;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=?", 1);
        if (str == 0) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                    } catch (Throwable th3) {
                        th2 = th3;
                        query.close();
                        roomSQLiteQuery.release();
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    roomSQLiteQuery = acquire;
                }
                try {
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                    int i6 = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(query.getCount());
                    while (query.moveToNext()) {
                        CloudIOFile cloudIOFile = new CloudIOFile();
                        if (query.isNull(columnIndexOrThrow)) {
                            i = columnIndexOrThrow;
                            str2 = null;
                        } else {
                            i = columnIndexOrThrow;
                            str2 = query.getString(columnIndexOrThrow);
                        }
                        cloudIOFile.setRecordId(str2);
                        if (query.isNull(columnIndexOrThrow2)) {
                            str3 = null;
                        } else {
                            str3 = query.getString(columnIndexOrThrow2);
                        }
                        cloudIOFile.setModule(str3);
                        if (query.isNull(columnIndexOrThrow3)) {
                            str4 = null;
                        } else {
                            str4 = query.getString(columnIndexOrThrow3);
                        }
                        cloudIOFile.setZone(str4);
                        cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                        if (query.isNull(columnIndexOrThrow5)) {
                            str5 = null;
                        } else {
                            str5 = query.getString(columnIndexOrThrow5);
                        }
                        cloudIOFile.setFileUri(str5);
                        if (query.isNull(columnIndexOrThrow6)) {
                            str6 = null;
                        } else {
                            str6 = query.getString(columnIndexOrThrow6);
                        }
                        cloudIOFile.setMd5(str6);
                        if (query.isNull(columnIndexOrThrow7)) {
                            str7 = null;
                        } else {
                            str7 = query.getString(columnIndexOrThrow7);
                        }
                        cloudIOFile.setCloudId(str7);
                        if (query.isNull(columnIndexOrThrow8)) {
                            str8 = null;
                        } else {
                            str8 = query.getString(columnIndexOrThrow8);
                        }
                        cloudIOFile.setFilePath(str8);
                        if (query.isNull(columnIndexOrThrow9)) {
                            str9 = null;
                        } else {
                            str9 = query.getString(columnIndexOrThrow9);
                        }
                        cloudIOFile.setShareInfo(str9);
                        if (query.isNull(columnIndexOrThrow10)) {
                            str10 = null;
                        } else {
                            str10 = query.getString(columnIndexOrThrow10);
                        }
                        cloudIOFile.setCacheUri(str10);
                        if (query.isNull(columnIndexOrThrow11)) {
                            str11 = null;
                        } else {
                            str11 = query.getString(columnIndexOrThrow11);
                        }
                        cloudIOFile.setCloudThumbInfo(str11);
                        cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                        if (query.isNull(columnIndexOrThrow13)) {
                            str12 = null;
                        } else {
                            str12 = query.getString(columnIndexOrThrow13);
                        }
                        cloudIOFile.setExtra(str12);
                        if (query.isNull(i6)) {
                            i2 = columnIndexOrThrow13;
                            str13 = null;
                        } else {
                            i2 = columnIndexOrThrow13;
                            str13 = query.getString(i6);
                        }
                        cloudIOFile.setServerExtra(str13);
                        if (query.isNull(columnIndexOrThrow15)) {
                            i3 = columnIndexOrThrow15;
                            str14 = null;
                        } else {
                            i3 = columnIndexOrThrow15;
                            str14 = query.getString(columnIndexOrThrow15);
                        }
                        cloudIOFile.setCheckPayload(str14);
                        cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                        cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                        cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                        cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                        if (query.isNull(columnIndexOrThrow20)) {
                            i4 = columnIndexOrThrow16;
                            str15 = null;
                        } else {
                            String string = query.getString(columnIndexOrThrow20);
                            i4 = columnIndexOrThrow16;
                            str15 = string;
                        }
                        cloudIOFile.setSliceRuleId(str15);
                        if (query.isNull(columnIndexOrThrow21)) {
                            columnIndexOrThrow21 = columnIndexOrThrow21;
                            str16 = null;
                        } else {
                            String string2 = query.getString(columnIndexOrThrow21);
                            columnIndexOrThrow21 = columnIndexOrThrow21;
                            str16 = string2;
                        }
                        cloudIOFile.setSpaceId(str16);
                        if (query.isNull(columnIndexOrThrow22)) {
                            columnIndexOrThrow22 = columnIndexOrThrow22;
                            str17 = null;
                        } else {
                            String string3 = query.getString(columnIndexOrThrow22);
                            columnIndexOrThrow22 = columnIndexOrThrow22;
                            str17 = string3;
                        }
                        cloudIOFile.setIoUrl(str17);
                        if (query.isNull(columnIndexOrThrow23)) {
                            columnIndexOrThrow23 = columnIndexOrThrow23;
                            str18 = null;
                        } else {
                            String string4 = query.getString(columnIndexOrThrow23);
                            columnIndexOrThrow23 = columnIndexOrThrow23;
                            str18 = string4;
                        }
                        cloudIOFile.setCompleteUrl(str18);
                        cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                        columnIndexOrThrow24 = columnIndexOrThrow24;
                        cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                        if (query.isNull(columnIndexOrThrow26)) {
                            columnIndexOrThrow26 = columnIndexOrThrow26;
                            str19 = null;
                        } else {
                            String string5 = query.getString(columnIndexOrThrow26);
                            columnIndexOrThrow26 = columnIndexOrThrow26;
                            str19 = string5;
                        }
                        cloudIOFile.setErrorMsg(str19);
                        cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                        cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                        if (query.isNull(columnIndexOrThrow29)) {
                            i5 = columnIndexOrThrow27;
                            str20 = null;
                        } else {
                            String string6 = query.getString(columnIndexOrThrow29);
                            i5 = columnIndexOrThrow27;
                            str20 = string6;
                        }
                        cloudIOFile.setServerMd5(str20);
                        columnIndexOrThrow28 = columnIndexOrThrow28;
                        cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                        columnIndexOrThrow30 = columnIndexOrThrow30;
                        cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                        arrayList.add(cloudIOFile);
                        columnIndexOrThrow31 = columnIndexOrThrow31;
                        columnIndexOrThrow13 = i2;
                        columnIndexOrThrow = i;
                        columnIndexOrThrow29 = columnIndexOrThrow29;
                        columnIndexOrThrow2 = columnIndexOrThrow2;
                        columnIndexOrThrow16 = i4;
                        columnIndexOrThrow20 = columnIndexOrThrow20;
                        columnIndexOrThrow4 = columnIndexOrThrow4;
                        columnIndexOrThrow18 = columnIndexOrThrow18;
                        columnIndexOrThrow25 = columnIndexOrThrow25;
                        columnIndexOrThrow27 = i5;
                        columnIndexOrThrow19 = columnIndexOrThrow19;
                        columnIndexOrThrow3 = columnIndexOrThrow3;
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        i6 = i6;
                        columnIndexOrThrow15 = i3;
                    }
                    roomDatabase.setTransactionSuccessful();
                    query.close();
                    roomSQLiteQuery.release();
                    roomDatabase.endTransaction();
                    return arrayList;
                } catch (Throwable th5) {
                    th2 = th5;
                    query.close();
                    roomSQLiteQuery.release();
                    throw th2;
                }
            } catch (Throwable th6) {
                th = th6;
                str.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            str = roomDatabase;
            str.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int u(long j, String str, String str2, int i, String str3, String str4, String str5) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        wg3 wg3 = this.i;
        SupportSQLiteStatement acquire = wg3.acquire();
        acquire.bindLong(1, j);
        if (str == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str);
        }
        if (str2 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str2);
        }
        acquire.bindLong(4, (long) i);
        if (str3 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str3);
        }
        if (str4 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str4);
        }
        if (str5 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str5);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            wg3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int v(int i, int i2, int i3, String str, long j, int i4, String str2, String str3, int i5, String str4, String str5, int i6, String str6, String str7, String str8, String str9, String str10) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        tg3 tg3 = this.f;
        SupportSQLiteStatement acquire = tg3.acquire();
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        acquire.bindLong(3, (long) i3);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        acquire.bindLong(5, j);
        acquire.bindLong(6, (long) i4);
        if (str2 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str2);
        }
        if (str3 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str3);
        }
        acquire.bindLong(9, (long) i5);
        if (str4 == null) {
            acquire.bindNull(10);
        } else {
            acquire.bindString(10, str4);
        }
        if (str5 == null) {
            acquire.bindNull(11);
        } else {
            acquire.bindString(11, str5);
        }
        acquire.bindLong(12, (long) i6);
        if (str6 == null) {
            acquire.bindNull(13);
        } else {
            acquire.bindString(13, str6);
        }
        if (str7 == null) {
            acquire.bindNull(14);
        } else {
            acquire.bindString(14, str7);
        }
        if (str8 == null) {
            acquire.bindNull(15);
        } else {
            acquire.bindString(15, str8);
        }
        if (str9 == null) {
            acquire.bindNull(16);
        } else {
            acquire.bindString(16, str9);
        }
        if (str10 == null) {
            acquire.bindNull(17);
        } else {
            acquire.bindString(17, str10);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            tg3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:0x0335 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0, types: [long] */
    /* JADX WARN: Type inference failed for: r37v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r37v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList w(long j) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        int i2;
        String str12;
        String str13;
        int i3;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i4;
        String str19;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudIOFile WHERE update_time < ?", 1);
        acquire.bindLong(1, j);
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i5 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i = columnIndexOrThrow;
                                    str = null;
                                } else {
                                    i = columnIndexOrThrow;
                                    str = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str2 = null;
                                } else {
                                    str2 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str2);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str3 = null;
                                } else {
                                    str3 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str3);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str4 = null;
                                } else {
                                    str4 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str4);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str5 = null;
                                } else {
                                    str5 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str5);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str6 = null;
                                } else {
                                    str6 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str6);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str7 = null;
                                } else {
                                    str7 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str7);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str8 = null;
                                } else {
                                    str8 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str8);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str9);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str10);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str11);
                                if (query.isNull(i5)) {
                                    i2 = i5;
                                    str12 = null;
                                } else {
                                    i2 = i5;
                                    str12 = query.getString(i5);
                                }
                                cloudIOFile.setServerExtra(str12);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str13 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str13 = string;
                                }
                                cloudIOFile.setCheckPayload(str13);
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i3 = columnIndexOrThrow16;
                                    str14 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow20);
                                    i3 = columnIndexOrThrow16;
                                    str14 = string2;
                                }
                                cloudIOFile.setSliceRuleId(str14);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str15 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str15 = string3;
                                }
                                cloudIOFile.setSpaceId(str15);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str16 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow22);
                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                    str16 = string4;
                                }
                                cloudIOFile.setIoUrl(str16);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str17 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str17 = string5;
                                }
                                cloudIOFile.setCompleteUrl(str17);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str18 = null;
                                } else {
                                    String string6 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str18 = string6;
                                }
                                cloudIOFile.setErrorMsg(str18);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i4 = columnIndexOrThrow27;
                                    str19 = null;
                                } else {
                                    String string7 = query.getString(columnIndexOrThrow29);
                                    i4 = columnIndexOrThrow27;
                                    str19 = string7;
                                }
                                cloudIOFile.setServerMd5(str19);
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow13 = columnIndexOrThrow13;
                                columnIndexOrThrow16 = i3;
                                columnIndexOrThrow = i;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow27 = i4;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                i5 = i2;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                j.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            j = roomDatabase;
            j.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int x(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        ig3 ig3 = this.o;
        SupportSQLiteStatement acquire = ig3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        acquire.bindLong(4, (long) i);
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        if (str8 == null) {
            acquire.bindNull(9);
        } else {
            acquire.bindString(9, str8);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            ig3.release(acquire);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:126:0x0389 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0, types: [int] */
    /* JADX WARN: Type inference failed for: r32v1, types: [androidx.room.RoomDatabase] */
    /* JADX WARN: Type inference failed for: r32v2 */
    @Override // com.oplus.aiunit.vision.dg3
    public final ArrayList y(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Throwable th;
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th2;
        int i2;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        int i3;
        String str19;
        String str20;
        int i4;
        String str21;
        String str22;
        int i5;
        String str23;
        String str24;
        String str25;
        int i6;
        String str26;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudIOFile where module=? and zone=? and type=? and file_path=? and md5=? and cloud_id=? and thumb_info=? and share_info=?", 8);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        acquire.bindLong(3, (long) i);
        if (str3 == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str3);
        }
        if (str4 == null) {
            acquire.bindNull(5);
        } else {
            acquire.bindString(5, str4);
        }
        if (str5 == null) {
            acquire.bindNull(6);
        } else {
            acquire.bindString(6, str5);
        }
        if (str6 == null) {
            acquire.bindNull(7);
        } else {
            acquire.bindString(7, str6);
        }
        if (str7 == null) {
            acquire.bindNull(8);
        } else {
            acquire.bindString(8, str7);
        }
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            try {
                Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "record_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "module");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zone");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "type");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_uri");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "md5");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "cloud_id");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "share_info");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "cache_uri");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumb_info");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, IMediaFormat.KEY_PRIORITY);
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "extra");
                    roomSQLiteQuery = acquire;
                    try {
                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "server_extra");
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "check_payload");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "limit_type");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "_id");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "status");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "slice_rule_id");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "space_id");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "io_url");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, "complete_url");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "sub_error_code");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "ignore_space_logic");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "server_md5");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "sub_download_type");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "download_support_range");
                            int i7 = columnIndexOrThrow14;
                            ArrayList arrayList = new ArrayList(query.getCount());
                            while (query.moveToNext()) {
                                CloudIOFile cloudIOFile = new CloudIOFile();
                                if (query.isNull(columnIndexOrThrow)) {
                                    i2 = columnIndexOrThrow;
                                    str8 = null;
                                } else {
                                    i2 = columnIndexOrThrow;
                                    str8 = query.getString(columnIndexOrThrow);
                                }
                                cloudIOFile.setRecordId(str8);
                                if (query.isNull(columnIndexOrThrow2)) {
                                    str9 = null;
                                } else {
                                    str9 = query.getString(columnIndexOrThrow2);
                                }
                                cloudIOFile.setModule(str9);
                                if (query.isNull(columnIndexOrThrow3)) {
                                    str10 = null;
                                } else {
                                    str10 = query.getString(columnIndexOrThrow3);
                                }
                                cloudIOFile.setZone(str10);
                                cloudIOFile.setType(query.getInt(columnIndexOrThrow4));
                                if (query.isNull(columnIndexOrThrow5)) {
                                    str11 = null;
                                } else {
                                    str11 = query.getString(columnIndexOrThrow5);
                                }
                                cloudIOFile.setFileUri(str11);
                                if (query.isNull(columnIndexOrThrow6)) {
                                    str12 = null;
                                } else {
                                    str12 = query.getString(columnIndexOrThrow6);
                                }
                                cloudIOFile.setMd5(str12);
                                if (query.isNull(columnIndexOrThrow7)) {
                                    str13 = null;
                                } else {
                                    str13 = query.getString(columnIndexOrThrow7);
                                }
                                cloudIOFile.setCloudId(str13);
                                if (query.isNull(columnIndexOrThrow8)) {
                                    str14 = null;
                                } else {
                                    str14 = query.getString(columnIndexOrThrow8);
                                }
                                cloudIOFile.setFilePath(str14);
                                if (query.isNull(columnIndexOrThrow9)) {
                                    str15 = null;
                                } else {
                                    str15 = query.getString(columnIndexOrThrow9);
                                }
                                cloudIOFile.setShareInfo(str15);
                                if (query.isNull(columnIndexOrThrow10)) {
                                    str16 = null;
                                } else {
                                    str16 = query.getString(columnIndexOrThrow10);
                                }
                                cloudIOFile.setCacheUri(str16);
                                if (query.isNull(columnIndexOrThrow11)) {
                                    str17 = null;
                                } else {
                                    str17 = query.getString(columnIndexOrThrow11);
                                }
                                cloudIOFile.setCloudThumbInfo(str17);
                                cloudIOFile.setPriority(query.getInt(columnIndexOrThrow12));
                                if (query.isNull(columnIndexOrThrow13)) {
                                    str18 = null;
                                } else {
                                    str18 = query.getString(columnIndexOrThrow13);
                                }
                                cloudIOFile.setExtra(str18);
                                if (query.isNull(i7)) {
                                    i3 = columnIndexOrThrow13;
                                    str19 = null;
                                } else {
                                    i3 = columnIndexOrThrow13;
                                    str19 = query.getString(i7);
                                }
                                cloudIOFile.setServerExtra(str19);
                                if (query.isNull(columnIndexOrThrow15)) {
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str20 = null;
                                } else {
                                    String string = query.getString(columnIndexOrThrow15);
                                    columnIndexOrThrow15 = columnIndexOrThrow15;
                                    str20 = string;
                                }
                                cloudIOFile.setCheckPayload(str20);
                                i7 = i7;
                                cloudIOFile.setLimitType(query.getInt(columnIndexOrThrow16));
                                cloudIOFile.setId(query.getLong(columnIndexOrThrow17));
                                cloudIOFile.setFileSize(query.getLong(columnIndexOrThrow18));
                                cloudIOFile.setStatus(query.getInt(columnIndexOrThrow19));
                                if (query.isNull(columnIndexOrThrow20)) {
                                    i4 = columnIndexOrThrow16;
                                    str21 = null;
                                } else {
                                    i4 = columnIndexOrThrow16;
                                    str21 = query.getString(columnIndexOrThrow20);
                                }
                                cloudIOFile.setSliceRuleId(str21);
                                if (query.isNull(columnIndexOrThrow21)) {
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str22 = null;
                                } else {
                                    String string2 = query.getString(columnIndexOrThrow21);
                                    columnIndexOrThrow21 = columnIndexOrThrow21;
                                    str22 = string2;
                                }
                                cloudIOFile.setSpaceId(str22);
                                if (query.isNull(columnIndexOrThrow22)) {
                                    i5 = columnIndexOrThrow22;
                                    str23 = null;
                                } else {
                                    i5 = columnIndexOrThrow22;
                                    str23 = query.getString(columnIndexOrThrow22);
                                }
                                cloudIOFile.setIoUrl(str23);
                                if (query.isNull(columnIndexOrThrow23)) {
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str24 = null;
                                } else {
                                    String string3 = query.getString(columnIndexOrThrow23);
                                    columnIndexOrThrow23 = columnIndexOrThrow23;
                                    str24 = string3;
                                }
                                cloudIOFile.setCompleteUrl(str24);
                                cloudIOFile.setErrorCode(query.getInt(columnIndexOrThrow24));
                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                cloudIOFile.setSubErrorCode(query.getInt(columnIndexOrThrow25));
                                if (query.isNull(columnIndexOrThrow26)) {
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str25 = null;
                                } else {
                                    String string4 = query.getString(columnIndexOrThrow26);
                                    columnIndexOrThrow26 = columnIndexOrThrow26;
                                    str25 = string4;
                                }
                                cloudIOFile.setErrorMsg(str25);
                                cloudIOFile.setUpdateTime(query.getLong(columnIndexOrThrow27));
                                cloudIOFile.setIgnoreSpaceLogic(query.getInt(columnIndexOrThrow28));
                                if (query.isNull(columnIndexOrThrow29)) {
                                    i6 = columnIndexOrThrow27;
                                    str26 = null;
                                } else {
                                    String string5 = query.getString(columnIndexOrThrow29);
                                    i6 = columnIndexOrThrow27;
                                    str26 = string5;
                                }
                                cloudIOFile.setServerMd5(str26);
                                columnIndexOrThrow28 = columnIndexOrThrow28;
                                cloudIOFile.setSubDownloadType(query.getInt(columnIndexOrThrow30));
                                columnIndexOrThrow30 = columnIndexOrThrow30;
                                cloudIOFile.setIsSupportRange(query.getInt(columnIndexOrThrow31));
                                arrayList.add(cloudIOFile);
                                columnIndexOrThrow31 = columnIndexOrThrow31;
                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                columnIndexOrThrow13 = i3;
                                columnIndexOrThrow = i2;
                                columnIndexOrThrow4 = columnIndexOrThrow4;
                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                columnIndexOrThrow25 = columnIndexOrThrow25;
                                columnIndexOrThrow27 = i6;
                                columnIndexOrThrow29 = columnIndexOrThrow29;
                                columnIndexOrThrow2 = columnIndexOrThrow2;
                                columnIndexOrThrow16 = i4;
                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                columnIndexOrThrow3 = columnIndexOrThrow3;
                                columnIndexOrThrow17 = columnIndexOrThrow17;
                                columnIndexOrThrow22 = i5;
                            }
                            roomDatabase.setTransactionSuccessful();
                            query.close();
                            roomSQLiteQuery.release();
                            roomDatabase.endTransaction();
                            return arrayList;
                        } catch (Throwable th3) {
                            th2 = th3;
                            query.close();
                            roomSQLiteQuery.release();
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    roomSQLiteQuery = acquire;
                }
            } catch (Throwable th6) {
                th = th6;
                i.endTransaction();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            i = roomDatabase;
            i.endTransaction();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.dg3
    public final int z(String str) {
        RoomDatabase roomDatabase = this.f12545a;
        roomDatabase.assertNotSuspendingTransaction();
        mg3 mg3 = this.s;
        SupportSQLiteStatement acquire = mg3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            mg3.release(acquire);
        }
    }
}
