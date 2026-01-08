package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fx3;
import com.oplus.gallery.cobox.assets.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class sx3 extends Lambda implements Function3<Deferred<? extends b>, b, Boolean, Unit> {
    final /* synthetic */ b71 $asset;
    final /* synthetic */ fx3 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sx3(fx3 fx3, b71 b71) {
        super(3);
        this.this$0 = fx3;
        this.$asset = b71;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Deferred<? extends b> deferred, b bVar, Boolean bool) {
        invoke(deferred, bVar, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Deferred<? extends b> deferred, b bVar, boolean z) {
        Function1<? super yhc, Unit> function1;
        Intrinsics.checkNotNullParameter(deferred, "job");
        this.this$0.q.remove(this.$asset);
        if (Intrinsics.areEqual(bVar, b.g.f13761a)) {
            fx3 fx3 = this.this$0;
            b71 b71 = this.$asset;
            fx3.getClass();
            b71 c = c71.c(b71);
            yhc yhc = c instanceof yhc ? (yhc) c : null;
            if (!(yhc == null || !yhc.isReady() || (function1 = yhc.b().b) == null)) {
                function1.invoke(yhc);
            }
            fx3.e eVar = this.this$0.g;
            b71 b712 = this.$asset;
            eVar.getClass();
            Intrinsics.checkNotNullParameter(b712, "asset");
            Function1<? super b71, Unit> function12 = eVar.f4321a;
            if (function12 != null) {
                function12.invoke(b712);
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (z) {
            bVar = b.C0707b.f13758a;
        } else if (bVar == null) {
            bVar = new b.h();
        }
        fx3.Y0(this.this$0, this.$asset, bVar);
    }
}
