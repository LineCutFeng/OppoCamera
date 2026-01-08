package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.timeline.draw.c;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ImmersiveSlotPresentation.kt */
@SourceDebugExtension({"SMAP\nImmersiveSlotPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/ImmersiveSlotPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
/* loaded from: classes8.dex */
public class gza extends cw1<aza, c> {
    public final String R;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gza(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.R = "TIMELINE.ImmersiveSlotPresentation#" + glb.f4628a;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        return new f77();
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void E(boolean z) {
        super.E(z);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean K() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final boolean L() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.cw1
    public final int R(int i) {
        return bbm.e(Level.DAY, o().getPaddingEnd() + o().getPaddingStart() + i);
    }

    /* renamed from: c0 */
    public c Y() {
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c cVar = new c(context);
        this.d.add(cVar);
        return cVar;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public String m() {
        return this.R;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        glb glb = this.i;
        Intrinsics.checkNotNullParameter(Dispatchers.INSTANCE, "<this>");
        return new aza(glb, null, this.D, BaseLayouter.Q.getValue());
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void w(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final void y(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }
}
