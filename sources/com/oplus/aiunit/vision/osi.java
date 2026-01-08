package com.oplus.aiunit.vision;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.zkb;
import com.oplus.gallery.framework.editingability.track.AvLayerType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderingRequestTools.kt */
@SourceDebugExtension({"SMAP\nRenderingRequestTools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingRequestTools.kt\ncom/oplus/gallery/framework/editingability/track/RenderingRequestToolsKt$makeFrameRenderingRequest$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1855#2,2:107\n*S KotlinDebug\n*F\n+ 1 RenderingRequestTools.kt\ncom/oplus/gallery/framework/editingability/track/RenderingRequestToolsKt$makeFrameRenderingRequest$1$1$1\n*L\n57#1:107,2\n*E\n"})
/* loaded from: classes9.dex */
public final class osi extends Lambda implements Function1<qnm.a, Unit> {
    final /* synthetic */ f4a $avTracker;
    final /* synthetic */ fhm $current;
    final /* synthetic */ di1 $track;

    /* compiled from: RenderingRequestTools.kt */
    @SourceDebugExtension({"SMAP\nRenderingRequestTools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingRequestTools.kt\ncom/oplus/gallery/framework/editingability/track/RenderingRequestToolsKt$makeFrameRenderingRequest$1$1$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1855#2,2:107\n*S KotlinDebug\n*F\n+ 1 RenderingRequestTools.kt\ncom/oplus/gallery/framework/editingability/track/RenderingRequestToolsKt$makeFrameRenderingRequest$1$1$1$1$1\n*L\n68#1:107,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<zkb.a, Unit> {
        final /* synthetic */ wg1 $clip;
        final /* synthetic */ fhm $current;
        final /* synthetic */ di1 $track;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(di1 di1, wg1 wg1, fhm fhm) {
            super(1);
            this.$track = di1;
            this.$clip = wg1;
            this.$current = fhm;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zkb.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(zkb.a aVar) {
            AvLayerType avLayerType;
            fhm fhm;
            Intrinsics.checkNotNullParameter(aVar, "$this$appendTrackRenderingRequest");
            int i = nsi.f7751a[this.$track.b.ordinal()];
            boolean z = true;
            if (i == 1) {
                avLayerType = AvLayerType.VIDEO;
            } else if (i == 2) {
                avLayerType = AvLayerType.AUDIO;
            } else if (i == 3) {
                avLayerType = AvLayerType.SUBTITLE;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            aVar.getClass();
            Intrinsics.checkNotNullParameter(avLayerType, "type");
            aVar.f13035a = avLayerType;
            wg1 wg1 = this.$clip;
            v71 v71 = wg1.b;
            sg1 sg1 = v71.f11118a;
            fhm fhm2 = this.$current;
            fhm fhm3 = fhm.d;
            fhm fhm4 = v71.c;
            fhm4.getClass();
            fhm fhm5 = v71.b;
            Intrinsics.checkNotNullParameter(fhm5, "other");
            fhm fhm6 = new fhm(fhm4.f4147a - fhm5.f4147a);
            Intrinsics.checkNotNullParameter(fhm6, "end");
            Intrinsics.checkNotNullParameter(fhm3, "start");
            Intrinsics.checkNotNullParameter(fhm6, "endInclusive");
            fhm fhm7 = new fhm(33333);
            Intrinsics.checkNotNullParameter(fhm3, "start");
            Intrinsics.checkNotNullParameter(fhm6, "endInclusive");
            Intrinsics.checkNotNullParameter(fhm7, "step");
            Intrinsics.checkNotNullParameter(fhm2, "value");
            if (fhm2.compareTo(fhm3) < 0 || fhm2.compareTo(fhm6) > 0) {
                z = false;
            }
            if (z) {
                fhm fhm8 = wg1.b.b;
                fhm8.getClass();
                Intrinsics.checkNotNullParameter(fhm2, "other");
                fhm = new fhm(new fhm(fhm8.f4147a + fhm2.f4147a));
            } else {
                fhm = fhm.b;
            }
            Intrinsics.checkNotNullParameter(sg1, "asset");
            Intrinsics.checkNotNullParameter(fhm, "position");
            aVar.b = sg1;
            aVar.c = fhm;
            Iterator<fh1> it = this.$clip.d.iterator();
            while (it.hasNext()) {
                fh1 next = it.next();
                Intrinsics.checkNotNullParameter(next, "effectUsage");
                aVar.d.add(next);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public osi(fhm fhm, f4a f4a, di1 di1) {
        super(1);
        this.$current = fhm;
        this.$avTracker = f4a;
        this.$track = di1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qnm.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(qnm.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$appendTrackRenderingRequest");
        fhm fhm = this.$current;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(fhm, AddressInfo.COLUMN_TIMESTAMP);
        aVar.f9079a = new fhm(fhm);
        di1 di1 = this.$track;
        fhm fhm2 = this.$current;
        for (wg1 wg1 : this.$avTracker.U0(this.$track, this.$current)) {
            a aVar2 = new a(di1, wg1, fhm2);
            Intrinsics.checkNotNullParameter(aVar2, "buildScope");
            ArrayList arrayList = aVar.c;
            zkb.a aVar3 = new zkb.a();
            aVar2.invoke((a) aVar3);
            AvLayerType avLayerType = aVar3.f13035a;
            if (avLayerType != null) {
                sg1 sg1 = aVar3.b;
                if (sg1 != null) {
                    arrayList.add(new zkb(avLayerType, new zkb.b(sg1, aVar3.c), aVar3.d));
                } else {
                    throw new IllegalArgumentException("The referenced asset must be specified");
                }
            } else {
                throw new IllegalArgumentException("The layer type must be specified");
            }
        }
        vi1 k = this.$avTracker.k(this.$track, this.$current);
        if (k != null) {
            Intrinsics.checkNotNullParameter(k, "transitionUsage");
            aVar.b = k;
        }
    }
}
