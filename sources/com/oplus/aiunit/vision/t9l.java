package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;

/* compiled from: StickerCategoryDao_Impl.java */
/* loaded from: classes10.dex */
public final class t9l extends EntityDeletionOrUpdateAdapter<o9l> {
    public t9l(StickerDatabase stickerDatabase) {
        super(stickerDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, o9l o9l) {
        o9l o9l2 = o9l;
        supportSQLiteStatement.bindLong(1, (long) o9l2.f7951a);
        String str = o9l2.b;
        if (str == null) {
            supportSQLiteStatement.bindNull(2);
        } else {
            supportSQLiteStatement.bindString(2, str);
        }
        String str2 = o9l2.c;
        if (str2 == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, str2);
        }
        supportSQLiteStatement.bindLong(4, (long) o9l2.d);
        String str3 = o9l2.e;
        if (str3 == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, str3);
        }
        String str4 = o9l2.f;
        if (str4 == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, str4);
        }
        String str5 = o9l2.g;
        if (str5 == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, str5);
        }
        String str6 = o9l2.h;
        if (str6 == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, str6);
        }
        String str7 = o9l2.i;
        if (str7 == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, str7);
        }
        String str8 = o9l2.j;
        if (str8 == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, str8);
        }
        supportSQLiteStatement.bindLong(11, (long) o9l2.k);
        supportSQLiteStatement.bindLong(12, (long) o9l2.l);
        Long l = o9l2.m;
        if (l == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindLong(13, l.longValue());
        }
        supportSQLiteStatement.bindLong(14, (long) o9l2.f7951a);
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `sticker_category` SET `id` = ?,`category_id` = ?,`name` = ?,`position` = ?,`file_url` = ?,`file_md5` = ?,`file_path` = ?,`file_highlight_url` = ?,`file_highlight_md5` = ?,`file_highlight_path` = ?,`is_valid` = ?,`is_new` = ?,`request_time` = ? WHERE `id` = ?";
    }
}
