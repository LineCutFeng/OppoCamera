package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.aiunit.vision.ho2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class go2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f4675a;
    public final /* synthetic */ ho2.a b;

    public /* synthetic */ go2(Function1 function1, ho2.a aVar) {
        this.f4675a = function1;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1 function1 = this.f4675a;
        Intrinsics.checkNotNullParameter(function1, "$onItemClicked");
        ho2.a aVar = this.b;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        function1.invoke(Integer.valueOf(aVar.b));
    }
}
