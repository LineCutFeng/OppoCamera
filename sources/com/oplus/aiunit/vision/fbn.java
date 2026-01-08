package com.oplus.aiunit.vision;

import com.oplus.os.OplusBuild;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VersionExt.kt */
@SourceDebugExtension({"SMAP\nVersionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VersionExt.kt\ncom/oplus/gallery/cobox/misc/VersionExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
/* loaded from: classes8.dex */
public final class fbn {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4071a;
    public static final int b;

    static {
        Integer num;
        Integer num2;
        try {
            Result.Companion companion = Result.Companion;
            num = Result.m99constructorimpl(Integer.valueOf(OplusBuild.VERSION.SDK_VERSION));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        f4071a = ((Number) num).intValue();
        try {
            num2 = Result.m99constructorimpl(Integer.valueOf(OplusBuild.VERSION.SDK_SUB_VERSION));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            num2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m105isFailureimpl(num2)) {
            num2 = -1;
        }
        b = ((Number) num2).intValue();
    }
}
