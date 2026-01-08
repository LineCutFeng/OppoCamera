package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorMediaDBOperation.kt */
/* loaded from: classes8.dex */
public final class wwj extends mz1<String> {
    public final /* synthetic */ List<String> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwj(List list, ArrayList arrayList) {
        super(list, 999);
        this.d = arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "items");
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT senior_media._data");
        StringBuilder sb2 = new StringBuilder(" FROM senior_media INNER JOIN local_media ON ");
        sb2.append((CharSequence) vxb.i());
        sb2.append(" = ");
        sb2.append((CharSequence) vxb.e());
        sb.append((CharSequence) sb2);
        sb.append(" WHERE senior_media._data IN (");
        for (String str : list) {
            mu4.c(sb, "'", str, "',");
        }
        if (!list.isEmpty()) {
            k35.b(sb, -1);
        }
        ydo.a(sb, ")", " AND ", "version", " != ");
        sb.append(2);
        List<String> list2 = this.d;
        try {
            Result.Companion companion = Result.Companion;
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new e93();
            aVar.f = sb.toString();
            Unit unit = null;
            aVar.g = null;
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    ArrayList arrayList = new ArrayList();
                    CloseableKt.closeFinally(cursor2, null);
                    return arrayList;
                }
                while (cursor3.moveToNext()) {
                    String string = cursor3.getString(0);
                    Intrinsics.checkNotNull(string);
                    list2.add(string);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.K("SeniorMediaDBOperation", "queryBatchMarkUserAttentionNeedUpdate, Exception =", r5);
        }
        return CollectionsKt.emptyList();
    }
}
