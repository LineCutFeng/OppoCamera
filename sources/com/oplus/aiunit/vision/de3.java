package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class de3 {
    public static HandlerThread a(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return handlerThread;
    }

    public static boolean b(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        supportSQLiteDatabase.query(str).close();
        return supportSQLiteDatabase.inTransaction();
    }
}
