package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final /* synthetic */ class dv6 implements pc3, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorTransformVM f3435a;

    public dv6(EditorTransformVM editorTransformVM) {
        this.f3435a = editorTransformVM;
    }

    @Override // com.oplus.aiunit.vision.pc3
    public final void a(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "p0");
        this.f3435a.H(rectF);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pc3) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f3435a, EditorTransformVM.class, "onClipRectChanged", "onClipRectChanged(Landroid/graphics/RectF;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
