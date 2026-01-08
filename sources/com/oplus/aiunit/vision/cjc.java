package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;
import com.oplus.andes.photos.kit.search.db.converter.StringListTypeConverter;
import java.util.List;

/* compiled from: MediaDataDao_Impl.java */
/* loaded from: classes7.dex */
public final class cjc extends EntityDeletionOrUpdateAdapter<gjc> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fjc f2814a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cjc(fjc fjc, AndesRoomDatabase andesRoomDatabase) {
        super(andesRoomDatabase);
        this.f2814a = fjc;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, gjc gjc) {
        gjc gjc2 = gjc;
        Integer num = gjc2.f4606a;
        if (num == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindLong(1, (long) num.intValue());
        }
        supportSQLiteStatement.bindLong(2, (long) gjc2.b);
        supportSQLiteStatement.bindLong(3, (long) gjc2.c);
        supportSQLiteStatement.bindLong(4, (long) gjc2.d);
        String str = gjc2.e;
        if (str == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, str);
        }
        String str2 = gjc2.f;
        if (str2 == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, str2);
        }
        String str3 = gjc2.g;
        if (str3 == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, str3);
        }
        String str4 = gjc2.h;
        if (str4 == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, str4);
        }
        String str5 = gjc2.i;
        if (str5 == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, str5);
        }
        String str6 = gjc2.j;
        if (str6 == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, str6);
        }
        Long l = gjc2.k;
        if (l == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindLong(11, l.longValue());
        }
        fjc fjc = this.f2814a;
        StringListTypeConverter stringListTypeConverter = fjc.c;
        List<String> list = gjc2.l;
        stringListTypeConverter.getClass();
        String a2 = StringListTypeConverter.a(list);
        if (a2 == null) {
            supportSQLiteStatement.bindNull(12);
        } else {
            supportSQLiteStatement.bindString(12, a2);
        }
        String str7 = gjc2.m;
        if (str7 == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindString(13, str7);
        }
        String str8 = gjc2.n;
        if (str8 == null) {
            supportSQLiteStatement.bindNull(14);
        } else {
            supportSQLiteStatement.bindString(14, str8);
        }
        List<String> list2 = gjc2.o;
        fjc.c.getClass();
        String a3 = StringListTypeConverter.a(list2);
        if (a3 == null) {
            supportSQLiteStatement.bindNull(15);
        } else {
            supportSQLiteStatement.bindString(15, a3);
        }
        String a4 = StringListTypeConverter.a(gjc2.p);
        if (a4 == null) {
            supportSQLiteStatement.bindNull(16);
        } else {
            supportSQLiteStatement.bindString(16, a4);
        }
        Long l2 = gjc2.q;
        if (l2 == null) {
            supportSQLiteStatement.bindNull(17);
        } else {
            supportSQLiteStatement.bindLong(17, l2.longValue());
        }
        String str9 = gjc2.r;
        if (str9 == null) {
            supportSQLiteStatement.bindNull(18);
        } else {
            supportSQLiteStatement.bindString(18, str9);
        }
        String str10 = gjc2.s;
        if (str10 == null) {
            supportSQLiteStatement.bindNull(19);
        } else {
            supportSQLiteStatement.bindString(19, str10);
        }
        String str11 = gjc2.t;
        if (str11 == null) {
            supportSQLiteStatement.bindNull(20);
        } else {
            supportSQLiteStatement.bindString(20, str11);
        }
        String str12 = gjc2.u;
        if (str12 == null) {
            supportSQLiteStatement.bindNull(21);
        } else {
            supportSQLiteStatement.bindString(21, str12);
        }
        String str13 = gjc2.v;
        if (str13 == null) {
            supportSQLiteStatement.bindNull(22);
        } else {
            supportSQLiteStatement.bindString(22, str13);
        }
        String str14 = gjc2.w;
        if (str14 == null) {
            supportSQLiteStatement.bindNull(23);
        } else {
            supportSQLiteStatement.bindString(23, str14);
        }
        String a5 = StringListTypeConverter.a(gjc2.x);
        if (a5 == null) {
            supportSQLiteStatement.bindNull(24);
        } else {
            supportSQLiteStatement.bindString(24, a5);
        }
        String a6 = StringListTypeConverter.a(gjc2.y);
        if (a6 == null) {
            supportSQLiteStatement.bindNull(25);
        } else {
            supportSQLiteStatement.bindString(25, a6);
        }
        String a7 = StringListTypeConverter.a(gjc2.z);
        if (a7 == null) {
            supportSQLiteStatement.bindNull(26);
        } else {
            supportSQLiteStatement.bindString(26, a7);
        }
        String a8 = StringListTypeConverter.a(gjc2.A);
        if (a8 == null) {
            supportSQLiteStatement.bindNull(27);
        } else {
            supportSQLiteStatement.bindString(27, a8);
        }
        String a9 = StringListTypeConverter.a(gjc2.B);
        if (a9 == null) {
            supportSQLiteStatement.bindNull(28);
        } else {
            supportSQLiteStatement.bindString(28, a9);
        }
        supportSQLiteStatement.bindLong(29, (long) gjc2.C);
        supportSQLiteStatement.bindLong(30, (long) gjc2.D);
        supportSQLiteStatement.bindLong(31, (long) gjc2.E);
        supportSQLiteStatement.bindLong(32, (long) gjc2.F);
        supportSQLiteStatement.bindLong(33, (long) gjc2.G);
        String str15 = gjc2.H;
        if (str15 == null) {
            supportSQLiteStatement.bindNull(34);
        } else {
            supportSQLiteStatement.bindString(34, str15);
        }
        String str16 = gjc2.I;
        if (str16 == null) {
            supportSQLiteStatement.bindNull(35);
        } else {
            supportSQLiteStatement.bindString(35, str16);
        }
        supportSQLiteStatement.bindLong(36, (long) gjc2.J);
        supportSQLiteStatement.bindLong(37, (long) gjc2.K);
        Integer num2 = gjc2.f4606a;
        if (num2 == null) {
            supportSQLiteStatement.bindNull(38);
        } else {
            supportSQLiteStatement.bindLong(38, (long) num2.intValue());
        }
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `andes_index_status` SET `_id` = ?,`gallery_id` = ?,`media_id` = ?,`media_type` = ?,`mime_type` = ?,`_data` = ?,`_display_name` = ?,`year` = ?,`month` = ?,`day` = ?,`date_taken` = ?,`festival` = ?,`bucket_id` = ?,`bucket_display_name` = ?,`person_id` = ?,`person` = ?,`gps_key` = ?,`country` = ?,`province` = ?,`city` = ?,`district` = ?,`street` = ?,`address` = ?,`ocr` = ?,`memories_name` = ?,`memory_id` = ?,`label_id` = ?,`label` = ?,`cshot_id` = ?,`is_trashed` = ?,`invalid` = ?,`is_favorite` = ?,`card_case_type` = ?,`_md5` = ?,`_original_data` = ?,`sync_status` = ?,`checksum` = ? WHERE `_id` = ?";
    }
}
