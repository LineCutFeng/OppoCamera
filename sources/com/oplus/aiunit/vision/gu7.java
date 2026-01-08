package com.oplus.aiunit.vision;

import android.util.Log;
import java.io.BufferedWriter;
import java.io.FileWriter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileChannel.kt */
/* loaded from: classes9.dex */
public final class gu7 extends Lambda implements Function0<Result<? extends Unit>> {
    final /* synthetic */ Function0<Result<Unit>> $createFile;
    final /* synthetic */ du7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gu7(du7 du7, Function0<Result<Unit>> function0) {
        super(0);
        this.this$0 = du7;
        this.$createFile = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
        return Result.m98boximpl(m49invoked1pmJ48());
    }

    /* renamed from: invoke-d1pmJ48  reason: not valid java name */
    public final Object m49invoked1pmJ48() {
        Object obj;
        du7 du7 = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            du7.h = new BufferedWriter(new FileWriter(du7.g, true), 1048576);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Function0<Result<Unit>> function0 = this.$createFile;
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            function0.invoke();
            Log.e("FileChannel", "[operateFileAndWriterIfNeed] mCurrentWriter is null, errorMsg : " + r1.getMessage());
        }
        return obj;
    }
}
