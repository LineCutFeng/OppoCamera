package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.aiunit.vision.du7;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileChannel.kt */
/* loaded from: classes9.dex */
public final class fu7 extends Lambda implements Function0<Result<? extends Unit>> {
    final /* synthetic */ du7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fu7(du7 du7) {
        super(0);
        this.this$0 = du7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
        return Result.m98boximpl(m48invoked1pmJ48());
    }

    /* renamed from: invoke-d1pmJ48  reason: not valid java name */
    public final Object m48invoked1pmJ48() {
        Object obj;
        String str = LocalDateTime.now().format(this.this$0.c) + ".txt";
        du7 du7 = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            du7.f(false);
            du7.g = pmn.d(du7.a(du7) + File.separator + du7.f3418a, str);
            yfa.a(du7.h);
            du7.h = new BufferedWriter(new FileWriter(du7.g, true), 1048576);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        du7 du72 = this.this$0;
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            yfa.a(du72.h);
            du72.d().sendEmptyMessageDelayed(3, 5000);
            du72.e = du7.a.ERROR;
            du72.f(true);
            Log.e("FileChannel", " [operateFileAndWriterIfNeed]  errorMsg : " + r1.getMessage());
        }
        return obj;
    }
}
