package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.l9j;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxDataHelper.kt */
/* loaded from: classes8.dex */
public final class m9j extends Lambda implements Function1<List<? extends Integer>, List<? extends Integer>> {
    final /* synthetic */ l9j.a $safeBoxTaskInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m9j(l9j.a aVar) {
        super(1);
        this.$safeBoxTaskInfo = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends Integer> invoke(List<? extends Integer> list) {
        return invoke((List<Integer>) list);
    }

    public final List<Integer> invoke(List<Integer> list) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "batchIds");
        l9j l9j = l9j.f6673a;
        l9j.a aVar = this.$safeBoxTaskInfo;
        try {
            Result.Companion companion = Result.Companion;
            Cursor a2 = l9j.a(l9j, list);
            if (a2 != null) {
                Cursor cursor = a2;
                l9j.b(l9j, cursor, aVar);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kk.c("getBatchFilePathFromMediaIds, thr = ", r3, "SafeBoxDataHelper", null);
        }
        return CollectionsKt.emptyList();
    }
}
