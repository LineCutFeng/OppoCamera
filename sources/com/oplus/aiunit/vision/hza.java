package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.draw.c;
import com.oplus.gallery.business_lib.timeline.draw.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImmersiveSortNumberSlotPresentation.kt */
@SourceDebugExtension({"SMAP\nImmersiveSortNumberSlotPresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImmersiveSortNumberSlotPresentation.kt\ncom/oplus/gallery/business_lib/timeline/presentation/ImmersiveSortNumberSlotPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
/* loaded from: classes8.dex */
public final class hza extends gza {
    public final String S;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hza(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.S = "TIMELINE.ImmersiveSortNumberSlotPresentation#" + glb.f4628a;
    }

    @Override // com.oplus.aiunit.vision.gza
    /* renamed from: c0 */
    public final c Y() {
        Context context = o().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        d dVar = new d(context);
        this.d.add(dVar);
        return dVar;
    }

    @Override // com.oplus.aiunit.vision.gza, com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.S;
    }
}
