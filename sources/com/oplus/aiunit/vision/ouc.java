package com.oplus.aiunit.vision;

import android.database.AbstractCursor;
import java.util.HashMap;

/* compiled from: MemoriesNameCursor.java */
/* loaded from: classes8.dex */
public final class ouc extends AbstractCursor {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, String> f8229a = new HashMap<>();

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final String[] getColumnNames() {
        return new String[]{"memories_title", "memories_sub_title"};
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final int getCount() {
        return !this.f8229a.isEmpty() ? 1 : 0;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final double getDouble(int i) {
        return 0.0d;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final float getFloat(int i) {
        return 0.0f;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final int getInt(int i) {
        return 0;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final long getLong(int i) {
        return 0;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final short getShort(int i) {
        return 0;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final String getString(int i) {
        if (i >= 2) {
            return null;
        }
        return this.f8229a.get(getColumnName(i));
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final boolean isNull(int i) {
        return false;
    }
}
