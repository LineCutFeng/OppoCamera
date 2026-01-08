package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.oplus.aiunit.vision.syn;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalBgColor;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.watermark.PrivacyDataStatus;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: WatermarkVM.kt */
@SourceDebugExtension({"SMAP\nWatermarkVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1537:1\n29#2:1538\n29#2:1540\n29#2:1553\n29#2:1555\n81#3:1539\n81#3:1541\n81#3:1554\n81#3:1556\n314#4,11:1542\n1#5:1557\n*S KotlinDebug\n*F\n+ 1 WatermarkVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkVM\n*L\n570#1:1538\n660#1:1540\n1031#1:1553\n1052#1:1555\n570#1:1539\n660#1:1541\n1031#1:1554\n1052#1:1556\n673#1:1542,11\n*E\n"})
/* loaded from: classes10.dex */
public final class z0o extends s96 {
    public static final int D = R$id.picture3d_editor_id_watermark_none;
    public static final int E = R$id.picture3d_editor_id_watermark_spring_festival;
    public static final int F = R$id.picture3d_editor_id_watermark_common;
    public static final int G = R$id.picture3d_editor_id_watermark_hasselblad;
    public static final int H = R$id.picture3d_editor_id_watermark_privacy;
    public static final int O = R$id.picture3d_editor_id_watermark_frame;
    public static final int P = R$id.picture3d_editor_id_watermark_street;
    public static final int Q = R$id.picture3d_editor_id_watermark_lonely_planet;
    public static final int R = R$id.picture3d_editor_id_watermark_color;
    public d4a B;
    public boolean C;
    public jsn f;
    public jsn g;
    public jsn h;
    public jsn i;
    public jsn j;
    public Bitmap l;
    public Boolean m;
    public k8i<w0o> p;
    public k8i<PrivacyDataStatus> q;
    public w5f k = new w5f((String) null, false, false, false, false, 0, 127);
    public int n = -1;
    public final Lazy o = LazyKt.lazy(new k(this));
    public final Lazy r = LazyKt.lazy(new m(this));
    public final l s = new l(this);
    public final j t = new j(this);
    public final q u = new q(this);
    public final e v = new e(this);
    public final d w = new d(this);
    public final i x = new i(this);
    public final r y = new r(this);
    public final f z = new f(this);
    public final y0o A = new y0o(this);

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12792a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[PrivacyWatermarkStyle.values().length];
            try {
                iArr[PrivacyWatermarkStyle.APPLY_CERTIFICATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacyWatermarkStyle.REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrivacyWatermarkStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12792a = iArr;
            int[] iArr2 = new int[SpringFestivalStyle.values().length];
            try {
                iArr2[SpringFestivalStyle.GREETING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SpringFestivalStyle.LOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SpringFestivalStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[WatermarkPattern.values().length];
            try {
                iArr3[WatermarkPattern.PATTERN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_STREET.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_FRAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            c = iArr3;
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[addPrivacyWatermark] WatermarkAnimating return";
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ z0o this$0;

        /* compiled from: WatermarkVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ z0o this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(z0o z0o) {
                super(0);
                this.this$0 = z0o;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                k8i<PrivacyDataStatus> k8i = this.this$0.q;
                if (k8i != null) {
                    k8i.a(PrivacyDataStatus.READY);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(z0o z0o) {
            super(1);
            this.this$0 = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            z0o.o(this.this$0, mp6, WatermarkCode.ADD_WATERMARK);
            z0o z0o = this.this$0;
            fw4.a(z0o, new a(z0o));
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12793a;

        public d(z0o z0o) {
            this.f12793a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            z0o z0o = this.f12793a;
            z0o.T(1);
            ie72.a(false, true);
            boolean H = z0o.H(z0o.g);
            xpa xpa = z0o.c;
            if (H) {
                kg8.b("WatermarkVM", 3, "[restoreWatermark] content is changed, so restore it");
                if (xpa != null) {
                    han.e(xpa, "WatermarkEditingVM/RestoreWatermarkIfNeed", Boolean.TRUE, Boolean.FALSE);
                }
            }
            if (xpa != null) {
                d4a d4a = z0o.B;
                if (d4a != null) {
                    y0o y0o = z0o.A;
                    d4a.h(Const.KEY_WATERMARK_DISPLAY_RECT, y0o);
                    d4a.h(Const.KEY_WATERMARK_TRANSPARENT, y0o);
                }
                xpa.h("OperatingVM/EffectUsage", z0o.z);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12794a;

        public e(z0o z0o) {
            this.f12794a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            z86 z86;
            jsn jsn;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            z0o z0o = this.f12794a;
            z0o.T(0);
            boolean H = z0o.H(z0o.g);
            xpa xpa = z0o.c;
            if (H) {
                if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                    jsn jsn2 = z0o.g;
                    if (jsn2 != null) {
                        jsn = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
                    } else {
                        jsn = null;
                    }
                    z86.b = jsn;
                }
                ie72.a(true, true);
            } else {
                ie72.a(false, true);
            }
            if (xpa != null) {
                d4a d4a = z0o.B;
                if (d4a != null) {
                    y0o y0o = z0o.A;
                    d4a.h(Const.KEY_WATERMARK_DISPLAY_RECT, y0o);
                    d4a.h(Const.KEY_WATERMARK_TRANSPARENT, y0o);
                }
                xpa.h("OperatingVM/EffectUsage", z0o.z);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(z0o z0o) {
            super(1);
            this.this$0 = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            Intrinsics.checkNotNullParameter(d4a, "it");
            z0o z0o = this.this$0;
            int i = z0o.D;
            z0o.getClass();
            String b = d4a.c().b();
            AvEffect.k0.f14113a.getClass();
            if (Intrinsics.areEqual(b, AvEffect.k0.b)) {
                d4a d4a2 = z0o.B;
                y0o y0o = z0o.A;
                if (d4a2 != null) {
                    d4a2.h(Const.KEY_WATERMARK_DISPLAY_RECT, y0o);
                    d4a2.h(Const.KEY_WATERMARK_TRANSPARENT, y0o);
                }
                d4a.e(Const.KEY_WATERMARK_DISPLAY_RECT, y0o);
                d4a.e(Const.KEY_WATERMARK_TRANSPARENT, y0o);
                z0o.B = d4a;
            }
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ Function1<mp6, Unit> $listener;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.mp6, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Function1<? super mp6, Unit> function1) {
            super(1);
            this.$listener = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            if (d4a != null) {
                d4a.g(this.$listener);
            }
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<Map.Entry<? extends yde, ? extends d4a>, Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(1);
        }

        public final Boolean invoke(Map.Entry<? extends yde, ? extends d4a> entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return Boolean.valueOf(entry.getKey() instanceof syn);
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends irk<jsn, ArrayList<sl6>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12795a;

        public i(z0o z0o) {
            this.f12795a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0073, code lost:
            if (r4 == true) goto L_0x0077;
         */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x0079  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.ArrayList<com.oplus.aiunit.vision.sl6> b(com.oplus.aiunit.vision.jsn r5) {
            /*
                r4 = this;
                com.oplus.aiunit.vision.jsn r5 = (com.oplus.aiunit.vision.jsn) r5
                java.lang.String r0 = "watermarkImageInfo"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "filterDisplayInfoRep "
                r0.<init>(r1)
                r0.append(r5)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "WatermarkVM"
                r2 = 0
                com.oplus.aiunit.vision.kg8.e(r1, r0, r2)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                com.oplus.aiunit.vision.z0o r4 = r4.f12795a
                com.oplus.aiunit.vision.xpa r4 = r4.c
                if (r4 == 0) goto L_0x0030
                java.lang.String r1 = "WatermarkVM/UiBean"
                java.lang.Object r4 = com.oplus.aiunit.vision.han.b(r4, r1)
                r2 = r4
                com.oplus.aiunit.vision.w0o r2 = (com.oplus.aiunit.vision.w0o) r2
            L_0x0030:
                com.oplus.aiunit.vision.opn r4 = r5.e
                if (r4 == 0) goto L_0x0089
                if (r2 == 0) goto L_0x0089
                java.util.List<com.oplus.aiunit.vision.sl6> r5 = r2.r
                if (r5 == 0) goto L_0x0089
                r1 = 1
                r2 = 0
                java.lang.String r3 = r4.b
                if (r3 == 0) goto L_0x004d
                int r3 = r3.length()
                if (r3 <= 0) goto L_0x0048
                r3 = r1
                goto L_0x0049
            L_0x0048:
                r3 = r2
            L_0x0049:
                if (r3 != r1) goto L_0x004d
                r3 = r1
                goto L_0x004e
            L_0x004d:
                r3 = r2
            L_0x004e:
                if (r3 == 0) goto L_0x0057
                java.lang.Object r3 = r5.get(r2)
                r0.add(r3)
            L_0x0057:
                double[] r3 = r4.f
                boolean r3 = com.oplus.aiunit.vision.ai8.e(r3)
                if (r3 == 0) goto L_0x0066
                java.lang.Object r3 = r5.get(r1)
                r0.add(r3)
            L_0x0066:
                java.lang.String r4 = r4.d
                if (r4 == 0) goto L_0x0076
                int r4 = r4.length()
                if (r4 <= 0) goto L_0x0072
                r4 = r1
                goto L_0x0073
            L_0x0072:
                r4 = r2
            L_0x0073:
                if (r4 != r1) goto L_0x0076
                goto L_0x0077
            L_0x0076:
                r1 = r2
            L_0x0077:
                if (r1 == 0) goto L_0x0081
                r4 = 2
                java.lang.Object r4 = r5.get(r4)
                r0.add(r4)
            L_0x0081:
                r4 = 3
                java.lang.Object r4 = r5.get(r4)
                r0.add(r4)
            L_0x0089:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.i.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends n67<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12796a;

        public j(z0o z0o) {
            this.f12796a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final String b() {
            this.f12796a.getClass();
            String i = bq4.i("watermark_custom_info_key", "");
            if (i == null) {
                return "";
            }
            return i;
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String[]> {
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(z0o z0o) {
            super(0);
            this.this$0 = z0o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            z0o z0o = this.this$0;
            int i = z0o.D;
            return z0o.d.getResources().getStringArray(R$array.picture3d_editor_array_spring_watermark_greetings);
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(z0o z0o) {
            super(0);
            this.this$0 = z0o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            String tag = PhotoEditorType.PRIVACY_WATERMARK.getTag();
            z0o z0o = this.this$0;
            int i = z0o.D;
            xpa xpa = z0o.c;
            return Boolean.valueOf(Intrinsics.areEqual(tag, xpa != null ? (String) han.b(xpa, "InputArgumentsVM/EditType") : null));
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<Unit> {
        final /* synthetic */ z0o this$0;

        /* compiled from: WatermarkVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ z0o this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(z0o z0o) {
                super(0);
                this.this$0 = z0o;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                z0o z0o = this.this$0;
                int i = z0o.D;
                xpa xpa = z0o.c;
                if (xpa != null) {
                    han.e(xpa, "PreviewVM/UpdateTextureWithAlpha", Boolean.TRUE);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(z0o z0o) {
            super(0);
            this.this$0 = z0o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            z86 z86;
            z0o z0o = this.this$0;
            int i = z0o.D;
            z0o.q(true);
            xpa xpa = this.this$0.c;
            if (!(xpa == null || (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) == null)) {
                jsn jsn = this.this$0.g;
                z86.b = jsn != null ? jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191) : null;
            }
            z0o z0o2 = this.this$0;
            z0o2.j(new a(z0o2));
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "has not get withoutWatermarkBitmap,send request to pipeline";
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(z0o z0o) {
            super(0);
            this.this$0 = z0o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            z86 z86;
            z0o z0o = this.this$0;
            int i = z0o.D;
            xpa xpa = z0o.c;
            if (xpa != null && (z86 = (z86) han.b(xpa, "OperatingVM/ImagePack")) != null) {
                jsn jsn = this.this$0.g;
                z86.b = jsn != null ? jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191) : null;
            }
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class q implements kui<Rect> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12797a;

        public q(z0o z0o) {
            this.f12797a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.kui
        public final Rect a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            if (objArr.length < 2) {
                return null;
            }
            Object obj = objArr[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = objArr[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.graphics.Rect");
            Rect rect = (Rect) obj2;
            if (booleanValue) {
                z0o z0o = this.f12797a;
                boolean J = z0o.J();
                Application application = z0o.d;
                if (J) {
                    rect.bottom -= application.getResources().getDimensionPixelOffset(R$dimen.picture3d_editor_privacy_watermark_bottom_container_bar_height_landscape);
                } else {
                    rect.bottom -= application.getResources().getDimensionPixelOffset(R$dimen.watermark_bottom_container_bar_height_landscape);
                }
            }
            return rect;
        }
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends irk<w0o, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ z0o f12798a;

        /* compiled from: WatermarkVM.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f12799a;

            static {
                int[] iArr = new int[WatermarkUiBeanId.values().length];
                try {
                    iArr[WatermarkUiBeanId.CHECK_PRIVACY_AUTHORIZE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WatermarkUiBeanId.PRIVACY_DIALOG_POSITIVE_CLICK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[WatermarkUiBeanId.PRIVACY_DIALOG_NEGATIVE_CLICK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[WatermarkUiBeanId.CHANGE_PRIVACY_WATERMARK_CUSTOM_INFO.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_PRIVACY_WATERMARK_STYLE_SELECTED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_SPRING_WATERMARK_STYLE_SELECTED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_EDITOR_STATE_ICON_SELECTED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_EDITOR_STATE_ICON_UNSELECTED.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_EDITOR_STATE_ICON_CLICK.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_SPRING_WATERMARK_CUSTOMINFO.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_SPRING_WATERMARK_LOTS.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[WatermarkUiBeanId.ON_EDITOR_CONFIG_CHANGE.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_SPRING_ITEM_TEXT.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[WatermarkUiBeanId.UPDATE_COLOR_WATERMARK_TIPS_SHOW.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_WATERMARK_CUSTOM_INFO.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_IS_NORMAL_LIST_VISIBLE.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_IS_NORMAL_WATERMARK_VISIBLE.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[WatermarkUiBeanId.SET_IS_DEFAULT_NORMAL_WATERMARK.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[WatermarkUiBeanId.INIT_DATA.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                f12799a = iArr;
            }
        }

        public r(z0o z0o) {
            this.f12798a = z0o;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x0117, code lost:
            if (r13 != false) goto L_0x0119;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0119, code lost:
            if (r8 != false) goto L_0x011b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x011b, code lost:
            r13 = true;
         */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x032e  */
        /* JADX WARNING: Removed duplicated region for block: B:138:0x0331  */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x0334  */
        /* JADX WARNING: Removed duplicated region for block: B:141:0x033b  */
        /* JADX WARNING: Removed duplicated region for block: B:154:0x035d  */
        /* JADX WARNING: Removed duplicated region for block: B:409:0x0340 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x01aa  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit b(com.oplus.aiunit.vision.w0o r31) {
            /*
            // Method dump skipped, instructions count: 2082
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.r.b(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0o(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
    }

    public static boolean E(jsn jsn) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        if (jsn == null) {
            return false;
        }
        nwn nwn = jsn.b;
        if (nwn != null) {
            z = nwn.b;
        } else {
            z = false;
        }
        if (!z) {
            if (nwn != null) {
                z2 = nwn.c;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (nwn != null) {
                    z3 = nwn.d;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    qpn qpn = jsn.c;
                    if (qpn != null) {
                        str = qpn.f9105a;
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

    public static void O(z0o z0o) {
        jsn jsn;
        jsn jsn2;
        cee cee;
        yde yde;
        e1o e1o = new e1o(z0o);
        z0o.getClass();
        kg8.c("WatermarkVM", 3, f1o.INSTANCE);
        Bitmap bitmap = z0o.l;
        if (bitmap != null) {
            bitmap.recycle();
        }
        z0o.l = null;
        z0o.D(true);
        jsn jsn3 = z0o.g;
        if (jsn3 != null) {
            jsn = jsn.a(jsn3, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        } else {
            jsn = null;
        }
        syn syn = new syn(Const.CMD_WATERMARK_ADD, jsn, z0o.k, null, false, 40);
        boolean z = false;
        xpa xpa = z0o.c;
        if (!(xpa == null || (cee = (cee) han.b(xpa, "OperatingVM/Record")) == null || (yde = cee.f2759a) == null)) {
            String e2 = yde.e();
            AvEffect.k0.f14113a.getClass();
            if (Intrinsics.areEqual(e2, AvEffect.k0.b) && yde.d().isEmpty()) {
                z = true;
            }
        }
        z0o.C(syn, e1o);
        if (!z0o.C || z) {
            jsn jsn4 = z0o.g;
            if (jsn4 != null) {
                jsn2 = jsn.a(jsn4, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            } else {
                jsn2 = new jsn(null, null, null, null, null, null, null, null, null, false, 8191);
            }
            if (!jsn2.i()) {
                WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
            }
        } else {
            k3c.a(new StringBuilder("[refreshNonWatermarkUI] withoutWatermarkBitmap is null or hasEmitWatermarkRecord="), z0o.C, "WatermarkVM", null);
        }
        z0o.C = true;
    }

    public static final void o(z0o z0o, mp6 mp6, WatermarkCode watermarkCode) {
        z0o.getClass();
        if (mp6.c != 0) {
            int ordinal = watermarkCode.ordinal();
            jsn jsn = z0o.g;
            String str = mp6.d;
            Intrinsics.checkNotNullParameter(str, "errorMsg");
            c0o.a("2006025011", new p0o(ordinal, str, jsn));
        }
    }

    public static /* synthetic */ void u(z0o z0o) {
        z0o.t(new a1o(z0o));
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            com.oplus.aiunit.vision.jsn r1 = r0.g
            if (r1 == 0) goto L_0x0012
            com.oplus.aiunit.vision.nwn r2 = r1.b
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.d
            r7 = r19
            if (r2 != r7) goto L_0x0014
            r2 = 1
            goto L_0x0015
        L_0x0012:
            r7 = r19
        L_0x0014:
            r2 = 0
        L_0x0015:
            if (r2 != 0) goto L_0x004b
            r2 = 0
            if (r1 == 0) goto L_0x0046
            r17 = 0
            com.oplus.aiunit.vision.nwn r3 = r1.b
            if (r3 == 0) goto L_0x0033
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 2039(0x7f7, float:2.857E-42)
            r7 = r19
            com.oplus.aiunit.vision.nwn r2 = com.oplus.aiunit.vision.nwn.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16)
        L_0x0033:
            r3 = r2
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 8189(0x1ffd, float:1.1475E-41)
            r2 = r17
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L_0x0046:
            r0.g = r2
            r18.N()
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.A(boolean):void");
    }

    public final void B(boolean z) {
        w0o w0o;
        boolean z2;
        nwn nwn;
        xpa xpa = this.c;
        if (xpa == null || (w0o = (w0o) han.b(xpa, "WatermarkVM/UiBean")) == null) {
            w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
        }
        boolean z3 = true;
        if (z) {
            w0o.b = true ^ I();
        } else {
            jsn jsn = this.g;
            if (jsn == null || (nwn = jsn.b) == null || !nwn.c) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 || I()) {
                z3 = false;
            }
            w0o.b = z3;
        }
        if (!z && w0o.b) {
            WatermarkUiBeanId watermarkUiBeanId = WatermarkUiBeanId.CHECK_PRIVACY_AUTHORIZE;
            Intrinsics.checkNotNullParameter(watermarkUiBeanId, "<set-?>");
            w0o.f11517a = watermarkUiBeanId;
            k8i<w0o> k8i = this.p;
            if (k8i != null) {
                k8i.a(w0o);
            }
        }
    }

    public final void C(syn syn, Function1<? super mp6, Unit> function1) {
        WatermarkPattern watermarkPattern;
        nwn nwn;
        D(false);
        jsn jsn = syn.k;
        if (jsn == null || (nwn = jsn.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        kg8.b("WatermarkVM", 3, "[emitRecordInner] pattern:" + watermarkPattern);
        s96.g(this, syn, null, false, new g(function1), 6);
    }

    public final void D(boolean z) {
        xpa xpa;
        if (this.f9810a.b.D(h.INSTANCE).component1().intValue() < 0 && (xpa = this.c) != null) {
            han.e(xpa, "WatermarkEditingVM/RemoveWatermarkIfNeed", Boolean.valueOf(z));
        }
    }

    public final boolean F() {
        mth mth;
        iy0 iy0;
        xpa xpa = this.c;
        if (xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null || (iy0 = mth.f) == null) {
            return false;
        }
        return iy0.a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:119:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:163:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean H(com.oplus.aiunit.vision.jsn r10) {
        /*
        // Method dump skipped, instructions count: 362
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.H(com.oplus.aiunit.vision.jsn):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final boolean I() {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        Context applicationContext = this.d.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(bja.class);
        } else {
            obj = th;
        }
        bja bja = (bja) obj;
        if (bja == null) {
            return true;
        }
        try {
            Boolean A1 = bja.A1("authorize_location_resolve");
            if (A1 != null) {
                z = A1.booleanValue();
            } else {
                kg8.e("WatermarkVM", "isPrivacyAuthorized, isPrivacyAuthorized get null", th);
                z = false;
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean J() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    public final void K(jsn jsn) {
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
            this.h = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            return;
        }
        if (jsn == null || (nwn2 = jsn.b) == null) {
            watermarkPattern2 = null;
        } else {
            watermarkPattern2 = nwn2.f7819a;
        }
        if (watermarkPattern2 == WatermarkPattern.PATTERN_PRIVACY) {
            this.i = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
            return;
        }
        if (!(jsn == null || (nwn = jsn.b) == null)) {
            watermarkPattern3 = nwn.f7819a;
        }
        if (watermarkPattern3 == WatermarkPattern.PATTERN_SPRING_FESTIVAL) {
            this.j = jsn.a(jsn, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
    }

    public final void L(z86 z86) {
        String str;
        boolean z;
        w5f w5f;
        qpn qpn;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.h("OperatingVM/ImagePack", this.s);
        }
        jsn jsn = z86.b;
        if (jsn != null) {
            jsn.n();
        }
        jsn jsn2 = z86.b;
        this.f = jsn2;
        this.g = jsn2;
        if (jsn2 == null || (qpn = jsn2.c) == null || (str = qpn.f9105a) == null) {
            str = "";
        }
        S(str);
        jsn jsn3 = this.g;
        boolean z2 = false;
        if (jsn3 == null || jsn3.i()) {
            z = false;
        } else {
            z = true;
        }
        if (z || jsn3 == null) {
            WatermarkPattern watermarkPattern = WatermarkPattern.PATTERN_NORMAL;
        }
        if (!(xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null)) {
            this.k = w5f;
        }
        if (J()) {
            jsn jsn4 = this.g;
            if (jsn4 != null && jsn4.i()) {
                z2 = true;
            }
            if (z2) {
                j(new n(this));
                return;
            }
            q(true);
            kg8.x("WatermarkVM", 3, o.INSTANCE);
            this.f9810a.b.z();
            j(new p(this));
        }
    }

    public final void M(int i2) {
        k4l k4l;
        String str;
        jsn jsn;
        String str2;
        k4l k4l2;
        nwn nwn;
        k4l k4l3;
        String str3;
        SpringFestivalBgColor springFestivalBgColor;
        nwn nwn2;
        k4l k4l4;
        jsn jsn2 = this.g;
        SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.values()[i2];
        if (jsn2 != null) {
            k4l = jsn2.h;
        } else {
            k4l = null;
        }
        StringBuilder sb = new StringBuilder("onSpringWatermarkStyleSelected content:");
        if (jsn2 == null || (k4l4 = jsn2.h) == null) {
            str = null;
        } else {
            str = k4l4.c;
        }
        zr2.e(sb, str, "WatermarkVM", null);
        jsn jsn3 = this.g;
        if (jsn3 != null) {
            if (jsn2 == null || (nwn2 = jsn2.b) == null) {
                nwn = null;
            } else {
                nwn = nwn.a(nwn2, null, false, false, false, null, null, null, 0, 0.0d, 0.0d, 1919);
            }
            Application application = this.d;
            Typeface font = application.getResources().getFont(R$font.source_han_serif_cn_bold);
            if (k4l != null) {
                int[] iArr = a.b;
                int i3 = iArr[springFestivalStyle.ordinal()];
                if (i3 == 1) {
                    kg8.e("WatermarkVM", "GREETING", null);
                    str3 = application.getResources().getString(R$string.picture_editor_spring_festival_default);
                } else if (i3 == 2 || i3 == 3) {
                    str3 = k4l.c;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                int i4 = iArr[springFestivalStyle.ordinal()];
                if (i4 == 1) {
                    springFestivalBgColor = SpringFestivalBgColor.RED;
                } else if (i4 == 2) {
                    SpringFestivalBgColor springFestivalBgColor2 = SpringFestivalBgColor.RED;
                    if (k4l.b == springFestivalBgColor2) {
                        springFestivalBgColor = SpringFestivalBgColor.GOLD;
                    } else {
                        springFestivalBgColor = springFestivalBgColor2;
                    }
                } else if (i4 == 3) {
                    springFestivalBgColor = SpringFestivalBgColor.GOLD;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                k4l3 = new k4l(springFestivalStyle, springFestivalBgColor, str3);
            } else {
                k4l3 = null;
            }
            jsn = jsn.a(jsn3, null, nwn, null, null, null, null, null, k4l3, font, null, null, false, 7805);
        } else {
            jsn = null;
        }
        this.g = jsn;
        StringBuilder sb2 = new StringBuilder("onSpringWatermarkStyleSelected content:");
        if (jsn2 == null || (k4l2 = jsn2.h) == null) {
            str2 = null;
        } else {
            str2 = k4l2.c;
        }
        sb2.append(str2);
        kg8.e("WatermarkVM", sb2.toString(), null);
        U();
        u(this);
    }

    public final void N() {
        if (E(this.g)) {
            u(this);
            return;
        }
        kg8.K("WatermarkVM", "[processWatermarkByCondition] hasConditionChoose false", null);
        O(this);
    }

    public final void P(boolean z) {
        w0o w0o;
        xpa xpa = this.c;
        if (xpa == null || (w0o = (w0o) han.b(xpa, "WatermarkVM/UiBean")) == null) {
            w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
        }
        w0o.A = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void S(String str) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.d.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(yla.class);
        } else {
            obj = th;
        }
        yla yla = (yla) obj;
        if (yla != null) {
            try {
                yla.A3(str);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th2);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void T(int r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.xpa r0 = r6.c
            if (r0 == 0) goto L_0x000d
            java.lang.String r1 = "InputArgumentsVM/DataSource"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r1)
            com.oplus.aiunit.vision.b65 r0 = (com.oplus.aiunit.vision.b65) r0
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            com.oplus.aiunit.vision.jsn r1 = r6.g
            com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType r2 = com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType.WATERMARK_OPERATION_NONE
            com.oplus.aiunit.vision.jsn r3 = r6.f
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0020
            boolean r3 = r3.i()
            if (r3 != r4) goto L_0x0020
            r3 = r4
            goto L_0x0021
        L_0x0020:
            r3 = r5
        L_0x0021:
            if (r3 == 0) goto L_0x003d
            com.oplus.aiunit.vision.jsn r3 = r6.g
            if (r3 == 0) goto L_0x002f
            boolean r3 = r3.i()
            if (r3 != r4) goto L_0x002f
            r3 = r4
            goto L_0x0030
        L_0x002f:
            r3 = r5
        L_0x0030:
            if (r3 == 0) goto L_0x003d
            com.oplus.aiunit.vision.jsn r3 = r6.g
            boolean r3 = r6.H(r3)
            if (r3 == 0) goto L_0x003d
            com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType r2 = com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType.WATERMARK_OPERATION_CHANGE
            goto L_0x007d
        L_0x003d:
            com.oplus.aiunit.vision.jsn r3 = r6.f
            if (r3 == 0) goto L_0x0049
            boolean r3 = r3.i()
            if (r3 != r4) goto L_0x0049
            r3 = r4
            goto L_0x004a
        L_0x0049:
            r3 = r5
        L_0x004a:
            if (r3 == 0) goto L_0x005e
            com.oplus.aiunit.vision.jsn r3 = r6.g
            if (r3 == 0) goto L_0x0058
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x0058
            r3 = r4
            goto L_0x0059
        L_0x0058:
            r3 = r5
        L_0x0059:
            if (r3 == 0) goto L_0x005e
            com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType r2 = com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType.WATERMARK_OPERATION_REMOVE
            goto L_0x007d
        L_0x005e:
            com.oplus.aiunit.vision.jsn r3 = r6.f
            if (r3 == 0) goto L_0x006a
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006a
            r3 = r4
            goto L_0x006b
        L_0x006a:
            r3 = r5
        L_0x006b:
            if (r3 == 0) goto L_0x007d
            com.oplus.aiunit.vision.jsn r6 = r6.g
            if (r6 == 0) goto L_0x0078
            boolean r6 = r6.i()
            if (r6 != r4) goto L_0x0078
            goto L_0x0079
        L_0x0078:
            r4 = r5
        L_0x0079:
            if (r4 == 0) goto L_0x007d
            com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType r2 = com.oplus.gallery.photoeditor.editingvvm.watermark.OperationType.WATERMARK_OPERATION_ADD
        L_0x007d:
            int r6 = r2.ordinal()
            if (r0 == 0) goto L_0x0087
            java.lang.String r0 = r0.b
            if (r0 != 0) goto L_0x0089
        L_0x0087:
            java.lang.String r0 = ""
        L_0x0089:
            com.oplus.aiunit.vision.c0o.b(r7, r1, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.T(int):void");
    }

    public final void U() {
        b65 b65;
        String str;
        w0o w0o;
        String str2;
        xpa xpa = this.c;
        qlc qlc = null;
        if (xpa != null) {
            b65 = (b65) han.b(xpa, "InputArgumentsVM/DataSource");
        } else {
            b65 = null;
        }
        if (b65 != null) {
            str = b65.b;
        } else {
            str = null;
        }
        boolean z = false;
        qlc i2 = fwb.i(fue.b(str), false, false);
        if (i2 == null) {
            StringBuilder sb = new StringBuilder("updateUIState getLocalMediaItem result is null,filePath=");
            que que = que.b;
            if (b65 != null) {
                str2 = b65.b;
            } else {
                str2 = null;
            }
            sb.append(que.a(str2));
            kg8.o("WatermarkVM", sb.toString(), null);
        } else {
            qlc = i2;
        }
        if (qlc == null || (qlc.Q() & 4) != 4) {
            z = true;
        }
        if (xpa == null || (w0o = (w0o) han.b(xpa, "WatermarkVM/UiBean")) == null) {
            w0o = new w0o(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
        }
        WatermarkUiBeanId watermarkUiBeanId = WatermarkUiBeanId.REFRESH_BUTTON_STATE;
        Intrinsics.checkNotNullParameter(watermarkUiBeanId, "<set-?>");
        w0o.f11517a = watermarkUiBeanId;
        w0o.o = this.g;
        w0o.n = z;
        k8i<w0o> k8i = this.p;
        if (k8i != null) {
            k8i.a(w0o);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        z86 z86;
        jsn jsn;
        super.onCreate();
        Boolean bool = null;
        xpa xpa = this.c;
        if (xpa != null) {
            z86 = (z86) han.b(xpa, "OperatingVM/ImagePack");
        } else {
            z86 = null;
        }
        if (z86 != null) {
            jsn = z86.b;
        } else {
            jsn = null;
        }
        if (jsn != null) {
            L(z86);
        } else if (xpa != null) {
            han.l(xpa, "OperatingVM/ImagePack", this.s);
        }
        if (xpa != null) {
            this.p = xpa.k("WatermarkVM/UiBean", this.y);
            xpa.o("WatermarkVM/FilterDisplayInfo", this.x);
            xpa.o("WatermarkVM/GetWatermarkCustomInfo", this.t);
            han.l(xpa, "OperatingVM/EffectUsage", this.z);
            this.q = xpa.j(null, "WatermarkVM/PrivacyWatermarkDataStatus");
        }
        if (!J()) {
            B(false);
            if (xpa != null) {
                han.e(xpa, "PreviewVM/UpdateTextureWithAlpha", Boolean.TRUE);
            }
        }
        if (xpa != null) {
            bool = (Boolean) han.b(xpa, "PreviewVM/regionClipEnable");
        }
        this.m = bool;
        if (xpa != null) {
            han.e(xpa, "PreviewVM/regionClipEnable", Boolean.TRUE);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        boolean z;
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            if (xpa != null) {
                d4a d4a = this.B;
                if (d4a != null) {
                    y0o y0o = this.A;
                    d4a.h(Const.KEY_WATERMARK_DISPLAY_RECT, y0o);
                    d4a.h(Const.KEY_WATERMARK_TRANSPARENT, y0o);
                }
                xpa.h("OperatingVM/EffectUsage", this.z);
            }
            han.n(xpa, "WatermarkVM/UiBean", this.y, this.p);
            xpa.b("WatermarkVM/FilterDisplayInfo", this.x);
            xpa.b("WatermarkVM/GetWatermarkCustomInfo", this.t);
            han.p(xpa, "WatermarkVM/PrivacyWatermarkDataStatus", this.q);
            han.e(xpa, "PreviewVM/UpdateTextureWithAlpha", Boolean.FALSE);
            Object[] objArr = new Object[1];
            Boolean bool = this.m;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            objArr[0] = Boolean.valueOf(z);
            han.e(xpa, "PreviewVM/regionClipEnable", objArr);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("PreviewVM/ChangePreviewSize", this.u);
            xpa.b("OperatingAction/Confirm", this.v);
            xpa.b("OperatingAction/Cancel", this.w);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("PreviewVM/ChangePreviewSize", this.u);
            xpa.o("OperatingAction/Confirm", this.v);
            xpa.o("OperatingAction/Cancel", this.w);
        }
    }

    public final void p(WatermarkPattern watermarkPattern) {
        WatermarkPattern watermarkPattern2;
        nwn nwn;
        if (F()) {
            kg8.K("WatermarkVM", "[addFrameWatermark] WatermarkAnimating return", null);
            U();
            return;
        }
        jsn jsn = this.g;
        if (jsn == null || (nwn = jsn.b) == null) {
            watermarkPattern2 = null;
        } else {
            watermarkPattern2 = nwn.f7819a;
        }
        if (watermarkPattern2 != watermarkPattern) {
            K(jsn);
            r(watermarkPattern, null);
            U();
            u(this);
        }
    }

    public final void q(boolean z) {
        WatermarkPattern watermarkPattern;
        nwn nwn;
        if (z || !F()) {
            jsn jsn = this.g;
            if (jsn == null || (nwn = jsn.b) == null) {
                watermarkPattern = null;
            } else {
                watermarkPattern = nwn.f7819a;
            }
            WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_PRIVACY;
            if (watermarkPattern != watermarkPattern2) {
                K(jsn);
                r(watermarkPattern2, this.i);
                U();
                t(new c(this));
                return;
            }
            return;
        }
        kg8.H("WatermarkVM", 3, b.INSTANCE);
        U();
    }

    public final void r(WatermarkPattern watermarkPattern, jsn jsn) {
        nwn nwn;
        qpn qpn;
        boolean z;
        boolean z2;
        boolean z3;
        opn opn;
        String str;
        opn opn2;
        String str2;
        String str3;
        nwn nwn2;
        nwn nwn3;
        lgi lgi;
        lgi lgi2;
        String str4;
        lgi lgi3;
        nwn nwn4;
        nwn nwn5;
        nwn nwn6;
        nwn nwn7;
        c4i c4i;
        nwn nwn8;
        nwn nwn9;
        k4l k4l;
        nwn nwn10;
        boolean z4 = true;
        jsn jsn2 = null;
        Context context = null;
        jsn jsn3 = null;
        Context context2 = null;
        jsn jsn4 = null;
        jsn jsn5 = null;
        Context context3 = null;
        Context context4 = null;
        jsn jsn6 = null;
        switch (a.c[watermarkPattern.ordinal()]) {
            case 1:
                jsn jsn7 = this.g;
                if (jsn7 != null) {
                    if (jsn == null || (nwn2 = jsn.b) == null) {
                        WatermarkPattern watermarkPattern2 = WatermarkPattern.PATTERN_NORMAL;
                        opn opn3 = jsn7.e;
                        if (opn3 == null || (str3 = opn3.b) == null || !(!StringsKt.isBlank(str3))) {
                            z = false;
                        } else {
                            z = true;
                        }
                        jsn jsn8 = this.g;
                        if (jsn8 == null || (opn2 = jsn8.e) == null || (str2 = opn2.c) == null || !(!StringsKt.isBlank(str2))) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        jsn jsn9 = this.g;
                        if (jsn9 == null || (opn = jsn9.e) == null || (str = opn.d) == null || !(!StringsKt.isBlank(str))) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        nwn = new nwn(watermarkPattern2, z, z2, z3, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    } else {
                        nwn = nwn2;
                    }
                    if (jsn == null || (qpn = jsn.c) == null) {
                        qpn = new qpn("");
                    }
                    jsn2 = jsn.a(jsn7, null, nwn, qpn, null, null, null, null, null, null, null, null, false, 8185);
                }
                this.g = jsn2;
                return;
            case 2:
                jsn jsn10 = this.g;
                if (jsn10 != null) {
                    if (jsn == null || (nwn4 = jsn.b) == null) {
                        nwn3 = new nwn(watermarkPattern, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    } else {
                        nwn3 = nwn4;
                    }
                    if (jsn != null) {
                        lgi = jsn.g;
                    } else {
                        lgi = null;
                    }
                    if (lgi == null) {
                        jsn jsn11 = this.g;
                        if (jsn11 != null) {
                            lgi = jsn11.g;
                        } else {
                            lgi = null;
                        }
                    }
                    if (lgi != null) {
                        zrn zrn = lgi.f6758a;
                        if (zrn != null) {
                            str4 = zrn.f13113a;
                        } else {
                            str4 = null;
                        }
                        if (!(str4 == null || str4.length() == 0)) {
                            z4 = false;
                        }
                        if (z4) {
                            lgi3 = lgi;
                        } else {
                            lgi3 = null;
                        }
                        if (lgi3 != null) {
                            Context context5 = zt4.f13129a;
                            if (context5 != null) {
                                context3 = context5;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            }
                            lgi2 = new lgi(new zrn(context3.getResources().getString(R$string.picture_editor_text_watermark_street)), lgi3.b, lgi3.c);
                            jsn6 = jsn.a(jsn10, null, nwn3, null, null, null, null, lgi2, null, null, null, null, false, 8125);
                        }
                    } else {
                        Context context6 = zt4.f13129a;
                        if (context6 != null) {
                            context4 = context6;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        lgi = new lgi(new zrn(context4.getResources().getString(R$string.picture_editor_text_watermark_street)), 6);
                    }
                    lgi2 = lgi;
                    jsn6 = jsn.a(jsn10, null, nwn3, null, null, null, null, lgi2, null, null, null, null, false, 8125);
                }
                this.g = jsn6;
                return;
            case 3:
            case 4:
            case 5:
                jsn jsn12 = this.g;
                if (jsn12 != null) {
                    if (jsn == null || (nwn6 = jsn.b) == null) {
                        nwn5 = new nwn(watermarkPattern, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    } else {
                        nwn5 = nwn6;
                    }
                    jsn5 = jsn.a(jsn12, null, nwn5, null, null, null, null, null, null, null, null, null, false, 8189);
                }
                this.g = jsn5;
                return;
            case 6:
                jsn jsn13 = this.g;
                if (jsn13 != null) {
                    if (jsn == null || (nwn8 = jsn.b) == null) {
                        nwn7 = new nwn(WatermarkPattern.PATTERN_PRIVACY, false, false, false, WatermarkTextSize.MEDIUM, WatermarkPosition.BOTTOM, (RectF) null, 0, 0.0d, 0.0d, 1088);
                    } else {
                        nwn7 = nwn8;
                    }
                    if (jsn == null || (c4i = jsn.f) == null) {
                        PrivacyWatermarkStyle privacyWatermarkStyle = PrivacyWatermarkStyle.REGISTER;
                        Context context7 = zt4.f13129a;
                        if (context7 != null) {
                            context2 = context7;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        c4i = new c4i(privacyWatermarkStyle, context2.getResources().getString(R$string.picture_editor_privacy_watermark_for_register), "");
                    }
                    jsn4 = jsn.a(jsn13, null, nwn7, null, null, null, c4i, null, null, null, null, null, false, 8157);
                }
                this.g = jsn4;
                return;
            case 7:
                jsn jsn14 = this.g;
                if (jsn14 != null) {
                    if (jsn == null || (nwn10 = jsn.b) == null) {
                        nwn9 = new nwn(WatermarkPattern.PATTERN_SPRING_FESTIVAL, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 1918);
                    } else {
                        nwn9 = nwn10;
                    }
                    if (jsn == null || (k4l = jsn.h) == null) {
                        SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.GREETING;
                        Context context8 = zt4.f13129a;
                        if (context8 != null) {
                            context = context8;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        k4l = new k4l(springFestivalStyle, context.getResources().getString(R$string.picture_editor_spring_festival_default), 2);
                    }
                    jsn3 = jsn.a(jsn14, null, nwn9, null, null, null, null, null, k4l, null, null, null, false, 8061);
                }
                this.g = jsn3;
                return;
            default:
                return;
        }
    }

    public final void t(Function1<? super mp6, Unit> function1) {
        jsn jsn;
        kg8.A("WatermarkVM", "addWatermark");
        cwc<Bitmap> cwc = syn.n;
        jsn jsn2 = this.g;
        if (jsn2 != null) {
            jsn = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        } else {
            jsn = null;
        }
        C(syn.a.a(jsn, this.k, false), function1);
        this.C = true;
    }

    public final void v(String str) {
        qpn qpn;
        jsn jsn = this.g;
        jsn jsn2 = null;
        if (jsn != null) {
            qpn = jsn.c;
        } else {
            qpn = null;
        }
        if (qpn == null) {
            qpn qpn2 = new qpn(str);
            if (jsn != null) {
                jsn2 = jsn.a(jsn, null, null, qpn2, null, null, null, null, null, null, null, null, false, 8187);
            }
            this.g = jsn2;
            N();
        } else if (!Intrinsics.areEqual(qpn.f9105a, str)) {
            jsn jsn3 = this.g;
            if (jsn3 != null) {
                jsn2 = jsn.a(jsn3, null, null, new qpn(str), null, null, null, null, null, null, null, null, false, 8187);
            }
            this.g = jsn2;
            N();
        }
    }

    public final void w(int i2) {
        boolean z;
        nwn nwn;
        nwn nwn2;
        nwn nwn3;
        WatermarkTextSize watermarkTextSize;
        jsn jsn = this.g;
        if (E(jsn)) {
            if (jsn == null || (nwn3 = jsn.b) == null || (watermarkTextSize = nwn3.e) == null || watermarkTextSize.ordinal() != i2) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                jsn jsn2 = this.g;
                jsn jsn3 = null;
                if (jsn2 != null) {
                    if (jsn == null || (nwn2 = jsn.b) == null) {
                        nwn = null;
                    } else {
                        nwn = nwn.a(nwn2, null, false, false, false, WatermarkTextSize.values()[i2], null, null, 0, 0.0d, 0.0d, 2031);
                    }
                    jsn3 = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                }
                this.g = jsn3;
                P(false);
                U();
                u(this);
            }
        }
    }

    public final void x(int i2) {
        boolean z;
        nwn nwn;
        nwn nwn2;
        nwn nwn3;
        WatermarkPosition watermarkPosition;
        jsn jsn = this.g;
        if (E(jsn)) {
            if (jsn == null || (nwn3 = jsn.b) == null || (watermarkPosition = nwn3.f) == null || watermarkPosition.ordinal() != i2) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                jsn jsn2 = this.g;
                jsn jsn3 = null;
                if (jsn2 != null) {
                    if (jsn == null || (nwn2 = jsn.b) == null) {
                        nwn = null;
                    } else {
                        nwn = nwn.a(nwn2, null, false, false, false, null, WatermarkPosition.values()[i2], null, 0, 0.0d, 0.0d, 2015);
                    }
                    jsn3 = jsn.a(jsn2, null, nwn, null, null, null, null, null, null, null, null, null, false, 8189);
                }
                this.g = jsn3;
                P(false);
                U();
                u(this);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(boolean r19) {
        /*
            r18 = this;
            r0 = r18
            com.oplus.aiunit.vision.jsn r1 = r0.g
            if (r1 == 0) goto L_0x0012
            com.oplus.aiunit.vision.nwn r2 = r1.b
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.b
            r5 = r19
            if (r2 != r5) goto L_0x0014
            r2 = 1
            goto L_0x0015
        L_0x0012:
            r5 = r19
        L_0x0014:
            r2 = 0
        L_0x0015:
            if (r2 != 0) goto L_0x004b
            r2 = 0
            if (r1 == 0) goto L_0x0046
            r17 = 0
            com.oplus.aiunit.vision.nwn r3 = r1.b
            if (r3 == 0) goto L_0x0033
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 2045(0x7fd, float:2.866E-42)
            r5 = r19
            com.oplus.aiunit.vision.nwn r2 = com.oplus.aiunit.vision.nwn.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16)
        L_0x0033:
            r3 = r2
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 8189(0x1ffd, float:1.1475E-41)
            r2 = r17
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L_0x0046:
            r0.g = r2
            r18.N()
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.y(boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(boolean r18) {
        /*
            r17 = this;
            r0 = r17
            com.oplus.aiunit.vision.jsn r1 = r0.g
            if (r1 == 0) goto L_0x0012
            com.oplus.aiunit.vision.nwn r2 = r1.b
            if (r2 == 0) goto L_0x0012
            boolean r2 = r2.c
            r6 = r18
            if (r2 != r6) goto L_0x0014
            r2 = 1
            goto L_0x0015
        L_0x0012:
            r6 = r18
        L_0x0014:
            r2 = 0
        L_0x0015:
            if (r2 != 0) goto L_0x004e
            r2 = 0
            if (r1 == 0) goto L_0x0033
            com.oplus.aiunit.vision.nwn r3 = r1.b
            if (r3 == 0) goto L_0x0033
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 2043(0x7fb, float:2.863E-42)
            r6 = r18
            com.oplus.aiunit.vision.nwn r1 = com.oplus.aiunit.vision.nwn.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16)
            r5 = r1
            goto L_0x0034
        L_0x0033:
            r5 = r2
        L_0x0034:
            com.oplus.aiunit.vision.jsn r3 = r0.g
            if (r3 == 0) goto L_0x0049
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 8189(0x1ffd, float:1.1475E-41)
            com.oplus.aiunit.vision.jsn r2 = com.oplus.aiunit.vision.jsn.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L_0x0049:
            r0.g = r2
            r17.N()
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z0o.z(boolean):void");
    }

    /* compiled from: WatermarkVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<z86, Unit> {
        final /* synthetic */ z0o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(z0o z0o) {
            super(1);
            this.this$0 = z0o;
        }

        public final void invoke(z86 z86) {
            Intrinsics.checkNotNullParameter(z86, "it");
            if (z86.b != null) {
                z0o z0o = this.this$0;
                int i = z0o.D;
                z0o.L(z86);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z86 z86) {
            invoke(z86);
            return Unit.INSTANCE;
        }
    }
}
