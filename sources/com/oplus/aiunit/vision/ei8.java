package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mtl;
import com.oplus.gallery.foundation.gstartup.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GStartup.kt */
@SourceDebugExtension({"SMAP\nGStartup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup$dispatchOnAttachBaseContext$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,336:1\n1855#2,2:337\n*S KotlinDebug\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup$dispatchOnAttachBaseContext$1\n*L\n232#1:337,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ei8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<mi8> $lifecycles;

    /* compiled from: GStartup.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<mi8> $lifecycles;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.mi8> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<? extends mi8> list) {
            super(0);
            this.$lifecycles = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$lifecycles, new StringBuilder("forAttachBaseContext. size="));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.mi8> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ei8(List<? extends mi8> list) {
        super(0);
        this.$lifecycles = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.i("GStartup", new a(this.$lifecycles), 2);
        mtl.b bVar = new mtl.b();
        bVar.g("onAppCreate");
        for (mi8 mi8 : this.$lifecycles) {
            mi8.c(bVar);
        }
        com.oplus.gallery.foundation.gstartup.a aVar = com.oplus.gallery.foundation.gstartup.a.f13978a;
        bVar.e();
        mtl mtl = bVar.f7330a;
        synchronized (aVar) {
            if (com.oplus.gallery.foundation.gstartup.a.e != null) {
                kg8.o("GStartup", "start. can start only once!", null);
                return;
            }
            com.oplus.gallery.foundation.gstartup.a.e = mtl;
            mtl.d(new di8());
            a.C0767a aVar2 = com.oplus.gallery.foundation.gstartup.a.g;
            Intrinsics.checkNotNullParameter(aVar2, "listener");
            mtl.p.add(aVar2);
            mtl.i();
        }
    }
}
