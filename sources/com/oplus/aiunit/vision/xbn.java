package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppIds;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoAudioDao_Impl.java */
/* loaded from: classes11.dex */
public final class xbn implements rbn {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f12046a;
    public final sbn b;
    public final ubn c;
    public final vbn d;

    public xbn(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f12046a = videoEditorSourceDatabase;
        this.b = new sbn(videoEditorSourceDatabase);
        new tbn(videoEditorSourceDatabase);
        this.c = new ubn(videoEditorSourceDatabase);
        this.d = new vbn(videoEditorSourceDatabase);
        new wbn(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.rbn
    public final ArrayList getAll() {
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
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM resource_video_audio ORDER BY _id DESC", 0);
        RoomDatabase roomDatabase = this.f12046a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "original_video_path");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "date_taken");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "icon_url");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "song_type");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "version");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "is_builtin");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "time_length");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    VideoAudioItem videoAudioItem = new VideoAudioItem();
                    if (query.isNull(columnIndexOrThrow)) {
                        i = columnIndexOrThrow;
                        str = null;
                    } else {
                        i = columnIndexOrThrow;
                        str = query.getString(columnIndexOrThrow);
                    }
                    videoAudioItem.setOriginalVideoPath(str);
                    videoAudioItem.setDateTaken(query.getLong(columnIndexOrThrow2));
                    videoAudioItem.setId(query.getInt(columnIndexOrThrow3));
                    if (query.isNull(columnIndexOrThrow4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow4);
                    }
                    videoAudioItem.setZhName(str2);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    videoAudioItem.setChName(str3);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    videoAudioItem.setEnName(str4);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    videoAudioItem.setIconUrl(str5);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow8);
                    }
                    videoAudioItem.setFilePath(str6);
                    videoAudioItem.setSongType(query.getInt(columnIndexOrThrow9));
                    if (query.isNull(columnIndexOrThrow10)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow10);
                    }
                    videoAudioItem.setVersion(str7);
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    videoAudioItem.setUpdateTime(str8);
                    videoAudioItem.setBuiltin(query.getInt(columnIndexOrThrow12));
                    videoAudioItem.setTimeSecondLength(query.getInt(columnIndexOrThrow13));
                    videoAudioItem.setDownloadState(query.getInt(i2));
                    videoAudioItem.setSongId(query.getInt(columnIndexOrThrow15));
                    arrayList.add(videoAudioItem);
                    columnIndexOrThrow2 = columnIndexOrThrow2;
                    columnIndexOrThrow15 = columnIndexOrThrow15;
                    columnIndexOrThrow = i;
                    columnIndexOrThrow13 = columnIndexOrThrow13;
                    columnIndexOrThrow12 = columnIndexOrThrow12;
                    i2 = i2;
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

    @Override // com.oplus.aiunit.vision.rbn
    public final int k(String str) {
        RoomDatabase roomDatabase = this.f12046a;
        roomDatabase.assertNotSuspendingTransaction();
        vbn vbn = this.d;
        SupportSQLiteStatement acquire = vbn.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            vbn.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final List<Long> o(List<VideoAudioItem> list) {
        RoomDatabase roomDatabase = this.f12046a;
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
    public final long r(VideoAudioItem videoAudioItem) {
        VideoAudioItem videoAudioItem2 = videoAudioItem;
        RoomDatabase roomDatabase = this.f12046a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(videoAudioItem2);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final int s(Item item) {
        VideoAudioItem videoAudioItem = (VideoAudioItem) item;
        RoomDatabase roomDatabase = this.f12046a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handle = this.c.handle(videoAudioItem) + 0;
            roomDatabase.setTransactionSuccessful();
            return handle;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.rbn
    public final VideoAudioItem v(String str) {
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
        int columnIndexOrThrow14;
        VideoAudioItem videoAudioItem;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM resource_video_audio WHERE original_video_path LIKE ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f12046a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "original_video_path");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "date_taken");
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "_id");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "zh_name");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "ch_name");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "en_name");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "icon_url");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "song_type");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "version");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, AppIds.UPDATE_TIME);
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "is_builtin");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "time_length");
            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            roomSQLiteQuery = acquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = acquire;
        }
        try {
            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "song_id");
            if (query.moveToFirst()) {
                VideoAudioItem videoAudioItem2 = new VideoAudioItem();
                if (query.isNull(columnIndexOrThrow)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow);
                }
                videoAudioItem2.setOriginalVideoPath(str2);
                videoAudioItem2.setDateTaken(query.getLong(columnIndexOrThrow2));
                videoAudioItem2.setId(query.getInt(columnIndexOrThrow3));
                if (query.isNull(columnIndexOrThrow4)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow4);
                }
                videoAudioItem2.setZhName(str3);
                if (query.isNull(columnIndexOrThrow5)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow5);
                }
                videoAudioItem2.setChName(str4);
                if (query.isNull(columnIndexOrThrow6)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow6);
                }
                videoAudioItem2.setEnName(str5);
                if (query.isNull(columnIndexOrThrow7)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow7);
                }
                videoAudioItem2.setIconUrl(str6);
                if (query.isNull(columnIndexOrThrow8)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow8);
                }
                videoAudioItem2.setFilePath(str7);
                videoAudioItem2.setSongType(query.getInt(columnIndexOrThrow9));
                if (query.isNull(columnIndexOrThrow10)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow10);
                }
                videoAudioItem2.setVersion(str8);
                if (query.isNull(columnIndexOrThrow11)) {
                    str9 = null;
                } else {
                    str9 = query.getString(columnIndexOrThrow11);
                }
                videoAudioItem2.setUpdateTime(str9);
                videoAudioItem2.setBuiltin(query.getInt(columnIndexOrThrow12));
                videoAudioItem2.setTimeSecondLength(query.getInt(columnIndexOrThrow13));
                videoAudioItem2.setDownloadState(query.getInt(columnIndexOrThrow14));
                videoAudioItem2.setSongId(query.getInt(columnIndexOrThrow15));
                videoAudioItem = videoAudioItem2;
            } else {
                videoAudioItem = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return videoAudioItem;
        } catch (Throwable th3) {
            th = th3;
            query.close();
            roomSQLiteQuery.release();
            throw th;
        }
    }
}
