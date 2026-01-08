package com.oplus.gallery.business_lib.timeline.view;

import android.os.Looper;
import com.oplus.gallery.business_lib.timeline.view.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncStateHelper.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<a.HandlerC0683a> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a.HandlerC0683a invoke() {
        a aVar = this.this$0;
        Looper looper = a.f.getValue().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return new a.HandlerC0683a(aVar, looper);
    }
}
