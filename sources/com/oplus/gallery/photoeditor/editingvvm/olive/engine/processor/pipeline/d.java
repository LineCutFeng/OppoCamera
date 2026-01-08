package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lui;
import com.oplus.aiunit.vision.o4i;
import com.oplus.aiunit.vision.p4i;
import com.oplus.aiunit.vision.ry1;
import com.oplus.camera.livephoto.inversetmc.GainmapInfo;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Worker.kt */
/* loaded from: classes10.dex */
public final class d extends ry1<p4i> {
    public final Lazy b = LazyKt.lazy(C0946d.INSTANCE);
    public final boolean c = true;

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] processorState is not INITED";
        }
    }

    /* compiled from: Worker.kt */
    @SourceDebugExtension({"SMAP\nWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Worker.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/ProXDRWorker$process$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,275:1\n1#2:276\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function3<Long, Bitmap, Bundle, Unit> {
        final /* synthetic */ p4i.a $inputParams;
        final /* synthetic */ c $workChain;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, p4i.a aVar) {
            super(3);
            this.$workChain = cVar;
            this.$inputParams = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap, Bundle bundle) {
            invoke(l.longValue(), bitmap, bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(long j, Bitmap bitmap, Bundle bundle) {
            SingleThreadBlockingPipeline.a aVar = this.$workChain.f;
            aVar.b = bitmap;
            GainmapInfo gainmapInfo = this.$inputParams.h;
            if (!(bitmap != null)) {
                gainmapInfo = null;
            }
            if (gainmapInfo != null) {
                Intrinsics.checkNotNullParameter(gainmapInfo, "info");
                float[] fArr = gainmapInfo.mGainmapRatioMin;
                Intrinsics.checkNotNullExpressionValue(fArr, "mGainmapRatioMin");
                float[] fArr2 = gainmapInfo.mGainmapRatioMax;
                Intrinsics.checkNotNullExpressionValue(fArr2, "mGainmapRatioMax");
                float[] fArr3 = gainmapInfo.mGainmapGamma;
                Intrinsics.checkNotNullExpressionValue(fArr3, "mGainmapGamma");
                float[] fArr4 = gainmapInfo.mEpsilonSdr;
                Intrinsics.checkNotNullExpressionValue(fArr4, "mEpsilonSdr");
                float[] fArr5 = gainmapInfo.mEpsilonHdr;
                Intrinsics.checkNotNullExpressionValue(fArr5, "mEpsilonHdr");
                aVar.c = new UHdrMetadataPack(new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, gainmapInfo.mDisplayRatioSdr, gainmapInfo.mDisplayRatioHdr, gainmapInfo.mHdrScale, gainmapInfo.mBaseImageType, gainmapInfo.mType));
            }
            this.$workChain.f.d++;
        }
    }

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[process] inputParams is null";
        }
    }

    /* compiled from: Worker.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.d$d  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0946d extends Lambda implements Function0<p4i> {
        public static final C0946d INSTANCE = new C0946d();

        public C0946d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final p4i invoke() {
            return new p4i();
        }
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final boolean a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final void b(lui lui, c cVar) {
        p4i.a aVar;
        Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(cVar, "workChain");
        d();
        if (this.f9688a != IProcessor.ProcessorState.INITED) {
            kg8.c("ProXDRWorker", 3, a.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        IProcessor.a convert = new o4i(cVar.f.f14873a).convert(lui.c);
        if (convert instanceof p4i.a) {
            aVar = (p4i.a) convert;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            kg8.c("ProXDRWorker", 3, c.INSTANCE);
            cVar.b(cVar.f);
            return;
        }
        ((p4i) this.b.getValue()).z6(aVar, new b(cVar, aVar));
        cVar.b(cVar.f);
    }

    /* Return type fixed from 'com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor' to match base method */
    @Override // com.oplus.aiunit.vision.ry1
    public final p4i c() {
        return (p4i) this.b.getValue();
    }
}
