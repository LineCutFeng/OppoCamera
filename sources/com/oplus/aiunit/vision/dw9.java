package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HealthDBTableHelper.kt */
@SourceDebugExtension({"SMAP\nHealthDBTableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/health/HealthDBTableHelper$updateDataByManual$2\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,509:1\n37#2,2:510\n*S KotlinDebug\n*F\n+ 1 HealthDBTableHelper.kt\ncom/oplus/gallery/business_lib/model/data/health/HealthDBTableHelper$updateDataByManual$2\n*L\n357#1:510,2\n*E\n"})
/* loaded from: classes8.dex */
public final class dw9 extends mz1<String> {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ long e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dw9(ArrayList arrayList, boolean z, long j) {
        super(arrayList, 400);
        this.d = z;
        this.e = j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "items");
        boolean z = this.d;
        long j = this.e;
        try {
            Result.Companion companion = Result.Companion;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 53;
            aVar.g = m65.G(list.size(), "_data");
            aVar.h = (String[]) list.toArray(new String[0]);
            aVar.f = new s7a(z, j) { // from class: com.oplus.aiunit.vision.cw9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f3018a;
                public final /* synthetic */ long b;

                {
                    this.f3018a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj2) {
                    Void r4 = (Void) obj2;
                    ContentValues contentValues = new ContentValues();
                    tv9.f10545a.getClass();
                    contentValues.put("is_health", Integer.valueOf(this.f3018a ? 1 : 0));
                    contentValues.put("is_manual", (Integer) 1);
                    contentValues.put("manual_date", Long.valueOf(this.b));
                    return contentValues;
                }
            };
            obj = Result.m99constructorimpl(new h6n(aVar).a());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            v83.f("updateDataByManual fail! e: ", r6, "HealthDBTableHelper", 3, null);
        }
        return CollectionsKt.emptyList();
    }
}
