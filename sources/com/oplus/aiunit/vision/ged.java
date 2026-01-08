package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MusicDao_Impl.java */
/* loaded from: classes11.dex */
public final class ged implements aed {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f4552a;
    public final bed b;
    public final ded c;
    public final eed d;
    public final fed e;

    public ged(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f4552a = videoEditorSourceDatabase;
        this.b = new bed(videoEditorSourceDatabase);
        new ced(videoEditorSourceDatabase);
        this.c = new ded(videoEditorSourceDatabase);
        this.d = new eed(videoEditorSourceDatabase);
        this.e = new fed(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.aed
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
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music", 0);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    MusicItem musicItem = new MusicItem();
                    musicItem.setPosition(query.getInt(columnIndexOrThrow));
                    musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    musicItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    musicItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    musicItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    musicItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    musicItem.setSourcePath(str5);
                    musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    musicItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    musicItem.setThumbnailPath(str7);
                    musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    musicItem.setIsBuiltin(z);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow13);
                    }
                    musicItem.setUpdateTime(str8);
                    arrayList.add(musicItem);
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    arrayList = arrayList;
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

    @Override // com.oplus.aiunit.vision.aed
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
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE builtin = 1", 0);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    MusicItem musicItem = new MusicItem();
                    musicItem.setPosition(query.getInt(columnIndexOrThrow));
                    musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    musicItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    musicItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    musicItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    musicItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    musicItem.setSourcePath(str5);
                    musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    musicItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    musicItem.setThumbnailPath(str7);
                    musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    musicItem.setIsBuiltin(z);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow13);
                    }
                    musicItem.setUpdateTime(str8);
                    arrayList.add(musicItem);
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    arrayList = arrayList;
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

    @Override // com.oplus.aiunit.vision.aed
    public final int e(int i) {
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        fed fed = this.e;
        SupportSQLiteStatement acquire = fed.acquire();
        acquire.bindLong(1, (long) i);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            fed.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.aed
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
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE download_state & 1 = 0", 0);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    MusicItem musicItem = new MusicItem();
                    musicItem.setPosition(query.getInt(columnIndexOrThrow));
                    musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    musicItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    musicItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    musicItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    musicItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    musicItem.setSourcePath(str5);
                    musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    musicItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    musicItem.setThumbnailPath(str7);
                    musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    musicItem.setIsBuiltin(z);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow13);
                    }
                    musicItem.setUpdateTime(str8);
                    arrayList.add(musicItem);
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    arrayList = arrayList;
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

    @Override // com.oplus.aiunit.vision.aed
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
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE position > ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    MusicItem musicItem = new MusicItem();
                    musicItem.setPosition(query.getInt(columnIndexOrThrow));
                    musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    musicItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    musicItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    musicItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    musicItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    musicItem.setSourcePath(str5);
                    musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    musicItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    musicItem.setThumbnailPath(str7);
                    musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    musicItem.setIsBuiltin(z);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow13);
                    }
                    musicItem.setUpdateTime(str8);
                    arrayList.add(musicItem);
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    arrayList = arrayList;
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

    @Override // com.oplus.aiunit.vision.aed
    public final MusicItem h(int i) {
        MusicItem musicItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE position = ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            if (query.moveToFirst()) {
                musicItem = new MusicItem();
                musicItem.setPosition(query.getInt(columnIndexOrThrow));
                musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                if (query.isNull(columnIndexOrThrow3)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow3);
                }
                musicItem.setZhName(str);
                if (query.isNull(columnIndexOrThrow4)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow4);
                }
                musicItem.setChName(str2);
                if (query.isNull(columnIndexOrThrow5)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow5);
                }
                musicItem.setEnName(str3);
                if (query.isNull(columnIndexOrThrow6)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow6);
                }
                musicItem.setFileUrl(str4);
                if (query.isNull(columnIndexOrThrow7)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow7);
                }
                musicItem.setSourcePath(str5);
                musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                if (query.isNull(columnIndexOrThrow9)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow9);
                }
                musicItem.setThumbnailUrl(str6);
                if (query.isNull(columnIndexOrThrow10)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow10);
                }
                musicItem.setThumbnailPath(str7);
                musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                if (query.getInt(columnIndexOrThrow12) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                musicItem.setIsBuiltin(z);
                if (query.isNull(columnIndexOrThrow13)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow13);
                }
                musicItem.setUpdateTime(str8);
            } else {
                musicItem = null;
            }
            return musicItem;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.aed
    public final void i() {
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        eed eed = this.d;
        SupportSQLiteStatement acquire = eed.acquire();
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            eed.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.aed
    public final ArrayList l() {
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
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music where download_state & 5 > 0", 0);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    MusicItem musicItem = new MusicItem();
                    musicItem.setPosition(query.getInt(columnIndexOrThrow));
                    musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                    if (query.isNull(columnIndexOrThrow3)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow3);
                    }
                    musicItem.setZhName(str);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    musicItem.setChName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    musicItem.setEnName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    musicItem.setFileUrl(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    musicItem.setSourcePath(str5);
                    musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                    if (query.isNull(columnIndexOrThrow9)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow9);
                    }
                    musicItem.setThumbnailUrl(str6);
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    musicItem.setThumbnailPath(str7);
                    musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                    if (query.getInt(columnIndexOrThrow12) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    musicItem.setIsBuiltin(z);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow13);
                    }
                    musicItem.setUpdateTime(str8);
                    arrayList.add(musicItem);
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    arrayList = arrayList;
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

    @Override // com.oplus.aiunit.vision.aed
    public final MusicItem m(String str) {
        MusicItem musicItem;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE source_path = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            if (query.moveToFirst()) {
                musicItem = new MusicItem();
                musicItem.setPosition(query.getInt(columnIndexOrThrow));
                musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                if (query.isNull(columnIndexOrThrow3)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow3);
                }
                musicItem.setZhName(str2);
                if (query.isNull(columnIndexOrThrow4)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow4);
                }
                musicItem.setChName(str3);
                if (query.isNull(columnIndexOrThrow5)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow5);
                }
                musicItem.setEnName(str4);
                if (query.isNull(columnIndexOrThrow6)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow6);
                }
                musicItem.setFileUrl(str5);
                if (query.isNull(columnIndexOrThrow7)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow7);
                }
                musicItem.setSourcePath(str6);
                musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                if (query.isNull(columnIndexOrThrow9)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow9);
                }
                musicItem.setThumbnailUrl(str7);
                if (query.isNull(columnIndexOrThrow10)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow10);
                }
                musicItem.setThumbnailPath(str8);
                musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                if (query.getInt(columnIndexOrThrow12) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                musicItem.setIsBuiltin(z);
                if (query.isNull(columnIndexOrThrow13)) {
                    str9 = null;
                } else {
                    str9 = query.getString(columnIndexOrThrow13);
                }
                musicItem.setUpdateTime(str9);
            } else {
                musicItem = null;
            }
            return musicItem;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final List<Long> o(List<MusicItem> list) {
        RoomDatabase roomDatabase = this.f4552a;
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

    @Override // com.oplus.aiunit.vision.aed
    public final MusicItem q(int i) {
        MusicItem musicItem;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM source_music WHERE music_id = ?", 1);
        acquire.bindLong(1, (long) i);
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "music_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "source_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_url");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "thumbnail_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            if (query.moveToFirst()) {
                musicItem = new MusicItem();
                musicItem.setPosition(query.getInt(columnIndexOrThrow));
                musicItem.setMusicId(query.getInt(columnIndexOrThrow2));
                if (query.isNull(columnIndexOrThrow3)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow3);
                }
                musicItem.setZhName(str);
                if (query.isNull(columnIndexOrThrow4)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow4);
                }
                musicItem.setChName(str2);
                if (query.isNull(columnIndexOrThrow5)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow5);
                }
                musicItem.setEnName(str3);
                if (query.isNull(columnIndexOrThrow6)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow6);
                }
                musicItem.setFileUrl(str4);
                if (query.isNull(columnIndexOrThrow7)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow7);
                }
                musicItem.setSourcePath(str5);
                musicItem.setDownloadState(query.getInt(columnIndexOrThrow8));
                if (query.isNull(columnIndexOrThrow9)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow9);
                }
                musicItem.setThumbnailUrl(str6);
                if (query.isNull(columnIndexOrThrow10)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow10);
                }
                musicItem.setThumbnailPath(str7);
                musicItem.setVersion(query.getLong(columnIndexOrThrow11));
                if (query.getInt(columnIndexOrThrow12) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                musicItem.setIsBuiltin(z);
                if (query.isNull(columnIndexOrThrow13)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow13);
                }
                musicItem.setUpdateTime(str8);
            } else {
                musicItem = null;
            }
            return musicItem;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final int s(Item item) {
        MusicItem musicItem = (MusicItem) item;
        RoomDatabase roomDatabase = this.f4552a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handle = this.c.handle(musicItem) + 0;
            roomDatabase.setTransactionSuccessful();
            return handle;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
