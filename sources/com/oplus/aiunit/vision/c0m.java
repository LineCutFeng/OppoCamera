package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ThemeDao_Impl.java */
/* loaded from: classes11.dex */
public final class c0m implements wzl {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f2612a;
    public final xzl b;
    public final zzl c;
    public final a0m d;
    public final b0m e;

    public c0m(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f2612a = videoEditorSourceDatabase;
        this.b = new xzl(videoEditorSourceDatabase);
        new yzl(videoEditorSourceDatabase);
        this.c = new zzl(videoEditorSourceDatabase);
        this.d = new a0m(videoEditorSourceDatabase);
        this.e = new b0m(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList b() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList d() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE builtin = 1", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final int e(int i) {
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        b0m b0m = this.e;
        SupportSQLiteStatement acquire = b0m.acquire();
        acquire.bindLong(1, (long) i);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            b0m.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList f() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE download_state & 1 = 0", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList g(int i) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        int i2;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE position > ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i3 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i3) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i2 = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i2 = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i2;
                    i3 = i3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ThemeItem h(int i) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        ThemeItem themeItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE position = ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                if (query.moveToFirst()) {
                    ThemeItem themeItem2 = new ThemeItem();
                    themeItem2.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem2.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem2.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem2.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem2.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem2.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem2.setSourcePath(str5);
                    themeItem2.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem2.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem2.setThumbnailPath(str7);
                    themeItem2.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem2.setVersion(query.getLong(columnIndexOrThrow12));
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem2.setIsBuiltin(z);
                    if (query.getInt(columnIndexOrThrow14) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    themeItem2.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem2.setUpdateTime(str8);
                    themeItem = themeItem2;
                } else {
                    themeItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return themeItem;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final void i() {
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        a0m a0m = this.d;
        SupportSQLiteStatement acquire = a0m.acquire();
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            a0m.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList j() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme where download_state & 2=0 and memory_theme = 1", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ThemeItem n(int i) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        ThemeItem themeItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE theme_id = ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                if (query.moveToFirst()) {
                    ThemeItem themeItem2 = new ThemeItem();
                    themeItem2.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem2.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem2.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem2.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem2.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem2.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem2.setSourcePath(str5);
                    themeItem2.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem2.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem2.setThumbnailPath(str7);
                    themeItem2.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem2.setVersion(query.getLong(columnIndexOrThrow12));
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem2.setIsBuiltin(z);
                    if (query.getInt(columnIndexOrThrow14) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    themeItem2.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem2.setUpdateTime(str8);
                    themeItem = themeItem2;
                } else {
                    themeItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return themeItem;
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

    @Override // com.oplus.aiunit.vision.aqk
    public final List<Long> o(List<ThemeItem> list) {
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            List<Long> insertAndReturnIdsList = this.b.insertAndReturnIdsList(list);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnIdsList;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList p() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme where download_state & 5 > 0 and memory_theme = 1", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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

    @Override // com.oplus.aiunit.vision.aqk
    public final int s(Item item) {
        ThemeItem themeItem = (ThemeItem) item;
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handle = this.c.handle(themeItem) + 0;
            roomDatabase.setTransactionSuccessful();
            return handle;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.wzl
    public final ThemeItem t(String str) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        ThemeItem themeItem;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        boolean z2;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE source_path = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                if (query.moveToFirst()) {
                    ThemeItem themeItem2 = new ThemeItem();
                    themeItem2.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem2.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow3);
                    }
                    themeItem2.setZhName(str2);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem2.setChName(str3);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem2.setEnName(str4);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem2.setZipUrl(str5);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem2.setSourcePath(str6);
                    themeItem2.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem2.setThumbnailUrl(str7);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem2.setThumbnailPath(str8);
                    themeItem2.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem2.setVersion(query.getLong(columnIndexOrThrow12));
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem2.setIsBuiltin(z);
                    if (query.getInt(columnIndexOrThrow14) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    themeItem2.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem2.setUpdateTime(str9);
                    themeItem = themeItem2;
                } else {
                    themeItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return themeItem;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ThemeItem u(int i) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        ThemeItem themeItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        boolean z2;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme WHERE song_id = ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                if (query.moveToFirst()) {
                    ThemeItem themeItem2 = new ThemeItem();
                    themeItem2.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem2.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem2.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem2.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem2.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem2.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem2.setSourcePath(str5);
                    themeItem2.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem2.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem2.setThumbnailPath(str7);
                    themeItem2.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem2.setVersion(query.getLong(columnIndexOrThrow12));
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem2.setIsBuiltin(z);
                    if (query.getInt(columnIndexOrThrow14) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    themeItem2.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem2.setUpdateTime(str8);
                    themeItem = themeItem2;
                } else {
                    themeItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return themeItem;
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

    @Override // com.oplus.aiunit.vision.wzl
    public final ArrayList w() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_theme where download_state & 2=2 and memory_theme = 1", 0);
        RoomDatabase roomDatabase = this.f2612a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "theme_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zip_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "memory_theme");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    ThemeItem themeItem = new ThemeItem();
                    themeItem.setPosition(query.getInt(columnIndexOrThrow));
                    themeItem.setThemeId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    themeItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    themeItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    themeItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    themeItem.setZipUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    themeItem.setSourcePath(str5);
                    themeItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    themeItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    themeItem.setThumbnailPath(str7);
                    themeItem.setSongId(query.getInt(columnIndexOrThrow11));
                    themeItem.setVersion(query.getLong(columnIndexOrThrow12));
                    boolean z2 = true;
                    if (query.getInt(columnIndexOrThrow13) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    themeItem.setIsBuiltin(z);
                    if (query.getInt(i2) == 0) {
                        z2 = false;
                    }
                    themeItem.setIsMemoryTheme(z2);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i = columnIndexOrThrow;
                        str8 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str8 = query.getString(columnIndexOrThrow15);
                    }
                    themeItem.setUpdateTime(str8);
                    arrayList.add(themeItem);
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    arrayList = arrayList;
                    columnIndexOrThrow = i;
                    i2 = i2;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                }
                query.close();
                roomSQLiteQuery.release();
                return arrayList;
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
}
