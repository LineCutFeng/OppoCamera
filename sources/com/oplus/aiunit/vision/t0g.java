package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class t0g implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f10166a;

    public /* synthetic */ t0g(b bVar) {
        this.f10166a = bVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        b bVar = this.f10166a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        kg8.c("PhotoLnSViewModel", 3, new m1g(booleanValue));
        if (booleanValue) {
            bVar.k = Long.valueOf(System.currentTimeMillis());
            Intrinsics.checkNotNullParameter("isOliveLongPressHandlingObserver", TypedValues.TransitionType.S_FROM);
            kg8.c("PhotoLnSViewModel", 3, new s1g(0.0f, "isOliveLongPressHandlingObserver"));
            bd2.f(bVar.v, Float.valueOf(0.0f));
        }
    }
}
