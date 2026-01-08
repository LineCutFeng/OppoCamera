package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.yce;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonFileAccessor.kt */
/* loaded from: classes9.dex */
public final class pdb {

    /* compiled from: JsonFileAccessor.kt */
    /* loaded from: classes9.dex */
    public static class a {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Boolean] */
    public static ArrayList a(Class cls, String str) {
        Object obj;
        Throwable th;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(cls, "classType");
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            yce.a aVar = new yce.a();
            aVar.a(str);
            yce yce = new yce(aVar);
            ut7 j = ut7.j();
            Context context = zt4.f13129a;
            Throwable th2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            InputStream a2 = j.a(context, yce);
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                InputStreamReader inputStreamReader = new InputStreamReader(a2, StandardCharsets.UTF_8);
                try {
                    char[] cArr = new char[512];
                    StringBuilder sb = new StringBuilder();
                    for (int read = inputStreamReader.read(cArr); read > 0; read = inputStreamReader.read(cArr)) {
                        sb.append(cArr, 0, read);
                    }
                    Object[] objArr = (Object[]) ydb.c(sb.toString(), cls);
                    if (objArr != null) {
                        Intrinsics.checkNotNull(objArr);
                        th = Boolean.valueOf(CollectionsKt.addAll(arrayList, objArr));
                    } else {
                        th = null;
                    }
                    th2 = th;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            obj = Result.m99constructorimpl(th2);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.o("JsonFileAccessor", "loadData exception, filePath=" + str, r8);
        }
        return arrayList;
    }

    /* JADX INFO: finally extract failed */
    public static void b(String str, List list) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(list, "itemList");
        String h = ydb.h(list);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        try {
            Result.Companion companion = Result.Companion;
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
            try {
                outputStreamWriter.write(h);
                outputStreamWriter.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamWriter, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStreamWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.K("JsonFileAccessor", "saveData exception, filePath=" + str, r4);
        }
    }
}
