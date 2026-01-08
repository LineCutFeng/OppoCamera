package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;

/* compiled from: AndesPrivateDao_Impl.java */
/* loaded from: classes7.dex */
public final class qu0 extends EntityDeletionOrUpdateAdapter<j4i> {
    public qu0(AndesRoomDatabase andesRoomDatabase) {
        super(andesRoomDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, j4i j4i) {
        j4i j4i2 = j4i;
        Integer num = j4i2.f5747a;
        if (num == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindLong(1, (long) num.intValue());
        }
        String str = j4i2.b;
        if (str == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, str);
        }
        String str2 = j4i2.c;
        if (str2 == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, str2);
        }
        String str3 = j4i2.d;
        if (str3 == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, str3);
        }
        Integer num2 = j4i2.f5747a;
        if (num2 == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindLong(5, (long) num2.intValue());
        }
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `andes_private_entry` SET `_id` = ?,`type` = ?,`value` = ?,`literal` = ? WHERE `_id` = ?";
    }
}
