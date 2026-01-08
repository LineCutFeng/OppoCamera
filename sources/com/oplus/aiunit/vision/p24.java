package com.oplus.aiunit.vision;

import android.view.KeyEvent;
import android.view.View;
import com.oplus.aiunit.vision.q24;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class p24 implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q24 f8318a;

    public /* synthetic */ p24(q24 q24) {
        this.f8318a = q24;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        q24 q24 = this.f8318a;
        Intrinsics.checkNotNullParameter(q24, "this$0");
        q24.a aVar = q24.b;
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(keyEvent);
        aVar.onKey(view, i, keyEvent);
        return false;
    }
}
