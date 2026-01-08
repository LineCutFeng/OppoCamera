package com.oplus.aiunit.vision;

import androidx.room.EntityInsertionAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.shield.authcode.dao.AuthenticationDb;

/* compiled from: AuthenticationDao_Impl.java */
/* loaded from: classes6.dex */
public final class ae1 extends EntityInsertionAdapter<ee1> {
    public ae1(AuthenticationDb authenticationDb) {
        super(authenticationDb);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityInsertionAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, ee1 ee1) {
        ee1 ee12 = ee1;
        supportSQLiteStatement.bindLong(1, (long) ee12.f3645a);
        String str = ee12.b;
        if (str == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, str);
        }
        supportSQLiteStatement.bindLong(3, ee12.c ? 1 : 0);
        supportSQLiteStatement.bindLong(4, (long) ee12.d);
        String str2 = ee12.e;
        if (str2 == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, str2);
        }
        String str3 = ee12.f;
        if (str3 == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, str3);
        }
        supportSQLiteStatement.bindLong(7, ee12.g);
        byte[] bArr = ee12.h;
        if (bArr == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindBlob(8, bArr);
        }
        supportSQLiteStatement.bindLong(9, ee12.i);
        supportSQLiteStatement.bindLong(10, ee12.j);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "INSERT OR REPLACE INTO `a_e` (`id`,`auth_code`,`is_enable`,`uid`,`packageName`,`capability_name`,`expiration`,`permission`,`last_update_time`,`cache_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
    }
}
