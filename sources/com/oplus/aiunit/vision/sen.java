package com.oplus.aiunit.vision;

import androidx.hardware.DataSpace;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.oi9;
import com.oplus.aiunit.vision.vj9;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cobox.technologies.ImageRenderingScope;
import com.oplus.gallery.cobox.technologies.i;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class sen extends Lambda implements Function3<xj9, oi9, si9, Unit> {
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ jen this$0;

    /* compiled from: VideoEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<ImageRenderingScope, Unit> {
        final /* synthetic */ si9 $bufferDesc;
        final /* synthetic */ oi9 $frameBuffer;
        final /* synthetic */ xj9 $gxRuntime;
        final /* synthetic */ zri $renderTarget;
        final /* synthetic */ jen this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jen jen, zri zri, xj9 xj9, oi9 oi9, si9 si9) {
            super(1);
            this.this$0 = jen;
            this.$renderTarget = zri;
            this.$gxRuntime = xj9;
            this.$frameBuffer = oi9;
            this.$bufferDesc = si9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageRenderingScope imageRenderingScope) {
            invoke(imageRenderingScope);
            return Unit.INSTANCE;
        }

        public final void invoke(ImageRenderingScope imageRenderingScope) {
            Pair pair;
            Intrinsics.checkNotNullParameter(imageRenderingScope, "$this$invoke");
            jen jen = this.this$0;
            zri zri = this.$renderTarget;
            oi9 oi9 = this.$frameBuffer;
            jen.getClass();
            asi asi = zri.i;
            if (asi != null) {
                int i = jen.c.f8069a.i;
                tii u = imageRenderingScope.u();
                int width = oi9.c.f8068a.getWidth();
                oi9.a aVar = oi9.c;
                u.r3(0, 0, width, aVar.f8068a.getHeight());
                if (i != 0) {
                    pair = TuplesKt.to(Integer.valueOf(asi.getHeight()), Integer.valueOf(asi.getWidth()));
                } else {
                    pair = TuplesKt.to(Integer.valueOf(asi.getWidth()), Integer.valueOf(asi.getHeight()));
                }
                imageRenderingScope.getBound().r3(0, 0, ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
                imageRenderingScope.q(asi.h());
                g38 v = imageRenderingScope.v();
                v.s();
                v.Y0(-((float) i), 0.5f, 0.5f);
                v.a1((float) aVar.f8068a.getWidth(), (float) aVar.f8068a.getHeight(), 1.0f);
                v.L1(0.0f, 0.0f, 0.0f);
                imageRenderingScope.y(aVar.b);
            }
            imageRenderingScope.r(wtl.d);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sen(zri zri, jen jen) {
        super(3);
        this.$renderTarget = zri;
        this.this$0 = jen;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(xj9 xj9, oi9 oi9, si9 si9) {
        invoke(xj9, oi9, si9);
        return Unit.INSTANCE;
    }

    public final void invoke(xj9 xj9, oi9 oi9, si9 si9) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(oi9, "frameBuffer");
        Intrinsics.checkNotNullParameter(si9, "bufferDesc");
        si9.b(this.$renderTarget.t.getLong("pts"));
        vj9.a.a(xj9.getResources(), asi.b.a.c, this.$renderTarget.h, null, null, 26);
        jen jen = this.this$0;
        jen.getClass();
        vyl vyl = oi9.c.c;
        gin gin = jen.f.d;
        vyl.v(gin != null ? gin.f : DataSpace.DATASPACE_BT709);
        cj.f("VideoExporterImpl", new pen(oi9));
        this.this$0.getClass();
        oi9.a aVar = oi9.c;
        aVar.c.r(g06.c(aVar.c.d()) ? 4.9261084f : 1.0f);
        cj.f("VideoExporterImpl", new qen(oi9));
        i iVar = (i) this.this$0.n.getValue();
        a aVar2 = new a(this.this$0, this.$renderTarget, xj9, oi9, si9);
        iVar.getClass();
        Intrinsics.checkNotNullParameter(aVar2, Constants.METHOD_CALLBACK);
        iVar.k(aVar2);
    }
}
