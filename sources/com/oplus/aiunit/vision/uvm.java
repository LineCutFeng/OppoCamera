package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TranslateUtils.kt */
/* loaded from: classes5.dex */
public final class uvm implements c15 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f10998a;
    public final /* synthetic */ String b;

    public uvm(Context context, String str) {
        this.f10998a = context;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.c15
    public final void a() {
        Object obj;
        c0c.a("TranslateUtils", "createTranslateMenu click translate");
        Context context = this.f10998a;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.b;
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            Result.Companion companion = Result.Companion;
            c0c.a("TranslateUtils", "pullTranslateAction supportUnifiedTranslate=" + vvm.f11441a);
            Intent intent = new Intent("oplus.intent.action.UNIFIED_TRANSLATE");
            intent.putExtra("src_text", str);
            intent.putExtra("source_app", context.getPackageName());
            intent.setFlags(268435456);
            context.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            c0c.b("TranslateUtils", "pullTranslatePanel error: " + r4.getMessage());
        }
    }
}
