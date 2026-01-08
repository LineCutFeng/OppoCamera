package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;
import com.oplus.andes.photos.kit.search.db.converter.StringListTypeConverter;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaDataDao_Impl.java */
/* loaded from: classes7.dex */
public final class fjc implements ajc {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f4165a;
    public final bjc b;
    public final StringListTypeConverter c = new StringListTypeConverter();
    public final cjc d;
    public final ejc e;

    public fjc(AndesRoomDatabase andesRoomDatabase) {
        this.f4165a = andesRoomDatabase;
        this.b = new bjc(this, andesRoomDatabase);
        this.d = new cjc(this, andesRoomDatabase);
        new djc(andesRoomDatabase);
        this.e = new ejc(andesRoomDatabase);
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final void a(List<gjc> list) {
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.d.handleMultiple(list);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final void b(List<Integer> list) {
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM andes_index_status WHERE gallery_id IN (");
        StringUtil.appendPlaceholders(newStringBuilder, list.size());
        newStringBuilder.append(")");
        SupportSQLiteStatement compileStatement = roomDatabase.compileStatement(newStringBuilder.toString());
        int i = 1;
        for (Integer num : list) {
            if (num == null) {
                compileStatement.bindNull(i);
            } else {
                compileStatement.bindLong(i, (long) num.intValue());
            }
            i++;
        }
        roomDatabase.beginTransaction();
        try {
            compileStatement.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final ArrayList c(ArrayList arrayList) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        Integer num;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Long l2;
        int i;
        String str12;
        int i2;
        String str13;
        int i3;
        String str14;
        int i4;
        String str15;
        int i5;
        String str16;
        int i6;
        String str17;
        int i7;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int i8;
        String str24;
        int i9;
        StringListTypeConverter stringListTypeConverter = this.c;
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT * FROM andes_index_status WHERE gallery_id in (");
        int size = arrayList.size();
        StringUtil.appendPlaceholders(newStringBuilder, size);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size + 0);
        Iterator it = arrayList.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            Integer num2 = (Integer) it.next();
            if (num2 == null) {
                acquire.bindNull(i10);
            } else {
                acquire.bindLong(i10, (long) num2.intValue());
            }
            i10++;
        }
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "gallery_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "media_type");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "mime_type");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "_data");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "year");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "month");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "day");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "date_taken");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "festival");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "bucket_id");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME);
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "person_id");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "person");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "gps_key");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "country");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, NearFieldEvent.BUNDLE_KEY_PROVINCE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, NearFieldEvent.BUNDLE_KEY_CITY);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "district");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "street");
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_ADDRESS);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "ocr");
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "memories_name");
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_MEMORIES_ID);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "label_id");
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "label");
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "cshot_id");
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "is_trashed");
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "invalid");
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "is_favorite");
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "card_case_type");
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "_md5");
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "_original_data");
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "sync_status");
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "checksum");
                int i11 = columnIndexOrThrow13;
                ArrayList arrayList2 = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    if (query.isNull(columnIndexOrThrow)) {
                        num = null;
                    } else {
                        num = Integer.valueOf(query.getInt(columnIndexOrThrow));
                    }
                    int i12 = query.getInt(columnIndexOrThrow2);
                    int i13 = query.getInt(columnIndexOrThrow3);
                    int i14 = query.getInt(columnIndexOrThrow4);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow5);
                    }
                    if (query.isNull(columnIndexOrThrow6)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow6);
                    }
                    if (query.isNull(columnIndexOrThrow7)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow7);
                    }
                    if (query.isNull(columnIndexOrThrow8)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow8);
                    }
                    if (query.isNull(columnIndexOrThrow9)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow9);
                    }
                    if (query.isNull(columnIndexOrThrow10)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow10);
                    }
                    if (query.isNull(columnIndexOrThrow11)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow11));
                    }
                    if (query.isNull(columnIndexOrThrow12)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow12);
                    }
                    stringListTypeConverter.getClass();
                    List b = StringListTypeConverter.b(str7);
                    if (query.isNull(i11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(i11);
                    }
                    if (query.isNull(columnIndexOrThrow14)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow14);
                    }
                    columnIndexOrThrow14 = columnIndexOrThrow14;
                    if (query.isNull(columnIndexOrThrow15)) {
                        str10 = null;
                    } else {
                        str10 = query.getString(columnIndexOrThrow15);
                    }
                    List b2 = StringListTypeConverter.b(str10);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    if (query.isNull(columnIndexOrThrow16)) {
                        str11 = null;
                    } else {
                        str11 = query.getString(columnIndexOrThrow16);
                    }
                    List b3 = StringListTypeConverter.b(str11);
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    if (query.isNull(columnIndexOrThrow17)) {
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        i = columnIndexOrThrow18;
                        l2 = null;
                    } else {
                        l2 = Long.valueOf(query.getLong(columnIndexOrThrow17));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        i = columnIndexOrThrow18;
                    }
                    if (query.isNull(i)) {
                        columnIndexOrThrow18 = i;
                        i2 = columnIndexOrThrow19;
                        str12 = null;
                    } else {
                        str12 = query.getString(i);
                        columnIndexOrThrow18 = i;
                        i2 = columnIndexOrThrow19;
                    }
                    if (query.isNull(i2)) {
                        columnIndexOrThrow19 = i2;
                        i3 = columnIndexOrThrow20;
                        str13 = null;
                    } else {
                        str13 = query.getString(i2);
                        columnIndexOrThrow19 = i2;
                        i3 = columnIndexOrThrow20;
                    }
                    if (query.isNull(i3)) {
                        columnIndexOrThrow20 = i3;
                        i4 = columnIndexOrThrow21;
                        str14 = null;
                    } else {
                        str14 = query.getString(i3);
                        columnIndexOrThrow20 = i3;
                        i4 = columnIndexOrThrow21;
                    }
                    if (query.isNull(i4)) {
                        columnIndexOrThrow21 = i4;
                        i5 = columnIndexOrThrow22;
                        str15 = null;
                    } else {
                        str15 = query.getString(i4);
                        columnIndexOrThrow21 = i4;
                        i5 = columnIndexOrThrow22;
                    }
                    if (query.isNull(i5)) {
                        columnIndexOrThrow22 = i5;
                        i6 = columnIndexOrThrow23;
                        str16 = null;
                    } else {
                        str16 = query.getString(i5);
                        columnIndexOrThrow22 = i5;
                        i6 = columnIndexOrThrow23;
                    }
                    if (query.isNull(i6)) {
                        columnIndexOrThrow23 = i6;
                        i7 = columnIndexOrThrow24;
                        str17 = null;
                    } else {
                        str17 = query.getString(i6);
                        columnIndexOrThrow23 = i6;
                        i7 = columnIndexOrThrow24;
                    }
                    if (query.isNull(i7)) {
                        str18 = null;
                    } else {
                        str18 = query.getString(i7);
                    }
                    List b4 = StringListTypeConverter.b(str18);
                    columnIndexOrThrow24 = i7;
                    if (query.isNull(columnIndexOrThrow25)) {
                        str19 = null;
                    } else {
                        str19 = query.getString(columnIndexOrThrow25);
                    }
                    List b5 = StringListTypeConverter.b(str19);
                    columnIndexOrThrow25 = columnIndexOrThrow25;
                    if (query.isNull(columnIndexOrThrow26)) {
                        str20 = null;
                    } else {
                        str20 = query.getString(columnIndexOrThrow26);
                    }
                    List b6 = StringListTypeConverter.b(str20);
                    columnIndexOrThrow26 = columnIndexOrThrow26;
                    if (query.isNull(columnIndexOrThrow27)) {
                        str21 = null;
                    } else {
                        str21 = query.getString(columnIndexOrThrow27);
                    }
                    List b7 = StringListTypeConverter.b(str21);
                    columnIndexOrThrow27 = columnIndexOrThrow27;
                    if (query.isNull(columnIndexOrThrow28)) {
                        str22 = null;
                    } else {
                        str22 = query.getString(columnIndexOrThrow28);
                    }
                    List b8 = StringListTypeConverter.b(str22);
                    columnIndexOrThrow28 = columnIndexOrThrow28;
                    int i15 = query.getInt(columnIndexOrThrow29);
                    columnIndexOrThrow29 = columnIndexOrThrow29;
                    int i16 = query.getInt(columnIndexOrThrow30);
                    columnIndexOrThrow30 = columnIndexOrThrow30;
                    int i17 = query.getInt(columnIndexOrThrow31);
                    columnIndexOrThrow31 = columnIndexOrThrow31;
                    int i18 = query.getInt(columnIndexOrThrow32);
                    columnIndexOrThrow32 = columnIndexOrThrow32;
                    int i19 = query.getInt(columnIndexOrThrow33);
                    columnIndexOrThrow33 = columnIndexOrThrow33;
                    if (query.isNull(columnIndexOrThrow34)) {
                        columnIndexOrThrow34 = columnIndexOrThrow34;
                        i8 = columnIndexOrThrow35;
                        str23 = null;
                    } else {
                        str23 = query.getString(columnIndexOrThrow34);
                        columnIndexOrThrow34 = columnIndexOrThrow34;
                        i8 = columnIndexOrThrow35;
                    }
                    if (query.isNull(i8)) {
                        columnIndexOrThrow35 = i8;
                        i9 = columnIndexOrThrow36;
                        str24 = null;
                    } else {
                        str24 = query.getString(i8);
                        columnIndexOrThrow35 = i8;
                        i9 = columnIndexOrThrow36;
                    }
                    int i20 = query.getInt(i9);
                    columnIndexOrThrow36 = i9;
                    int i21 = query.getInt(columnIndexOrThrow37);
                    columnIndexOrThrow37 = columnIndexOrThrow37;
                    arrayList2.add(new gjc(num, i12, i13, i14, str, str2, str3, str4, str5, str6, l, b, str8, str9, b2, b3, l2, str12, str13, str14, str15, str16, str17, b4, b5, b6, b7, b8, i15, i16, i17, i18, i19, str23, str24, i20, i21));
                    columnIndexOrThrow = columnIndexOrThrow;
                    i11 = i11;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList2;
            } catch (Throwable th2) {
                th = th2;
                query.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = acquire;
        }
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final void d(List<gjc> list) {
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.beginTransaction();
        try {
            Intrinsics.checkNotNullParameter(list, "entries");
            f();
            uj4.c(list, new zic(this));
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final void e(List<gjc> list) {
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    public final void f() {
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        ejc ejc = this.e;
        SupportSQLiteStatement acquire = ejc.acquire();
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            ejc.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.ajc
    public final ArrayList getAll() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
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
        Integer num;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Long l2;
        int i;
        String str12;
        int i2;
        String str13;
        int i3;
        String str14;
        int i4;
        String str15;
        int i5;
        String str16;
        int i6;
        String str17;
        int i7;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int i8;
        String str24;
        int i9;
        StringListTypeConverter stringListTypeConverter = this.c;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM andes_index_status", 0);
        RoomDatabase roomDatabase = this.f4165a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "gallery_id");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_MEDIA_ID);
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "media_type");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "mime_type");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "_data");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "year");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "month");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "day");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "date_taken");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "festival");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "bucket_id");
            roomSQLiteQuery = acquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME);
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "person_id");
            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "person");
            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "gps_key");
            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "country");
            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, NearFieldEvent.BUNDLE_KEY_PROVINCE);
            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, NearFieldEvent.BUNDLE_KEY_CITY);
            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(query, "district");
            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(query, "street");
            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_ADDRESS);
            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(query, "ocr");
            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(query, "memories_name");
            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_MEMORIES_ID);
            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(query, "label_id");
            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(query, "label");
            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(query, "cshot_id");
            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(query, "is_trashed");
            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(query, "invalid");
            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(query, "is_favorite");
            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(query, "card_case_type");
            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(query, "_md5");
            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(query, "_original_data");
            int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(query, "sync_status");
            int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(query, "checksum");
            int i10 = columnIndexOrThrow13;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                if (query.isNull(columnIndexOrThrow)) {
                    num = null;
                } else {
                    num = Integer.valueOf(query.getInt(columnIndexOrThrow));
                }
                int i11 = query.getInt(columnIndexOrThrow2);
                int i12 = query.getInt(columnIndexOrThrow3);
                int i13 = query.getInt(columnIndexOrThrow4);
                if (query.isNull(columnIndexOrThrow5)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow5);
                }
                if (query.isNull(columnIndexOrThrow6)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow6);
                }
                if (query.isNull(columnIndexOrThrow7)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow7);
                }
                if (query.isNull(columnIndexOrThrow8)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow8);
                }
                if (query.isNull(columnIndexOrThrow9)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow9);
                }
                if (query.isNull(columnIndexOrThrow10)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow10);
                }
                if (query.isNull(columnIndexOrThrow11)) {
                    l = null;
                } else {
                    l = Long.valueOf(query.getLong(columnIndexOrThrow11));
                }
                if (query.isNull(columnIndexOrThrow12)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow12);
                }
                stringListTypeConverter.getClass();
                List b = StringListTypeConverter.b(str7);
                if (query.isNull(i10)) {
                    str8 = null;
                } else {
                    str8 = query.getString(i10);
                }
                if (query.isNull(columnIndexOrThrow14)) {
                    str9 = null;
                } else {
                    str9 = query.getString(columnIndexOrThrow14);
                }
                columnIndexOrThrow14 = columnIndexOrThrow14;
                if (query.isNull(columnIndexOrThrow15)) {
                    str10 = null;
                } else {
                    str10 = query.getString(columnIndexOrThrow15);
                }
                List b2 = StringListTypeConverter.b(str10);
                columnIndexOrThrow15 = columnIndexOrThrow15;
                if (query.isNull(columnIndexOrThrow16)) {
                    str11 = null;
                } else {
                    str11 = query.getString(columnIndexOrThrow16);
                }
                List b3 = StringListTypeConverter.b(str11);
                columnIndexOrThrow16 = columnIndexOrThrow16;
                if (query.isNull(columnIndexOrThrow17)) {
                    columnIndexOrThrow17 = columnIndexOrThrow17;
                    i = columnIndexOrThrow18;
                    l2 = null;
                } else {
                    l2 = Long.valueOf(query.getLong(columnIndexOrThrow17));
                    columnIndexOrThrow17 = columnIndexOrThrow17;
                    i = columnIndexOrThrow18;
                }
                if (query.isNull(i)) {
                    columnIndexOrThrow18 = i;
                    i2 = columnIndexOrThrow19;
                    str12 = null;
                } else {
                    str12 = query.getString(i);
                    columnIndexOrThrow18 = i;
                    i2 = columnIndexOrThrow19;
                }
                if (query.isNull(i2)) {
                    columnIndexOrThrow19 = i2;
                    i3 = columnIndexOrThrow20;
                    str13 = null;
                } else {
                    str13 = query.getString(i2);
                    columnIndexOrThrow19 = i2;
                    i3 = columnIndexOrThrow20;
                }
                if (query.isNull(i3)) {
                    columnIndexOrThrow20 = i3;
                    i4 = columnIndexOrThrow21;
                    str14 = null;
                } else {
                    str14 = query.getString(i3);
                    columnIndexOrThrow20 = i3;
                    i4 = columnIndexOrThrow21;
                }
                if (query.isNull(i4)) {
                    columnIndexOrThrow21 = i4;
                    i5 = columnIndexOrThrow22;
                    str15 = null;
                } else {
                    str15 = query.getString(i4);
                    columnIndexOrThrow21 = i4;
                    i5 = columnIndexOrThrow22;
                }
                if (query.isNull(i5)) {
                    columnIndexOrThrow22 = i5;
                    i6 = columnIndexOrThrow23;
                    str16 = null;
                } else {
                    str16 = query.getString(i5);
                    columnIndexOrThrow22 = i5;
                    i6 = columnIndexOrThrow23;
                }
                if (query.isNull(i6)) {
                    columnIndexOrThrow23 = i6;
                    i7 = columnIndexOrThrow24;
                    str17 = null;
                } else {
                    str17 = query.getString(i6);
                    columnIndexOrThrow23 = i6;
                    i7 = columnIndexOrThrow24;
                }
                if (query.isNull(i7)) {
                    str18 = null;
                } else {
                    str18 = query.getString(i7);
                }
                List b4 = StringListTypeConverter.b(str18);
                columnIndexOrThrow24 = i7;
                if (query.isNull(columnIndexOrThrow25)) {
                    str19 = null;
                } else {
                    str19 = query.getString(columnIndexOrThrow25);
                }
                List b5 = StringListTypeConverter.b(str19);
                columnIndexOrThrow25 = columnIndexOrThrow25;
                if (query.isNull(columnIndexOrThrow26)) {
                    str20 = null;
                } else {
                    str20 = query.getString(columnIndexOrThrow26);
                }
                List b6 = StringListTypeConverter.b(str20);
                columnIndexOrThrow26 = columnIndexOrThrow26;
                if (query.isNull(columnIndexOrThrow27)) {
                    str21 = null;
                } else {
                    str21 = query.getString(columnIndexOrThrow27);
                }
                List b7 = StringListTypeConverter.b(str21);
                columnIndexOrThrow27 = columnIndexOrThrow27;
                if (query.isNull(columnIndexOrThrow28)) {
                    str22 = null;
                } else {
                    str22 = query.getString(columnIndexOrThrow28);
                }
                List b8 = StringListTypeConverter.b(str22);
                columnIndexOrThrow28 = columnIndexOrThrow28;
                int i14 = query.getInt(columnIndexOrThrow29);
                columnIndexOrThrow29 = columnIndexOrThrow29;
                int i15 = query.getInt(columnIndexOrThrow30);
                columnIndexOrThrow30 = columnIndexOrThrow30;
                int i16 = query.getInt(columnIndexOrThrow31);
                columnIndexOrThrow31 = columnIndexOrThrow31;
                int i17 = query.getInt(columnIndexOrThrow32);
                columnIndexOrThrow32 = columnIndexOrThrow32;
                int i18 = query.getInt(columnIndexOrThrow33);
                columnIndexOrThrow33 = columnIndexOrThrow33;
                if (query.isNull(columnIndexOrThrow34)) {
                    columnIndexOrThrow34 = columnIndexOrThrow34;
                    i8 = columnIndexOrThrow35;
                    str23 = null;
                } else {
                    str23 = query.getString(columnIndexOrThrow34);
                    columnIndexOrThrow34 = columnIndexOrThrow34;
                    i8 = columnIndexOrThrow35;
                }
                if (query.isNull(i8)) {
                    columnIndexOrThrow35 = i8;
                    i9 = columnIndexOrThrow36;
                    str24 = null;
                } else {
                    str24 = query.getString(i8);
                    columnIndexOrThrow35 = i8;
                    i9 = columnIndexOrThrow36;
                }
                int i19 = query.getInt(i9);
                columnIndexOrThrow36 = i9;
                int i20 = query.getInt(columnIndexOrThrow37);
                columnIndexOrThrow37 = columnIndexOrThrow37;
                arrayList.add(new gjc(num, i11, i12, i13, str, str2, str3, str4, str5, str6, l, b, str8, str9, b2, b3, l2, str12, str13, str14, str15, str16, str17, b4, b5, b6, b7, b8, i14, i15, i16, i17, i18, str23, str24, i19, i20));
                columnIndexOrThrow = columnIndexOrThrow;
                i10 = i10;
            }
            query.close();
            roomSQLiteQuery.release();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }
}
