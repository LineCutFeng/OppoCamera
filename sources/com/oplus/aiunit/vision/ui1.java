package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvTracker.kt */
@SourceDebugExtension({"SMAP\nAvTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvTracker.kt\ncom/oplus/gallery/framework/editingability/track/AvTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1855#2,2:51\n1855#2,2:53\n*S KotlinDebug\n*F\n+ 1 AvTracker.kt\ncom/oplus/gallery/framework/editingability/track/AvTracker\n*L\n31#1:51,2\n42#1:53,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ui1 implements f4a {

    /* renamed from: a  reason: collision with root package name */
    public final ah1 f10818a;

    public ui1(ah1 ah1) {
        Intrinsics.checkNotNullParameter(ah1, "context");
        this.f10818a = ah1;
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final List<wg1> U0(di1 di1, fhm fhm) {
        boolean z;
        Intrinsics.checkNotNullParameter(di1, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(fhm, "position");
        ArrayList arrayList = new ArrayList();
        Iterator<wg1> it = di1.d.iterator();
        while (it.hasNext()) {
            wg1 next = it.next();
            fhm fhm2 = next.c;
            v71 v71 = next.b;
            fhm fhm3 = v71.c;
            fhm3.getClass();
            fhm fhm4 = v71.b;
            Intrinsics.checkNotNullParameter(fhm4, "other");
            long j = fhm3.f4147a - fhm4.f4147a;
            fhm fhm5 = new fhm(j);
            fhm2.getClass();
            Intrinsics.checkNotNullParameter(fhm5, "other");
            fhm fhm6 = new fhm(fhm2.f4147a + j);
            Intrinsics.checkNotNullParameter(fhm6, "end");
            Intrinsics.checkNotNullParameter(fhm2, "start");
            Intrinsics.checkNotNullParameter(fhm6, "endInclusive");
            fhm fhm7 = new fhm(33333);
            Intrinsics.checkNotNullParameter(fhm2, "start");
            Intrinsics.checkNotNullParameter(fhm6, "endInclusive");
            Intrinsics.checkNotNullParameter(fhm7, "step");
            Intrinsics.checkNotNullParameter(fhm, "value");
            if (fhm.compareTo(fhm2) < 0 || fhm.compareTo(fhm6) > 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final Collection<di1> a() {
        return this.f10818a.e;
    }

    @Override // com.oplus.aiunit.vision.f4a
    public final vi1 k(di1 di1, fhm fhm) {
        Intrinsics.checkNotNullParameter(di1, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(fhm, "position");
        Iterator<T> it = di1.e.iterator();
        if (!it.hasNext()) {
            return null;
        }
        ((vi1) it.next()).getClass();
        throw null;
    }
}
