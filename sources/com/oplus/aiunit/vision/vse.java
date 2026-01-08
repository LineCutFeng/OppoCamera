package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParametricProjectDataHelper.kt */
/* loaded from: classes8.dex */
public final class vse extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
    final /* synthetic */ List<String> $existFilePathList;
    final /* synthetic */ String $fileColumns;

    /* compiled from: ParametricProjectDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $batchFilePaths;
        final /* synthetic */ List<String> $existFilePathList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<String> list, List<String> list2) {
            super(0);
            this.$batchFilePaths = list;
            this.$existFilePathList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("filterExistData, batch=");
            nd5.a(this.$batchFilePaths, sb, ", exist=");
            return dic.a(this.$existFilePathList, sb);
        }
    }

    /* compiled from: ParametricProjectDataHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ List<String> $batchFilePaths;
        final /* synthetic */ List<String> $existFilePathList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, List<String> list2) {
            super(0);
            this.$batchFilePaths = list;
            this.$existFilePathList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("filterExistData, batch=");
            nd5.a(this.$batchFilePaths, sb, ", exist=");
            return dic.a(this.$existFilePathList, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vse(String str, List<String> list) {
        super(1);
        this.$fileColumns = str;
        this.$existFilePathList = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke((List<String>) list);
    }

    public final List<String> invoke(List<String> list) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "batchFilePaths");
        wse wse = wse.f11839a;
        String str = this.$fileColumns;
        List<String> list2 = this.$existFilePathList;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 35;
            aVar.f = new String[]{str};
            aVar.g = m65.E(str, list);
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    list2.add(string);
                }
                kg8.i("ParametricProjectDataHelper", new a(list, list2), 2);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("ParametricProjectDataHelper", "filterExistData, cursor is null!", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("ParametricProjectDataHelper", "filterExistData, query failed! error=", r1);
        }
        kg8.i("ParametricProjectDataHelper", new b(list, this.$existFilePathList), 2);
        return CollectionsKt.emptyList();
    }
}
