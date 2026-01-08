package com.oplus.dmp.sdk.search.engine;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.dmp.sdk.common.utils.CursorUtils;
import com.oplus.dmp.sdk.index.config.DataType;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CustomCursor implements Cursor {
    private final Cursor delegated;
    private final int extendIndex;
    private final int hitTermFieldIndex;
    private final int recallTypeStrIndex;
    private final int scoreFieldIndex;

    public CustomCursor(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "delegated");
        this.delegated = cursor;
        this.hitTermFieldIndex = cursor.getColumnIndex(SearchProtocol.HIT_TERMS_FIELD_NAME);
        this.scoreFieldIndex = cursor.getColumnIndex("score");
        this.recallTypeStrIndex = cursor.getColumnIndex(SearchProtocol.RECALL_TYPE_STR);
        this.extendIndex = cursor.getColumnIndex(SearchProtocol.EXTENDS);
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegated.close();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.delegated.copyStringToBuffer(i, charArrayBuffer);
    }

    @Override // android.database.Cursor
    @Deprecated(message = "Deprecated in Java")
    public void deactivate() {
        this.delegated.deactivate();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i) {
        return this.delegated.getBlob(i);
    }

    public final boolean getBoolean(int i) {
        if (this.delegated.getLong(i) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return this.delegated.getColumnCount();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        return this.delegated.getColumnIndex(str);
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        return this.delegated.getColumnIndexOrThrow(str);
    }

    @Override // android.database.Cursor
    public String getColumnName(int i) {
        return this.delegated.getColumnName(i);
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.delegated.getColumnNames();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.delegated.getCount();
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        return this.delegated.getDouble(i);
    }

    public final String getExtend() {
        int i = this.extendIndex;
        if (i == -1) {
            return "";
        }
        return CursorUtils.getValue(this.delegated, DataType.DATA_TYPE_STRING, i).toString();
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return this.delegated.getExtras();
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        return this.delegated.getFloat(i);
    }

    public final int[] getHitTermIds() {
        int i = this.hitTermFieldIndex;
        if (i == -1) {
            return new int[0];
        }
        int[] hitTermIds = CursorUtils.getHitTermIds(this.delegated, i);
        Intrinsics.checkNotNullExpressionValue(hitTermIds, "getHitTermIds(...)");
        return hitTermIds;
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        return this.delegated.getInt(i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        return this.delegated.getLong(i);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return this.delegated.getNotificationUri();
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.delegated.getPosition();
    }

    public final String getRecallTypeStr() {
        int i = this.recallTypeStrIndex;
        if (i == -1) {
            return "";
        }
        return CursorUtils.getValue(this.delegated, DataType.DATA_TYPE_STRING, i).toString();
    }

    public final double getScore() {
        int i = this.scoreFieldIndex;
        if (i == -1) {
            return 0.0d;
        }
        return this.delegated.getDouble(i);
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        return this.delegated.getShort(i);
    }

    @Override // android.database.Cursor
    public String getString(int i) {
        return this.delegated.getString(i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        return this.delegated.getType(i);
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return this.delegated.getWantsAllOnMoveCalls();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return this.delegated.isAfterLast();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return this.delegated.isBeforeFirst();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return this.delegated.isClosed();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.delegated.isFirst();
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.delegated.isLast();
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.delegated.isNull(i);
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return this.delegated.move(i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        return this.delegated.moveToFirst();
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        return this.delegated.moveToLast();
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        return this.delegated.moveToNext();
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        return this.delegated.moveToPosition(i);
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        return this.delegated.moveToPrevious();
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        this.delegated.registerContentObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.delegated.registerDataSetObserver(dataSetObserver);
    }

    @Override // android.database.Cursor
    @Deprecated(message = "Deprecated in Java")
    public boolean requery() {
        return this.delegated.requery();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return this.delegated.respond(bundle);
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
        this.delegated.setExtras(bundle);
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        this.delegated.setNotificationUri(contentResolver, uri);
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        this.delegated.unregisterContentObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.delegated.unregisterDataSetObserver(dataSetObserver);
    }
}
