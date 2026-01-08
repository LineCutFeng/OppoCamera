package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class ffe extends Lambda implements Function0<String> {
    final /* synthetic */ qde $action;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ffe(qde qde, f fVar) {
        super(0);
        this.$action = qde;
        this.this$0 = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Object obj;
        f fVar = this.this$0;
        qde qde = this.$action;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(fVar.d.getResources().getResourceEntryName(qde.f8934a));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        StringBuilder a2 = yxh.a("notifyAction: actionName=", (String) obj, ", invoker = ");
        a2.append(this.$action.b);
        return a2.toString();
    }
}
