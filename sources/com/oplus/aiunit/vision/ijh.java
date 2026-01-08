package com.oplus.aiunit.vision;

import android.widget.PopupWindow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ijh implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5522a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ijh(Object obj, int i) {
        this.f5522a = i;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i = this.f5522a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$tmp0");
                function0.invoke();
                return;
            default:
                yu yuVar = (yu) obj;
                Intrinsics.checkNotNullParameter(yuVar, "this$0");
                yuVar.b = null;
                return;
        }
    }
}
