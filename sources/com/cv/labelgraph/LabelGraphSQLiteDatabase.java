package com.cv.labelgraph;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: LabelGraphSQLiteDatabase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH ¨\u0006\u000b"}, d2 = {"Lcom/cv/labelgraph/LabelGraphSQLiteDatabase;", "", "()V", "openDatabase", "Lnet/sqlcipher/database/SQLiteDatabase;", "context", "Landroid/content/Context;", "path", "", "factory", "Lnet/sqlcipher/database/SQLiteDatabase$CursorFactory;", "database_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LabelGraphSQLiteDatabase {
    public static final LabelGraphSQLiteDatabase INSTANCE = new LabelGraphSQLiteDatabase();

    static {
        try {
            Result.Companion companion = Result.Companion;
            System.loadLibrary("sqlcipher");
            System.loadLibrary("cv_label_graph");
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
    }

    private LabelGraphSQLiteDatabase() {
    }

    public final native SQLiteDatabase openDatabase(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory);
}
