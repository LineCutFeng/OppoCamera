package com.oplus.gallery.foundation.codec.extend.portraitblur;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RearDepthStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/RearDepthStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/RearDepthData;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class RearDepthStruct extends PortraitBlurDepthStruct<RearDepthData> {
    public final pel.g A;
    public final pel.g B;
    public final pel.g C;
    public final pel.g D;
    public final pel.g E;
    public final pel.g F;
    public final pel.g G;
    public final pel.g H;
    public final pel.g I;
    public final pel.g J;
    public final pel.g K;
    public final pel.c L;
    public final pel.c M;
    public final pel.g N;
    public final pel.g[][] O;
    public final pel.g[] P;
    public final pel.g[][] Q;
    public final pel.g[][] R;
    public final pel.i[][] S;

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13968a;
    public final pel.c[] f;
    public final pel.c[] g;
    public final pel.g j;
    public final pel.g k;
    public final pel.c l;
    public final pel.g m;
    public final pel.b n;
    public final pel.g o;
    public final pel.g p;
    public final pel.g q;
    public final pel.g[] r;
    public final pel.b s;
    public final pel.g t;
    public final pel.g u;
    public final pel.g v;
    public final pel.g w;
    public final pel.c x;
    public final pel.g y;
    public final pel.g z;
    public final pel.g b = new pel.g();
    public final pel.g c = new pel.g();
    public final pel.g d = new pel.g();
    public final pel.g e = new pel.g();
    public final pel.g h = new pel.g();
    public final pel.g i = new pel.g();

    /* compiled from: RearDepthStruct.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ RearDepthStruct this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RearDepthStruct rearDepthStruct) {
            super(0);
            this.this$0 = rearDepthStruct;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "asCameraRearConfig: version = " + this.this$0.f13968a;
        }
    }

    /* compiled from: RearDepthStruct.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ RearDepthStruct this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RearDepthStruct rearDepthStruct) {
            super(0);
            this.this$0 = rearDepthStruct;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "asCameraRearConfig oplusBokehVersion:" + this.this$0.H + ", iso:" + this.this$0.I + ", zoomRatio:" + this.this$0.J + ", focusRoiType:" + this.this$0.K + ", shutter:" + this.this$0.L + ", aecLuxIdx:" + this.this$0.M + ", faceCount:" + this.this$0.N + ", faces:" + this.this$0.O + ", faceAngles:" + this.this$0.P;
        }
    }

    /* compiled from: RearDepthStruct.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toData: is error. " + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RearDepthStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        pel.c cVar = new pel.c();
        this.f13968a = cVar;
        pel.e[] array = array(new pel.c[32]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.f = (pel.c[]) array;
        pel.e[] array2 = array(new pel.c[32]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.g = (pel.c[]) array2;
        kg8.c("RearDepthStruct", 3, new a(this));
        if (cVar.c() >= 2.0f) {
            this.j = new pel.g();
            this.k = new pel.g();
            this.l = new pel.c();
            this.m = new pel.g();
            this.n = new pel.b();
            this.o = new pel.g();
            this.p = new pel.g();
            this.q = new pel.g();
        }
        if (cVar.c() >= 2.2f) {
            this.r = (pel.g[]) array(new pel.g[4]);
            this.s = new pel.b();
        }
        if (cVar.c() >= 2.3f) {
            this.t = new pel.g();
        }
        if (cVar.c() >= 2.4f) {
            this.u = new pel.g();
            this.v = new pel.g();
            this.w = new pel.g();
            this.x = new pel.c();
            this.y = new pel.g();
            this.z = new pel.g();
            this.A = new pel.g();
            this.B = new pel.g();
            this.C = new pel.g();
            this.D = new pel.g();
        }
        if (cVar.c() >= 2.5f) {
            this.E = new pel.g();
            this.F = new pel.g();
            this.G = new pel.g();
        }
        if (cVar.c() >= 4.0f) {
            this.H = new pel.g();
            this.I = new pel.g();
            this.J = new pel.g();
            this.K = new pel.g();
            this.L = new pel.c();
            this.M = new pel.c();
            this.N = new pel.g();
            pel.g[][] gVarArr = new pel.g[10];
            for (int i = 0; i < 10; i++) {
                pel.g[] gVarArr2 = new pel.g[4];
                for (int i2 = 0; i2 < 4; i2++) {
                    gVarArr2[i2] = new pel.g();
                }
                gVarArr[i] = gVarArr2;
            }
            this.O = gVarArr;
            this.P = (pel.g[]) array(new pel.g[10]);
            pel.g[][] gVarArr3 = new pel.g[10];
            for (int i3 = 0; i3 < 10; i3++) {
                pel.g[] gVarArr4 = new pel.g[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM];
                for (int i4 = 0; i4 < 296; i4++) {
                    gVarArr4[i4] = new pel.g();
                }
                gVarArr3[i3] = gVarArr4;
            }
            this.Q = gVarArr3;
            pel.g[][] gVarArr5 = new pel.g[10];
            for (int i5 = 0; i5 < 10; i5++) {
                pel.g[] gVarArr6 = new pel.g[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM];
                for (int i6 = 0; i6 < 296; i6++) {
                    gVarArr6[i6] = new pel.g();
                }
                gVarArr5[i5] = gVarArr6;
            }
            this.R = gVarArr5;
            pel.i[][] iVarArr = new pel.i[10];
            for (int i7 = 0; i7 < 10; i7++) {
                pel.i[] iVarArr2 = new pel.i[CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM];
                for (int i8 = 0; i8 < 296; i8++) {
                    iVarArr2[i8] = new pel.i();
                }
                iVarArr[i7] = iVarArr2;
            }
            this.S = iVarArr;
            kg8.c("RearDepthStruct", 3, new b(this));
        }
    }

    /* renamed from: e */
    public final RearDepthData a() {
        Object obj;
        Object obj2;
        Object obj3;
        Integer num;
        Integer num2;
        Float f;
        Integer num3;
        Boolean bool;
        Integer num4;
        Integer num5;
        Integer num6;
        int[] iArr;
        Boolean bool2;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Float f2;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer num14;
        Integer num15;
        Integer num16;
        Integer num17;
        Integer num18;
        Integer num19;
        Integer num20;
        Integer num21;
        Integer num22;
        Integer num23;
        Float f3;
        Float f4;
        Integer num24;
        int[][] iArr2;
        int[] iArr3;
        int[][] iArr4;
        int[][] iArr5;
        Integer num25;
        Integer num26;
        Float f5;
        int[][] iArr6;
        try {
            Result.Companion companion = Result.Companion;
            Float valueOf = Float.valueOf(this.f13968a.c());
            Integer valueOf2 = Integer.valueOf(this.b.c());
            Integer valueOf3 = Integer.valueOf(this.c.c());
            Integer valueOf4 = Integer.valueOf(this.d.c());
            Integer valueOf5 = Integer.valueOf(this.e.c());
            float[] b2 = b(this.f);
            float[] b3 = b(this.g);
            Integer valueOf6 = Integer.valueOf(this.h.c());
            Integer valueOf7 = Integer.valueOf(this.i.c());
            pel.g gVar = this.j;
            if (gVar != null) {
                num = Integer.valueOf(gVar.c());
            } else {
                num = null;
            }
            pel.g gVar2 = this.k;
            if (gVar2 != null) {
                num2 = Integer.valueOf(gVar2.c());
            } else {
                num2 = null;
            }
            pel.c cVar = this.l;
            if (cVar != null) {
                f = Float.valueOf(cVar.c());
            } else {
                f = null;
            }
            pel.g gVar3 = this.m;
            if (gVar3 != null) {
                num3 = Integer.valueOf(gVar3.c());
            } else {
                num3 = null;
            }
            pel.b bVar = this.n;
            if (bVar != null) {
                bool = Boolean.valueOf(bVar.c());
            } else {
                bool = null;
            }
            pel.g gVar4 = this.o;
            if (gVar4 != null) {
                num4 = Integer.valueOf(gVar4.c());
            } else {
                num4 = null;
            }
            pel.g gVar5 = this.p;
            if (gVar5 != null) {
                num5 = Integer.valueOf(gVar5.c());
            } else {
                num5 = null;
            }
            pel.g gVar6 = this.q;
            if (gVar6 != null) {
                num6 = Integer.valueOf(gVar6.c());
            } else {
                num6 = null;
            }
            pel.g[] gVarArr = this.r;
            if (gVarArr != null) {
                iArr = ExtendStruct.c(gVarArr);
            } else {
                iArr = null;
            }
            pel.b bVar2 = this.s;
            if (bVar2 != null) {
                bool2 = Boolean.valueOf(bVar2.c());
            } else {
                bool2 = null;
            }
            pel.g gVar7 = this.t;
            if (gVar7 != null) {
                num7 = Integer.valueOf(gVar7.c());
            } else {
                num7 = null;
            }
            pel.g gVar8 = this.u;
            if (gVar8 != null) {
                num8 = Integer.valueOf(gVar8.c());
            } else {
                num8 = null;
            }
            pel.g gVar9 = this.v;
            if (gVar9 != null) {
                num9 = Integer.valueOf(gVar9.c());
            } else {
                num9 = null;
            }
            pel.g gVar10 = this.w;
            if (gVar10 != null) {
                num10 = Integer.valueOf(gVar10.c());
            } else {
                num10 = null;
            }
            pel.c cVar2 = this.x;
            if (cVar2 != null) {
                f2 = Float.valueOf(cVar2.c());
            } else {
                f2 = null;
            }
            pel.g gVar11 = this.y;
            if (gVar11 != null) {
                num11 = Integer.valueOf(gVar11.c());
            } else {
                num11 = null;
            }
            pel.g gVar12 = this.z;
            if (gVar12 != null) {
                num12 = Integer.valueOf(gVar12.c());
            } else {
                num12 = null;
            }
            pel.g gVar13 = this.A;
            if (gVar13 != null) {
                num13 = Integer.valueOf(gVar13.c());
            } else {
                num13 = null;
            }
            pel.g gVar14 = this.B;
            if (gVar14 != null) {
                num14 = Integer.valueOf(gVar14.c());
            } else {
                num14 = null;
            }
            pel.g gVar15 = this.C;
            if (gVar15 != null) {
                num15 = Integer.valueOf(gVar15.c());
            } else {
                num15 = null;
            }
            pel.g gVar16 = this.D;
            if (gVar16 != null) {
                num16 = Integer.valueOf(gVar16.c());
            } else {
                num16 = null;
            }
            pel.g gVar17 = this.E;
            if (gVar17 != null) {
                num17 = Integer.valueOf(gVar17.c());
            } else {
                num17 = null;
            }
            pel.g gVar18 = this.F;
            if (gVar18 != null) {
                num18 = Integer.valueOf(gVar18.c());
            } else {
                num18 = null;
            }
            pel.g gVar19 = this.G;
            if (gVar19 != null) {
                num19 = Integer.valueOf(gVar19.c());
            } else {
                num19 = null;
            }
            pel.g gVar20 = this.H;
            if (gVar20 != null) {
                num20 = Integer.valueOf(gVar20.c());
            } else {
                num20 = null;
            }
            pel.g gVar21 = this.I;
            if (gVar21 != null) {
                num21 = Integer.valueOf(gVar21.c());
            } else {
                num21 = null;
            }
            pel.g gVar22 = this.J;
            if (gVar22 != null) {
                num22 = Integer.valueOf(gVar22.c());
            } else {
                num22 = null;
            }
            pel.g gVar23 = this.K;
            if (gVar23 != null) {
                num23 = Integer.valueOf(gVar23.c());
            } else {
                num23 = null;
            }
            pel.c cVar3 = this.L;
            if (cVar3 != null) {
                f3 = Float.valueOf(cVar3.c());
            } else {
                f3 = null;
            }
            pel.c cVar4 = this.M;
            if (cVar4 != null) {
                f4 = Float.valueOf(cVar4.c());
            } else {
                f4 = null;
            }
            pel.g gVar24 = this.N;
            if (gVar24 != null) {
                num24 = Integer.valueOf(gVar24.c());
            } else {
                num24 = null;
            }
            pel.g[][] gVarArr2 = this.O;
            if (gVarArr2 != null) {
                iArr2 = ExtendStruct.d(gVarArr2);
            } else {
                iArr2 = null;
            }
            pel.g[] gVarArr3 = this.P;
            if (gVarArr3 != null) {
                iArr3 = ExtendStruct.c(gVarArr3);
            } else {
                iArr3 = null;
            }
            pel.g[][] gVarArr4 = this.Q;
            if (gVarArr4 != null) {
                iArr4 = ExtendStruct.d(gVarArr4);
            } else {
                iArr4 = null;
            }
            pel.g[][] gVarArr5 = this.R;
            if (gVarArr5 != null) {
                iArr5 = ExtendStruct.d(gVarArr5);
            } else {
                iArr5 = null;
            }
            pel.i[][] iVarArr = this.S;
            if (iVarArr != null) {
                Intrinsics.checkNotNullParameter(iVarArr, "<this>");
                int length = iVarArr.length;
                int[][] iArr7 = new int[length];
                f5 = f;
                int i = 0;
                while (i < length) {
                    int length2 = iVarArr[i].length;
                    int[] iArr8 = new int[length2];
                    for (int i2 = 0; i2 < length2; i2++) {
                        iArr8[i2] = iVarArr[i][i2].c();
                    }
                    iArr7[i] = iArr8;
                    i++;
                    length = length;
                    num2 = num2;
                    num = num;
                }
                num25 = num;
                num26 = num2;
                iArr6 = iArr7;
            } else {
                num25 = num;
                num26 = num2;
                f5 = f;
                iArr6 = null;
            }
            obj = Result.m99constructorimpl(new RearDepthData(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, b2, b3, valueOf6, valueOf7, num25, num26, f5, num3, bool, num4, num5, num6, iArr, bool2, num7, num8, num9, num10, f2, num11, num12, num13, num14, num15, num16, num17, num18, num19, num20, num21, num22, num23, f3, f4, num24, iArr2, iArr3, iArr4, iArr5, iArr6));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            obj2 = null;
            kg8.s("RearDepthStruct", 3, null, new c(r1), 4);
        } else {
            obj2 = null;
        }
        if (Result.m105isFailureimpl(obj)) {
            obj3 = obj2;
        } else {
            obj3 = obj;
        }
        return (RearDepthData) obj3;
    }
}
