package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.business_lib.timeline.draw.b;
import com.oplus.gallery.business_lib.timeline.draw.c;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SlotPresentation.kt */
@SourceDebugExtension({"SMAP\nSlotPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/SlotPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1#2:99\n1855#3,2:100\n*S KotlinDebug\n*F\n+ 1 SlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/SlotPresentation\n*L\n72#1:100,2\n*E\n"})
/* loaded from: classes8.dex */
public class fxk extends cw1<e72, c> {
    public final String R;
    public b S;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fxk(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.R = "TIMELINE.SlotPresentation#" + glb.f4628a;
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void A() {
        super.A();
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        b bVar = new b(context, this.i);
        this.d.add(bVar);
        this.S = bVar;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public qna D(jt1<?> jt1, int i, int i2) {
        Intrinsics.checkNotNullParameter(jt1, TypedValues.AttributesType.S_TARGET);
        return new f77();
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
    public int R(int i) {
        return bbm.e(Level.DAY, o().getPaddingEnd() + o().getPaddingStart() + i);
    }

    /* renamed from: c0 */
    public e72 t() {
        return new e72(this.i, (bme) null, this.D, 10);
    }

    /* renamed from: d0 */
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
    public final void w(Canvas canvas) {
        Pair<gam, ? extends is1> pair;
        gam first;
        is1 is1;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Z(canvas);
        Iterator it = T().d.iterator();
        while (it.hasNext()) {
            f95 f95 = (f95) it.next();
            if (!(T().z(f95) || (pair = f95.k) == null || (first = pair.getFirst()) == null)) {
                Pair<gam, ? extends is1> pair2 = f95.k;
                ocm ocm = null;
                if (pair2 != null) {
                    is1 = (is1) pair2.getSecond();
                } else {
                    is1 = null;
                }
                if (is1 instanceof ocm) {
                    ocm = (ocm) is1;
                }
                if (ocm != null) {
                    Rect rect = ocm.c;
                    rect.set(f95.f13625a);
                    rect.offset(0, -((e72) i()).A);
                    if (r()) {
                        ocm.f = true;
                    }
                    b bVar = this.S;
                    if (bVar != null) {
                        bVar.f(canvas, first, ocm, f95.b);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jt1
    public void y(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // com.oplus.aiunit.vision.cw1, com.oplus.aiunit.vision.jt1
    public final void z() {
        super.z();
        F();
    }
}
