package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudTransferRecordEntityDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class tv3 extends EntityInsertionAdapter<rv3> {
    public tv3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, rv3 rv3) {
        rv3 rv32 = rv3;
        String str = rv32.f9643a;
        if (str == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, str);
        }
        supportSQLiteStatement.bindLong(2, (long) rv32.b);
        supportSQLiteStatement.bindLong(3, rv32.c);
        supportSQLiteStatement.bindLong(4, rv32.d);
        supportSQLiteStatement.bindLong(5, (long) rv32.e);
        supportSQLiteStatement.bindLong(6, (long) rv32.f);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `CloudTransferRecordEntity` (`_key`,`transfer_type`,`file_size`,`data`,`success_count`,`fail_count`) VALUES (?,?,?,?,?,?)";
    }
}
