package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.split.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelfSplitter.kt */
@SourceDebugExtension({"SMAP\nSelfSplitter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfSplitter.kt\ncom/oplus/gallery/foundation/ui/split/SelfSplitter$multiWindowTrigger$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
/* loaded from: classes9.dex */
public final class dvj extends Lambda implements Function0<tdd> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dvj(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final tdd invoke() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(new tdd());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (tdd) obj;
    }
}
