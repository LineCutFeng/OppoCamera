package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.View;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kkk;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.sqd;
import com.oplus.aiunit.vision.uqd;
import com.oplus.aiunit.vision.vqd;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.wqd;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: OLiveTrimView.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u00100\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00104\u001a\u0002018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010;\u001a\u0002018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R$\u0010>\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\b<\u0010\"\"\u0004\b=\u0010&R$\u0010A\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\b?\u0010\"\"\u0004\b@\u0010&R$\u0010D\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\bB\u0010\"\"\u0004\bC\u0010&R$\u0010G\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\bE\u0010\"\"\u0004\bF\u0010&R$\u0010M\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u00048\u0006@BX\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR$\u0010P\u001a\u0002012\u0006\u0010)\u001a\u0002018\u0002@BX\u000e¢\u0006\f\n\u0004\bN\u00103\"\u0004\bO\u00107R$\u0010S\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\bQ\u0010\"\"\u0004\bR\u0010&R$\u0010V\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\bT\u0010\"\"\u0004\bU\u0010&R#\u0010[\u001a\n W*\u0004\u0018\u00010(0(8BX\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010-R\u001b\u0010^\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010$R\u001b\u0010a\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b_\u0010Y\u001a\u0004\b`\u0010$R*\u0010c\u001a\u0002012\u0006\u0010)\u001a\u0002018\u0006@FX\u000e¢\u0006\u0012\n\u0004\bb\u00103\u001a\u0004\bc\u00105\"\u0004\bd\u00107R$\u0010e\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028\u0002@BX\u000e¢\u0006\f\n\u0004\be\u0010\"\"\u0004\bf\u0010&R\u001e\u0010h\u001a\u0004\u0018\u00010g8B@\u0002X\u000e¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k¨\u0006l"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveTrimView;", "Landroid/view/View;", "", "getTrimValidSelectWidth", "", "currentPostPercent", "", "setCurrentPositionPercent", "getSelectBoxWidth", "getSelectBoxHeight", "getTrimHandleWidth", "playPosPercent", "setPlayPosPercent", "getTrimContentLayoutWidth", "getCurrentAdsorptionPosition", "getTrimMinSpacing", "Lcom/oplus/aiunit/vision/sqd;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/sqd;", "getPositionChangeListener", "()Lcom/oplus/aiunit/vision/sqd;", "setPositionChangeListener", "(Lcom/oplus/aiunit/vision/sqd;)V", "positionChangeListener", "", "", "b", "Ljava/util/List;", "getAdsorbentLengthList", "()Ljava/util/List;", "setAdsorbentLengthList", "(Ljava/util/List;)V", "adsorbentLengthList", "c", "I", "getSubContentCount", "()I", "setSubContentCount", "(I)V", "subContentCount", "Landroid/graphics/Bitmap;", "value", "d", "Landroid/graphics/Bitmap;", "getCurrentSelectBitmap", "()Landroid/graphics/Bitmap;", "setCurrentSelectBitmap", "(Landroid/graphics/Bitmap;)V", "currentSelectBitmap", "", "e", "Z", "isTrimming", "()Z", "setTrimming", "(Z)V", "f", "getHasInitPos", "setHasInitPos", "hasInitPos", "m", "setLeftPadding", "leftPadding", "n", "setRightPadding", "rightPadding", "o", "setTopPadding", "topPadding", "p", "setBottomPadding", "bottomPadding", "<set-?>", "x", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getCurrentSelectPercent", "()F", "currentSelectPercent", "B", "setShowSelectBox", "isShowSelectBox", "V", "setTrimWindowHandWidth", "trimWindowHandWidth", "a0", "setBorderBgColor", "borderBgColor", "kotlin.jvm.PlatformType", "i0", "Lkotlin/Lazy;", "getPosBitmap", "posBitmap", "k0", "getPosImgWidth", "posImgWidth", "l0", "getPosImgDrawOffset", "posImgDrawOffset", "m0", "isDrawPlayPos", "setDrawPlayPos", "trimFrameHeight", "setTrimFrameHeight", "Landroid/graphics/Rect;", "currentSelectBitmapSrcRect", "Landroid/graphics/Rect;", "getCurrentSelectBitmapSrcRect", "()Landroid/graphics/Rect;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveTrimView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveTrimView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveTrimView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Rect.kt\nandroidx/core/graphics/RectKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1720:1\n1#2:1721\n337#3:1722\n337#3:1723\n337#3:1724\n337#3:1725\n1045#4:1726\n*S KotlinDebug\n*F\n+ 1 OLiveTrimView.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveTrimView\n*L\n782#1:1722\n806#1:1723\n836#1:1724\n853#1:1725\n1419#1:1726\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveTrimView extends View {
    public static final /* synthetic */ int n0 = 0;
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public float O;
    public NinePatch P;
    public NinePatch Q;
    public NinePatch R;
    public Rect S;
    public Bitmap T;
    public Rect U;
    public int V;
    public long W;

    /* renamed from: a  reason: collision with root package name */
    public sqd f14913a;
    public int a0;
    public List<Long> b;
    public boolean b0;
    public int c;
    public ValueAnimator c0;
    public Bitmap d;
    public final COUIMoveEaseInterpolator d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public final long f0;
    public final Paint g;
    public int g0;
    public final Paint h;
    public final float h0;
    public final Paint i;
    public final Lazy i0;
    public final Paint j;
    public float j0;
    public final PorterDuffXfermode k;
    public final Lazy k0;
    public VelocityTracker l;
    public final Lazy l0;
    public int m;
    public boolean m0;
    public int n;
    public int o;
    public int p;
    public float q;
    public int r;
    public float s;
    public int t;
    public float u;
    public int v;
    public int w;
    public float x;
    public boolean y;
    public float z;

    /* compiled from: OLiveTrimView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $adsorbentPos;
        final /* synthetic */ int $currentPos;
        final /* synthetic */ Ref.BooleanRef $isAdsorbent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, Ref.BooleanRef booleanRef) {
            super(0);
            this.$currentPos = i;
            this.$adsorbentPos = i2;
            this.$isAdsorbent = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isAdsorptionPosition] currentPos: " + this.$currentPos + ", adsorbentPos: " + this.$adsorbentPos + ", isAdsorbent: " + this.$isAdsorbent.element;
        }
    }

    /* compiled from: OLiveTrimView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ OLiveTrimView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OLiveTrimView oLiveTrimView) {
            super(0);
            this.this$0 = oLiveTrimView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            return BitmapFactory.decodeResource(this.this$0.getResources(), R$drawable.photoedit_trim_play_pos);
        }
    }

    /* compiled from: OLiveTrimView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ OLiveTrimView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OLiveTrimView oLiveTrimView) {
            super(0);
            this.this$0 = oLiveTrimView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.olive_edit_pos_image_draw_offset));
        }
    }

    /* compiled from: OLiveTrimView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ OLiveTrimView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(OLiveTrimView oLiveTrimView) {
            super(0);
            this.this$0 = oLiveTrimView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.olive_edit_pos_image_width));
        }
    }

    /* compiled from: OLiveTrimView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f14914a;
        public final /* synthetic */ OLiveTrimView b;

        public e(boolean z, OLiveTrimView oLiveTrimView) {
            this.f14914a = z;
            this.b = oLiveTrimView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationCancel(animator);
            kg8.b("OLiveTrimView", 3, "onTouchEventActionClickSelect onAnimationCancel");
            int i = OLiveTrimView.n0;
            this.b.i();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            StringBuilder sb = new StringBuilder("onTouchEventActionClickSelect onAnimationEnd isAdsorption = ");
            boolean z = this.f14914a;
            al2.b(sb, z, "OLiveTrimView", 3);
            int i = OLiveTrimView.n0;
            OLiveTrimView oLiveTrimView = this.b;
            oLiveTrimView.i();
            if (z) {
                oLiveTrimView.n();
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveTrimView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(OLiveTrimView oLiveTrimView, int i) {
        Intrinsics.checkNotNullParameter(oLiveTrimView, "this$0");
        oLiveTrimView.e(i);
        oLiveTrimView.setShowSelectBox(true);
        oLiveTrimView.invalidate();
        oLiveTrimView.A = 0;
    }

    public static void b(OLiveTrimView oLiveTrimView) {
        boolean z;
        Intrinsics.checkNotNullParameter(oLiveTrimView, "this$0");
        oLiveTrimView.D = (oLiveTrimView.getWidth() - oLiveTrimView.m) - oLiveTrimView.n;
        ij8.b(new StringBuilder("updatePosition mViewWidth:"), oLiveTrimView.D, "OLiveTrimView", 3);
        float f = oLiveTrimView.s;
        boolean z2 = true;
        if (f == -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (oLiveTrimView.u != -1.0f) {
                z2 = false;
            }
            if (!z2) {
                oLiveTrimView.r = (int) (f * ((float) oLiveTrimView.getTrimContentLayoutWidth()));
                oLiveTrimView.t = (int) (oLiveTrimView.u * ((float) oLiveTrimView.getTrimContentLayoutWidth()));
                oLiveTrimView.v = (int) (((float) oLiveTrimView.getTrimValidSelectWidth()) * oLiveTrimView.x);
                if (oLiveTrimView.getSelectBoxWidth() + oLiveTrimView.r > oLiveTrimView.t) {
                    int i = oLiveTrimView.v;
                    if (i < oLiveTrimView.r) {
                        oLiveTrimView.r = i;
                    }
                    if (oLiveTrimView.getSelectBoxWidth() + i > oLiveTrimView.t) {
                        oLiveTrimView.t = oLiveTrimView.getSelectBoxWidth() + oLiveTrimView.v;
                    }
                    oLiveTrimView.s = ((float) oLiveTrimView.r) / ((float) oLiveTrimView.getTrimContentLayoutWidth());
                    oLiveTrimView.u = ((float) oLiveTrimView.t) / ((float) oLiveTrimView.getTrimContentLayoutWidth());
                } else {
                    int selectBoxWidth = oLiveTrimView.getSelectBoxWidth() + oLiveTrimView.v;
                    int i2 = oLiveTrimView.t;
                    if (selectBoxWidth > i2) {
                        int selectBoxWidth2 = oLiveTrimView.getSelectBoxWidth() + oLiveTrimView.v;
                        oLiveTrimView.t = selectBoxWidth2;
                        oLiveTrimView.u = ((float) selectBoxWidth2) / ((float) oLiveTrimView.getTrimContentLayoutWidth());
                    } else {
                        int i3 = oLiveTrimView.v;
                        if (i3 < oLiveTrimView.r) {
                            oLiveTrimView.r = i3;
                            oLiveTrimView.s = ((float) i2) / ((float) oLiveTrimView.getTrimContentLayoutWidth());
                        }
                    }
                }
                oLiveTrimView.setCurrentPositionPercent(oLiveTrimView.x);
                oLiveTrimView.postInvalidate();
                return;
            }
        }
        kg8.l("OLiveTrimView", 3, "updatePosition error initPosPercent illegal", null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final int getCurrentAdsorptionPosition() {
        /*
            r8 = this;
            java.util.List<java.lang.Long> r0 = r8.b
            boolean r0 = r0.isEmpty()
            r1 = -1
            r2 = 3
            java.lang.String r3 = "OLiveTrimView"
            if (r0 != 0) goto L_0x009a
            long r4 = r8.W
            r6 = 0
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L_0x0016
            goto L_0x009a
        L_0x0016:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.List<java.lang.Long> r4 = r8.b
            java.util.Iterator r4 = r4.iterator()
        L_0x0021:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0050
            java.lang.Object r5 = r4.next()
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            float r5 = (float) r5
            long r6 = r8.W
            float r6 = (float) r6
            float r5 = r5 / r6
            int r6 = r8.getTrimValidSelectWidth()
            float r6 = (float) r6
            float r5 = r5 * r6
            int r5 = (int) r5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            int r7 = r8.v
            int r5 = r5 - r7
            int r5 = java.lang.Math.abs(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.put(r6, r5)
            goto L_0x0021
        L_0x0050:
            boolean r4 = r0.isEmpty()
            r5 = 0
            if (r4 == 0) goto L_0x0058
            goto L_0x006b
        L_0x0058:
            java.util.Set r0 = r0.entrySet()
            com.oplus.aiunit.vision.xqd r4 = new com.oplus.aiunit.vision.xqd
            r4.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r0, r4)
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L_0x006d
        L_0x006b:
            r0 = r1
            goto L_0x007d
        L_0x006d:
            java.lang.Object r0 = r0.get(r5)
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L_0x007d:
            if (r0 >= 0) goto L_0x0085
            java.lang.String r8 = "getCurrentAdsorptionPosition adsorptionPos < 0 "
            com.oplus.aiunit.vision.kg8.G(r2, r3, r8)
            return r1
        L_0x0085:
            java.lang.String r1 = "getCurrentAdsorptionPosition adsorptionPos = "
            java.lang.String r4 = ", mAdsorbentValueList = "
            java.lang.StringBuilder r1 = com.oplus.aiunit.vision.be8.a(r1, r0, r4)
            java.util.List<java.lang.Long> r8 = r8.b
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.oplus.aiunit.vision.kg8.b(r3, r2, r8)
            return r0
        L_0x009a:
            java.lang.String r8 = "getCurrentAdsorptionPosition no Adsorption"
            com.oplus.aiunit.vision.kg8.G(r2, r3, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView.getCurrentAdsorptionPosition():int");
    }

    private final Rect getCurrentSelectBitmapSrcRect() {
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                return w52.b(bitmap.getWidth(), bitmap.getHeight(), this.G, this.H);
            }
        }
        kg8.G(3, "OLiveTrimView", "[getCurrentSelectBitmapSrcRect] bitmap is invalid, return");
        return null;
    }

    private final Bitmap getPosBitmap() {
        return (Bitmap) this.i0.getValue();
    }

    private final int getPosImgDrawOffset() {
        return ((Number) this.l0.getValue()).intValue();
    }

    private final int getPosImgWidth() {
        return ((Number) this.k0.getValue()).intValue();
    }

    private final int getTrimContentLayoutWidth() {
        return this.D - (this.V * 2);
    }

    private final int getTrimMinSpacing() {
        int i;
        int i2 = (int) (this.q * ((float) this.D));
        Bitmap bitmap = this.T;
        if (bitmap != null) {
            i = bitmap.getWidth();
        } else {
            i = 0;
        }
        if (i2 >= i) {
            return i2;
        }
        Bitmap bitmap2 = this.T;
        if (bitmap2 != null) {
            return bitmap2.getWidth();
        }
        return 0;
    }

    private final void setBorderBgColor(int i) {
        this.a0 = i;
        postInvalidate();
    }

    private final void setBottomPadding(int i) {
        this.p = i;
        postInvalidate();
    }

    private final void setLeftPadding(int i) {
        this.m = i;
        postInvalidate();
    }

    private final void setRightPadding(int i) {
        this.n = i;
        postInvalidate();
    }

    private final void setShowSelectBox(boolean z) {
        this.B = z;
        postInvalidate();
    }

    private final void setTopPadding(int i) {
        this.o = i;
        postInvalidate();
    }

    private final void setTrimFrameHeight(int i) {
        postInvalidate();
    }

    private final void setTrimWindowHandWidth(int i) {
        this.V = i;
        postInvalidate();
    }

    public final float c(int i, Float f) {
        float f2;
        if (f != null) {
            f2 = f.floatValue();
        } else {
            f2 = (float) getTrimValidSelectWidth();
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        return ((float) i) / f2;
    }

    public final boolean d(int i, int i2, Float f) {
        if (i2 < 0 || f == null || Math.abs(f.floatValue()) > 50.0f) {
            kg8.b("OLiveTrimView", 3, "[isAdsorptionPosition] adsorbentPos: " + i2 + ", velocity: " + f + ", return");
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int i3 = this.g0;
        if (i < i2 + i3 && i > i2 - i3) {
            booleanRef.element = true;
        }
        kg8.c("OLiveTrimView", 3, new a(i, i2, booleanRef));
        return booleanRef.element;
    }

    public final void e(int i) {
        this.e = false;
        if (this.f14913a != null) {
            m();
            if (i == 1) {
                f(true);
            } else if (i == 2) {
                f(false);
            } else if (i == 3) {
                this.y = false;
                postDelayed(new kkk(this, 3), 100);
            }
        }
    }

    public final void f(boolean z) {
        float f;
        float trimContentLayoutWidth = (float) getTrimContentLayoutWidth();
        if (trimContentLayoutWidth <= 0.0f) {
            kg8.l("OLiveTrimView", 3, "notifyTrimLeftComplete trimContentWidth <=0 so return", null);
        } else if (this.b.isEmpty()) {
            kg8.l("OLiveTrimView", 3, "notifyTrimLeftComplete adsorbentLengthList is empty, so return", null);
        } else {
            if (z) {
                f = c(this.r, null);
            } else {
                f = c(this.t - getSelectBoxWidth(), null);
            }
            float c2 = c(this.r, Float.valueOf(trimContentLayoutWidth));
            float c3 = c(this.t, Float.valueOf(trimContentLayoutWidth));
            sqd sqd = this.f14913a;
            if (sqd != null) {
                sqd.p(c2, c3, f, z);
            }
        }
    }

    public final void g(boolean z) {
        float trimContentLayoutWidth = (float) getTrimContentLayoutWidth();
        if (trimContentLayoutWidth <= 0.0f) {
            kg8.l("OLiveTrimView", 3, "notifyTrimSeeking trimContentWidth <=0 so return", null);
        } else if (this.f14913a != null) {
            float c2 = c(this.r, Float.valueOf(trimContentLayoutWidth));
            float c3 = c(this.t, Float.valueOf(trimContentLayoutWidth));
            sqd sqd = this.f14913a;
            if (sqd != null) {
                sqd.s(c2, c3, z);
            }
        }
    }

    public final List<Long> getAdsorbentLengthList() {
        return this.b;
    }

    public final Bitmap getCurrentSelectBitmap() {
        return this.d;
    }

    public final float getCurrentSelectPercent() {
        return this.x;
    }

    public final boolean getHasInitPos() {
        return this.f;
    }

    public final sqd getPositionChangeListener() {
        return this.f14913a;
    }

    public final int getSelectBoxHeight() {
        Bitmap bitmap = this.T;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return this.F;
    }

    public final int getSelectBoxWidth() {
        Bitmap bitmap = this.T;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return this.F;
    }

    public final int getSubContentCount() {
        return this.c;
    }

    public final int getTrimHandleWidth() {
        return this.V;
    }

    public final int getTrimValidSelectWidth() {
        return getTrimContentLayoutWidth() - getSelectBoxWidth();
    }

    public final void h() {
        invalidate();
        m();
        sqd sqd = this.f14913a;
        if (sqd != null) {
            sqd.j(this.x);
        }
    }

    public final void i() {
        kg8.b("OLiveTrimView", 3, "onTouchEventActionUpWhenSelectEnd");
        setShowSelectBox(true);
        invalidate();
        this.A = 3;
        e(3);
        this.A = 0;
    }

    public final void j(long j, long j2, long j3, long j4) {
        StringBuilder a2 = gq.a("[setInitPos] totalLen: ", j, ", leftTrimLength: ");
        a2.append(j2);
        ogc.b(a2, ", rightTrimLength: ", j3, ", selectLength: ");
        a2.append(j4);
        kg8.b("OLiveTrimView", 3, a2.toString());
        if (j <= 0) {
            kg8.l("OLiveTrimView", 3, "setInitPos() duration == 0", null);
            return;
        }
        this.W = j;
        setShowSelectBox(true);
        long j5 = this.f0;
        if (j5 >= j) {
            this.q = 1.0f;
            this.x = 0.0f;
            this.s = 0.0f;
            this.u = 1.0f;
            post(new c31(this, 6));
            return;
        }
        if (j3 < j5) {
            j3 = j5;
        }
        long j6 = j3 - j5;
        if (j2 > j6) {
            j2 = j6;
        }
        float f = (float) j;
        this.q = ((float) j5) / f;
        this.x = ((float) j4) / f;
        this.s = ((float) j2) / f;
        this.u = ((float) j3) / f;
        post(new c31(this, 6));
        this.f = true;
    }

    public final void k(boolean z) {
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            Intrinsics.checkNotNull(valueAnimator);
            if (valueAnimator.isRunning()) {
                ValueAnimator valueAnimator2 = this.c0;
                Intrinsics.checkNotNull(valueAnimator2);
                valueAnimator2.cancel();
            }
        }
        int i = this.w;
        int i2 = this.v;
        e eVar = new e(z, this);
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.setDuration((long) 350);
        ofInt.setInterpolator(this.d0);
        ofInt.addUpdateListener(new uqd(this, 0));
        ofInt.addListener(eVar);
        Intrinsics.checkNotNull(ofInt);
        this.c0 = ofInt;
        Intrinsics.checkNotNull(ofInt);
        ofInt.start();
    }

    public final void l(long j) {
        long j2 = this.W;
        if (j2 <= 0) {
            kg8.l("OLiveTrimView", 3, "[startSelectMoveAnimator] totalLen <= 0", null);
            i();
            return;
        }
        setCurrentPositionPercent(((float) j) / ((float) j2));
        StringBuilder sb = new StringBuilder("[startSelectMoveAnimator] lastCurrentSelectPos=");
        sb.append(this.w);
        sb.append(", currentSelectPos=");
        ij8.b(sb, this.v, "OLiveTrimView", 3);
        if (getSelectBoxWidth() + this.v > this.t) {
            this.t = getSelectBoxWidth() + this.v;
        } else {
            int i = this.v;
            if (i < this.r) {
                this.r = i;
            }
        }
        if (Math.abs(this.v - this.w) <= 1) {
            i();
        }
    }

    public final void m() {
        Object obj;
        float f;
        boolean z;
        float trimValidSelectWidth = (float) getTrimValidSelectWidth();
        if (trimValidSelectWidth > 0.0f) {
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (this.v == ((int) ((((float) ((Number) obj).longValue()) / ((float) this.W)) * trimValidSelectWidth))) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            Long l = (Long) obj;
            if (l != null) {
                f = ((float) l.longValue()) / ((float) this.W);
            } else {
                f = ((float) this.v) / trimValidSelectWidth;
            }
            this.x = f;
        }
    }

    public final void n() {
        Context applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        VibratorUtils.d(applicationContext, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i2 = this.r;
        Paint paint = this.g;
        float f = this.h0;
        if (i2 >= 0) {
            int i3 = this.m;
            canvas.drawRoundRect(new RectF(new Rect(i3, this.o, i2 + i3 + 12, this.E - this.p)), f, f, paint);
        }
        int i4 = this.t;
        int i5 = this.D;
        int i6 = this.V;
        if (i4 <= i5 - i6) {
            int i7 = this.m;
            canvas.drawRoundRect(new RectF(new Rect(nl.a(i6, 2, i4 + i7, -12), this.o, i5 + i7, this.E - this.p)), f, f, paint);
        }
        int i8 = this.t;
        if (i8 != 0) {
            int i9 = this.r;
            int i10 = this.m;
            int i11 = i9 + i10;
            int i12 = this.o;
            int i13 = (this.V * 2) + i8 + i10;
            int i14 = this.E - this.p;
            Rect rect = new Rect(i11, i12, i13, i14);
            this.S = new Rect(this.m, i12, (this.V * 2) + getTrimContentLayoutWidth() + this.m, i14);
            if (this.r > 0 || (((i = this.t) != 0 && i < getTrimContentLayoutWidth()) || this.e)) {
                NinePatch ninePatch = this.R;
                if (ninePatch != null) {
                    ninePatch.draw(canvas, this.S);
                }
                NinePatch ninePatch2 = this.Q;
                if (ninePatch2 != null) {
                    ninePatch2.draw(canvas, rect);
                }
            } else {
                NinePatch ninePatch3 = this.P;
                if (ninePatch3 != null) {
                    ninePatch3.draw(canvas, rect);
                }
            }
        }
        if (this.m0) {
            Rect rect2 = new Rect(0, 0, getPosBitmap().getWidth(), getPosBitmap().getHeight());
            float trimContentLayoutWidth = (((float) getTrimContentLayoutWidth()) * this.j0) + ((float) this.V) + ((float) this.m);
            canvas.drawBitmap(getPosBitmap(), rect2, new RectF(trimContentLayoutWidth - (((float) getPosImgWidth()) / 2.0f), ((float) this.o) - ((float) getPosImgDrawOffset()), (((float) getPosImgWidth()) / 2.0f) + trimContentLayoutWidth, ((float) (this.E - this.p)) + ((float) getPosImgDrawOffset())), (Paint) null);
        } else if (!this.B || this.U == null || this.v == -1) {
            kg8.H("OLiveTrimView", 3, new vqd(this));
        } else {
            Bitmap bitmap = this.T;
            if (bitmap == null || bitmap.isRecycled()) {
                bitmap = null;
            }
            Bitmap bitmap2 = this.d;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                bitmap2 = null;
            }
            if (bitmap == null || bitmap2 == null) {
                kg8.H("OLiveTrimView", 3, new wqd(bitmap, bitmap2));
                return;
            }
            int i15 = this.v + this.m + this.V;
            int selectBoxWidth = (this.E - getSelectBoxWidth()) / 2;
            Rect rect3 = new Rect(i15, selectBoxWidth, getSelectBoxWidth() + i15, getSelectBoxHeight() + selectBoxWidth);
            RectF rectF = new RectF(rect3);
            float f2 = this.O;
            canvas.drawRoundRect(rectF, f2, f2, this.i);
            canvas.drawBitmap(bitmap, this.U, rect3, this.h);
            this.w = this.v;
            int selectBoxWidth2 = this.v + this.m + this.V + ((getSelectBoxWidth() - this.G) / 2);
            int selectBoxWidth3 = ((this.E - getSelectBoxWidth()) / 2) + ((getSelectBoxHeight() - this.H) / 2);
            Rect rect4 = new Rect(selectBoxWidth2, selectBoxWidth3, this.G + selectBoxWidth2, this.H + selectBoxWidth3);
            float width = (float) canvas.getWidth();
            float height = (float) canvas.getHeight();
            Paint paint2 = this.j;
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, width, height, paint2);
            float dimensionPixelSize = (float) getResources().getDimensionPixelSize(R$dimen.olive_edit_trim_select_inside_radius);
            canvas.drawRoundRect(new RectF(rect4), dimensionPixelSize, dimensionPixelSize, paint2);
            paint2.setXfermode(this.k);
            canvas.drawBitmap(bitmap2, getCurrentSelectBitmapSrcRect(), rect4, paint2);
            paint2.setXfermode(null);
            canvas.restoreToCount(saveLayer);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.D;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            i3 = size;
        }
        int i4 = this.E;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            i4 = size2;
        }
        setMeasuredDimension(i3, i4);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0037, code lost:
        if (r0 != 3) goto L_0x03e7;
     */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
        // Method dump skipped, instructions count: 1004
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setAdsorbentLengthList(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.b = list;
    }

    public final void setCurrentPositionPercent(float f) {
        int i;
        this.x = f;
        this.v = (int) (((float) getTrimValidSelectWidth()) * this.x);
        if (this.t - getSelectBoxWidth() >= this.r) {
            i = this.t - getSelectBoxWidth();
        } else {
            i = this.t;
        }
        RangesKt.coerceIn(this.v, this.r, i);
    }

    public final void setCurrentSelectBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.l("OLiveTrimView", 3, "[setCurrentSelectBitmap] bitmap is invalid", null);
            return;
        }
        this.d = bitmap;
        if (this.B) {
            postInvalidate();
        }
    }

    public final void setDrawPlayPos(boolean z) {
        if (!z) {
            postInvalidate();
        }
        this.m0 = z;
    }

    public final void setHasInitPos(boolean z) {
        this.f = z;
    }

    public final void setPlayPosPercent(float f) {
        this.j0 = f;
        postInvalidate();
    }

    public final void setPositionChangeListener(sqd sqd) {
        this.f14913a = sqd;
    }

    public final void setSubContentCount(int i) {
        this.c = i;
    }

    public final void setTrimming(boolean z) {
        this.e = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveTrimView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OLiveTrimView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OLiveTrimView(android.content.Context r6, android.util.AttributeSet r7, int r8, int r9) {
        /*
        // Method dump skipped, instructions count: 524
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
