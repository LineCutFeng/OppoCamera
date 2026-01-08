package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CShotDataHelper.kt */
/* loaded from: classes8.dex */
public final class xn2 extends Lambda implements Function1<List<? extends Integer>, List<? extends Integer>> {
    final /* synthetic */ Ref.IntRef $allFilterCount;
    final /* synthetic */ List<Long> $cshotIds;
    final /* synthetic */ List<Integer> $galleryIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xn2(Ref.IntRef intRef, List<Integer> list, List<Long> list2) {
        super(1);
        this.$allFilterCount = intRef;
        this.$galleryIds = list;
        this.$cshotIds = list2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends Integer> invoke(List<? extends Integer> list) {
        return invoke((List<Integer>) list);
    }

    public final List<Integer> invoke(List<Integer> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "batchIds");
        wn2 wn2 = wn2.f11773a;
        Ref.IntRef intRef = this.$allFilterCount;
        List<Integer> list2 = this.$galleryIds;
        List<Long> list3 = this.$cshotIds;
        try {
            Result.Companion companion = Result.Companion;
            wn2.getClass();
            Cursor g = wn2.g(list);
            Unit unit = null;
            if (g != null) {
                Cursor cursor = g;
                intRef.element += wn2.a(wn2, wn2.d(cursor), list2, list3);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.l("CShotDataHelper", 3, "filterAndCollectCShotIds, thr: ", r6);
        }
        return CollectionsKt.emptyList();
    }
}
