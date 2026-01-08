package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Size;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkSwitchAnimType;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkSheet.kt */
@SourceDebugExtension({"SMAP\nWatermarkSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,792:1\n1#2:793\n314#3,11:794\n*S KotlinDebug\n*F\n+ 1 WatermarkSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkSheet\n*L\n697#1:794,11\n*E\n"})
/* loaded from: classes10.dex */
public final class hzn extends ljk {
    public WatermarkPattern A = WatermarkPattern.PATTERN_NO_WATERMARK;
    public boolean B;
    public Bitmap r;
    public dx6 s;
    public boolean t;
    public boolean u;
    public Bitmap v;
    public jsn w;
    public jsn x;
    public jsn y;
    public jsn z;

    /* compiled from: WatermarkSheet.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5302a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_NO_WATERMARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f5302a = iArr;
            int[] iArr2 = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr2[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
            int[] iArr3 = new int[SpringFestivalStyle.values().length];
            try {
                iArr3[SpringFestivalStyle.GREETING.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SpringFestivalStyle.LOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[SpringFestivalStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            c = iArr3;
        }
    }

    /* compiled from: WatermarkSheet.kt */
    @SourceDebugExtension({"SMAP\nWatermarkSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkSheet$addWatermark$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,792:1\n1#2:793\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<pqn, Unit> {
        final /* synthetic */ jsn $watermarkInfo;
        final /* synthetic */ hzn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hzn hzn, jsn jsn) {
            super(1);
            this.this$0 = hzn;
            this.$watermarkInfo = jsn;
        }

        public static final void invoke$lambda$1(hzn hzn, pqn pqn, jsn jsn, boolean z, Bitmap bitmap, yyl yyl) {
            Intrinsics.checkNotNullParameter(hzn, "this$0");
            Intrinsics.checkNotNullParameter(pqn, "$watermarkTaskResult");
            if (z) {
                hzn.c.p(pqn.e);
                RectF rectF = pqn.d;
                if (rectF == null) {
                    kg8.K("WatermarkSheet", "[updateWatermarkData] data is null.", null);
                } else {
                    sua sua = hzn.c.b.f11340a;
                    if (sua instanceof isn) {
                        ((isn) sua).l(rectF);
                    }
                }
                hzn.r0(jsn);
                if (!Intrinsics.areEqual(hzn.r, hzn.v)) {
                    w52.r(hzn.r);
                }
                Bitmap bitmap2 = pqn.e;
                if (bitmap2 != null) {
                    hzn.r = bitmap2;
                }
                if (yyl != null) {
                    hzn.c.b.f = yyl;
                } else {
                    kg8.o("WatermarkSheet", "[uploadTexture] uploadedTexture is null", null);
                }
            } else {
                kg8.o("WatermarkSheet", "[addWatermark] updateTexture failed.", null);
            }
        }

        public static final void invoke$lambda$2() {
            kim.g(R$string.picture3d_ai_filter_toast_add_failed);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
            invoke(pqn);
            return Unit.INSTANCE;
        }

        public final void invoke(pqn pqn) {
            Context v0;
            Intrinsics.checkNotNullParameter(pqn, "watermarkTaskResult");
            Context context = null;
            WatermarkPattern watermarkPattern = null;
            context = null;
            if (pqn.f8620a) {
                hzn hzn = this.this$0;
                Bitmap bitmap = pqn.e;
                Bitmap bitmap2 = pqn.f;
                jsn jsn = this.$watermarkInfo;
                nwn nwn = jsn.b;
                if (nwn != null) {
                    watermarkPattern = nwn.f7819a;
                }
                hzn.s0(bitmap, bitmap2, watermarkPattern, new izn(hzn, pqn, jsn));
            } else {
                if ((pqn.b == WatermarkCode.DRAW_BACKGROUND_EXCEED_LIMIT ? 1 : null) != null) {
                    kg8.e("WatermarkSheet", "[addWatermark] bitmapHeightExceedLimit.", null);
                    q8h q8h = this.this$0.b;
                    if (!(q8h == null || (v0 = q8h.v0()) == null)) {
                        context = v0.getApplicationContext();
                    }
                    new Handler(context.getMainLooper()).post(new cl3(1));
                }
            }
            this.this$0.B = false;
        }
    }

