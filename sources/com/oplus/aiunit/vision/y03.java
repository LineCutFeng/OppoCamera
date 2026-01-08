package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CaptionFontsDao_Impl.java */
/* loaded from: classes11.dex */
public final class y03 implements u03 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f12340a;
    public final v03 b;

    public y03(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f12340a = videoEditorSourceDatabase;
        this.b = new v03(videoEditorSourceDatabase);
        new w03(videoEditorSourceDatabase);
        new x03(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.u03
    public final int a(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f12340a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM caption_fonts WHERE font_id IN (");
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

    @Override // com.oplus.aiunit.vision.u03
    public final List<Long> b(List<CaptionFontItem> list) {
        RoomDatabase roomDatabase = this.f12340a;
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

    @Override // com.oplus.aiunit.vision.u03
    public final CaptionFontItem c(String str) {
        RoomSQLiteQuery roomSQLiteQuery;
        Throwable th;
        CaptionFontItem captionFontItem;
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
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM caption_fonts WHERE font_id = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f12340a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "font_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "font_name_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "font_name_resource_url");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "font_name_resource_local_path");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "font_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "zh_icon_url");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "en_icon_url");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "local_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "updated_date");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "version");
                if (query.moveToFirst()) {
                    CaptionFontItem captionFontItem2 = new CaptionFontItem();
                    captionFontItem2.setId(query.getLong(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow2);
                    }
                    captionFontItem2.setResourceId(str2);
                    if (query.isNull(columnIndexOrThrow3)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow3);
                    }
                    captionFontItem2.setFontNameId(str3);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow4);
                    }
                    captionFontItem2.setFontNameResourceUrl(str4);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow5);
                    }
                    captionFontItem2.setFontNameResourceLocalPath(str5);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow6);
                    }
                    captionFontItem2.setResourceUrl(str6);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow7);
                    }
                    captionFontItem2.setZhIconUrl(str7);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow8);
                    }
                    captionFontItem2.setEnIconUrl(str8);
                    captionFontItem2.setDownloadState(query.getInt(columnIndexOrThrow9));
                    captionFontItem2.setBuiltin(query.getInt(columnIndexOrThrow10));
                    if (query.isNull(columnIndexOrThrow11)) {
                        str9 = null;
                    } else {
                        str9 = query.getString(columnIndexOrThrow11);
                    }
                    captionFontItem2.setLocalPath(str9);
                    captionFontItem2.setUpdatedDate(query.getLong(columnIndexOrThrow12));
                    captionFontItem2.setOrderNum(query.getInt(columnIndexOrThrow13));
                    if (query.isNull(columnIndexOrThrow14)) {
                        str10 = null;
                    } else {
                        str10 = query.getString(columnIndexOrThrow14);
                    }
                    captionFontItem2.setResourceMd5(str10);
                    if (query.isNull(columnIndexOrThrow15)) {
                        str11 = null;
                    } else {
                        str11 = query.getString(columnIndexOrThrow15);
                    }
                    captionFontItem2.setVersion(str11);
                    captionFontItem = captionFontItem2;
                } else {
                    captionFontItem = null;
                }
                query.close();
                roomSQLiteQuery.release();
                return captionFontItem;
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

    @Override // com.oplus.aiunit.vision.u03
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
        String str8;
        int i;
        String str9;
        int i2;
        String str10;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM caption_fonts ORDER BY order_num ASC", 0);
        RoomDatabase roomDatabase = this.f12340a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "font_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "font_name_id");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "font_name_resource_url");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "font_name_resource_local_path");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "font_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "zh_icon_url");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "en_icon_url");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "local_path");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "updated_date");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            roomSQLiteQuery = acquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(query, "version");
                int i3 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    CaptionFontItem captionFontItem = new CaptionFontItem();
                    captionFontItem.setId(query.getLong(columnIndexOrThrow));
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    captionFontItem.setResourceId(str);
                    if (query.isNull(columnIndexOrThrow3)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow3);
                    }
                    captionFontItem.setFontNameId(str2);
                    if (query.isNull(columnIndexOrThrow4)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow4);
                    }
                    captionFontItem.setFontNameResourceUrl(str3);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow5);
                    }
                    captionFontItem.setFontNameResourceLocalPath(str4);
                    if (query.isNull(columnIndexOrThrow6)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow6);
                    }
                    captionFontItem.setResourceUrl(str5);
                    if (query.isNull(columnIndexOrThrow7)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow7);
                    }
                    captionFontItem.setZhIconUrl(str6);
                    if (query.isNull(columnIndexOrThrow8)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow8);
                    }
                    captionFontItem.setEnIconUrl(str7);
                    captionFontItem.setDownloadState(query.getInt(columnIndexOrThrow9));
                    captionFontItem.setBuiltin(query.getInt(columnIndexOrThrow10));
                    if (query.isNull(columnIndexOrThrow11)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow11);
                    }
                    captionFontItem.setLocalPath(str8);
                    columnIndexOrThrow12 = columnIndexOrThrow12;
                    captionFontItem.setUpdatedDate(query.getLong(columnIndexOrThrow12));
                    captionFontItem.setOrderNum(query.getInt(columnIndexOrThrow13));
                    if (query.isNull(i3)) {
                        i = columnIndexOrThrow;
                        str9 = null;
                    } else {
                        i = columnIndexOrThrow;
                        str9 = query.getString(i3);
                    }
                    captionFontItem.setResourceMd5(str9);
                    if (query.isNull(columnIndexOrThrow15)) {
                        i2 = columnIndexOrThrow15;
                        str10 = null;
                    } else {
                        i2 = columnIndexOrThrow15;
                        str10 = query.getString(columnIndexOrThrow15);
                    }
                    captionFontItem.setVersion(str10);
                    arrayList.add(captionFontItem);
                    columnIndexOrThrow15 = i2;
                    columnIndexOrThrow = i;
                    i3 = i3;
                    columnIndexOrThrow3 = columnIndexOrThrow3;
                    columnIndexOrThrow13 = columnIndexOrThrow13;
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

    @Override // com.oplus.aiunit.vision.u03
    public final long e(CaptionFontItem captionFontItem) {
        RoomDatabase roomDatabase = this.f12340a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(captionFontItem);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
