package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l1b;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.rqm;
import com.oplus.aiunit.vision.wpm;
import com.oplus.aiunit.vision.zp1;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrVideoFrameTransformProcessorImpl.kt */
@SourceDebugExtension({"SMAP\nHdrVideoFrameTransformProcessorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrVideoFrameTransformProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/HdrVideoFrameTransformProcessorImpl\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n17#2,6:142\n1#3:148\n*S KotlinDebug\n*F\n+ 1 HdrVideoFrameTransformProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/HdrVideoFrameTransformProcessorImpl\n*L\n62#1:142,6\n*E\n"})
/* loaded from: classes10.dex */
public final class c implements IProcessor {

    /* renamed from: a  reason: collision with root package name */
    public boolean f14869a;
    public final zp1 b = com.oplus.gallery.foundation.hdrtransform.a.a(HdrTransformType.CPU);

    /* compiled from: HdrVideoFrameTransformProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends IProcessor.a {

        /* renamed from: a  reason: collision with root package name */
        public final long f14870a;
        public final Bitmap b;
        public final Bitmap c;
        public final HdrTransformData d;

        public a(Bitmap bitmap, Bitmap bitmap2, HdrTransformData hdrTransformData) {
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "outputBitmap");
            Intrinsics.checkNotNullParameter(hdrTransformData, "data");
            this.f14870a = currentTimeMillis;
            this.b = bitmap;
            this.c = bitmap2;
            this.d = hdrTransformData;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f14870a == aVar.f14870a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + mi.a(this.c, mi.a(this.b, Long.hashCode(this.f14870a) * 31, 31), 31);
        }

        public final String toString() {
            return "Params(id=" + this.f14870a + ", inputBitmap=" + this.b + ", outputBitmap=" + this.c + ", data=" + this.d + ')';
        }
    }

    /* compiled from: HdrVideoFrameTransformProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ a $params;
        final /* synthetic */ long $processTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.BooleanRef booleanRef, long j, a aVar) {
            super(0);
            this.$isSuccess = booleanRef;
            this.$processTime = j;
            this.$params = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestProcess] process finish. process success = " + this.$isSuccess.element + ", processTime = " + this.$processTime + "ms inputBitmap = " + this.$params.b + '[' + a42.r(this.$params.b) + "] outputBitmap = " + this.$params.c + '[' + a42.r(this.$params.c) + ']';
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.destroy();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final IProcessor.ProcessorType getType() {
        return IProcessor.ProcessorType.HDR_VIDEO_FRAME_TRANSFORM;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final boolean init() {
        return true;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final void z6(IProcessor.a aVar, Function3<? super Long, ? super Bitmap, ? super Bundle, Unit> function3) {
        a aVar2;
        Intrinsics.checkNotNullParameter(aVar, "requestParams");
        Intrinsics.checkNotNullParameter(function3, "responseCallback");
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            boolean z = this.f14869a;
            zp1 zp1 = this.b;
            HdrTransformData hdrTransformData = aVar2.d;
            if (!z) {
                zp1.a(new l1b(hdrTransformData.getTmcMode(), hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), hdrTransformData.getLightUpEnable()));
                this.f14869a = true;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Bitmap bitmap = aVar2.b;
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            Bitmap bitmap2 = aVar2.c;
            if (config != config2) {
                long currentTimeMillis = System.currentTimeMillis();
                booleanRef.element = zp1.b(new rqm(new wpm(bitmap, bitmap2), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()));
                kg8.c("HdrVideoFrameTransformProcessorImpl", 3, new b(booleanRef, System.currentTimeMillis() - currentTimeMillis, aVar2));
            }
            if (booleanRef.element) {
                bitmap = bitmap2;
            } else {
                Bitmap.Config config3 = bitmap.getConfig();
                Bitmap.Config config4 = Bitmap.Config.ARGB_8888;
                if (config3 != config4) {
                    bitmap = bitmap.copy(config4, true);
                }
            }
            function3.invoke(Long.valueOf(aVar2.f14870a), bitmap, null);
        }
    }
}
