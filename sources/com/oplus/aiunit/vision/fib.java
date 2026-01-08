package com.oplus.aiunit.vision;

import android.content.Context;
import com.cv.labelgraph.LabelGraphSQLiteDatabase;
import java.io.File;
import java.nio.file.NoSuchFileException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: LabelGraphDatabaseHelper.kt */
@SourceDebugExtension({"SMAP\nLabelGraphDatabaseHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelGraphDatabaseHelper.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/db/LabelGraphDatabaseHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1855#2,2:128\n*S KotlinDebug\n*F\n+ 1 LabelGraphDatabaseHelper.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/db/LabelGraphDatabaseHelper\n*L\n117#1:128,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fib {
    public static void a(LinkedHashSet linkedHashSet) {
        if (!linkedHashSet.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            kg8.F("LabelGraphDatabaseHelper", "loadEngineSo start");
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                File file = new File(str);
                if (file.exists()) {
                    System.load(str);
                } else {
                    throw new NoSuchFileException(file.getPath() + " does not exist!");
                }
            }
            n4c.a(currentTimeMillis, new StringBuilder("loadEngineSo end cost time = "), "LabelGraphDatabaseHelper");
            return;
        }
        throw new NoSuchFileException("soFileList is empty: please check!");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v14, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v15, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final SQLiteDatabase b(qq1 qq1, Context context) {
        Object obj;
        boolean z;
        Object obj2;
        T t;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qq1, "curConfig");
        if (!qq1.i(context) && qq1.j(context) > 0) {
            qq1.a(context);
        }
        if (!qq1.i(context)) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            a(qq1.k(context));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.l("LabelGraphDatabaseHelper", 3, "loadLabelGraphEngineSo", r0);
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return null;
        }
        File databasePath = context.getDatabasePath(qq1.f());
        Intrinsics.checkNotNull(databasePath);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            kg8.b("LabelGraphDatabaseHelper", 3, "openLabelGraphDatabase modelVersion: " + qq1.j(context));
            if (qq1.j(context) > 5) {
                t = SQLiteDatabase.openOrCreateDatabase(databasePath.getPath(), qq1.g(context), (SQLiteDatabase.CursorFactory) null);
            } else {
                t = LabelGraphSQLiteDatabase.INSTANCE.openDatabase(context, databasePath.getPath(), null);
            }
            objectRef.element = t;
            obj2 = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj2);
        if (r7 != null) {
            v83.f("openLabelGraphDatabase ", r7, "LabelGraphDatabaseHelper", 3, null);
        }
        return (SQLiteDatabase) objectRef.element;
    }
}
