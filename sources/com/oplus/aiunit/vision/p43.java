package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CaptionStylesDao_Impl.java */
/* loaded from: classes11.dex */
public final class p43 implements l43 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f8334a;
    public final m43 b;

    public p43(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f8334a = videoEditorSourceDatabase;
        this.b = new m43(videoEditorSourceDatabase);
        new n43(videoEditorSourceDatabase);
        new o43(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.l43
    public final int a(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f8334a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM caption_styles WHERE style_id IN (");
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

    @Override // com.oplus.aiunit.vision.l43
    public final List<Long> b(List<CaptionStyleItem> list) {
        RoomDatabase roomDatabase = this.f8334a;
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

    @Override // com.oplus.aiunit.vision.l43
    public final ArrayList c() {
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i;
        String str8;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM caption_styles ORDER BY order_num ASC", 0);
        RoomDatabase roomDatabase = this.f8334a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, MapBundleKey.MapObjKey.OBJ_STYLE_ID);
            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "style_url");
            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "zh_icon_url");
            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_icon_url");
            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "local_path");
            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "updated_date");
            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "font_id");
            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "version");
            roomSQLiteQuery = acquire;
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = acquire;
        }
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                CaptionStyleItem captionStyleItem = new CaptionStyleItem();
                captionStyleItem.setId(query.getLong(columnIndexOrThrow));
                if (query.isNull(columnIndexOrThrow2)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow2);
                }
                captionStyleItem.setResourceId(str);
                if (query.isNull(columnIndexOrThrow3)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow3);
                }
                captionStyleItem.setResourceUrl(str2);
                if (query.isNull(columnIndexOrThrow4)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow4);
                }
                captionStyleItem.setZhIconUrl(str3);
                if (query.isNull(columnIndexOrThrow5)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow5);
                }
                captionStyleItem.setEnIconUrl(str4);
                captionStyleItem.setDownloadState(query.getInt(columnIndexOrThrow6));
                captionStyleItem.setBuiltin(query.getInt(columnIndexOrThrow7));
                if (query.isNull(columnIndexOrThrow8)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow8);
                }
                captionStyleItem.setLocalPath(str5);
                captionStyleItem.setUpdatedDate(query.getLong(columnIndexOrThrow9));
                captionStyleItem.setOrderNum(query.getInt(columnIndexOrThrow10));
                if (query.isNull(columnIndexOrThrow11)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow11);
                }
                captionStyleItem.setResourceMd5(str6);
                columnIndexOrThrow12 = columnIndexOrThrow12;
                if (query.isNull(columnIndexOrThrow12)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow12);
                }
                captionStyleItem.setFontId(str7);
                columnIndexOrThrow13 = columnIndexOrThrow13;
                if (query.isNull(columnIndexOrThrow13)) {
                    i = columnIndexOrThrow;
                    str8 = null;
                } else {
                    i = columnIndexOrThrow;
                    str8 = query.getString(columnIndexOrThrow13);
                }
                captionStyleItem.setVersion(str8);
                arrayList.add(captionStyleItem);
                columnIndexOrThrow = i;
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

    @Override // com.oplus.aiunit.vision.l43
    public final long d(CaptionStyleItem captionStyleItem) {
        RoomDatabase roomDatabase = this.f8334a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(captionStyleItem);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.l43
    public final CaptionStyleItem e(String str) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        CaptionStyleItem captionStyleItem;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM caption_styles WHERE style_id = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f8334a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, MapBundleKey.MapObjKey.OBJ_STYLE_ID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "style_url");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "zh_icon_url");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "en_icon_url");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "local_path");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "updated_date");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "font_id");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "version");
            if (query.moveToFirst()) {
                captionStyleItem = new CaptionStyleItem();
                roomSQLiteQuery = acquire;
                try {
                    captionStyleItem.setId(query.getLong(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow2);
                    }
                    captionStyleItem.setResourceId(str2);
                    if (query.isNull(columnIndexOrThrow3)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow3);
                    }
                    captionStyleItem.setResourceUrl(str3);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow4);
                    }
                    captionStyleItem.setZhIconUrl(str4);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow5);
                    }
                    captionStyleItem.setEnIconUrl(str5);
                    captionStyleItem.setDownloadState(query.getInt(columnIndexOrThrow6));
                    captionStyleItem.setBuiltin(query.getInt(columnIndexOrThrow7));
                    if (query.isNull(columnIndexOrThrow8)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow8);
                    }
                    captionStyleItem.setLocalPath(str6);
                    captionStyleItem.setUpdatedDate(query.getLong(columnIndexOrThrow9));
                    captionStyleItem.setOrderNum(query.getInt(columnIndexOrThrow10));
                    if (query.isNull(columnIndexOrThrow11)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow11);
                    }
                    captionStyleItem.setResourceMd5(str7);
                    if (query.isNull(columnIndexOrThrow12)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow12);
                    }
                    captionStyleItem.setFontId(str8);
                    if (query.isNull(columnIndexOrThrow13)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow13);
                    }
                    captionStyleItem.setVersion(str9);
                } catch (Throwable th2) {
                    th = th2;
                    query.close();
                    roomSQLiteQuery.release();
                    throw th;
                }
            } else {
                roomSQLiteQuery = acquire;
                captionStyleItem = null;
            }
            query.close();
            roomSQLiteQuery.release();
            return captionStyleItem;
        } catch (Throwable th3) {
            th = th3;
            roomSQLiteQuery = acquire;
        }
    }
}
