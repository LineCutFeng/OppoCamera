package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBoxAudioMixManager.kt */
/* loaded from: classes8.dex */
public final class ux3 extends b16 implements bc1 {
    public mc1 c;
    public final String b = "audiomix";
    public final pc1 d = new pc1();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ux3(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.b16, com.oplus.aiunit.vision.wol
    public final void release() {
        ArrayList arrayList = this.d.f8425a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((oc1) it.next()).release();
        }
        arrayList.clear();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x002a */
    @Override // com.oplus.aiunit.vision.bc1
    public final AudioFrameBuffer v0(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "inputs");
        pc1 pc1 = this.d;
        pc1.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "multiBuffers");
        Iterator it = pc1.f8425a.iterator();
        ArrayList arrayList2 = arrayList;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            List<AudioFrameBuffer> a2 = ((oc1) it.next()).a(arrayList2);
            arrayList2 = a2;
            if (a2 == null) {
                arrayList2 = null;
                break;
            }
        }
        if (arrayList2 != null) {
            return (AudioFrameBuffer) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.bc1
    public final void z0(int i, int i2, int i3) {
        if (this.c == null) {
            this.c = new mc1(i, i3, i2);
            zb1 zb1 = new zb1();
            mc1 mc1 = this.c;
            if (mc1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioParameters");
                mc1 = null;
            }
            zb1.b(mc1, nc1.INSTANCE);
            pc1 pc1 = this.d;
            pc1.getClass();
            Intrinsics.checkNotNullParameter(zb1, "processor");
            pc1.f8425a.add(zb1);
        }
    }
}
