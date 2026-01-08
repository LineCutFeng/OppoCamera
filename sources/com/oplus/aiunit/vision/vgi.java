package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.database.MatrixCursor;
import kotlin.Unit;

/* compiled from: RecommendCache.kt */
/* loaded from: classes9.dex */
public final class vgi {

    /* renamed from: a  reason: collision with root package name */
    public MatrixCursor f11254a;
    public MatrixCursor b;
    public MatrixCursor c;
    public MatrixCursor d;
    public MatrixCursor e;
    public MatrixCursor f;
    public MatrixCursor g;
    public MatrixCursor h;

    public static MatrixCursor a(MatrixCursor matrixCursor) {
        MatrixCursor matrixCursor2;
        if (matrixCursor == null || matrixCursor.getCount() == 0) {
            return null;
        }
        synchronized (matrixCursor) {
            String[] columnNames = matrixCursor.getColumnNames();
            int count = matrixCursor.getCount();
            int columnCount = matrixCursor.getColumnCount();
            matrixCursor2 = new MatrixCursor(columnNames, count);
            matrixCursor.moveToFirst();
            do {
                MatrixCursor.RowBuilder newRow = matrixCursor2.newRow();
                for (int i = 0; i < columnCount; i++) {
                    newRow.add(matrixCursor.getString(i));
                }
            } while (matrixCursor.moveToNext());
        }
        return matrixCursor2;
    }

    public static MatrixCursor b(MatrixCursor matrixCursor, Cursor cursor) {
        MatrixCursor a2 = a(matrixCursor);
        if (cursor != null) {
            synchronized (cursor) {
                cursor.close();
                Unit unit = Unit.INSTANCE;
            }
        }
        return a2;
    }
}
