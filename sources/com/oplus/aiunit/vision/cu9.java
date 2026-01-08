package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.FileInputStream;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
/* loaded from: classes8.dex */
public final class cu9 extends aq1 {
    public static final a j = new a();
    public static final float[] k = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public final tpm f;
    public b h;
    public final String g = "HdrVideoOliveSelfTransformGLProcessor";
    public float[] i = k;

    /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
    @SourceDebugExtension({"SMAP\nHdrVideoOliveSelfTransformGLProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrVideoOliveSelfTransformGLProcessor.kt\ncom/oplus/gallery/business/contentloading/loader/effect/HdrVideoOliveSelfTransformGLProcessor$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,264:1\n12341#2,2:265\n*S KotlinDebug\n*F\n+ 1 HdrVideoOliveSelfTransformGLProcessor.kt\ncom/oplus/gallery/business/contentloading/loader/effect/HdrVideoOliveSelfTransformGLProcessor$Companion\n*L\n255#1:265,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(HdrTransformData hdrTransformData);

        float[] b();

        int c();

        boolean d();
    }

    /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class c implements b {

        /* renamed from: a  reason: collision with root package name */
        public float[] f2993a;

        /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar) {
                super(0);
                this.this$0 = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<init> hlgToSdr3DLutTable.size=");
                float[] fArr = this.this$0.f2993a;
                sb.append(fArr != null ? Integer.valueOf(fArr.length) : null);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
        /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.cu9.b
        public final void a(HdrTransformData hdrTransformData) {
            float[] fArr;
            tt7 tt7;
            Intrinsics.checkNotNullParameter(hdrTransformData, "data");
            bpm.f2464a.getClass();
            float[] fArr2 = bpm.b;
            if (fArr2 == null) {
                fArr2 = null;
                try {
                    Result.Companion companion = Result.Companion;
                    tt7 = new tt7("/odm/etc/camera/basictone/odt/ODT_Photo");
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    fArr = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (!tt7.e()) {
                    kg8.s("Transform3DLutGenerator", 3, null, vom.INSTANCE, 4);
                } else {
                    FileInputStream fileInputStream = new FileInputStream(tt7.b);
                    byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
                    CloseableKt.closeFinally(fileInputStream, null);
                    int length = readBytes.length / 4;
                    if (readBytes.length % 4 != 0) {
                        kg8.s("Transform3DLutGenerator", 3, null, new wom(readBytes), 4);
                    } else {
                        float[] d = t61.d(readBytes);
                        if (d != null && d.length == length) {
                            int i = length / 3;
                            if (length % 3 != 0) {
                                kg8.s("Transform3DLutGenerator", 3, null, new yom(length), 4);
                            } else {
                                float[] fArr3 = new float[length];
                                for (int i2 = 0; i2 < i; i2++) {
                                    int i3 = i2 * 3;
                                    fArr3[i3] = d[i2];
                                    fArr3[i3 + 1] = d[(i * 1) + i2];
                                    fArr3[i3 + 2] = d[(i * 2) + i2];
                                }
                                kg8.c("Transform3DLutGenerator", 3, new zom(length, i));
                                bpm.b = fArr3;
                                fArr = Result.m99constructorimpl(fArr3);
                                Throwable r3 = Result.m102exceptionOrNullimpl(fArr);
                                if (r3 != null) {
                                    kg8.m("Transform3DLutGenerator", 3, r3, apm.INSTANCE);
                                }
                                if (!Result.m105isFailureimpl(fArr)) {
                                    fArr2 = fArr;
                                }
                                fArr2 = fArr2;
                            }
                        }
                        kg8.s("Transform3DLutGenerator", 3, null, xom.INSTANCE, 4);
                    }
                }
            }
            this.f2993a = fArr2;
            kg8.c("TransformHdrToSdr3DLutMapper", 3, new a(this));
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final float[] b() {
            return this.f2993a;
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final int c() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final boolean d() {
            float[] fArr = this.f2993a;
            boolean z = false;
            if (fArr != null && fArr.length == 786432) {
                z = true;
            }
            return !z;
        }
    }

    /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
    /* loaded from: classes8.dex */
    public static final class d implements b {

        /* renamed from: a  reason: collision with root package name */
        public float[] f2994a;

        /* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar) {
                super(0);
                this.this$0 = dVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<init> hlgToSdrGammaLutTable.size=");
                float[] fArr = this.this$0.f2994a;
                sb.append(fArr != null ? Integer.valueOf(fArr.length) : null);
                return sb.toString();
            }
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final void a(HdrTransformData hdrTransformData) {
            int[] srgbDstGammaTable;
            float[] fArr;
            float f;
            Intrinsics.checkNotNullParameter(hdrTransformData, "data");
            if (this.f2994a == null) {
                float[] fArr2 = new float[1024];
                Arrays.fill(fArr2, 0.0f);
                this.f2994a = fArr2;
            }
            int[] hlgDstGammaTable = hdrTransformData.getHlgDstGammaTable();
            if (!(hlgDstGammaTable == null || (srgbDstGammaTable = hdrTransformData.getSrgbDstGammaTable()) == null || (fArr = this.f2994a) == null)) {
                int length = hlgDstGammaTable.length;
                Intrinsics.checkNotNullParameter(hlgDstGammaTable, "hdrGamTable");
                Intrinsics.checkNotNullParameter(srgbDstGammaTable, "sdrGamTable");
                Intrinsics.checkNotNullParameter(fArr, "transTable");
                int i = length - 1;
                int i2 = hlgDstGammaTable[i];
                float f2 = ((float) 1) + 1023.0f;
                int i3 = (int) f2;
                int[] iArr = new int[257];
                float f3 = f2 / ((float) i);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = (int) (((float) i4) * f3);
                }
                int i5 = (int) 1023.0f;
                iArr[i] = i5;
                float[] fArr3 = new float[1024];
                if (i2 == i5) {
                    fw5.d(hlgDstGammaTable, iArr, fArr3, length, 1024);
                } else {
                    fw5.d(hlgDstGammaTable, iArr, fArr3, length, i2);
                    while (i2 < i3) {
                        fArr3[i2] = fArr3[i2 - 1];
                        i2++;
                    }
                }
                int i6 = 0;
                for (int i7 = 1024; i6 < i7; i7 = 1024) {
                    float f4 = fArr3[i6];
                    if (Math.abs(f4 - 0.0f) >= 1.0E-7f) {
                        if (Math.abs(f4 - ((float) AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES)) < 1.0E-7f) {
                            f = (float) srgbDstGammaTable[i];
                        } else {
                            int intValue = ((Number) tgc.f(Integer.valueOf((int) (f4 / ((float) 4))), 0, 255)).intValue();
                            int i8 = iArr[intValue];
                            float f5 = (float) i8;
                            if (f4 >= f5) {
                                int i9 = intValue + 1;
                                int i10 = iArr[i9];
                                if (f4 <= ((float) i10)) {
                                    int i11 = srgbDstGammaTable[i9];
                                    int i12 = srgbDstGammaTable[intValue];
                                    f = kw5.a(f4, f5, ((float) (i11 - i12)) / ((float) (i10 - i8)), (float) i12);
                                }
                            }
                        }
                        fArr[i6] = f;
                        fArr[i6] = ((Number) tgc.f(Float.valueOf(f * 9.775171E-4f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                        i6++;
                    }
                    f = 0.0f;
                    fArr[i6] = f;
                    fArr[i6] = ((Number) tgc.f(Float.valueOf(f * 9.775171E-4f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                    i6++;
                }
                kg8.c("TransformHdrToSdrGammaMapper", 3, new a(this));
            }
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final float[] b() {
            return this.f2994a;
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final int c() {
            return 1;
        }

        @Override // com.oplus.aiunit.vision.cu9.b
        public final boolean d() {
            float[] fArr = this.f2994a;
            boolean z = false;
            if (fArr != null && fArr.length == 1024) {
                z = true;
            }
            return !z;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cu9(boolean z, HdrTransformData hdrTransformData, tpm tpm) {
        super(z, hdrTransformData, tpm);
        Intrinsics.checkNotNullParameter(tpm, "transformConfig");
        this.f = tpm;
    }

    @Override // com.oplus.aiunit.vision.aq1
    public final boolean a() {
        b bVar = this.h;
        if (bVar != null) {
            return bVar.d();
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.aq1
    public final void b(eri eri, hnn hnn, hnn hnn2, ColorSpace colorSpace, HdrTransformData hdrTransformData) {
        float[] b2;
        Integer num;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(hnn, "inputTexture");
        Intrinsics.checkNotNullParameter(hnn2, "outputTexture");
        Intrinsics.checkNotNullParameter(colorSpace, "outputColorSpace");
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        b bVar = this.h;
        if (bVar != null && (b2 = bVar.b()) != null) {
            pkd pkd = pkd.f;
            eri.i(pkd);
            gsi.d.getClass();
            l3b l3b = (l3b) gsi.b.b(l3b.class);
            seb.a aVar = seb.d;
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), hnn);
            eri.n(aVar.a(pkd, "outputTexture"), hnn2);
            eri.n(aVar.a(pkd, "hdrTransformData"), b2);
            seb a2 = aVar.a(pkd, "hdrTransformHdrToSdrMappingType");
            b bVar2 = this.h;
            if (bVar2 != null) {
                num = Integer.valueOf(bVar2.c());
            } else {
                num = null;
            }
            eri.n(a2, num);
            eri.n(aVar.a(pkd, "deviceHdrSdrRatio"), this.f.f10465a.invoke());
            eri.n(aVar.a(pkd, "hdrTransformCcmData"), this.i);
            l3b.f(eri, null);
            GlUtil.a();
        }
    }

    @Override // com.oplus.aiunit.vision.aq1
    public final String c() {
        return this.g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.aq1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(com.oplus.gallery.foundation.codec.extend.HdrTransformData r10) {
        /*
            r9 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.oplus.aiunit.vision.cu9$a r0 = com.oplus.aiunit.vision.cu9.j
            r0.getClass()
            float[] r0 = r10.getCcmData()
            r1 = 3
            java.lang.String r2 = "HdrVideoOliveSelfTransformGLProcessor"
            if (r0 != 0) goto L_0x001f
            com.oplus.aiunit.vision.bu9 r0 = new com.oplus.aiunit.vision.bu9
            r0.<init>(r10)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
            goto L_0x004a
        L_0x001f:
            int r3 = r0.length
            r4 = 9
            if (r3 == r4) goto L_0x002d
            com.oplus.aiunit.vision.zt9 r0 = new com.oplus.aiunit.vision.zt9
            r0.<init>(r3)
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
            goto L_0x004a
        L_0x002d:
            int r3 = r0.length
            r4 = 0
            r5 = r4
        L_0x0030:
            r6 = 1
            if (r5 >= r3) goto L_0x0042
            r7 = r0[r5]
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L_0x003b
            goto L_0x003c
        L_0x003b:
            r6 = r4
        L_0x003c:
            if (r6 != 0) goto L_0x003f
            goto L_0x0043
        L_0x003f:
            int r5 = r5 + 1
            goto L_0x0030
        L_0x0042:
            r4 = r6
        L_0x0043:
            if (r4 == 0) goto L_0x004c
            com.oplus.aiunit.vision.au9 r0 = com.oplus.aiunit.vision.au9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r1, r0)
        L_0x004a:
            float[] r0 = com.oplus.aiunit.vision.cu9.k
        L_0x004c:
            r9.i = r0
            boolean r0 = r10.getGammaEnable()
            if (r0 == 0) goto L_0x005a
            com.oplus.aiunit.vision.cu9$d r0 = new com.oplus.aiunit.vision.cu9$d
            r0.<init>()
            goto L_0x0067
        L_0x005a:
            boolean r0 = r10.getLutEnable()
            if (r0 == 0) goto L_0x0066
            com.oplus.aiunit.vision.cu9$c r0 = new com.oplus.aiunit.vision.cu9$c
            r0.<init>()
            goto L_0x0067
        L_0x0066:
            r0 = 0
        L_0x0067:
            r9.h = r0
            if (r0 == 0) goto L_0x006e
            r0.a(r10)
        L_0x006e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cu9.d(com.oplus.gallery.foundation.codec.extend.HdrTransformData):void");
    }
}
