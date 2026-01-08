package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.ManualMosaicRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MosaicRecord.kt */
@SourceDebugExtension({"SMAP\nMosaicRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicRecord\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n22#2:424\n1#3:425\n*S KotlinDebug\n*F\n+ 1 MosaicRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicRecord\n*L\n119#1:424\n*E\n"})
/* loaded from: classes10.dex */
public class x4d extends ald {
    public boolean i = true;
    public final ArrayList j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x4d() {
        super(new ArrayMap(), AvEffect.x.b);
        AvEffect.x.f14125a.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        this.j = arrayList;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final Map<String, Object> a(List<AvEffect.n> list) {
        return d();
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof x4d) {
            this.i = false;
            boolean z = this instanceof ManualMosaicRecord;
            ArrayList arrayList = this.j;
            if (z) {
                arrayList.addAll(0, ((x4d) yde).j);
                return;
            }
            boolean z2 = this instanceof gg1;
            if (z2 && (yde instanceof gg1)) {
                x4d x4d = (x4d) yde;
                ArrayList arrayList2 = x4d.j;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    if (arrayList2.get(i) instanceof gg1) {
                        arrayList2.set(i, this);
                    }
                }
                arrayList.clear();
                arrayList.addAll(x4d.j);
            } else if (z2 && (yde instanceof ManualMosaicRecord)) {
                x4d x4d2 = (x4d) yde;
                ArrayList arrayList3 = x4d2.j;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (true) {
                    ArrayList arrayList4 = x4d2.j;
                    if (i2 >= size2) {
                        arrayList.addAll(0, arrayList4);
                        return;
                    } else if (arrayList3.get(i2) instanceof gg1) {
                        arrayList3.set(i2, this);
                        arrayList.clear();
                        arrayList.addAll(arrayList4);
                        return;
                    } else {
                        i2++;
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yde
    public final List<yde> m() {
        return this.j;
    }
}
