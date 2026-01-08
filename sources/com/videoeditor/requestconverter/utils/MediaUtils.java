package com.videoeditor.requestconverter.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.yxh;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* loaded from: classes4.dex */
public class MediaUtils {
    private static final String TAG = "MediaUtils";

    public static int getIdByMediaStore(Context context, Uri uri, String str) {
        Cursor cursor;
        String str2 = TAG;
        Debugger.i(str2, "getIdByMediaStore start uri:" + uri + " filePath:" + str);
        int i = -1;
        if (uri == null || context == null) {
            Debugger.i(str2, "getIdByMediaStore param invalid");
            return -1;
        }
        if (TextUtil.isEmpty(str)) {
            cursor = context.getContentResolver().query(uri, new String[]{"_id"}, null, null, null);
        } else {
            cursor = context.getContentResolver().query(uri, new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        }
        if (cursor == null || !cursor.moveToFirst()) {
            Debugger.i(str2, "getIdByMediaStore cursor == null or cursor is empty");
        } else {
            int columnIndex = cursor.getColumnIndex("_id");
            if (columnIndex >= 0) {
                i = cursor.getInt(columnIndex);
            } else {
                Debugger.i(str2, "getIdByMediaStore index:" + columnIndex + " < 0");
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        Debugger.i(str2, "getIdByMediaStore to return id:" + i);
        return i;
    }

    public static boolean isValidUri(String str) {
        boolean z = false;
        if (!(str == null || str.length() == 0)) {
            try {
                if (Uri.parse(str) != null) {
                    z = true;
                }
            } catch (Exception e) {
                String str2 = TAG;
                Debugger.d(str2, "isValidUri e:" + e.getMessage());
            }
            if (!z) {
                String str3 = TAG;
                Debugger.d(str3, "isValidUri. " + str + " is not a valid Uri");
            }
        }
        return z;
    }

    public static void printCursorColumn(Cursor cursor, String str) {
        if (cursor == null || str == null) {
            Debugger.i(TAG, "printCursorColumn >>>. param invalid");
            return;
        }
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            Debugger.i(TAG, "printCursorColumn >>>. index < 0");
            return;
        }
        int type = cursor.getType(columnIndex);
        String str2 = TAG;
        Debugger.i(str2, "printCursorColumn >>>. type:" + type);
        if (type == 1) {
            StringBuilder a2 = yxh.a("printCursorColumn >>> ", str, EventType.EventAssociationExtra.JOINT);
            a2.append(cursor.getInt(columnIndex));
            Debugger.i(str2, a2.toString());
        } else if (type == 2) {
            StringBuilder a3 = yxh.a("printCursorColumn >>> ", str, EventType.EventAssociationExtra.JOINT);
            a3.append(cursor.getFloat(columnIndex));
            Debugger.i(str2, a3.toString());
        } else if (type == 3) {
            StringBuilder a4 = yxh.a("printCursorColumn >>> ", str, EventType.EventAssociationExtra.JOINT);
            a4.append(cursor.getString(columnIndex));
            Debugger.i(str2, a4.toString());
        }
    }

    public static void printUriColumns(Context context, Uri uri) {
        String str = TAG;
        Debugger.i(str, "printUriColumns start uri:" + uri);
        if (context == null || uri == null) {
            Debugger.i(str, "printUriColumns param invalid");
            return;
        }
        Cursor query = context.getContentResolver().query(uri, null, null, null, null);
        if (query == null || !query.moveToFirst()) {
            Debugger.i(str, "printUriColumns cursor == null or cursor is empty");
        } else {
            String[] columnNames = query.getColumnNames();
            if (columnNames != null) {
                for (String str2 : columnNames) {
                    printCursorColumn(query, str2);
                }
            } else {
                Debugger.i(str, "printUriColumns columns == null");
            }
        }
        Debugger.i(TAG, "printUriColumns end");
        if (query != null) {
            query.close();
        }
    }
}
