package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;

/* compiled from: CloudSliceRuleDao_Impl.java */
/* loaded from: classes6.dex */
public final class er3 implements br3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f3811a;
    public final cr3 b;

    public er3(CloudPublicBase cloudPublicBase) {
        this.f3811a = cloudPublicBase;
        this.b = new cr3(cloudPublicBase);
        new dr3(cloudPublicBase);
    }

    @Override // com.oplus.aiunit.vision.br3
    public final long a(CloudSliceRule cloudSliceRule) {
        RoomDatabase roomDatabase = this.f3811a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(cloudSliceRule);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.br3
    public final CloudSliceRule b() {
        String str;
        boolean z = false;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudSliceRule  ORDER BY ROWID DESC LIMIT 1", 0);
        RoomDatabase roomDatabase = this.f3811a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        CloudSliceRule cloudSliceRule = null;
        String str2 = null;
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rule_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "small_file_threshold");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "enable_encryption");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "large_file_rules");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time");
            if (query.moveToFirst()) {
                CloudSliceRule cloudSliceRule2 = new CloudSliceRule();
                if (query.isNull(columnIndexOrThrow)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow);
                }
                cloudSliceRule2.setRuleId(str);
                cloudSliceRule2.setSmallFileThreshold(query.getLong(columnIndexOrThrow2));
                if (query.getInt(columnIndexOrThrow3) != 0) {
                    z = true;
                }
                cloudSliceRule2.setEnableEncryption(z);
                if (!query.isNull(columnIndexOrThrow4)) {
                    str2 = query.getString(columnIndexOrThrow4);
                }
                cloudSliceRule2.setLargeFileRulesJson(str2);
                cloudSliceRule2.setTime(query.getLong(columnIndexOrThrow5));
                cloudSliceRule = cloudSliceRule2;
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return cloudSliceRule;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.br3
    public final CloudSliceRule c(String str) {
        String str2;
        boolean z = true;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudSliceRule WHERE rule_id = (?)", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f3811a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        CloudSliceRule cloudSliceRule = null;
        String str3 = null;
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "rule_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "small_file_threshold");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "enable_encryption");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "large_file_rules");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "time");
            if (query.moveToFirst()) {
                CloudSliceRule cloudSliceRule2 = new CloudSliceRule();
                if (query.isNull(columnIndexOrThrow)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow);
                }
                cloudSliceRule2.setRuleId(str2);
                cloudSliceRule2.setSmallFileThreshold(query.getLong(columnIndexOrThrow2));
                if (query.getInt(columnIndexOrThrow3) == 0) {
                    z = false;
                }
                cloudSliceRule2.setEnableEncryption(z);
                if (!query.isNull(columnIndexOrThrow4)) {
                    str3 = query.getString(columnIndexOrThrow4);
                }
                cloudSliceRule2.setLargeFileRulesJson(str3);
                cloudSliceRule2.setTime(query.getLong(columnIndexOrThrow5));
                cloudSliceRule = cloudSliceRule2;
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return cloudSliceRule;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
