package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: SongDao_Impl.java */
/* loaded from: classes11.dex */
public final class t0l implements n0l {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f10168a;
    public final o0l b;
    public final q0l c;

    public t0l(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f10168a = videoEditorSourceDatabase;
        this.b = new o0l(videoEditorSourceDatabase);
        new p0l(videoEditorSourceDatabase);
        this.c = new q0l(videoEditorSourceDatabase);
        new r0l(videoEditorSourceDatabase);
        new s0l(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.n0l
    public final int a(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f10168a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM resource_song WHERE song_id IN (");
        StringUtil.appendPlaceholders(newStringBuilder, arrayList.size());
        newStringBuilder.append(")");
        SupportSQLiteStatement compileStatement = roomDatabase.compileStatement(newStringBuilder.toString());
        Iterator it = arrayList.iterator();
        int i = 1;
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

    @Override // com.oplus.aiunit.vision.n0l
    public final ArrayList c() {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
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
        int i2;
        String str11;
        String str12;
        String str13;
        int i3;
        String str14;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM resource_song ORDER BY position ASC", 0);
        RoomDatabase roomDatabase = this.f10168a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, TriggerEvent.NOTIFICATION_TAG);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "source");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "duration");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "resource_url");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "resource_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "resource_size");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "new_resource");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "resource_hash");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "category");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "version");
                int i4 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    SongItem songItem = new SongItem();
                    if (query.isNull(columnIndexOrThrow)) {
                        i = columnIndexOrThrow;
                        str = null;
                    } else {
                        i = columnIndexOrThrow;
                        str = query.getString(columnIndexOrThrow);
                    }
                    songItem.setSongId(str);
                    songItem.setPosition(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow3);
                    }
                    songItem.setTag(str2);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow4);
                    }
                    songItem.setSource(str3);
                    songItem.setDuration(query.getLong(columnIndexOrThrow5));
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    songItem.setZhName(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    songItem.setChName(str5);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow8);
                    }
                    songItem.setEnName(str6);
                    songItem.setBuiltin(query.getInt(columnIndexOrThrow9));
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    songItem.setResourceUrl(str7);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    songItem.setResourcePath(str8);
                    if (query.isNull(columnIndexOrThrow12)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow12);
                    }
                    songItem.setUpdateTime(str9);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str10 = null;
                    } else {
                        str10 = query.getString(columnIndexOrThrow13);
                    }
                    songItem.setThumbnailPath(str10);
                    songItem.setResourceSize(query.getLong(i4));
                    songItem.setNewResource(query.getInt(columnIndexOrThrow15));
                    if (query.isNull(columnIndexOrThrow16)) {
                        i2 = columnIndexOrThrow2;
                        str11 = null;
                    } else {
                        String string = query.getString(columnIndexOrThrow16);
                        i2 = columnIndexOrThrow2;
                        str11 = string;
                    }
                    songItem.setResourceHash(str11);
                    if (query.isNull(columnIndexOrThrow17)) {
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        str12 = null;
                    } else {
                        String string2 = query.getString(columnIndexOrThrow17);
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        str12 = string2;
                    }
                    songItem.setThumbnailUrl(str12);
                    if (query.isNull(columnIndexOrThrow18)) {
                        columnIndexOrThrow18 = columnIndexOrThrow18;
                        str13 = null;
                    } else {
                        String string3 = query.getString(columnIndexOrThrow18);
                        columnIndexOrThrow18 = columnIndexOrThrow18;
                        str13 = string3;
                    }
                    songItem.setCategory(str13);
                    songItem.setDownloadState(query.getInt(columnIndexOrThrow19));
                    if (query.isNull(columnIndexOrThrow20)) {
                        i3 = columnIndexOrThrow19;
                        str14 = null;
                    } else {
                        String string4 = query.getString(columnIndexOrThrow20);
                        i3 = columnIndexOrThrow19;
                        str14 = string4;
                    }
                    songItem.setVersion(str14);
                    arrayList.add(songItem);
                    columnIndexOrThrow19 = i3;
                    columnIndexOrThrow = i;
                    columnIndexOrThrow20 = columnIndexOrThrow20;
                    columnIndexOrThrow2 = i2;
                    columnIndexOrThrow16 = columnIndexOrThrow16;
                    columnIndexOrThrow4 = columnIndexOrThrow4;
                    i4 = i4;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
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

    @Override // com.oplus.aiunit.vision.n0l
    public final SongItem getItem(String str) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        SongItem songItem;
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
        String str13;
        String str14;
        String str15;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM resource_song WHERE song_id = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f10168a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, TriggerEvent.NOTIFICATION_TAG);
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "source");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "duration");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "resource_url");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "resource_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "resource_size");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "new_resource");
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(query, "resource_hash");
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(query, "category");
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(query, "version");
                if (query.moveToFirst()) {
                    SongItem songItem2 = new SongItem();
                    if (query.isNull(columnIndexOrThrow)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow);
                    }
                    songItem2.setSongId(str2);
                    songItem2.setPosition(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow3);
                    }
                    songItem2.setTag(str3);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow4);
                    }
                    songItem2.setSource(str4);
                    songItem2.setDuration(query.getLong(columnIndexOrThrow5));
                    if (query.isNull(columnIndexOrThrow6)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow6);
                    }
                    songItem2.setZhName(str5);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow7);
                    }
                    songItem2.setChName(str6);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow8);
                    }
                    songItem2.setEnName(str7);
                    songItem2.setBuiltin(query.getInt(columnIndexOrThrow9));
                    if (query.isNull(columnIndexOrThrow10)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow10);
                    }
                    songItem2.setResourceUrl(str8);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow11);
                    }
                    songItem2.setResourcePath(str9);
                    if (query.isNull(columnIndexOrThrow12)) {
                        str10 = null;
                    } else {
                        str10 = query.getString(columnIndexOrThrow12);
                    }
                    songItem2.setUpdateTime(str10);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str11 = null;
                    } else {
                        str11 = query.getString(columnIndexOrThrow13);
                    }
                    songItem2.setThumbnailPath(str11);
                    songItem2.setResourceSize(query.getLong(columnIndexOrThrow14));
                    songItem2.setNewResource(query.getInt(columnIndexOrThrow15));
                    if (query.isNull(columnIndexOrThrow16)) {
                        str12 = null;
                    } else {
                        str12 = query.getString(columnIndexOrThrow16);
                    }
                    songItem2.setResourceHash(str12);
                    if (query.isNull(columnIndexOrThrow17)) {
                        str13 = null;
                    } else {
                        str13 = query.getString(columnIndexOrThrow17);
                    }
                    songItem2.setThumbnailUrl(str13);
                    if (query.isNull(columnIndexOrThrow18)) {
                        str14 = null;
                    } else {
                        str14 = query.getString(columnIndexOrThrow18);
                    }
                    songItem2.setCategory(str14);
                    songItem2.setDownloadState(query.getInt(columnIndexOrThrow19));
                    if (query.isNull(columnIndexOrThrow20)) {
                        str15 = null;
                    } else {
                        str15 = query.getString(columnIndexOrThrow20);
                    }
                    songItem2.setVersion(str15);
                    songItem = songItem2;
                } else {
                    songItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return songItem;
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
    public final List<Long> o(List<SongItem> list) {
        RoomDatabase roomDatabase = this.f10168a;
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

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.aqk
    public final long r(SongItem songItem) {
        SongItem songItem2 = songItem;
        RoomDatabase roomDatabase = this.f10168a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(songItem2);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final int s(Item item) {
        SongItem songItem = (SongItem) item;
        RoomDatabase roomDatabase = this.f10168a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handle = this.c.handle(songItem) + 0;
            roomDatabase.setTransactionSuccessful();
            return handle;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
