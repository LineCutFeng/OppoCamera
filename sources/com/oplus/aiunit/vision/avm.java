package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TransitionDao_Impl.java */
/* loaded from: classes11.dex */
public final class avm implements uum {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f2116a;
    public final vum b;
    public final xum c;

    public avm(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f2116a = videoEditorSourceDatabase;
        this.b = new vum(videoEditorSourceDatabase);
        new wum(videoEditorSourceDatabase);
        this.c = new xum(videoEditorSourceDatabase);
        new yum(videoEditorSourceDatabase);
        new zum(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.uum
    public final int a(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.f2116a;
        roomDatabase.assertNotSuspendingTransaction();
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("DELETE FROM transition WHERE _id IN (");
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

    @Override // com.oplus.aiunit.vision.uum
    public final ArrayList c() {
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
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM transition ORDER BY order_num ASC", 0);
        RoomDatabase roomDatabase = this.f2116a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "name_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "name_url");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "icon_url");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "icon_path");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "resource_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "resource_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                TransitionItem transitionItem = new TransitionItem();
                if (query.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    str = null;
                } else {
                    i = columnIndexOrThrow;
                    str = query.getString(columnIndexOrThrow);
                }
                transitionItem.setId(str);
                if (query.isNull(columnIndexOrThrow2)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow2);
                }
                transitionItem.setNameId(str2);
                if (query.isNull(columnIndexOrThrow3)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow3);
                }
                transitionItem.setNameUrl(str3);
                if (query.isNull(columnIndexOrThrow4)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow4);
                }
                transitionItem.setIconUrl(str4);
                if (query.isNull(columnIndexOrThrow5)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow5);
                }
                transitionItem.setIconPath(str5);
                if (query.isNull(columnIndexOrThrow6)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow6);
                }
                transitionItem.setResourceUrl(str6);
                if (query.isNull(columnIndexOrThrow7)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow7);
                }
                transitionItem.setResourcePath(str7);
                if (query.isNull(columnIndexOrThrow8)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow8);
                }
                transitionItem.setResourceMd5(str8);
                transitionItem.setDownloadState(query.getInt(columnIndexOrThrow9));
                transitionItem.setBuiltin(query.getInt(columnIndexOrThrow10));
                transitionItem.setOrderNum(query.getInt(columnIndexOrThrow11));
                if (query.isNull(columnIndexOrThrow12)) {
                    str9 = null;
                } else {
                    str9 = query.getString(columnIndexOrThrow12);
                }
                transitionItem.setVersion(str9);
                arrayList.add(transitionItem);
                columnIndexOrThrow = i;
            }
            return arrayList;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.uum
    public final TransitionItem getItem(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM transition WHERE _id = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f2116a;
        roomDatabase.assertNotSuspendingTransaction();
        TransitionItem transitionItem = null;
        String str10 = null;
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "name_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "name_url");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "icon_url");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "icon_path");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "resource_url");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "resource_path");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "resource_md5");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "download_state");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "builtin");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "order_num");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "version");
            if (query.moveToFirst()) {
                TransitionItem transitionItem2 = new TransitionItem();
                if (query.isNull(columnIndexOrThrow)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow);
                }
                transitionItem2.setId(str2);
                if (query.isNull(columnIndexOrThrow2)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow2);
                }
                transitionItem2.setNameId(str3);
                if (query.isNull(columnIndexOrThrow3)) {
                    str4 = null;
                } else {
                    str4 = query.getString(columnIndexOrThrow3);
                }
                transitionItem2.setNameUrl(str4);
                if (query.isNull(columnIndexOrThrow4)) {
                    str5 = null;
                } else {
                    str5 = query.getString(columnIndexOrThrow4);
                }
                transitionItem2.setIconUrl(str5);
                if (query.isNull(columnIndexOrThrow5)) {
                    str6 = null;
                } else {
                    str6 = query.getString(columnIndexOrThrow5);
                }
                transitionItem2.setIconPath(str6);
                if (query.isNull(columnIndexOrThrow6)) {
                    str7 = null;
                } else {
                    str7 = query.getString(columnIndexOrThrow6);
                }
                transitionItem2.setResourceUrl(str7);
                if (query.isNull(columnIndexOrThrow7)) {
                    str8 = null;
                } else {
                    str8 = query.getString(columnIndexOrThrow7);
                }
                transitionItem2.setResourcePath(str8);
                if (query.isNull(columnIndexOrThrow8)) {
                    str9 = null;
                } else {
                    str9 = query.getString(columnIndexOrThrow8);
                }
                transitionItem2.setResourceMd5(str9);
                transitionItem2.setDownloadState(query.getInt(columnIndexOrThrow9));
                transitionItem2.setBuiltin(query.getInt(columnIndexOrThrow10));
                transitionItem2.setOrderNum(query.getInt(columnIndexOrThrow11));
                if (!query.isNull(columnIndexOrThrow12)) {
                    str10 = query.getString(columnIndexOrThrow12);
                }
                transitionItem2.setVersion(str10);
                transitionItem = transitionItem2;
            }
            return transitionItem;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final List<Long> o(List<TransitionItem> list) {
        RoomDatabase roomDatabase = this.f2116a;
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
    public final long r(TransitionItem transitionItem) {
        TransitionItem transitionItem2 = transitionItem;
        RoomDatabase roomDatabase = this.f2116a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(transitionItem2);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.aqk
    public final int s(Item item) {
        TransitionItem transitionItem = (TransitionItem) item;
        RoomDatabase roomDatabase = this.f2116a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handle = this.c.handle(transitionItem) + 0;
            roomDatabase.setTransactionSuccessful();
            return handle;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
