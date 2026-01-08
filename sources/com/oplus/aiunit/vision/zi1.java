package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.phoneclonepage.br.ai.MemorySetBRComponent;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BRComponentFactory.kt */
@SourceDebugExtension({"SMAP\nBRComponentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BRComponentFactory.kt\ncom/oplus/gallery/phoneclonepage/br/BRComponentFactory\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,74:1\n37#2,2:75\n*S KotlinDebug\n*F\n+ 1 BRComponentFactory.kt\ncom/oplus/gallery/phoneclonepage/br/BRComponentFactory\n*L\n70#1:75,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zi1 implements k2a {
    @JvmStatic
    public static final i4a[] e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new i4a[]{new rwh(), new g3k(), new tn0(), new xke(), new gj0(), new x1o(), new MemorySetBRComponent(linkedHashMap), new ghb(linkedHashMap), new ym7(linkedHashMap), new zsd(linkedHashMap), new h4h(linkedHashMap), new swj(linkedHashMap), new tt2(), new sg0(), new jwm(linkedHashMap), new q3f(linkedHashMap), new q1f(linkedHashMap), new j03(linkedHashMap), new rel(linkedHashMap), new hv9(linkedHashMap)};
    }

    @JvmStatic
    public static final gn1[] f() {
        List mutableListOf = CollectionsKt.mutableListOf(new m9l());
        if (bq4.e("feature_is_support_project_save", false, 4)) {
            mutableListOf.add(new u16());
        }
        return (gn1[]) mutableListOf.toArray(new gn1[0]);
    }

    @Override // com.oplus.aiunit.vision.k2a
    public w1b a(String str) {
        Intrinsics.checkNotNullParameter(str, "jsonAllConfig");
        return l2a.a(str, "mars");
    }

    @Override // com.oplus.aiunit.vision.k2a
    public boolean b() {
        if (1 != c()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.k2a
    public int c() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return zn4.c(context, "aifilter_mars", 1);
    }

    @Override // com.oplus.aiunit.vision.k2a
    public void d(boolean z) {
        if (z) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            zn4.f(context, "aifilter_mars", 1);
        }
    }
}
