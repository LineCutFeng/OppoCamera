package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseActivity.kt */
/* loaded from: classes8.dex */
public final class uk1 extends Lambda implements Function0<String> {
    final /* synthetic */ BaseActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uk1(BaseActivity baseActivity) {
        super(0);
        this.this$0 = baseActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<" + this.this$0.N() + "> decorView ACTION_DOWN and OutOfBounds";
    }
}
