package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.component.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class c2d extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c2d(f fVar) {
        super(1);
        this.this$0 = fVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        f fVar = this.this$0;
        fVar.getClass();
        fVar.f.invoke(new NotificationAction.g(null, null, true, i, null, null, null, 115));
    }
}
