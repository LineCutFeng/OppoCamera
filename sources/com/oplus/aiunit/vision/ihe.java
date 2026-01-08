package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Gainmap;
import android.system.Os;
import android.system.OsConstants;
import com.oplus.media.OplusImageHdrImpl;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusImageHdrWrapper.kt */
/* loaded from: classes6.dex */
public final class ihe {

    /* renamed from: a  reason: collision with root package name */
    public static final ihe f5501a = new ihe();

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, byte[]] */
    public static byte[] a(Bitmap bitmap) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        th = 0;
        if (bitmap.getConfig() != Bitmap.Config.ALPHA_8) {
            return th;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f5501a.getClass();
            Boolean valueOf = Boolean.valueOf(b(bitmap, byteArrayOutputStream));
            boolean booleanValue = valueOf.booleanValue();
            if (!booleanValue) {
                q8j.f("OplusImageHdrImplWrapper", "[alpha8BitmapToByteBuffer] fail from compressAlpha8Bitmap", th);
            }
            if (!booleanValue) {
                valueOf = th;
            }
            if (valueOf != null) {
                valueOf.booleanValue();
                bArr = byteArrayOutputStream.toByteArray();
            } else {
                bArr = th;
            }
            return bArr;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static boolean b(Bitmap bitmap, OutputStream outputStream) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Lazy lazy = gbn.f4514a;
        if (!gbn.f(30, 9)) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            bool = Result.m99constructorimpl(Boolean.valueOf(OplusImageHdrImpl.compressAlpha8(bitmap, Bitmap.CompressFormat.JPEG, 100, outputStream)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("OplusImageHdrImplWrapper", "compressAlpha8Bitmap error form OplusImageHdrImpl.compressAlpha8, bitmap=" + bitmap, r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @JvmStatic
    @TargetApi(34)
    public static final Gainmap c(Gainmap gainmap) {
        if (gainmap == null) {
            return null;
        }
        Bitmap gainmapContents = gainmap.getGainmapContents();
        Intrinsics.checkNotNullExpressionValue(gainmapContents, "getGainmapContents(...)");
        Bitmap.Config config = gainmapContents.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Gainmap gainmap2 = new Gainmap(gainmapContents.copy(config, true));
        float[] ratioMin = gainmap.getRatioMin();
        Intrinsics.checkNotNullExpressionValue(ratioMin, "getRatioMin(...)");
        com.oplus.gallery.addon.graphics.a.g(ratioMin, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.ihe.a
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMin(f, f2, f3);
            }
        });
        float[] ratioMax = gainmap.getRatioMax();
        Intrinsics.checkNotNullExpressionValue(ratioMax, "getRatioMax(...)");
        com.oplus.gallery.addon.graphics.a.g(ratioMax, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.ihe.b
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setRatioMax(f, f2, f3);
            }
        });
        float[] gamma = gainmap.getGamma();
        Intrinsics.checkNotNullExpressionValue(gamma, "getGamma(...)");
        com.oplus.gallery.addon.graphics.a.g(gamma, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.ihe.c
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setGamma(f, f2, f3);
            }
        });
        float[] epsilonSdr = gainmap.getEpsilonSdr();
        Intrinsics.checkNotNullExpressionValue(epsilonSdr, "getEpsilonSdr(...)");
        com.oplus.gallery.addon.graphics.a.g(epsilonSdr, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.ihe.d
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonSdr(f, f2, f3);
            }
        });
        float[] epsilonHdr = gainmap.getEpsilonHdr();
        Intrinsics.checkNotNullExpressionValue(epsilonHdr, "getEpsilonHdr(...)");
        com.oplus.gallery.addon.graphics.a.g(epsilonHdr, new Function3<Float, Float, Float, Unit>(gainmap2) { // from class: com.oplus.aiunit.vision.ihe.e
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
                invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2, float f3) {
                ((Gainmap) this.receiver).setEpsilonHdr(f, f2, f3);
            }
        });
        gainmap2.setMinDisplayRatioForHdrTransition(gainmap.getMinDisplayRatioForHdrTransition());
        gainmap2.setDisplayRatioForFullHdr(gainmap.getDisplayRatioForFullHdr());
        com.oplus.gallery.addon.graphics.a.c(gainmap2, com.oplus.gallery.addon.graphics.a.b(gainmap));
        return gainmap2;
    }

    @JvmStatic
    public static final Bitmap d(InputStream inputStream, BitmapFactory.Options options) {
        Object obj;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(inputStream, "iScream");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.c()) {
                bitmap = OplusImageHdrImpl.decodeBaseJpeg(inputStream, options);
            } else {
                bitmap = BitmapFactory.decodeStream(inputStream);
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            q8j.f("OplusImageHdrImplWrapper", "decodeWithoutGainmap is failed", r3);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Bitmap) obj;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Pair<android.graphics.Bitmap, com.oplus.gallery.addon.graphics.UltraHdrInfo> e(java.io.FileDescriptor r4, int r5) {
        /*
            java.lang.String r0 = "fd"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = com.oplus.aiunit.vision.gbn.f4514a
            boolean r0 = com.oplus.aiunit.vision.gbn.c()
            r1 = 0
            if (r0 == 0) goto L_0x0058
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x0036
            int r0 = android.system.OsConstants.SEEK_SET     // Catch: all -> 0x0036
            r2 = 0
            android.system.Os.lseek(r4, r2, r0)     // Catch: all -> 0x0036
            com.oplus.media.OplusImageHdrImpl$GainmapInfo r4 = com.oplus.media.OplusImageHdrImpl.decodeGainmapAndMetadata(r4, r5)     // Catch: all -> 0x0036
            if (r4 == 0) goto L_0x0030
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0036
            boolean r5 = r4.mIsJpegR     // Catch: all -> 0x0036
            if (r5 == 0) goto L_0x0030
            kotlin.Pair r5 = new kotlin.Pair     // Catch: all -> 0x0036
            android.graphics.Bitmap r0 = r4.mGainmap     // Catch: all -> 0x0036
            com.oplus.gallery.addon.graphics.UltraHdrInfo r4 = com.oplus.gallery.addon.graphics.a.f(r4)     // Catch: all -> 0x0036
            r5.<init>(r0, r4)     // Catch: all -> 0x0036
            goto L_0x0031
        L_0x0030:
            r5 = r1
        L_0x0031:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0036
            goto L_0x0041
        L_0x0036:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
        L_0x0041:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r5 == 0) goto L_0x004e
            java.lang.String r0 = "OplusImageHdrImplWrapper"
            java.lang.String r2 = "getUHdrImageAndInfo is failed"
            com.oplus.aiunit.vision.q8j.f(r0, r2, r5)
        L_0x004e:
            boolean r5 = kotlin.Result.m105isFailureimpl(r4)
            if (r5 == 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r1 = r4
        L_0x0056:
            kotlin.Pair r1 = (kotlin.Pair) r1
        L_0x0058:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ihe.e(java.io.FileDescriptor, int):kotlin.Pair");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Pair<android.graphics.Bitmap, com.oplus.gallery.addon.graphics.UltraHdrInfo> f(java.io.InputStream r3, int r4) {
        /*
            java.lang.String r0 = "iStream"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.Lazy r0 = com.oplus.aiunit.vision.gbn.f4514a
            boolean r0 = com.oplus.aiunit.vision.gbn.c()
            r1 = 0
            if (r0 == 0) goto L_0x0051
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x002f
            com.oplus.media.OplusImageHdrImpl$GainmapInfo r3 = com.oplus.media.OplusImageHdrImpl.decodeGainmapAndMetadata(r3, r4)     // Catch: all -> 0x002f
            if (r3 == 0) goto L_0x0029
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x002f
            boolean r4 = r3.mIsJpegR     // Catch: all -> 0x002f
            if (r4 == 0) goto L_0x0029
            kotlin.Pair r4 = new kotlin.Pair     // Catch: all -> 0x002f
            android.graphics.Bitmap r0 = r3.mGainmap     // Catch: all -> 0x002f
            com.oplus.gallery.addon.graphics.UltraHdrInfo r3 = com.oplus.gallery.addon.graphics.a.f(r3)     // Catch: all -> 0x002f
            r4.<init>(r0, r3)     // Catch: all -> 0x002f
            goto L_0x002a
        L_0x0029:
            r4 = r1
        L_0x002a:
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x002f
            goto L_0x003a
        L_0x002f:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x003a:
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r4 == 0) goto L_0x0047
            java.lang.String r0 = "OplusImageHdrImplWrapper"
            java.lang.String r2 = "getUHdrImageAndInfo is failed"
            com.oplus.aiunit.vision.q8j.f(r0, r2, r4)
        L_0x0047:
            boolean r4 = kotlin.Result.m105isFailureimpl(r3)
            if (r4 == 0) goto L_0x004e
            goto L_0x004f
        L_0x004e:
            r1 = r3
        L_0x004f:
            kotlin.Pair r1 = (kotlin.Pair) r1
        L_0x0051:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ihe.f(java.io.InputStream, int):kotlin.Pair");
    }

    @JvmStatic
    public static final boolean g(FileDescriptor fileDescriptor) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        Lazy lazy = gbn.f4514a;
        boolean z = false;
        if (!gbn.c()) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
            OplusImageHdrImpl.GainmapInfo demuxFile = OplusImageHdrImpl.demuxFile(fileDescriptor);
            if (demuxFile != null) {
                z = demuxFile.mIsJpegR;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(bool);
        if (r0 != null) {
            q8j.f("OplusImageHdrImplWrapper", "isUHdrImage is failed", r0);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }
}
