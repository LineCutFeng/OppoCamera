package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.strategy.windowstrategy.FailureAction;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowLoadingStrategy.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class i4o implements pum, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c4o f5350a;

    public i4o(c4o c4o) {
        this.f5350a = c4o;
    }

    @Override // com.oplus.aiunit.vision.pum
    public final FailureAction a(q4o q4o) {
        Intrinsics.checkNotNullParameter(q4o, "p0");
        this.f5350a.getClass();
        if (!q4o.d() && q4o.d) {
            return FailureAction.WAIT;
        }
        if (q4o.f.compareTo(q4o.e) > 0) {
            return FailureAction.WAIT;
        }
        return FailureAction.IGNORE;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pum) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f5350a, c4o.class, "doHandleTransitFailure", "doHandleTransitFailure(Lcom/oplus/gallery/photopager/strategy/windowstrategy/WindowStateEvent;)Lcom/oplus/gallery/photopager/strategy/windowstrategy/FailureAction;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
