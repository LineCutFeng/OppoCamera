package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.msi;
import com.oplus.aiunit.vision.vy9;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.wtl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cobox.systems.rendering.TraverseOrder;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class fti extends Lambda implements Function3<oac, asi, msi.a, Unit> {
    final /* synthetic */ Set<ra7> $entities;
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ List<w58<?>> $usingFrames;
    final /* synthetic */ usi this$0;

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<ra7, Integer, Unit> {
        final /* synthetic */ msi.a $idGenerator;
        final /* synthetic */ asi $maskBuffer;
        final /* synthetic */ zri $renderTarget;
        final /* synthetic */ oac $this_prepareMaskBuffer;
        final /* synthetic */ List<w58<?>> $usingFrames;
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(usi usi, oac oac, asi asi, zri zri, msi.a aVar, List<w58<?>> list) {
            super(2);
            this.this$0 = usi;
            this.$this_prepareMaskBuffer = oac;
            this.$maskBuffer = asi;
            this.$renderTarget = zri;
            this.$idGenerator = aVar;
            this.$usingFrames = list;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, Integer num) {
            invoke(ra7, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:57:0x012e  */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x0133  */
        /* JADX WARNING: Removed duplicated region for block: B:61:0x0138  */
        /* JADX WARNING: Removed duplicated region for block: B:62:0x013b  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x013e  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x014b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.ra7 r13, int r14) {
            /*
            // Method dump skipped, instructions count: 467
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fti.a.invoke(com.oplus.aiunit.vision.ra7, int):void");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.ra7> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fti(usi usi, Set<? extends ra7> set, zri zri, List<w58<?>> list) {
        super(3);
        this.this$0 = usi;
        this.$entities = set;
        this.$renderTarget = zri;
        this.$usingFrames = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(oac oac, asi asi, msi.a aVar) {
        invoke(oac, asi, aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(oac oac, asi asi, msi.a aVar) {
        Intrinsics.checkNotNullParameter(oac, "$this$prepareMaskBuffer");
        Intrinsics.checkNotNullParameter(asi, "maskBuffer");
        Intrinsics.checkNotNullParameter(aVar, "idGenerator");
        Lazy<wj4> lazy = wj4.d;
        asi.t(null, wj4.g.a(), null, 0);
        usi usi = this.this$0;
        wa7 wa7 = usi.p;
        vy9.b a2 = usi.d().a();
        wa7.getClass();
        Intrinsics.checkNotNullParameter(a2, "<set-?>");
        wa7.d = a2;
        usi usi2 = this.this$0;
        wa7 wa72 = usi2.p;
        Set<ra7> set = this.$entities;
        TraverseOrder traverseOrder = TraverseOrder.ASC;
        a aVar2 = new a(usi2, oac, asi, this.$renderTarget, aVar, this.$usingFrames);
        wa72.getClass();
        Intrinsics.checkNotNullParameter(set, "sortingEntities");
        Intrinsics.checkNotNullParameter(traverseOrder, "order");
        Intrinsics.checkNotNullParameter(aVar2, Constants.METHOD_CALLBACK);
        wa72.b(set, traverseOrder, new xa7(wa72), aVar2);
        wtl.a.C0541a.a(oac);
    }
}
