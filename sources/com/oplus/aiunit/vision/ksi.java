package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RendererGroup.kt */
@SourceDebugExtension({"SMAP\nRendererGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/RendererGroup\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n26#2:130\n1855#3,2:131\n1#4:133\n*S KotlinDebug\n*F\n+ 1 RendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/RendererGroup\n*L\n42#1:130\n69#1:131,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ksi extends gsi {
    public final LinkedList<gsi> h = new LinkedList<>();
    public final c6i i = new c6i(0);
    public final t4k[] j = new t4k[0];

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ksi(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "rendererName");
    }

    public static void m(ksi ksi, gsi gsi) {
        ksi.getClass();
        Intrinsics.checkNotNullParameter(gsi, "renderer");
        LinkedList<gsi> linkedList = ksi.h;
        linkedList.add(linkedList.size(), gsi);
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public o69 e(c6i c6i) {
        LinkedList<gsi> linkedList = this.h;
        if (c6i != null) {
            Iterator<gsi> it = linkedList.iterator();
            while (it.hasNext()) {
                c6i d = it.next().d();
                Intrinsics.checkNotNullParameter(d, "programShader");
                c6i.f2660a.j(d.f2660a);
                c6i.b.j(d.b);
            }
        }
        o69 e = super.e(c6i);
        for (gsi gsi : linkedList) {
            gsi.e(c6i);
        }
        return e;
    }
}
