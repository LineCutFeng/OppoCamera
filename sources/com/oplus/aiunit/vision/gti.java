package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.vy9;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.wtl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cobox.systems.rendering.TraverseOrder;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderingSystem.kt */
@SourceDebugExtension({"SMAP\nRenderingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem$tryRender$3$1\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n*L\n1#1,597:1\n41#2,5:598\n41#2,5:603\n41#2,5:608\n*S KotlinDebug\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem$tryRender$3$1\n*L\n236#1:598,5\n243#1:603,5\n250#1:608,5\n*E\n"})
/* loaded from: classes8.dex */
public final class gti extends Lambda implements Function1<ImageRenderingScope, Unit> {
    final /* synthetic */ Set<ra7> $entities;
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ msi $renderer;
    final /* synthetic */ asi $renderingBuffer;
    final /* synthetic */ List<w58<?>> $usingFrames;
    final /* synthetic */ usi this$0;

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<ra7, Integer, Unit> {
        final /* synthetic */ zri $renderTarget;
        final /* synthetic */ msi $renderer;
        final /* synthetic */ asi $renderingBuffer;
        final /* synthetic */ ImageRenderingScope $this_withImageRendering;
        final /* synthetic */ List<w58<?>> $usingFrames;
        final /* synthetic */ tii $visibleArea;
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(usi usi, ImageRenderingScope imageRenderingScope, msi msi, asi asi, zri zri, tii tii, List<w58<?>> list) {
            super(2);
            this.this$0 = usi;
            this.$this_withImageRendering = imageRenderingScope;
            this.$renderer = msi;
            this.$renderingBuffer = asi;
            this.$renderTarget = zri;
            this.$visibleArea = tii;
            this.$usingFrames = list;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, Integer num) {
            invoke(ra7, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7, int i) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            usi usi = this.this$0;
            ImageRenderingScope imageRenderingScope = this.$this_withImageRendering;
            msi msi = this.$renderer;
            asi asi = this.$renderingBuffer;
            zri zri = this.$renderTarget;
            tii tii = this.$visibleArea;
            List<w58<?>> list = this.$usingFrames;
            ghm ghm = usi.q;
            usi.i(imageRenderingScope, msi, asi, zri, ra7, i, tii, list, false);
        }
    }

    /* compiled from: RenderingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<ra7, Integer, Unit> {
        final /* synthetic */ zri $renderTarget;
        final /* synthetic */ msi $renderer;
        final /* synthetic */ asi $renderingBuffer;
        final /* synthetic */ ImageRenderingScope $this_withImageRendering;
        final /* synthetic */ List<w58<?>> $usingFrames;
        final /* synthetic */ tii $visibleArea;
        final /* synthetic */ usi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(usi usi, ImageRenderingScope imageRenderingScope, msi msi, asi asi, zri zri, tii tii, List<w58<?>> list) {
            super(2);
            this.this$0 = usi;
            this.$this_withImageRendering = imageRenderingScope;
            this.$renderer = msi;
            this.$renderingBuffer = asi;
            this.$renderTarget = zri;
            this.$visibleArea = tii;
            this.$usingFrames = list;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(ra7 ra7, Integer num) {
            invoke(ra7, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ra7 ra7, int i) {
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            usi usi = this.this$0;
            ImageRenderingScope imageRenderingScope = this.$this_withImageRendering;
            msi msi = this.$renderer;
            asi asi = this.$renderingBuffer;
            zri zri = this.$renderTarget;
            tii tii = this.$visibleArea;
            List<w58<?>> list = this.$usingFrames;
            ghm ghm = usi.q;
            usi.i(imageRenderingScope, msi, asi, zri, ra7, i, tii, list, true);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Set<? extends com.oplus.aiunit.vision.ra7> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gti(asi asi, usi usi, Set<? extends ra7> set, msi msi, zri zri, List<w58<?>> list) {
        super(1);
        this.$renderingBuffer = asi;
        this.this$0 = usi;
        this.$entities = set;
        this.$renderer = msi;
        this.$renderTarget = zri;
        this.$usingFrames = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope imageRenderingScope) {
        invoke(imageRenderingScope);
        return Unit.INSTANCE;
    }

    public final void invoke(ImageRenderingScope imageRenderingScope) {
        fsh fsh;
        Intrinsics.checkNotNullParameter(imageRenderingScope, "$this$withImageRendering");
        asi asi = this.$renderingBuffer;
        Lazy<wj4> lazy = wj4.d;
        asi.t(null, wj4.g.a(), null, null);
        usi usi = this.this$0;
        wa7 wa7 = usi.p;
        vy9.b a2 = usi.d().a();
        wa7.getClass();
        Intrinsics.checkNotNullParameter(a2, "<set-?>");
        wa7.d = a2;
        usi usi2 = this.this$0;
        tii tii = (!(usi2.j != null) && (fsh = (fsh) usi2.o.getValue()) != null) ? fsh.b : null;
        usi usi3 = this.this$0;
        Set<ra7> set = this.$entities;
        msi msi = this.$renderer;
        asi asi2 = this.$renderingBuffer;
        zri zri = this.$renderTarget;
        List<w58<?>> list = this.$usingFrames;
        gj.a("tryRender.renderContent");
        try {
            wa7 wa72 = usi3.p;
            TraverseOrder traverseOrder = TraverseOrder.ASC;
            a aVar = new a(usi3, imageRenderingScope, msi, asi2, zri, tii, list);
            wa72.getClass();
            Intrinsics.checkNotNullParameter(set, "sortingEntities");
            Intrinsics.checkNotNullParameter(traverseOrder, "order");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            wa72.b(set, traverseOrder, new xa7(wa72), aVar);
            Unit unit = Unit.INSTANCE;
            gj.c();
            usi usi4 = this.this$0;
            Set<ra7> set2 = this.$entities;
            msi msi2 = this.$renderer;
            asi asi3 = this.$renderingBuffer;
            zri zri2 = this.$renderTarget;
            List<w58<?>> list2 = this.$usingFrames;
            gj.a("tryRender.renderOverlay");
            try {
                wa7 wa73 = usi4.p;
                b bVar = new b(usi4, imageRenderingScope, msi2, asi3, zri2, tii, list2);
                wa73.getClass();
                Intrinsics.checkNotNullParameter(set2, "sortingEntities");
                Intrinsics.checkNotNullParameter(traverseOrder, "order");
                Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
                wa73.b(set2, traverseOrder, ya7.INSTANCE, bVar);
                gj.c();
                gj.a("tryRender.waitFinish");
                try {
                    wtl.a.C0541a.a(imageRenderingScope);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}
