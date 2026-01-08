package com.oplus.aiunit.vision;

import android.database.Cursor;

/* compiled from: IncrementCompare.java */
/* loaded from: classes9.dex */
public abstract class j0b {

    /* renamed from: a  reason: collision with root package name */
    public int f5707a;
    public long b;
    public long c;
    public int d;

    public final boolean a(Cursor cursor) {
        if (cursor == null || !cursor.moveToFirst()) {
            return false;
        }
        this.f5707a = cursor.getInt(0);
        this.b = cursor.getLong(1);
        this.c = cursor.getLong(2);
        this.d = cursor.getInt(3);
        return true;
    }
}
