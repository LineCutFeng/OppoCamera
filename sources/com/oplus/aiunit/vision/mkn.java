package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.ioa;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: VideoUhdrEngine.kt */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nVideoUhdrEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoUhdrEngine.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/uhdr/VideoUhdrEngine\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,179:1\n314#2,11:180\n*S KotlinDebug\n*F\n+ 1 VideoUhdrEngine.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/uhdr/VideoUhdrEngine\n*L\n149#1:180,11\n*E\n"})
/* loaded from: classes11.dex */
public final class mkn implements xoa {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f7219a;
    public int b = 1;

    /* compiled from: VideoUhdrEngine.kt */
    /* loaded from: classes11.dex */
    public static final class a implements IImageGrabListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation<Bitmap> f7220a;

        public a(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f7220a = cancellableContinuationImpl;
        }

        @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
            this.f7220a.resumeWith(Result.m99constructorimpl(bitmap));
        }
    }

    /* compiled from: VideoUhdrEngine.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<ke8, Bitmap> {
        final /* synthetic */ Bitmap $hdrBitmap;
        final /* synthetic */ ColorSpace.Rgb $p3Hlg;
        final /* synthetic */ mkn this$0;

        /* compiled from: VideoUhdrEngine.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bitmap bitmap) {
                super(0);
                this.$it = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<transformToUhdr> bmpConfig=" + this.$it.getConfig() + " colorSpace=" + this.$it.getColorSpace();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, ColorSpace.Rgb rgb, mkn mkn) {
            super(1);
            this.$hdrBitmap = bitmap;
            this.$p3Hlg = rgb;
            this.this$0 = mkn;
        }

        public final Bitmap invoke(ke8 ke8) {
            UltraHdrInfo metadata;
            Intrinsics.checkNotNullParameter(ke8, "$this$runOnGLContext");
            lri.f6888a.getClass();
            eri b = lri.b();
            r52 r52 = new r52(this.$hdrBitmap);
            ifi ifi = new ifi(r52.getWidth(), r52.getHeight(), (ColorSpace) null, TexConfig.RGBA_F16, 0, 52);
            lri.g(b, r52, this.$p3Hlg, ifi);
            Pair i = lri.i(b, mkn.c(this.this$0), ifi);
            Gainmap gainmap = null;
            if (i == null) {
                return null;
            }
            Bitmap a2 = ioa.b.a((ioa) i.getFirst(), false, 3);
            IHdrMetadataPack x = ((cba) i.getSecond()).x();
            UHdrMetadataPack uHdrMetadataPack = x instanceof UHdrMetadataPack ? (UHdrMetadataPack) x : null;
            if (!(uHdrMetadataPack == null || (metadata = uHdrMetadataPack.getMetadata()) == null)) {
                gainmap = com.oplus.gallery.addon.graphics.a.d(ioa.b.a((ioa) i.getSecond(), false, 3), metadata);
            }
            a2.setGainmap(gainmap);
            kg8.c("VideoUhdrEngine", 3, new a(a2));
            lri.d(b);
            return a2;
        }
    }

    public mkn(Context context, ch6 ch6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch6, "videoEngine");
        this.f7219a = ch6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.foundation.codec.extend.HdrTransformData c(com.oplus.aiunit.vision.mkn r23) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mkn.c(com.oplus.aiunit.vision.mkn):com.oplus.gallery.foundation.codec.extend.HdrTransformData");
    }

    @Override // com.oplus.aiunit.vision.xoa
    public final Bitmap a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "hdrBitmap");
        ColorSpace.Rgb e = yk4.e();
        if (e == null) {
            return null;
        }
        return (Bitmap) ne8.b(new b(bitmap, e, this));
    }

    @Override // com.oplus.aiunit.vision.xoa
    public final Object b(long j, Continuation<? super Bitmap> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ColorSpace a2 = yk4.a();
        if (a2 != null) {
            MeicamTimeline t = this.f7219a.t();
            if (t == null) {
                cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(null));
            } else {
                Boxing.boxBoolean(t.grabImageFromTimelineAsync(new o89(j, 0, tgn.e.a().c(), Bitmap.Config.RGBA_1010102, a2), new a(cancellableContinuationImpl)));
            }
        } else {
            cancellableContinuationImpl.resumeWith(Result.m99constructorimpl(null));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
