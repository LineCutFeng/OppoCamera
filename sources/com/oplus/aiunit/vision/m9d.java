package com.oplus.aiunit.vision;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoveToCardCaseAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class m9d extends gxc<Unit> {
    public y53 i;
    public List<fue> j = CollectionsKt.emptyList();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m9d(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference weakReference;
        Unit unit;
        y53 y53;
        Map<String, Object> map = this.b;
        Object obj = map.get("fragment_ref");
        List<fue> list = null;
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("MoveToCardCaseAlbumOperation", "onCheckAndPrepare, currentFragmentRef is null", null);
            return false;
        }
        Object obj2 = map.get("movable_count_set");
        if (obj2 instanceof y53) {
            y53 = (y53) obj2;
        } else {
            y53 = null;
        }
        this.i = y53;
        if (y53 == null) {
            kg8.o("MoveToCardCaseAlbumOperation", "onCheckAndPrepare, movableCountSet is null", null);
            return false;
        }
        Object obj3 = map.get("movable_paths");
        if (obj3 instanceof List) {
            list = (List) obj3;
        }
        if (list == null) {
            return true;
        }
        this.j = list;
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Object obj;
        y53 y53 = this.i;
        if (y53 != null) {
            b63 b63 = b63.f2224a;
            List<fue> list = this.j;
            b63.getClass();
            Intrinsics.checkNotNullParameter(y53, "countSet");
            Intrinsics.checkNotNullParameter(list, "paths");
            s6o.b();
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                List<fue> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (fue fue : list2) {
                    String str = fue.b;
                    Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                pnn.a(context, "CardCaseDataOperationApi");
                ArrayList arrayList3 = new ArrayList();
                b63.a(arrayList3, arrayList2);
                if (arrayList3.isEmpty()) {
                    kg8.c("CardCaseDataOperationApi", 3, new e63(currentTimeMillis));
                } else {
                    kg8.c("CardCaseDataOperationApi", 3, new f63(arrayList3));
                    kg8.c("CardCaseDataOperationApi", 3, new g63(b63.b(arrayList3), currentTimeMillis));
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.l("CardCaseDataOperationApi", 3, "moveToCardCase", r2);
                pnn.b();
            }
            if (Result.m106isSuccessimpl(obj)) {
                Unit unit = (Unit) obj;
                pnn.b();
            }
            b63 b632 = b63.f2224a;
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