    public static boolean j0(isn isn) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        if (isn == null) {
            return false;
        }
        nwn i = isn.i();
        if (i != null) {
            z = i.b;
        } else {
            z = false;
        }
        if (!z) {
            nwn i2 = isn.i();
            if (i2 != null) {
                z2 = i2.c;
            } else {
                z2 = false;
            }
            if (!z2) {
                nwn i3 = isn.i();
                if (i3 != null) {
                    z3 = i3.d;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    qpn h = isn.h();
                    if (h != null) {
                        str = h.f9105a;
                    } else {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static WatermarkSwitchAnimType l0(WatermarkPattern watermarkPattern) {
        int i;
        if (watermarkPattern == null) {
            i = -1;
        } else {
            i = a.f5302a[watermarkPattern.ordinal()];
        }
        switch (i) {
            case 1:
                return WatermarkSwitchAnimType.ANIM_NORMAL;
            case 2:
                return WatermarkSwitchAnimType.ANIM_PRIVACY;
            case 3:
                return WatermarkSwitchAnimType.ANIM_NO_WATERMARK;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return WatermarkSwitchAnimType.ANIM_FRAME;
            default:
                return WatermarkSwitchAnimType.ANIM_NO_WATERMARK;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void E(boolean z) {
        super.E(false);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        dx6 dx6;
        jsn jsn;
        String str;
        qpn h;
        jsn jsn2;
        super.F();
        this.r = u(this.c.b.e);
        this.v = w(false);
        this.t = true;
        pe6 pe6 = this.e.h;
        dx6 dx62 = null;
        if (pe6 instanceof dx6) {
            dx6 = (dx6) pe6;
        } else {
            dx6 = null;
        }
        this.s = dx6;
        isn y = y();
        if (y == null || (jsn2 = y.e) == null) {
            jsn = null;
        } else {
            jsn = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
        this.w = jsn;
        k0(jsn);
        t0();
        isn y2 = y();
        if (y2 == null || (h = y2.h()) == null || (str = h.f9105a) == null) {
            str = "";
        }
        pe6 pe62 = i0().h;
        if (pe62 instanceof dx6) {
            dx62 = (dx6) pe62;
        }
        if (dx62 != null) {
            dx62.M0(str);
        }
        r0(this.w);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.c.e();
        dx6 dx6 = this.s;
        if (dx6 != null) {
            dx6.g0(new bk3(this, 9));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        if (bVar != null) {
            bVar.onPrepared();
        }
        if (Z(this.c.b.f, this.r)) {
            this.c.p(this.r);
            q(bVar, true);
            return 0;
        }
        q(bVar, false);
        return 6;
    }

    public final void a0(WatermarkPattern watermarkPattern) {
        isn isn;
        WatermarkPattern watermarkPattern2;
        jsn jsn;
        nwn i;
        Intrinsics.checkNotNullParameter(watermarkPattern, "watermarkPattern");
        if (this.B || i0().V()) {
            t0();
            return;
        }
        sua sua = this.c.b.f11340a;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (isn == null || (i = isn.i()) == null) {
            watermarkPattern2 = null;
        } else {
            watermarkPattern2 = i.f7819a;
        }
        if (watermarkPattern2 != watermarkPattern) {
            if (isn != null) {
                jsn = isn.e;
            } else {
                jsn = null;
            }
            k0(jsn);
            if (isn != null) {
                isn.b(watermarkPattern, null);
            }
            t0();
            b0();
        }
    }

    public final void b0() {
        Bitmap bitmap = this.v;
        jsn p = p();
        if (bitmap != null) {
            this.B = true;
            myn myn = this.k;
            Intrinsics.checkNotNullExpressionValue(myn, "mWatermarkProcessor");
            myn.b(bitmap, p, false, new b(this, p));
        }
    }

    public final void c0(String str) {
        qpn qpn;
        String str2;
        isn y = y();
        jsn jsn = null;
        jsn jsn2 = null;
        qpn qpn2 = null;
        if (y != null) {
            qpn = y.h();
        } else {
            qpn = null;
        }
        if (qpn == null) {
            qpn qpn3 = new qpn(str);
            if (y != null) {
                jsn jsn3 = y.e;
                if (jsn3 != null) {
                    jsn2 = jsn.a(jsn3, null, null, qpn3, null, null, null, null, null, null, null, null, false, 8187);
                }
                y.e = jsn2;
            }
            m0();
            return;
        }
        qpn h = y.h();
        if (h != null) {
            str2 = h.f9105a;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, str)) {
            jsn jsn4 = y.e;
            if (jsn4 != null) {
                if (y.h() != null) {
                    qpn2 = new qpn(str);
                }
                jsn = jsn.a(jsn4, null, null, qpn2, null, null, null, null, null, null, null, null, false, 8187);
            }
            y.e = jsn;
            m0();
        }
    }

    public final void d0(int i) {
        isn isn;
        boolean z;
        nwn i2;
        WatermarkTextSize watermarkTextSize;
        sua sua = this.c.b.f11340a;
        jsn jsn = null;
        nwn nwn = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (j0(isn)) {
            if (isn == null || (i2 = isn.i()) == null || (watermarkTextSize = i2.e) == null || watermarkTextSize.ordinal() != i) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (isn != null) {
                    jsn jsn2 = isn.e;
                    if (jsn2 != null) {
                        nwn i3 = isn.i();
                        if (i3 != null) {
                            nwn = nwn.a(i3, null, false, false, false, WatermarkTextSize.values()[i], null, null, 0, 0.0d, 0.0d, 2031);
                        }
                        jsn = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                    }
                    isn.e = jsn;
                }
                t0();
                b0();
            }
        }
    }

    public final void e0(int i) {
        isn isn;
        boolean z;
        nwn i2;
        WatermarkPosition watermarkPosition;
        sua sua = this.c.b.f11340a;
        jsn jsn = null;
        nwn nwn = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (j0(isn)) {
            if (isn == null || (i2 = isn.i()) == null || (watermarkPosition = i2.f) == null || watermarkPosition.ordinal() != i) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (isn != null) {
                    jsn jsn2 = isn.e;
                    if (jsn2 != null) {
                        nwn i3 = isn.i();
                        if (i3 != null) {
                            nwn = nwn.a(i3, null, false, false, false, null, WatermarkPosition.values()[i], null, 0, 0.0d, 0.0d, 2015);
                        }
                        jsn = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                    }
                    isn.e = jsn;
                }
                t0();
                b0();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f0(boolean r19) {
        /*
            r18 = this;
            com.oplus.aiunit.vision.isn r0 = r18.y()
            if (r0 == 0) goto L_0x0014
            com.oplus.aiunit.vision.nwn r1 = r0.i()
            if (r1 == 0) goto L_0x0014
            boolean r1 = r1.b
            r4 = r19
            if (r1 != r4) goto L_0x0016
            r1 = 1
            goto L_0x0017
        L_0x0014:
            r4 = r19
        L_0x0016:
            r1 = 0
        L_0x0017:
            if (r1 != 0) goto L_0x0061
            if (r0 != 0) goto L_0x001c
            goto L_0x005e
        L_0x001c:
            com.oplus.aiunit.vision.jsn r1 = r0.e
            r2 = 0
            if (r1 == 0) goto L_0x005c
            r16 = 0
            com.oplus.aiunit.vision.nwn r3 = r0.i()
            if (r3 == 0) goto L_0x0048
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r17 = 2045(0x7fd, float:2.866E-42)
            r2 = r3
            r3 = r5
            r4 = r19
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r13 = r14
            r15 = r17
            com.oplus.aiunit.vision.nwn r2 = com.oplus.aiunit.vision.nwn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15)
        L_0x0048:
            r4 = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 8189(0x1ffd, float:1.1475E-41)
            r2 = r1
            r3 = r16
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x005c:
            r0.e = r2
        L_0x005e:
            r18.m0()
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hzn.f0(boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g0(boolean r19) {
        /*
            r18 = this;
            com.oplus.aiunit.vision.isn r0 = r18.y()
            if (r0 == 0) goto L_0x0014
            com.oplus.aiunit.vision.nwn r1 = r0.i()
            if (r1 == 0) goto L_0x0014
            boolean r1 = r1.c
            r5 = r19
            if (r1 != r5) goto L_0x0016
            r1 = 1
            goto L_0x0017
        L_0x0014:
            r5 = r19
        L_0x0016:
            r1 = 0
        L_0x0017:
            if (r1 != 0) goto L_0x0061
            if (r0 != 0) goto L_0x001c
            goto L_0x005e
        L_0x001c:
            com.oplus.aiunit.vision.jsn r1 = r0.e
            r2 = 0
            if (r1 == 0) goto L_0x005c
            r16 = 0
            com.oplus.aiunit.vision.nwn r3 = r0.i()
            if (r3 == 0) goto L_0x0048
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r17 = 2043(0x7fb, float:2.863E-42)
            r2 = r3
            r3 = r4
            r4 = r6
            r5 = r19
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r13 = r14
            r15 = r17
            com.oplus.aiunit.vision.nwn r2 = com.oplus.aiunit.vision.nwn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15)
        L_0x0048:
            r4 = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 8189(0x1ffd, float:1.1475E-41)
            r2 = r1
            r3 = r16
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x005c:
            r0.e = r2
        L_0x005e:
            r18.m0()
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hzn.g0(boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h0(boolean r19) {
        /*
            r18 = this;
            com.oplus.aiunit.vision.isn r0 = r18.y()
            if (r0 == 0) goto L_0x0014
            com.oplus.aiunit.vision.nwn r1 = r0.i()
            if (r1 == 0) goto L_0x0014
            boolean r1 = r1.d
            r6 = r19
            if (r1 != r6) goto L_0x0016
            r1 = 1
            goto L_0x0017
        L_0x0014:
            r6 = r19
        L_0x0016:
            r1 = 0
        L_0x0017:
            if (r1 != 0) goto L_0x0061
            if (r0 != 0) goto L_0x001c
            goto L_0x005e
        L_0x001c:
            com.oplus.aiunit.vision.jsn r1 = r0.e
            r2 = 0
            if (r1 == 0) goto L_0x005c
            r16 = 0
            com.oplus.aiunit.vision.nwn r3 = r0.i()
            if (r3 == 0) goto L_0x0048
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r17 = 2039(0x7f7, float:2.857E-42)
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r7
            r6 = r19
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r13 = r14
            r15 = r17
            com.oplus.aiunit.vision.nwn r2 = com.oplus.aiunit.vision.nwn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15)
        L_0x0048:
            r4 = r2
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 8189(0x1ffd, float:1.1475E-41)
            r2 = r1
            r3 = r16
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L_0x005c:
            r0.e = r2
        L_0x005e:
            r18.m0()
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hzn.h0(boolean):void");
    }

    public final zw6 i0() {
        zd6 zd6 = this.e;
        Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkState");
        return (zw6) zd6;
    }

    public final void k0(jsn jsn) {
        WatermarkPattern watermarkPattern;
        WatermarkPattern watermarkPattern2;
        nwn nwn;
        nwn nwn2;
        nwn nwn3;
        WatermarkPattern watermarkPattern3 = null;
        if (jsn == null || (nwn3 = jsn.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn3.f7819a;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
            this.x = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            return;
        }
        if (jsn == null || (nwn2 = jsn.b) == null) {
            watermarkPattern2 = null;
        } else {
            watermarkPattern2 = nwn2.f7819a;
        }
        if (watermarkPattern2 == WatermarkPattern.PATTERN_PRIVACY) {
            this.y = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            return;
        }
        if (!(jsn == null || (nwn = jsn.b) == null)) {
            watermarkPattern3 = nwn.f7819a;
        }
        if (watermarkPattern3 == WatermarkPattern.PATTERN_SPRING_FESTIVAL) {
            this.z = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
    }

    public final void m0() {
        if (j0(y())) {
            b0();
        } else {
            n0();
        }
    }

    public final void n0() {
        Bitmap bitmap = this.v;
        if (bitmap != null) {
            this.r = bitmap;
        }
        s0(bitmap, null, WatermarkPattern.PATTERN_NO_WATERMARK, new gzn(this));
    }

    public final void o0(yyl yyl, Bitmap bitmap) {
        dx6 dx6;
        zw6 i0 = i0();
        i0.getClass();
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        pe6 pe6 = i0.h;
        if (pe6 instanceof dx6) {
            dx6 = (dx6) pe6;
        } else {
            dx6 = null;
        }
        if (dx6 != null) {
            Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            Bitmap f = w52.f(bitmap, null);
            dx6.D = f;
            w52.g(bitmap, f);
            dx6.E = yyl;
        }
    }

    public final void p0(yyl yyl, int i) {
        dx6 dx6;
        zw6 i0 = i0();
        i0.getClass();
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        pe6 pe6 = i0.h;
        if (pe6 instanceof dx6) {
            dx6 = (dx6) pe6;
        } else {
            dx6 = null;
        }
        if (dx6 != null) {
            Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            dx6.A0(true);
            Context context = dx6.c;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).runOnUiThread(new ac6(dx6, i, yyl));
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void q(zd6.b bVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        jsn jsn;
        boolean z5;
        jsn jsn2;
        boolean z6;
        jsn jsn3;
        if (z) {
            OperationType operationType = OperationType.WATERMARK_OPERATION_NONE;
            isn y = y();
            jsn jsn4 = this.w;
            boolean z7 = true;
            if (jsn4 == null || !jsn4.i()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                if (y == null || (jsn3 = y.e) == null || !jsn3.i()) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (z6 && z()) {
                    operationType = OperationType.WATERMARK_OPERATION_CHANGE;
                    this.c.f11337a.b(operationType, p(), this.v);
                }
            }
            jsn jsn5 = this.w;
            if (jsn5 == null || !jsn5.i()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                if (y == null || (jsn2 = y.e) == null || jsn2.i()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    operationType = OperationType.WATERMARK_OPERATION_REMOVE;
                    this.c.f11337a.b(operationType, p(), this.v);
                }
            }
            jsn jsn6 = this.w;
            if (jsn6 == null || jsn6.i()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                if (y == null || (jsn = y.e) == null || !jsn.i()) {
                    z7 = false;
                }
                if (z7) {
                    operationType = OperationType.WATERMARK_OPERATION_ADD;
                }
            }
            this.c.f11337a.b(operationType, p(), this.v);
        }
        super.q(bVar, z);
    }

    public final void q0(boolean z, yyl yyl, yyl yyl2, Bitmap bitmap) {
        dx6 dx6 = this.s;
        if (dx6 != null) {
            Intrinsics.checkNotNullParameter(yyl, "postEffectTexture");
            Intrinsics.checkNotNullParameter(yyl2, "withoutWatermarkTexture");
            Intrinsics.checkNotNullParameter(bitmap, "transparentBitmap");
            dx6.A0(true);
            zd6 zd6 = dx6.p;
            zd6.c.M(dx6.t0);
            dx6.u0 = yyl;
            if (!z) {
                PhotoEditorView photoEditorView = zd6.c;
                photoEditorView.e0(yyl2);
                photoEditorView.i0(new Size(yyl2.f(), yyl2.d()));
            }
            dx6.g0(new ax6(0, bitmap, dx6));
        }
    }

    public final void r0(jsn jsn) {
        WatermarkPattern watermarkPattern;
        boolean z = false;
        if (jsn != null && !jsn.i()) {
            z = true;
        }
        if (z || jsn == null) {
            watermarkPattern = WatermarkPattern.PATTERN_NO_WATERMARK;
        } else {
            nwn nwn = jsn.b;
            if (nwn != null) {
                watermarkPattern = nwn.f7819a;
            } else {
                watermarkPattern = null;
            }
        }
        this.A = watermarkPattern;
    }

    public final void s0(Bitmap bitmap, Bitmap bitmap2, WatermarkPattern watermarkPattern, ljk.d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        yyl yyl = new yyl(bitmap);
        yyl yyl2 = new yyl(this.v);
        if (this.A == null) {
            this.A = WatermarkPattern.PATTERN_NO_WATERMARK;
        }
        Pair pair = TuplesKt.to(l0(this.A), l0(watermarkPattern));
        WatermarkSwitchAnimType watermarkSwitchAnimType = WatermarkSwitchAnimType.ANIM_NO_WATERMARK;
        WatermarkSwitchAnimType watermarkSwitchAnimType2 = WatermarkSwitchAnimType.ANIM_FRAME;
        if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType, watermarkSwitchAnimType2))) {
            z = true;
        } else {
            z = Intrinsics.areEqual(pair, TuplesKt.to(WatermarkSwitchAnimType.ANIM_NORMAL, watermarkSwitchAnimType2));
        }
        if (z) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(pair, TuplesKt.to(WatermarkSwitchAnimType.ANIM_PRIVACY, watermarkSwitchAnimType2));
        }
        if (z2) {
            p0(yyl, 1);
            this.u = false;
        } else {
            dx6 dx6 = null;
            if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType2, watermarkSwitchAnimType2))) {
                zw6 i0 = i0();
                i0.getClass();
                Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                pe6 pe6 = i0.h;
                if (pe6 instanceof dx6) {
                    dx6 = (dx6) pe6;
                }
                if (dx6 != null) {
                    Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                    dx6.H = yyl;
                    dx6.A0(true);
                    dx6.g0(new g9n(6, yyl, dx6));
                }
                this.u = false;
            } else if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType2, watermarkSwitchAnimType))) {
                o0(yyl2, bitmap2);
                p0(yyl, 0);
                this.u = false;
            } else {
                WatermarkSwitchAnimType watermarkSwitchAnimType3 = WatermarkSwitchAnimType.ANIM_NORMAL;
                if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType2, watermarkSwitchAnimType3))) {
                    z3 = true;
                } else {
                    z3 = Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType2, WatermarkSwitchAnimType.ANIM_PRIVACY));
                }
                if (z3) {
                    o0(yyl2, bitmap2);
                    p0(yyl, 3);
                    this.u = false;
                } else if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType, watermarkSwitchAnimType3))) {
                    o0(yyl2, bitmap2);
                    zw6 i02 = i0();
                    i02.getClass();
                    Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                    pe6 pe62 = i02.h;
                    if (pe62 instanceof dx6) {
                        dx6 = (dx6) pe62;
                    }
                    if (dx6 != null) {
                        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                        dx6.F = yyl;
                        dx6.N0();
                    }
                    this.u = false;
                } else {
                    WatermarkSwitchAnimType watermarkSwitchAnimType4 = WatermarkSwitchAnimType.ANIM_PRIVACY;
                    if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType, watermarkSwitchAnimType4))) {
                        if (bitmap2 != null) {
                            q0(true, yyl, yyl2, bitmap2);
                        }
                        this.u = false;
                    } else if (Intrinsics.areEqual(pair, TuplesKt.to(watermarkSwitchAnimType3, watermarkSwitchAnimType4))) {
                        if (bitmap2 != null) {
                            q0(false, yyl, yyl2, bitmap2);
                        }
                        this.u = false;
                    } else {
                        this.d.d0(yyl);
                        this.u = true;
                    }
                }
            }
        }
        dVar.a(true, bitmap, yyl);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x011d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0218  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:204:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x023f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x024f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x025d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x026b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x0283  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x02c5  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x02d6  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x02e3  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x02f3  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x03a0  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x03b2  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:559:0x06e4  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:560:0x06eb  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x010a A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void t0() {
        /*
        // Method dump skipped, instructions count: 1792
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hzn.t0():void");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        return this.c.j();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap w(boolean z) {
        if (!this.t) {
            return super.w(z);
        }
        Bitmap bitmap = this.r;
        if (bitmap == null) {
            return super.w(z);
        }
        return bitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:122:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0163 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:166:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean z() {
        /*
        // Method dump skipped, instructions count: 364
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hzn.z():boolean");
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void R() {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
