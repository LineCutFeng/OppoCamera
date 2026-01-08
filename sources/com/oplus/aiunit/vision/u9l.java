package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlinx.coroutines.flow.Flow;

/* compiled from: StickerCategoryDao_Impl.java */
/* loaded from: classes10.dex */
public final class u9l implements q9l {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f10710a;

    /* compiled from: StickerCategoryDao_Impl.java */
    /* loaded from: classes10.dex */
    public class a implements Callable<List<o9l>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RoomSQLiteQuery f10711a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(RoomSQLiteQuery roomSQLiteQuery) {
            this.f10711a = roomSQLiteQuery;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final List<o9l> call() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            Long l;
            Cursor query = DBUtil.query(u9l.this.f10710a, this.f10711a, false, null);
            try {
                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "category_id");
                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "name");
                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "position");
                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_md5");
                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_url");
                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_md5");
                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_path");
                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "is_valid");
                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "is_new");
                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "request_time");
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    o9l o9l = new o9l();
                    o9l.f7951a = query.getInt(columnIndexOrThrow);
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    o9l.b = str;
                    if (query.isNull(columnIndexOrThrow3)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow3);
                    }
                    o9l.c = str2;
                    o9l.d = query.getInt(columnIndexOrThrow4);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    o9l.e = str3;
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    o9l.f = str4;
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    o9l.g = str5;
                    if (query.isNull(columnIndexOrThrow8)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow8);
                    }
                    o9l.h = str6;
                    if (query.isNull(columnIndexOrThrow9)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow9);
                    }
                    o9l.i = str7;
                    if (query.isNull(columnIndexOrThrow10)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow10);
                    }
                    o9l.j = str8;
                    o9l.k = query.getInt(columnIndexOrThrow11);
                    o9l.l = query.getInt(columnIndexOrThrow12);
                    if (query.isNull(columnIndexOrThrow13)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow13));
                    }
                    o9l.m = l;
                    arrayList = arrayList;
                    arrayList.add(o9l);
                }
                return arrayList;
            } finally {
                query.close();
            }
        }

        @Override // java.lang.Object
        public final void finalize() {
            this.f10711a.release();
        }
    }

    /* compiled from: StickerCategoryDao_Impl.java */
    /* loaded from: classes10.dex */
    public class b implements Callable<v9l> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RoomSQLiteQuery f10712a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(RoomSQLiteQuery roomSQLiteQuery) {
            this.f10712a = roomSQLiteQuery;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARNING: Removed duplicated region for block: B:87:0x01a5 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:6:0x0061, B:7:0x0066, B:9:0x006c, B:11:0x0072, B:13:0x0080, B:16:0x0092, B:18:0x00a3, B:20:0x00a9, B:22:0x00af, B:24:0x00b5, B:26:0x00bb, B:28:0x00c1, B:30:0x00c7, B:32:0x00cd, B:34:0x00d3, B:36:0x00d9, B:38:0x00df, B:40:0x00e5, B:42:0x00ed, B:48:0x0100, B:51:0x0113, B:52:0x0117, B:55:0x0121, B:56:0x0125, B:59:0x0135, B:60:0x0139, B:63:0x0143, B:64:0x0147, B:67:0x0151, B:68:0x0155, B:71:0x015f, B:72:0x0163, B:75:0x016d, B:76:0x0171, B:79:0x017b, B:80:0x017f, B:83:0x0195, B:84:0x019d, B:85:0x019f, B:87:0x01a5, B:90:0x01b4, B:91:0x01b9, B:95:0x01c3), top: B:108:0x0061 }] */
        /* JADX WARNING: Removed duplicated region for block: B:88:0x01b1  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x01b4 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:6:0x0061, B:7:0x0066, B:9:0x006c, B:11:0x0072, B:13:0x0080, B:16:0x0092, B:18:0x00a3, B:20:0x00a9, B:22:0x00af, B:24:0x00b5, B:26:0x00bb, B:28:0x00c1, B:30:0x00c7, B:32:0x00cd, B:34:0x00d3, B:36:0x00d9, B:38:0x00df, B:40:0x00e5, B:42:0x00ed, B:48:0x0100, B:51:0x0113, B:52:0x0117, B:55:0x0121, B:56:0x0125, B:59:0x0135, B:60:0x0139, B:63:0x0143, B:64:0x0147, B:67:0x0151, B:68:0x0155, B:71:0x015f, B:72:0x0163, B:75:0x016d, B:76:0x0171, B:79:0x017b, B:80:0x017f, B:83:0x0195, B:84:0x019d, B:85:0x019f, B:87:0x01a5, B:90:0x01b4, B:91:0x01b9, B:95:0x01c3), top: B:108:0x0061 }] */
        @Override // java.util.concurrent.Callable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.v9l call() {
            /*
            // Method dump skipped, instructions count: 477
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u9l.b.call():java.lang.Object");
        }

        @Override // java.lang.Object
        public final void finalize() {
            this.f10712a.release();
        }
    }

    public u9l(StickerDatabase stickerDatabase) {
        this.f10710a = stickerDatabase;
        new r9l(stickerDatabase);
        new s9l(stickerDatabase);
        new t9l(stickerDatabase);
    }

    /* JADX WARNING: Removed duplicated region for block: B:89:0x01b2 A[Catch: all -> 0x01cc, TryCatch #2 {all -> 0x01cc, blocks: (B:8:0x006e, B:9:0x0073, B:11:0x0079, B:13:0x007f, B:15:0x008d, B:18:0x009f, B:20:0x00b0, B:22:0x00b6, B:24:0x00bc, B:26:0x00c2, B:28:0x00c8, B:30:0x00ce, B:32:0x00d4, B:34:0x00da, B:36:0x00e0, B:38:0x00e6, B:40:0x00ec, B:42:0x00f2, B:44:0x00fa, B:50:0x010d, B:53:0x0120, B:54:0x0124, B:57:0x012e, B:58:0x0132, B:61:0x0142, B:62:0x0146, B:65:0x0150, B:66:0x0154, B:69:0x015e, B:70:0x0162, B:73:0x016c, B:74:0x0170, B:77:0x017a, B:78:0x017e, B:81:0x0188, B:82:0x018c, B:85:0x01a2, B:86:0x01aa, B:87:0x01ac, B:89:0x01b2, B:92:0x01c0, B:93:0x01c5, B:97:0x01cf), top: B:115:0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c0 A[Catch: all -> 0x01cc, TryCatch #2 {all -> 0x01cc, blocks: (B:8:0x006e, B:9:0x0073, B:11:0x0079, B:13:0x007f, B:15:0x008d, B:18:0x009f, B:20:0x00b0, B:22:0x00b6, B:24:0x00bc, B:26:0x00c2, B:28:0x00c8, B:30:0x00ce, B:32:0x00d4, B:34:0x00da, B:36:0x00e0, B:38:0x00e6, B:40:0x00ec, B:42:0x00f2, B:44:0x00fa, B:50:0x010d, B:53:0x0120, B:54:0x0124, B:57:0x012e, B:58:0x0132, B:61:0x0142, B:62:0x0146, B:65:0x0150, B:66:0x0154, B:69:0x015e, B:70:0x0162, B:73:0x016c, B:74:0x0170, B:77:0x017a, B:78:0x017e, B:81:0x0188, B:82:0x018c, B:85:0x01a2, B:86:0x01aa, B:87:0x01ac, B:89:0x01b2, B:92:0x01c0, B:93:0x01c5, B:97:0x01cf), top: B:115:0x006e }] */
    @Override // com.oplus.aiunit.vision.q9l
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.v9l f(int r21) {
        /*
        // Method dump skipped, instructions count: 500
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u9l.f(int):com.oplus.aiunit.vision.v9l");
    }

    @Override // com.oplus.aiunit.vision.q9l
    public final ArrayList g() {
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
        Long l;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM sticker_category ORDER BY position", 0);
        RoomDatabase roomDatabase = this.f10710a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "category_id");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "name");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "position");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "file_url");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "file_md5");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH);
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_url");
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_md5");
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(query, "file_highlight_path");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(query, "is_valid");
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(query, "is_new");
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(query, "request_time");
            roomSQLiteQuery = acquire;
            try {
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    o9l o9l = new o9l();
                    o9l.f7951a = query.getInt(columnIndexOrThrow);
                    if (query.isNull(columnIndexOrThrow2)) {
                        str = null;
                    } else {
                        str = query.getString(columnIndexOrThrow2);
                    }
                    o9l.b = str;
                    if (query.isNull(columnIndexOrThrow3)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(columnIndexOrThrow3);
                    }
                    o9l.c = str2;
                    o9l.d = query.getInt(columnIndexOrThrow4);
                    if (query.isNull(columnIndexOrThrow5)) {
                        str3 = null;
                    } else {
                        str3 = query.getString(columnIndexOrThrow5);
                    }
                    o9l.e = str3;
                    if (query.isNull(columnIndexOrThrow6)) {
                        str4 = null;
                    } else {
                        str4 = query.getString(columnIndexOrThrow6);
                    }
                    o9l.f = str4;
                    if (query.isNull(columnIndexOrThrow7)) {
                        str5 = null;
                    } else {
                        str5 = query.getString(columnIndexOrThrow7);
                    }
                    o9l.g = str5;
                    if (query.isNull(columnIndexOrThrow8)) {
                        str6 = null;
                    } else {
                        str6 = query.getString(columnIndexOrThrow8);
                    }
                    o9l.h = str6;
                    if (query.isNull(columnIndexOrThrow9)) {
                        str7 = null;
                    } else {
                        str7 = query.getString(columnIndexOrThrow9);
                    }
                    o9l.i = str7;
                    if (query.isNull(columnIndexOrThrow10)) {
                        str8 = null;
                    } else {
                        str8 = query.getString(columnIndexOrThrow10);
                    }
                    o9l.j = str8;
                    o9l.k = query.getInt(columnIndexOrThrow11);
                    o9l.l = query.getInt(columnIndexOrThrow12);
                    if (query.isNull(columnIndexOrThrow13)) {
                        l = null;
                    } else {
                        l = Long.valueOf(query.getLong(columnIndexOrThrow13));
                    }
                    o9l.m = l;
                    arrayList = arrayList;
                    arrayList.add(o9l);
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

    @Override // com.oplus.aiunit.vision.q9l
    public final Flow<List<o9l>> l() {
        a aVar = new a(RoomSQLiteQuery.acquire("SELECT * FROM sticker_category ORDER BY position", 0));
        return CoroutinesRoom.createFlow(this.f10710a, false, new String[]{"sticker_category"}, aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:127:0x01d9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01be A[Catch: all -> 0x01eb, TryCatch #2 {all -> 0x01eb, blocks: (B:8:0x0069, B:9:0x006e, B:11:0x0074, B:13:0x007a, B:15:0x0088, B:18:0x009a, B:19:0x00ae, B:21:0x00b4, B:23:0x00ba, B:25:0x00c0, B:27:0x00c6, B:29:0x00cc, B:31:0x00d2, B:33:0x00d8, B:35:0x00de, B:37:0x00e4, B:39:0x00ea, B:41:0x00f0, B:43:0x00f6, B:45:0x00fe, B:51:0x0115, B:54:0x012c, B:55:0x0130, B:58:0x013a, B:59:0x013e, B:62:0x014e, B:63:0x0152, B:66:0x015c, B:67:0x0160, B:70:0x016a, B:71:0x016e, B:74:0x0178, B:75:0x017c, B:78:0x0186, B:79:0x018a, B:82:0x0194, B:83:0x0198, B:86:0x01ae, B:87:0x01b6, B:88:0x01b8, B:90:0x01be, B:93:0x01d4, B:94:0x01d9, B:97:0x01ed), top: B:115:0x0069 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01d4 A[Catch: all -> 0x01eb, TryCatch #2 {all -> 0x01eb, blocks: (B:8:0x0069, B:9:0x006e, B:11:0x0074, B:13:0x007a, B:15:0x0088, B:18:0x009a, B:19:0x00ae, B:21:0x00b4, B:23:0x00ba, B:25:0x00c0, B:27:0x00c6, B:29:0x00cc, B:31:0x00d2, B:33:0x00d8, B:35:0x00de, B:37:0x00e4, B:39:0x00ea, B:41:0x00f0, B:43:0x00f6, B:45:0x00fe, B:51:0x0115, B:54:0x012c, B:55:0x0130, B:58:0x013a, B:59:0x013e, B:62:0x014e, B:63:0x0152, B:66:0x015c, B:67:0x0160, B:70:0x016a, B:71:0x016e, B:74:0x0178, B:75:0x017c, B:78:0x0186, B:79:0x018a, B:82:0x0194, B:83:0x0198, B:86:0x01ae, B:87:0x01b6, B:88:0x01b8, B:90:0x01be, B:93:0x01d4, B:94:0x01d9, B:97:0x01ed), top: B:115:0x0069 }] */
    @Override // com.oplus.aiunit.vision.q9l
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList m() {
        /*
        // Method dump skipped, instructions count: 530
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u9l.m():java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.q9l
    public final Flow<v9l> n(int i) {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM sticker_category WHERE position == ? ORDER BY position ", 1);
        acquire.bindLong(1, (long) i);
        b bVar = new b(acquire);
        return CoroutinesRoom.createFlow(this.f10710a, true, new String[]{"sticker_item", "sticker_category"}, bVar);
    }

    public final void s(ArrayMap<String, ArrayList<StickerItem>> arrayMap) {
        ArrayList<StickerItem> arrayList;
        String str;
        String str2;
        Long l;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Set<String> keySet = arrayMap.keySet();
        if (!keySet.isEmpty()) {
            if (arrayMap.size() > 999) {
                ArrayMap<String, ArrayList<StickerItem>> arrayMap2 = new ArrayMap<>(999);
                int size = arrayMap.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    arrayMap2.put(arrayMap.keyAt(i), arrayMap.valueAt(i));
                    i++;
                    i2++;
                    if (i2 == 999) {
                        s(arrayMap2);
                        arrayMap2 = new ArrayMap<>(999);
                        i2 = 0;
                    }
                }
                if (i2 > 0) {
                    s(arrayMap2);
                    return;
                }
                return;
            }
            StringBuilder newStringBuilder = StringUtil.newStringBuilder();
            newStringBuilder.append("SELECT `id`,`name`,`position`,`category_id`,`request_time`,`file_path`,`file_url`,`file_md5`,`thumbnail_path`,`thumbnail_url`,`thumbnail_md5`,`version`,`is_valid`,`is_new`,`is_build_in`,`download_state`,`display_name` FROM `sticker_item` WHERE `category_id` IN (");
            int size2 = keySet.size();
            StringUtil.appendPlaceholders(newStringBuilder, size2);
            newStringBuilder.append(")");
            RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size2 + 0);
            int i3 = 1;
            for (String str10 : keySet) {
                if (str10 == null) {
                    acquire.bindNull(i3);
                } else {
                    acquire.bindString(i3, str10);
                }
                i3++;
            }
            Cursor query = DBUtil.query(this.f10710a, acquire, false, null);
            try {
                int columnIndex = CursorUtil.getColumnIndex(query, "category_id");
                if (columnIndex != -1) {
                    while (query.moveToNext()) {
                        if (!query.isNull(columnIndex) && (arrayList = arrayMap.get(query.getString(columnIndex))) != null) {
                            StickerItem stickerItem = new StickerItem();
                            stickerItem.setId(query.getInt(0));
                            if (query.isNull(1)) {
                                str = null;
                            } else {
                                str = query.getString(1);
                            }
                            stickerItem.setName(str);
                            stickerItem.setPosition(query.getInt(2));
                            if (query.isNull(3)) {
                                str2 = null;
                            } else {
                                str2 = query.getString(3);
                            }
                            stickerItem.setStickerCategoryId(str2);
                            if (query.isNull(4)) {
                                l = null;
                            } else {
                                l = Long.valueOf(query.getLong(4));
                            }
                            stickerItem.setRequestTime(l);
                            if (query.isNull(5)) {
                                str3 = null;
                            } else {
                                str3 = query.getString(5);
                            }
                            stickerItem.setFilePath(str3);
                            if (query.isNull(6)) {
                                str4 = null;
                            } else {
                                str4 = query.getString(6);
                            }
                            stickerItem.setFileUrl(str4);
                            if (query.isNull(7)) {
                                str5 = null;
                            } else {
                                str5 = query.getString(7);
                            }
                            stickerItem.setFileMd5(str5);
                            if (query.isNull(8)) {
                                str6 = null;
                            } else {
                                str6 = query.getString(8);
                            }
                            stickerItem.setThumbnailPath(str6);
                            if (query.isNull(9)) {
                                str7 = null;
                            } else {
                                str7 = query.getString(9);
                            }
                            stickerItem.setThumbnailUrl(str7);
                            if (query.isNull(10)) {
                                str8 = null;
                            } else {
                                str8 = query.getString(10);
                            }
                            stickerItem.setThumbnailMd5(str8);
                            stickerItem.setVersion(query.getInt(11));
                            stickerItem.setValid(query.getInt(12));
                            stickerItem.setNewData(query.getInt(13));
                            stickerItem.setBuildIn(query.getInt(14));
                            stickerItem.setDownloadState(query.getInt(15));
                            if (query.isNull(16)) {
                                str9 = null;
                            } else {
                                str9 = query.getString(16);
                            }
                            stickerItem.setDisplayName(str9);
                            arrayList.add(stickerItem);
                        }
                    }
                }
            } finally {
                query.close();
            }
        }
    }
}
