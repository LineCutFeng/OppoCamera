package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* compiled from: StickerItemDao_Impl.java */
/* loaded from: classes10.dex */
public final class eal implements y9l {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f3603a;
    public final z9l b;
    public final aal c;
    public final bal d;
    public final cal e;
    public final dal f;

    /* compiled from: StickerItemDao_Impl.java */
    /* loaded from: classes10.dex */
    public class a implements Callable<List<StickerItem>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RoomSQLiteQuery f3604a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(RoomSQLiteQuery roomSQLiteQuery) {
            this.f3604a = roomSQLiteQuery;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final List<StickerItem> call() {
            String str;
            String str2;
            Long l;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            int i;
            String str9;
            Cursor query = DBUtil.query(eal.this.f3603a, this.f3604a, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "name");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "position");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "category_id");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "request_time");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "file_md5");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_md5");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "is_valid");
                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "is_new");
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "is_build_in");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_DISPLAY_NAME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    StickerItem stickerItem = new StickerItem();
                    stickerItem.setId(query.getInt(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    stickerItem.setName(str);
                    stickerItem.setPosition(query.getInt(columnIndexOrThrow3));
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    stickerItem.setStickerCategoryId(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow5));
                    }
                    stickerItem.setRequestTime(l);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow6);
                    }
                    stickerItem.setFilePath(str3);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow7);
                    }
                    stickerItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow8);
                    }
                    stickerItem.setFileMd5(str5);
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    stickerItem.setThumbnailPath(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    stickerItem.setThumbnailUrl(str7);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    stickerItem.setThumbnailMd5(str8);
                    stickerItem.setVersion(query.getInt(columnIndexOrThrow12));
                    stickerItem.setValid(query.getInt(columnIndexOrThrow13));
                    stickerItem.setNewData(query.getInt(i2));
                    stickerItem.setBuildIn(query.getInt(columnIndexOrThrow15));
                    stickerItem.setDownloadState(query.getInt(columnIndexOrThrow16));
                    if (query.isNull(columnIndexOrThrow17)) {
                        i = columnIndexOrThrow17;
                        str9 = null;
                    } else {
                        i = columnIndexOrThrow17;
                        str9 = query.getString(columnIndexOrThrow17);
                    }
                    stickerItem.setDisplayName(str9);
                    arrayList.add(stickerItem);
                    columnIndexOrThrow17 = i;
                    arrayList = arrayList;
                    columnIndexOrThrow = columnIndexOrThrow;
                    i2 = i2;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                }
                return arrayList;
            } finally {
                query.close();
            }
        }

        @Override // java.lang.Object
        public final void finalize() {
            this.f3604a.release();
        }
    }

    public eal(StickerDatabase stickerDatabase) {
        this.f3603a = stickerDatabase;
        this.b = new z9l(stickerDatabase);
        this.c = new aal(stickerDatabase);
        this.d = new bal(stickerDatabase);
        this.e = new cal(stickerDatabase);
        this.f = new dal(stickerDatabase);
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final ArrayList a() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        Long l;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM sticker_item WHERE category_id == ?", 1);
        acquire.bindString(1, "custom");
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "category_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "request_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "file_md5");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_md5");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "is_valid");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "is_new");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "is_build_in");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_DISPLAY_NAME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    StickerItem stickerItem = new StickerItem();
                    stickerItem.setId(query.getInt(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    stickerItem.setName(str);
                    stickerItem.setPosition(query.getInt(columnIndexOrThrow3));
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    stickerItem.setStickerCategoryId(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow5));
                    }
                    stickerItem.setRequestTime(l);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow6);
                    }
                    stickerItem.setFilePath(str3);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow7);
                    }
                    stickerItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow8);
                    }
                    stickerItem.setFileMd5(str5);
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    stickerItem.setThumbnailPath(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    stickerItem.setThumbnailUrl(str7);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    stickerItem.setThumbnailMd5(str8);
                    stickerItem.setVersion(query.getInt(columnIndexOrThrow12));
                    stickerItem.setValid(query.getInt(columnIndexOrThrow13));
                    stickerItem.setNewData(query.getInt(i2));
                    stickerItem.setBuildIn(query.getInt(columnIndexOrThrow15));
                    stickerItem.setDownloadState(query.getInt(columnIndexOrThrow16));
                    if (query.isNull(columnIndexOrThrow17)) {
                        i = columnIndexOrThrow17;
                        str9 = null;
                    } else {
                        i = columnIndexOrThrow17;
                        str9 = query.getString(columnIndexOrThrow17);
                    }
                    stickerItem.setDisplayName(str9);
                    arrayList.add(stickerItem);
                    columnIndexOrThrow17 = i;
                    arrayList = arrayList;
                    columnIndexOrThrow = columnIndexOrThrow;
                    i2 = i2;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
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

    @Override // com.oplus.aiunit.vision.yy1
    public final void b(List<? extends StickerItem> list) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.d.handleMultiple(list);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.yy1
    public final void c(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.c.insert((Iterable) arrayList);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final int d() {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM sticker_item WHERE category_id = ?", 1);
        acquire.bindString(1, "custom");
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        int i = 0;
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            if (query.moveToFirst()) {
                i = query.getInt(0);
            }
            return i;
        } finally {
            query.close();
            acquire.release();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object[]] */
    @Override // com.oplus.aiunit.vision.yy1
    public final int e(StickerItem[] stickerItemArr) {
        StickerItem[] stickerItemArr2 = stickerItemArr;
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handleMultiple = this.d.handleMultiple(stickerItemArr2) + 0;
            roomDatabase.setTransactionSuccessful();
            return handleMultiple;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final void h(List<Integer> list) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM sticker_item WHERE id IN (");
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

    @Override // com.oplus.aiunit.vision.yy1
    public final long i(StickerItem stickerItem) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(stickerItem);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final int j(List<Integer> list) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("UPDATE sticker_item SET request_time = 0 WHERE id in (");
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
            int executeUpdateDelete = compileStatement.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final ArrayList k() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        String str;
        String str2;
        Long l;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM sticker_item WHERE request_time != 0 ORDER BY request_time DESC", 0);
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "name");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "category_id");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "request_time");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "file_md5");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_md5");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "is_valid");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "is_new");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "is_build_in");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, GalleryOpenProvider.COLUMN_DISPLAY_NAME);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    StickerItem stickerItem = new StickerItem();
                    stickerItem.setId(query.getInt(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    stickerItem.setName(str);
                    stickerItem.setPosition(query.getInt(columnIndexOrThrow3));
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    stickerItem.setStickerCategoryId(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow5));
                    }
                    stickerItem.setRequestTime(l);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow6);
                    }
                    stickerItem.setFilePath(str3);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow7);
                    }
                    stickerItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow8);
                    }
                    stickerItem.setFileMd5(str5);
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    stickerItem.setThumbnailPath(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    stickerItem.setThumbnailUrl(str7);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    stickerItem.setThumbnailMd5(str8);
                    stickerItem.setVersion(query.getInt(columnIndexOrThrow12));
                    stickerItem.setValid(query.getInt(columnIndexOrThrow13));
                    stickerItem.setNewData(query.getInt(i2));
                    stickerItem.setBuildIn(query.getInt(columnIndexOrThrow15));
                    stickerItem.setDownloadState(query.getInt(columnIndexOrThrow16));
                    if (query.isNull(columnIndexOrThrow17)) {
                        i = columnIndexOrThrow17;
                        str9 = null;
                    } else {
                        i = columnIndexOrThrow17;
                        str9 = query.getString(columnIndexOrThrow17);
                    }
                    stickerItem.setDisplayName(str9);
                    arrayList.add(stickerItem);
                    columnIndexOrThrow17 = i;
                    arrayList = arrayList;
                    columnIndexOrThrow = columnIndexOrThrow;
                    i2 = i2;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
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

    @Override // com.oplus.aiunit.vision.y9l
    public final Flow<List<StickerItem>> o() {
        a aVar = new a(RoomSQLiteQuery.acquire("SELECT * FROM sticker_item WHERE request_time != 0 ORDER BY request_time DESC", 0));
        return CoroutinesRoom.createFlow(this.f3603a, false, new String[]{"sticker_item"}, aVar);
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final void p(int i) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        dal dal = this.f;
        SupportSQLiteStatement acquire = dal.acquire();
        acquire.bindLong(1, (long) i);
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            dal.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final ArrayList q(List list) {
        String str;
        String str2;
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT name,category_id FROM sticker_item WHERE id IN (");
        int size = list.size();
        StringUtil.appendPlaceholders(newStringBuilder, size);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size + 0);
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (str3 == null) {
                acquire.bindNull(i);
            } else {
                acquire.bindString(i, str3);
            }
            i++;
        }
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                if (query.isNull(0)) {
                    str = null;
                } else {
                    str = query.getString(0);
                }
                if (query.isNull(1)) {
                    str2 = null;
                } else {
                    str2 = query.getString(1);
                }
                arrayList.add(new kal(str, str2));
            }
            return arrayList;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.y9l
    public final int r(int i) {
        RoomDatabase roomDatabase = this.f3603a;
        roomDatabase.assertNotSuspendingTransaction();
        cal cal = this.e;
        SupportSQLiteStatement acquire = cal.acquire();
        acquire.bindLong(1, (long) i);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            cal.release(acquire);
        }
    }
}
