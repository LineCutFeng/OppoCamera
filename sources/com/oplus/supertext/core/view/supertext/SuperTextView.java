package com.oplus.supertext.core.view.supertext;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.Magnifier;
import android.widget.PopupWindow;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.b15;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.cil;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.fil;
import com.oplus.aiunit.vision.gil;
import com.oplus.aiunit.vision.gn9;
import com.oplus.aiunit.vision.i95;
import com.oplus.aiunit.vision.iil;
import com.oplus.aiunit.vision.jil;
import com.oplus.aiunit.vision.kil;
import com.oplus.aiunit.vision.lil;
import com.oplus.aiunit.vision.ll2;
import com.oplus.aiunit.vision.mil;
import com.oplus.aiunit.vision.mnb;
import com.oplus.aiunit.vision.nxl;
import com.oplus.aiunit.vision.qf6;
import com.oplus.aiunit.vision.qm2;
import com.oplus.aiunit.vision.qnb;
import com.oplus.aiunit.vision.rm2;
import com.oplus.aiunit.vision.s9e;
import com.oplus.aiunit.vision.shl;
import com.oplus.aiunit.vision.sjl;
import com.oplus.aiunit.vision.sm2;
import com.oplus.aiunit.vision.snb;
import com.oplus.aiunit.vision.tji;
import com.oplus.aiunit.vision.uhl;
import com.oplus.aiunit.vision.vhl;
import com.oplus.aiunit.vision.xil;
import com.oplus.aiunit.vision.zhl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.supertext.core.data.LinkType;
import com.oplus.supertext.core.scenes.SceneState;
import com.oplus.supertext.core.view.InvokeTextView;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.core.view.supertext.a;
import com.oplus.supertext.core.view.supertext.view.HandlerView;
import com.oplus.supertext.interfaces.PopupItem;
import com.oplus.supertext.ostatic.R$dimen;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextView.kt */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001xB\u0011\b\u0016\u0012\u0006\u0010r\u001a\u00020q¢\u0006\u0004\bs\u0010tB\u0019\b\u0016\u0012\u0006\u0010r\u001a\u00020q\u0012\u0006\u0010v\u001a\u00020u¢\u0006\u0004\bs\u0010wJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\nH\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nH\u0016J\b\u0010 \u001a\u0004\u0018\u00010\u001fJ\b\u0010!\u001a\u0004\u0018\u00010\u001fJ\u0006\u0010\"\u001a\u00020\u001fJ\u000e\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\nJ\u000e\u0010)\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\nJ\u000e\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\nJ\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0016J\n\u00105\u001a\u0004\u0018\u000104H\u0016J\u000e\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u000206J\u0006\u0010:\u001a\u000209J\u0006\u0010;\u001a\u000209J\u000e\u0010=\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\rJ\u000e\u0010>\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\rJ\u000e\u0010?\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\nJ\u000e\u0010B\u001a\u00020\u00052\u0006\u0010A\u001a\u00020@J\u000e\u0010E\u001a\u00020\u00052\u0006\u0010D\u001a\u00020CJ\u000e\u0010H\u001a\u00020\u00052\u0006\u0010G\u001a\u00020FJ\u000e\u0010I\u001a\u00020\u00052\u0006\u0010D\u001a\u00020CJ\u000e\u0010J\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\nJ\u000e\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u000204J\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0MJ\u000e\u0010P\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\nJ\u000e\u0010S\u001a\u00020\u00052\u0006\u0010R\u001a\u00020QJ\u000e\u0010U\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\nJ\b\u0010W\u001a\u0004\u0018\u00010VJ\u000e\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\nJ\u000e\u0010Z\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010[\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\nJ\b\u0010\\\u001a\u00020\nH\u0016J\b\u0010^\u001a\u00020]H\u0016J\u000e\u0010a\u001a\u00020\u00052\u0006\u0010`\u001a\u00020_J\u0010\u0010b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002R\u001b\u0010h\u001a\u00020c8BX\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010l\u001a\u00020\u00018BX\u0002¢\u0006\f\n\u0004\bi\u0010e\u001a\u0004\bj\u0010kR\u001b\u0010p\u001a\u00020]8BX\u0002¢\u0006\f\n\u0004\bm\u0010e\u001a\u0004\bn\u0010o¨\u0006y"}, d2 = {"Lcom/oplus/supertext/core/view/supertext/SuperTextView;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/uhl;", "Lcom/oplus/aiunit/vision/shl;", "superTextConfig", "", "setSuperTextConfig", "Landroid/graphics/Matrix;", "matrix", "setMatrix", "", "isVisible", "setTextHandlerVisibility", "", "visibility", "setVisibility", "isDebug", "setDebugMode", "", "getViewStartX", "getViewStartY", "getViewWidth", "getViewHeight", "Landroid/graphics/Rect;", "getViewGlobalRect", "getToolBarHeight", "boolean", "setLinkMenuStatus", "enable", "setLongPressLinkVibratorEnable", "setLongPressTextVibratorEnable", "", "getSuperTextString", "getSuperTextFormatText", "getSelectedText", "visible", "setTextToolVisible", "setLinkLineVisible", "isEnableHighlight", "setEnableHighlight", "isEnableGuide", "setEnableGuide", "Lcom/oplus/aiunit/vision/mil;", Constants.METHOD_CALLBACK, "setGuideCallback", "isLimit", "setIsLimitHandlerPosition", "isEnable", "setLightSwipeEnable", "", "Lcom/oplus/aiunit/vision/cil;", "getSuperTextEventListeners", "Lcom/oplus/aiunit/vision/sjl;", "getSuperTextTouchEventCallback", "Lcom/oplus/supertext/core/scenes/SceneState;", "state", "setSceneState", "Landroid/widget/PopupWindow;", "getTextHandler1", "getTextHandler2", "layoutType", "setHandleBarLayoutType", "setLinkMenuLayoutType", "setMagnifierEnable", "Landroid/widget/FrameLayout;", "toolBarContainer", "setToolBarContainer", "", "time", "setLongPressTime", "Landroid/graphics/RectF;", "rect", "setDrawRectF", "setHighlightAnimTime", "setLimitTextToolShow", "superTextTouchEventCallback", "setSuperTextTouchEventCallback", "Lkotlin/Pair;", "getSelectedTextIndex", "useZoomWindow", "setSearchWithZoomWindow", "Landroid/graphics/Path;", "path", "setClipPath", "withAnim", "setShowLinkWithAnim", "Landroid/graphics/PointF;", "getCenterPoint", "change", "setMenuChange", "setTextLayoutEnable", "setDoubleClickEnable", "getDoubleClickEnable", "Lcom/oplus/aiunit/vision/i95;", "getDeepLinkManager", "Lcom/oplus/aiunit/vision/b15;", "customMenu", "setCustomMenu", "setViewVisible", "Lcom/oplus/supertext/core/view/InvokeTextView;", "m", "Lkotlin/Lazy;", "getMInvokeTextView", "()Lcom/oplus/supertext/core/view/InvokeTextView;", "mInvokeTextView", "n", "getMLinkAnchorView", "()Landroid/view/View;", "mLinkAnchorView", ExifInterface.GPS_DIRECTION_TRUE, "getMDeeplinkManager", "()Lcom/oplus/aiunit/vision/i95;", "mDeeplinkManager", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attr", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "ostatic_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSuperTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,965:1\n1855#2,2:966\n1855#2,2:969\n1855#2,2:971\n1#3:968\n*S KotlinDebug\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView\n*L\n275#1:966,2\n446#1:969,2\n537#1:971,2\n*E\n"})
/* loaded from: classes5.dex */
public final class SuperTextView extends View implements uhl {
    public static final /* synthetic */ int V = 0;
    public final Handler A;
    public boolean B;
    public boolean C;
    public boolean D;
    public volatile boolean E;
    public boolean F;
    public boolean G;
    public final PointF H;
    public ValueAnimator O;
    public boolean P;
    public final Path Q;
    public boolean R;
    public kil S;
    public final Lazy T;
    public final Runnable U;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16019a;
    public final xil d;
    public final vhl e;
    public final a f;
    public FrameLayout g;
    public FrameLayout h;
    public final int k;
    public boolean l;
    public boolean o;
    public final float p;
    public boolean q;
    public shl s;
    public final PopupWindow t;
    public final PopupWindow u;
    public final Rect v;
    public final Rect w;
    public PopupWindow x;
    public final Magnifier y;
    public final int z;
    public SceneState b = SceneState.Uninitialized;
    public final ArrayList<cil> c = new ArrayList<>();
    public final Rect i = new Rect();
    public final Rect j = new Rect();
    public final Lazy m = LazyKt.lazy(new c(this));
    public final Lazy n = LazyKt.lazy(new d(this));
    public boolean r = true;

    /* compiled from: SuperTextView.kt */
    @SourceDebugExtension({"SMAP\nSuperTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView$HandlerMoveCallBackImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,965:1\n1855#2,2:966\n1855#2,2:968\n*S KotlinDebug\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView$HandlerMoveCallBackImpl\n*L\n120#1:966,2\n145#1:968,2\n*E\n"})
    /* loaded from: classes5.dex */
    public final class a implements gn9 {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f16020a;
        public final PointF b = new PointF();
        public final PointF c = new PointF();

        public a(boolean z) {
            this.f16020a = z;
        }

        @Override // com.oplus.aiunit.vision.gn9
        public final void a(float f, float f2) {
            int i = SuperTextView.V;
            SuperTextView superTextView = SuperTextView.this;
            superTextView.getClass();
            PointF pointF = this.c;
            PointF pointF2 = this.b;
            pointF.set(pointF2.x + f, pointF2.y + f2);
            superTextView.d.r(pointF);
            boolean z = this.f16020a;
            vhl vhl = superTextView.e;
            if (z) {
                vhl.getClass();
                Intrinsics.checkNotNullParameter(pointF, "endPoint");
                vhl.c(pointF, true);
                return;
            }
            vhl.getClass();
            Intrinsics.checkNotNullParameter(pointF, "startPoint");
            vhl.c(pointF, false);
        }

        @Override // com.oplus.aiunit.vision.gn9
        public final void b() {
            SuperTextView.this.E = false;
            SuperTextView.this.a();
            SuperTextView.this.f(false);
            SuperTextView.this.getClass();
            SuperTextView.this.d.c();
            Iterator<cil> it = SuperTextView.this.c.iterator();
            while (it.hasNext()) {
                it.next().d(false);
            }
        }

        @Override // com.oplus.aiunit.vision.gn9
        public final void c() {
            SuperTextView.this.E = true;
            SuperTextView.this.k();
            nxl nxl = null;
            if (this.f16020a) {
                xil xil = SuperTextView.this.d;
                zhl zhl = xil.f;
                if (zhl != null) {
                    nxl = zhl.e(xil.g);
                }
            } else {
                xil xil2 = SuperTextView.this.d;
                zhl zhl2 = xil2.f;
                if (zhl2 != null) {
                    nxl = zhl2.e(xil2.h);
                }
            }
            if (nxl != null) {
                SuperTextView superTextView = SuperTextView.this;
                this.b.set(nxl.k);
                superTextView.d.v(this.b);
            }
            Iterator<cil> it = SuperTextView.this.c.iterator();
            while (it.hasNext()) {
                it.next().d(true);
            }
        }
    }

    /* compiled from: SuperTextView.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<i95> {
        final /* synthetic */ SuperTextView this$0;

        /* compiled from: SuperTextView.kt */
        @SourceDebugExtension({"SMAP\nSuperTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView$mDeeplinkManager$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,965:1\n1855#2,2:966\n*S KotlinDebug\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView$mDeeplinkManager$2$1\n*L\n188#1:966,2\n*E\n"})
        /* loaded from: classes5.dex */
        public static final class a implements s9e {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SuperTextView f16021a;

            public a(SuperTextView superTextView) {
                this.f16021a = superTextView;
            }

            @Override // com.oplus.aiunit.vision.s9e
            public final void a(PopupItem popupItem) {
                Intrinsics.checkNotNullParameter(popupItem, "popupItem");
                for (cil cil : this.f16021a.getSuperTextEventListeners()) {
                    cil.f(popupItem);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SuperTextView superTextView) {
            super(0);
            this.this$0 = superTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final i95 invoke() {
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SuperTextView superTextView = this.this$0;
            return new i95(context, superTextView.s, new a(superTextView));
        }
    }

    /* compiled from: SuperTextView.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<InvokeTextView> {
        final /* synthetic */ SuperTextView this$0;

        /* compiled from: SuperTextView.kt */
        /* loaded from: classes5.dex */
        public static final class a implements InvokeTextView.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SuperTextView f16022a;

            public a(SuperTextView superTextView) {
                this.f16022a = superTextView;
            }

            @Override // com.oplus.supertext.core.view.InvokeTextView.a
            public final void a() {
                SuperTextView superTextView = this.f16022a;
                vhl vhl = superTextView.e;
                Context context = superTextView.f16019a;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p(...)");
                Intent intent = new Intent();
                intent.setAction("com.oplus.intent.action.SHARE_FOR_TEXT_SWIPE_VIEW");
                Unit unit = Unit.INSTANCE;
                vhl.b(context, intent);
            }

            @Override // com.oplus.supertext.core.view.InvokeTextView.a
            public final void b() {
                SuperTextView superTextView = this.f16022a;
                vhl vhl = superTextView.e;
                Context context = superTextView.f16019a;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p(...)");
                Intent intent = new Intent();
                intent.setAction("com.oplus.intent.action.SELECT_ALL_FOR_TEXT_SWIPE_VIEW");
                Unit unit = Unit.INSTANCE;
                vhl.b(context, intent);
            }

            @Override // com.oplus.supertext.core.view.InvokeTextView.a
            public final void c() {
                SuperTextView superTextView = this.f16022a;
                vhl vhl = superTextView.e;
                Context context = superTextView.f16019a;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p(...)");
                Intent intent = new Intent();
                intent.setAction("com.oplus.intent.action.COPY_FOR_TEXT_SWIPE_VIEW");
                Unit unit = Unit.INSTANCE;
                vhl.b(context, intent);
            }

            @Override // com.oplus.supertext.core.view.InvokeTextView.a
            public final void d(String str) {
                Intrinsics.checkNotNullParameter(str, "text");
                SuperTextView superTextView = this.f16022a;
                vhl vhl = superTextView.e;
                Context context = superTextView.f16019a;
                Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p(...)");
                Intent intent = new Intent();
                intent.setAction("com.oplus.intent.action.SEARCH_FOR_TEXT_SWIPE_VIEW");
                intent.putExtra("intent_extra_select_text", str);
                Unit unit = Unit.INSTANCE;
                vhl.b(context, intent);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SuperTextView superTextView) {
            super(0);
            this.this$0 = superTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final InvokeTextView invoke() {
            Context context = this.this$0.f16019a;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p(...)");
            InvokeTextView invokeTextView = new InvokeTextView(context, null, 6, 0);
            SuperTextView superTextView = this.this$0;
            invokeTextView.setAlpha(0.0f);
            invokeTextView.setSuperTextEventListeners(superTextView.c);
            invokeTextView.setModel(superTextView.d);
            invokeTextView.setMenuChange(superTextView.l);
            invokeTextView.setOnClickToolItem(new a(superTextView));
            return invokeTextView;
        }
    }

    /* compiled from: SuperTextView.kt */
    @SourceDebugExtension({"SMAP\nSuperTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextView.kt\ncom/oplus/supertext/core/view/supertext/SuperTextView$mLinkAnchorView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,965:1\n1#2:966\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<View> {
        final /* synthetic */ SuperTextView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SuperTextView superTextView) {
            super(0);
            this.this$0 = superTextView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            View view = new View(this.this$0.f16019a);
            view.setVisibility(4);
            return view;
        }
    }

    /* compiled from: SuperTextView.kt */
    /* loaded from: classes5.dex */
    public static final class e implements a.AbstractC1058a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SuperTextView f16023a;

        public e(SuperTextView superTextView) {
            this.f16023a = superTextView;
        }

        @Override // com.oplus.supertext.core.view.supertext.a.AbstractC1058a
        public final void a() {
            nxl d;
            kil kil = this.f16023a.S;
            if (kil != null && !kil.j) {
                kil.a(true);
                zhl p = kil.f6337a.p();
                if (p != null && (d = p.d()) != null) {
                    PointF pointF = d.e;
                    float f = pointF.x;
                    PointF pointF2 = d.f;
                    float f2 = (float) 2;
                    kil.a aVar = new kil.a(new PointF((f + pointF2.x) / f2, (pointF.y + pointF2.y) / f2));
                    kil.c cVar = kil.c;
                    ValueAnimator ofInt = ValueAnimator.ofInt(0, cVar.f);
                    ofInt.setDuration(200L);
                    ofInt.setInterpolator(new LinearInterpolator());
                    ofInt.addUpdateListener(new fil(kil, d));
                    Unit unit = Unit.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(ofInt, "apply(...)");
                    aVar.a(ofInt);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(cVar.d, cVar.e);
                    ofFloat.setDuration(200L);
                    ofFloat.setInterpolator(new LinearInterpolator());
                    ofFloat.addUpdateListener(new qf6(kil, 2));
                    Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
                    aVar.a(ofFloat);
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat2.setDuration(600L);
                    ofFloat2.setInterpolator(new DecelerateInterpolator());
                    ofFloat2.addUpdateListener(new ll2(kil, 5));
                    Intrinsics.checkNotNullExpressionValue(ofFloat2, "apply(...)");
                    aVar.a(ofFloat2);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.setDuration(950L);
                    ofFloat3.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.41f, 1.0f));
                    ofFloat3.addUpdateListener(new gil(kil, d));
                    Intrinsics.checkNotNullExpressionValue(ofFloat3, "apply(...)");
                    aVar.a(ofFloat3);
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(cVar.f, 0);
                    ofInt2.setDuration(300L);
                    ofInt2.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                    ofInt2.setStartDelay(250);
                    ofInt2.addUpdateListener(new qm2(kil, 3));
                    Intrinsics.checkNotNullExpressionValue(ofInt2, "apply(...)");
                    aVar.a(ofInt2);
                    ValueAnimator ofInt3 = ValueAnimator.ofInt(0, cVar.c);
                    ofInt3.setDuration(300L);
                    ofInt3.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                    ofInt3.addUpdateListener(new rm2(kil, 1));
                    Intrinsics.checkNotNullExpressionValue(ofInt3, "apply(...)");
                    aVar.a(ofInt3);
                    ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    ofFloat4.setDuration(300L);
                    ofFloat4.setInterpolator(new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
                    ofFloat4.setStartDelay(1000);
                    ofFloat4.addUpdateListener(new sm2(kil, 3));
                    ofFloat4.addListener(new lil(kil));
                    Intrinsics.checkNotNullExpressionValue(ofFloat4, "apply(...)");
                    aVar.a(ofFloat4);
                    kil.k = aVar;
                    ValueAnimator valueAnimator = aVar.f6338a;
                    if (valueAnimator != null) {
                        valueAnimator.addListener(new iil(aVar));
                    }
                    ValueAnimator valueAnimator2 = aVar.b;
                    if (valueAnimator2 != null) {
                        valueAnimator2.addListener(new jil(aVar));
                    }
                    ValueAnimator valueAnimator3 = aVar.f6338a;
                    if (valueAnimator3 != null) {
                        valueAnimator3.start();
                    }
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        this.f16019a = context2;
        xil xil = new xil(this);
        this.d = xil;
        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
        this.e = new vhl(context2, xil, this);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.f = new a(this, context3, xil);
        this.k = context2.getResources().getDimensionPixelSize(R$dimen.dp_40);
        this.p = context2.getResources().getDimension(R$dimen.dp_90);
        shl shl = new shl();
        LinkType linkType = LinkType.Phone;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        ArrayList<LinkType> arrayList = shl.f9932a;
        if (!arrayList.contains(linkType)) {
            arrayList.add(linkType);
        }
        LinkType linkType2 = LinkType.Email;
        Intrinsics.checkNotNullParameter(linkType2, "linkType");
        if (!arrayList.contains(linkType2)) {
            arrayList.add(linkType2);
        }
        LinkType linkType3 = LinkType.Web;
        Intrinsics.checkNotNullParameter(linkType3, "linkType");
        if (!arrayList.contains(linkType3)) {
            arrayList.add(linkType3);
        }
        shl.b = false;
        this.s = shl;
        a aVar = new a(true);
        a aVar2 = new a(false);
        PopupWindow m = m(aVar);
        this.t = m;
        this.u = m(aVar2);
        this.v = new Rect();
        this.w = new Rect();
        this.x = m;
        Magnifier build = new Magnifier.Builder(this).setCornerRadius((float) context2.getResources().getDimensionPixelSize(R$dimen.dp_8)).setDefaultSourceToMagnifierOffset(0, -context2.getResources().getDimensionPixelSize(R$dimen.dp_48)).build();
        Intrinsics.checkNotNull(build);
        this.y = build;
        this.z = context2.getResources().getDimensionPixelSize(R$dimen.dp_27);
        this.A = new Handler(Looper.getMainLooper());
        this.G = true;
        this.H = new PointF();
        this.Q = new Path();
        this.R = true;
        this.T = LazyKt.lazy(new b(this));
        setForceDarkAllowed(false);
        this.U = new ef8(this, 9);
    }

    private final i95 getMDeeplinkManager() {
        return (i95) this.T.getValue();
    }

    private final InvokeTextView getMInvokeTextView() {
        return (InvokeTextView) this.m.getValue();
    }

    private final View getMLinkAnchorView() {
        return (View) this.n.getValue();
    }

    public static void l(SuperTextView superTextView, snb snb, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(superTextView, "this$0");
        Intrinsics.checkNotNullParameter(snb, "$linkTextData");
        Intrinsics.checkNotNullParameter(str, "$selectedText");
        i95 mDeeplinkManager = superTextView.getMDeeplinkManager();
        LinkType linkType = snb.c;
        View mLinkAnchorView = superTextView.getMLinkAnchorView();
        c0c.c("SuperTextView", "mx = " + i + ", my = " + i2);
        Unit unit = Unit.INSTANCE;
        mDeeplinkManager.getClass();
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        Intrinsics.checkNotNullParameter(str, "inputStr");
        Intrinsics.checkNotNullParameter(mLinkAnchorView, "archView");
        ArrayList<qnb> arrayList = mDeeplinkManager.c;
        Iterator<qnb> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        Iterator<qnb> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            qnb next = it2.next();
            if (next.c() == linkType) {
                next.e(mDeeplinkManager.f5397a, mLinkAnchorView, str, mDeeplinkManager.f);
            }
        }
        if (!superTextView.P) {
            superTextView.setLinkMenuStatus(true);
        }
    }

    private final void setViewVisible(boolean z) {
        boolean z2 = this.o;
        if (z2 != z) {
            if (!z && z2) {
                h();
                a();
                k();
            }
            this.o = z;
        }
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void a() {
        if (this.G) {
            this.A.post(new tji(this, 12));
            this.C = false;
            this.D = false;
        }
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void b() {
        invalidate();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void c() {
        this.f.a(true, new e(this), this.R);
        setDoubleClickEnable(true);
        this.d.p = false;
        k();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void d(float f, float f2) {
        long j;
        if (this.G && this.o) {
            PointF pointF = this.H;
            if (pointF.equals(0.0f, 0.0f) || !this.F) {
                t(f, f2);
            } else {
                PointF pointF2 = new PointF(pointF.x, pointF.y);
                PointF pointF3 = new PointF(f, f2);
                Intrinsics.checkNotNullParameter(pointF2, "p1");
                Intrinsics.checkNotNullParameter(pointF3, "p2");
                float f3 = pointF2.x;
                float f4 = pointF2.y;
                float f5 = f3 - pointF3.x;
                float f6 = f4 - pointF3.y;
                float sqrt = (float) Math.sqrt((double) Math.abs((f6 * f6) + (f5 * f5)));
                if (sqrt < 20.0f) {
                    ValueAnimator valueAnimator = this.O;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        t(f, f2);
                    } else {
                        return;
                    }
                } else {
                    ValueAnimator valueAnimator2 = this.O;
                    if (valueAnimator2 != null) {
                        valueAnimator2.removeAllUpdateListeners();
                        if (valueAnimator2.isRunning()) {
                            valueAnimator2.cancel();
                        }
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    if (sqrt > 200.0f) {
                        j = 200;
                    } else {
                        j = (long) sqrt;
                    }
                    ofFloat.setDuration(j);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(pointF2, pointF3, this) { // from class: com.oplus.aiunit.vision.yjl

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ PointF f12581a;
                        public final /* synthetic */ PointF b;
                        public final /* synthetic */ SuperTextView c;

                        {
                            this.f12581a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                            int i = SuperTextView.V;
                            PointF pointF4 = this.f12581a;
                            Intrinsics.checkNotNullParameter(pointF4, "$start");
                            PointF pointF5 = this.b;
                            Intrinsics.checkNotNullParameter(pointF5, "$end");
                            SuperTextView superTextView = this.c;
                            Intrinsics.checkNotNullParameter(superTextView, "this$0");
                            Intrinsics.checkNotNullParameter(valueAnimator3, "it");
                            Object animatedValue = valueAnimator3.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float floatValue = ((Float) animatedValue).floatValue();
                            float f7 = pointF4.x;
                            float a2 = kw5.a(pointF5.x, f7, floatValue, f7);
                            float f8 = pointF4.y;
                            superTextView.t(a2, ((pointF5.y - f8) * floatValue) + f8);
                        }
                    });
                    ofFloat.start();
                    this.O = ofFloat;
                }
            }
            pointF.set(f, f2);
        }
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void e(int i, int i2, snb snb, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(snb, "linkTextData");
        Intrinsics.checkNotNullParameter(str, "selectedText");
        if (o()) {
            StringBuilder a2 = bl2.a("showLinkMenu, x = ", i, ", y = ", i2, ", view.x = ");
            a2.append(getX());
            a2.append(", view.y = ");
            a2.append(getY());
            c0c.c("SuperTextView", a2.toString());
            int x = (int) (getX() + ((float) i));
            int y = (int) (getY() + ((float) i2));
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                if (ViewCompat.getLayoutDirection(frameLayout) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = frameLayout.getWidth() - i;
                }
                if (getMLinkAnchorView().getParent() != null) {
                    View mLinkAnchorView = getMLinkAnchorView();
                    ViewGroup.LayoutParams layoutParams = getMLinkAnchorView().getLayoutParams();
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.setMarginStart(i);
                        layoutParams2.topMargin = y;
                    }
                    Unit unit = Unit.INSTANCE;
                    frameLayout.updateViewLayout(mLinkAnchorView, layoutParams);
                } else {
                    View mLinkAnchorView2 = getMLinkAnchorView();
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(1, 1);
                    layoutParams3.setMarginStart(i);
                    layoutParams3.topMargin = y;
                    Unit unit2 = Unit.INSTANCE;
                    frameLayout.addView(mLinkAnchorView2, layoutParams3);
                }
            }
            getMLinkAnchorView().post(new Runnable(snb, str, x, y) { // from class: com.oplus.aiunit.vision.xjl
                public final /* synthetic */ snb b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    SuperTextView.l(SuperTextView.this, this.b, this.c, this.d, this.e);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void f(boolean z) {
        if (this.o) {
            if (z || (this.t.isShowing() && this.u.isShowing())) {
                setTextHandlerVisibility(true);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final boolean g() {
        return isAttachedToWindow();
    }

    public final PointF getCenterPoint() {
        nxl d2;
        zhl zhl = this.d.f;
        if (zhl == null || (d2 = zhl.d()) == null) {
            return null;
        }
        PointF pointF = d2.e;
        float f = pointF.x;
        PointF pointF2 = d2.f;
        float f2 = (float) 2;
        return new PointF((f + pointF2.x) / f2, (pointF.y + pointF2.y) / f2);
    }

    @Override // com.oplus.aiunit.vision.uhl
    public i95 getDeepLinkManager() {
        return getMDeeplinkManager();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public boolean getDoubleClickEnable() {
        if (isAttachedToWindow()) {
            return this.r;
        }
        return false;
    }

    public final String getSelectedText() {
        return this.d.d();
    }

    public final Pair<Integer, Integer> getSelectedTextIndex() {
        xil xil = this.d;
        return new Pair<>(Integer.valueOf(xil.g), Integer.valueOf(xil.h));
    }

    @Override // com.oplus.aiunit.vision.uhl
    public List<cil> getSuperTextEventListeners() {
        return this.c;
    }

    public final String getSuperTextFormatText() {
        zhl zhl = this.d.f;
        if (zhl != null) {
            return zhl.b;
        }
        return null;
    }

    public final String getSuperTextString() {
        return this.d.m();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public sjl getSuperTextTouchEventCallback() {
        return null;
    }

    public final PopupWindow getTextHandler1() {
        return this.t;
    }

    public final PopupWindow getTextHandler2() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public float getToolBarHeight() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public Rect getViewGlobalRect() {
        Rect rect = this.i;
        getGlobalVisibleRect(rect);
        return rect;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public int getViewHeight() {
        return getMeasuredHeight();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public float getViewStartX() {
        if (isAttachedToWindow()) {
            return getX();
        }
        return 0.0f;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public float getViewStartY() {
        if (isAttachedToWindow()) {
            return getY();
        }
        return 0.0f;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public int getViewWidth() {
        return getMeasuredWidth();
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void h() {
        setTextHandlerVisibility(false);
        this.d.h(-1, -1, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01a1 A[LOOP:0: B:62:0x019b->B:64:0x01a1, LOOP_END] */
    @Override // com.oplus.aiunit.vision.uhl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.lang.String r12, int r13, int r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 428
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.supertext.core.view.supertext.SuperTextView.i(java.lang.String, int, int, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final boolean isStatic() {
        if (this.b == SceneState.OStatic) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void j() {
        this.t.getContentView().setVisibility(8);
        this.u.getContentView().setVisibility(8);
        Handler handler = this.A;
        Runnable runnable = this.U;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 200);
    }

    @Override // com.oplus.aiunit.vision.uhl
    public final void k() {
        if (!this.q) {
            getMInvokeTextView().d();
        }
    }

    public final PopupWindow m(a aVar) {
        Context context = this.f16019a;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        HandlerView handlerView = new HandlerView(context, aVar);
        int i = this.k;
        PopupWindow popupWindow = new PopupWindow(handlerView, i, i);
        popupWindow.setClippingEnabled(false);
        return popupWindow;
    }

    public final void n() {
        k();
        h();
        Iterator<qnb> it = getMDeeplinkManager().c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        setLinkMenuStatus(false);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            frameLayout = this.g;
        }
        if (frameLayout != null) {
            if (getMInvokeTextView().getParent() != null) {
                getMInvokeTextView().d();
                frameLayout.removeView(getMInvokeTextView());
            }
            if (getMLinkAnchorView().getParent() != null) {
                frameLayout.removeView(getMLinkAnchorView());
            }
        }
    }

    public final boolean o() {
        Context context = this.f16019a;
        if (context != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return false;
            }
        }
        if (getWindowToken() == null || getParent() == null || !isAttachedToWindow()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof FrameLayout) {
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
            this.g = (FrameLayout) parent;
        }
        setViewVisible(true);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setViewVisible(false);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        Path path = this.Q;
        if (!path.isEmpty()) {
            canvas.clipPath(path);
        }
        xil xil = this.d;
        canvas.setMatrix(xil.b);
        a aVar = this.f;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        zhl p = aVar.b.p();
        if (p != null) {
            if (aVar.i) {
                canvas.drawPath((Path) p.q.getValue(), aVar.c);
                for (mnb mnb : p.d) {
                    for (nxl nxl : mnb.e) {
                        PointF pointF = nxl.e;
                        canvas.drawCircle(pointF.x, pointF.y, 2.0f, (Paint) aVar.g.getValue());
                        PointF pointF2 = nxl.g;
                        canvas.drawCircle(pointF2.x, pointF2.y, 2.0f, (Paint) aVar.h.getValue());
                    }
                }
            }
            if (aVar.o || aVar.n) {
                Path path2 = p.n;
                Paint paint = aVar.d;
                paint.setStrokeWidth(Math.max(p.r, aVar.l));
                Unit unit = Unit.INSTANCE;
                canvas.drawPath(path2, paint);
            }
            if (aVar.n) {
                canvas.drawPath(p.m, aVar.f);
            }
            canvas.drawPath(p.o, aVar.e);
        }
        canvas.restore();
        kil kil = this.S;
        if (kil != null) {
            canvas.setMatrix(xil.b);
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (!kil.j) {
                float[] fArr = new float[9];
                canvas.getMatrix().getValues(fArr);
                float f = fArr[0];
                if (f <= 0.0f) {
                    f = 1.0f;
                }
                kil.b bVar = kil.d;
                boolean equals = bVar.f6339a.equals(0.0f, 0.0f);
                Path path3 = kil.i;
                if (!equals) {
                    PointF pointF3 = bVar.c;
                    if (!pointF3.equals(0.0f, 0.0f)) {
                        path3.reset();
                        PointF pointF4 = bVar.f6339a;
                        path3.moveTo(pointF4.x, pointF4.y);
                        PointF pointF5 = bVar.b;
                        path3.lineTo(pointF5.x, pointF5.y);
                        path3.lineTo(pointF3.x, pointF3.y);
                        PointF pointF6 = bVar.d;
                        path3.lineTo(pointF6.x, pointF6.y);
                        path3.close();
                        Paint paint2 = kil.g;
                        paint2.setAlpha(bVar.e);
                        Unit unit2 = Unit.INSTANCE;
                        canvas.drawPath(path3, paint2);
                    }
                }
                PointF pointF7 = bVar.f;
                Paint paint3 = kil.f;
                paint3.setAlpha(bVar.j);
                Unit unit3 = Unit.INSTANCE;
                canvas.drawCircle(pointF7.x, pointF7.y, bVar.i / f, paint3);
                Paint paint4 = kil.e;
                paint4.setAlpha(bVar.h);
                canvas.drawCircle(pointF7.x, pointF7.y, bVar.g / f, paint4);
                RectF rectF = bVar.l;
                if (rectF.width() > 0.0f) {
                    RectF rectF2 = bVar.m;
                    if (rectF2.width() > 0.0f) {
                        RectF rectF3 = new RectF(rectF);
                        rectF3.left = rectF3.right - (rectF3.width() / f);
                        rectF3.bottom = (rectF3.height() / f) + rectF3.top;
                        Paint paint5 = kil.h;
                        paint5.setColor(kil.c.i | (bVar.k << 24));
                        path3.reset();
                        float f2 = (float) 2;
                        path3.addCircle(rectF3.centerX(), rectF3.centerY(), Math.min(rectF3.width(), rectF3.height()) / f2, Path.Direction.CW);
                        path3.addRect(rectF3.centerX(), rectF3.top, rectF3.right, rectF3.centerY(), Path.Direction.CW);
                        RectF rectF4 = new RectF(rectF2);
                        rectF4.right = (rectF4.width() / f) + rectF4.left;
                        rectF4.bottom = (rectF4.height() / f) + rectF4.top;
                        path3.addCircle(rectF4.centerX(), rectF4.centerY(), Math.min(rectF4.width(), rectF4.height()) / f2, Path.Direction.CW);
                        path3.addRect(rectF4.left, rectF4.top, rectF4.centerX(), rectF4.centerY(), Path.Direction.CW);
                        canvas.drawPath(path3, paint5);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            Iterator<cil> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().g();
            }
            k();
            a();
            Iterator<qnb> it2 = getMDeeplinkManager().c.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            setLinkMenuStatus(false);
        }
        this.f.getClass();
        kil kil = this.S;
        if (kil != null && (!kil.j)) {
            return true;
        }
        boolean q = q();
        vhl vhl = this.e;
        if (!q) {
            return vhl.f(motionEvent);
        }
        if (motionEvent == null || !vhl.f(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        setViewVisible(z);
    }

    public final boolean p(float f, float f2, Rect rect) {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Magnifier magnifier = this.y;
        Rect rect2 = new Rect(0, 0, magnifier.getWidth(), magnifier.getHeight());
        rect2.offsetTo((((int) f) - (rect2.width() / 2)) + iArr[0], ((((int) f2) - rect2.height()) - this.z) + iArr[1]);
        return rect2.intersect(rect);
    }

    public final boolean q() {
        if (this.t.isShowing() || this.u.isShowing()) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        if (getMInvokeTextView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void s(PopupWindow popupWindow, nxl nxl, boolean z, boolean z2) {
        PointF pointF;
        int i;
        float f;
        Rect rect;
        if (o()) {
            PointF pointF2 = new PointF();
            if (z) {
                pointF = nxl.h;
            } else {
                pointF = nxl.g;
            }
            pointF2.set(pointF);
            this.d.v(pointF2);
            Rect rect2 = this.i;
            int i2 = ((int) pointF2.x) + rect2.left;
            int i3 = this.k;
            if (z) {
                i = i3;
            } else {
                i = 0;
            }
            float f2 = (float) (i2 - i);
            if (z) {
                f = (float) i3;
            } else {
                f = (float) (-i3);
            }
            int i4 = (int) ((f * 0.3f) + f2);
            int i5 = (int) (((float) (((int) pointF2.y) + rect2.top)) - (((float) i3) * 0.3f));
            View contentView = popupWindow.getContentView();
            if (this.B) {
                if (!this.j.contains(i4, i5) || z2) {
                    contentView.setVisibility(8);
                } else {
                    contentView.setVisibility(0);
                }
            } else if (z2) {
                contentView.setVisibility(8);
            } else {
                contentView.setVisibility(0);
            }
            if (popupWindow.isShowing()) {
                popupWindow.update(i4, i5, i3, i3);
            } else {
                a();
                Context context = this.f16019a;
                if (context instanceof Activity) {
                    popupWindow.showAtLocation(((Activity) context).getWindow().getDecorView(), 0, i4, i5);
                } else {
                    popupWindow.showAtLocation(this, 0, i4, i5);
                }
            }
            View contentView2 = popupWindow.getContentView();
            int[] iArr = new int[2];
            contentView2.getLocationOnScreen(iArr);
            if (Intrinsics.areEqual(popupWindow, this.t)) {
                rect = this.v;
            } else {
                rect = this.w;
            }
            contentView2.getGlobalVisibleRect(rect);
            rect.offsetTo(iArr[0], iArr[1]);
            rect.inset((int) (((float) rect.width()) * 0.3f), (int) (((float) rect.height()) * 0.3f));
            View contentView3 = popupWindow.getContentView();
            if (contentView3 instanceof HandlerView) {
                HandlerView handlerView = (HandlerView) contentView3;
                if (handlerView.g != z) {
                    handlerView.g = z;
                    handlerView.a();
                    handlerView.invalidate();
                }
            }
        }
    }

    public final void setClipPath(Path path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.Q.set(path);
        invalidate();
    }

    public final void setCustomMenu(b15 b15) {
        Intrinsics.checkNotNullParameter(b15, "customMenu");
        getMInvokeTextView().setCustomMenu(b15);
    }

    public void setDebugMode(boolean z) {
        this.f.i = z;
        this.d.o = z;
    }

    public final void setDoubleClickEnable(boolean z) {
        this.r = z;
    }

    public final void setDrawRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        this.d.x(rectF);
    }

    public final void setEnableGuide(boolean z) {
        ValueAnimator valueAnimator;
        if (z) {
            this.S = new kil(this.d, this);
            return;
        }
        kil kil = this.S;
        if (kil != null) {
            kil.j = true;
            kil.a aVar = kil.k;
            if (!(aVar == null || (valueAnimator = aVar.f6338a) == null)) {
                valueAnimator.cancel();
            }
            kil.a(false);
        }
    }

    public final void setEnableHighlight(boolean z) {
        this.f.n = z;
    }

    public final void setGuideCallback(mil mil) {
        Intrinsics.checkNotNullParameter(mil, Constants.METHOD_CALLBACK);
        if (this.S != null) {
            Intrinsics.checkNotNullParameter(mil, Constants.METHOD_CALLBACK);
        }
    }

    public final void setHandleBarLayoutType(int i) {
        this.t.setWindowLayoutType(i);
        this.u.setWindowLayoutType(i);
    }

    public final void setHighlightAnimTime(long j) {
        this.f.p = j;
    }

    public final void setIsLimitHandlerPosition(boolean z) {
        this.B = z;
    }

    public final void setLightSwipeEnable(boolean z) {
        this.e.n = z;
    }

    public final void setLimitTextToolShow(boolean z) {
        this.q = z;
    }

    public final void setLinkLineVisible(boolean z) {
        this.f.o = z;
        this.d.getClass();
    }

    public final void setLinkMenuLayoutType(int i) {
        getMDeeplinkManager().f = i;
    }

    @Override // com.oplus.aiunit.vision.uhl
    public void setLinkMenuStatus(boolean z) {
        this.P = z;
    }

    public void setLongPressLinkVibratorEnable(boolean z) {
        this.e.u = z;
    }

    public void setLongPressTextVibratorEnable(boolean z) {
        this.e.v = z;
    }

    public final void setLongPressTime(long j) {
        this.e.d(j);
    }

    public final void setMagnifierEnable(boolean z) {
        this.G = z;
    }

    public void setMatrix(Matrix matrix) {
        this.d.y(matrix);
    }

    public final void setMenuChange(boolean z) {
        this.l = z;
    }

    public final void setSceneState(SceneState sceneState) {
        Intrinsics.checkNotNullParameter(sceneState, "state");
        if (this.b == SceneState.Uninitialized) {
            this.b = sceneState;
        }
    }

    public final void setSearchWithZoomWindow(boolean z) {
        this.e.w = z;
    }

    public final void setShowLinkWithAnim(boolean z) {
        this.R = z;
    }

    public final void setSuperTextConfig(shl shl) {
        Intrinsics.checkNotNullParameter(shl, "superTextConfig");
        this.s = shl;
    }

    public final void setSuperTextTouchEventCallback(sjl sjl) {
        Intrinsics.checkNotNullParameter(sjl, "superTextTouchEventCallback");
    }

    public final void setTextHandlerVisibility(boolean z) {
        nxl nxl;
        PopupWindow popupWindow;
        PopupWindow popupWindow2 = this.u;
        PopupWindow popupWindow3 = this.t;
        if (z) {
            if (this.g != null) {
                xil xil = this.d;
                zhl zhl = xil.f;
                nxl nxl2 = null;
                if (zhl != null) {
                    nxl = zhl.e(xil.g);
                } else {
                    nxl = null;
                }
                zhl zhl2 = xil.f;
                if (zhl2 != null) {
                    nxl2 = zhl2.e(xil.h);
                }
                if (nxl != null && nxl2 != null) {
                    if (nxl2.b < nxl.b) {
                        popupWindow = popupWindow2;
                    } else {
                        popupWindow = popupWindow3;
                    }
                    this.x = popupWindow;
                    Rect rect = this.i;
                    getGlobalVisibleRect(rect);
                    Rect rect2 = this.j;
                    rect2.set(rect);
                    int i = rect2.left;
                    float f = (float) this.k;
                    int i2 = (int) (0.3f * f);
                    rect2.left = i - i2;
                    rect2.top -= i2;
                    int i3 = (int) (f * 0.7f);
                    rect2.right -= i3;
                    rect2.bottom -= i3;
                    s(popupWindow3, nxl, Intrinsics.areEqual(this.x, popupWindow3), this.C);
                    s(popupWindow2, nxl2, Intrinsics.areEqual(this.x, popupWindow2), this.D);
                    Rect rect3 = this.v;
                    if (!rect3.isEmpty()) {
                        Rect rect4 = this.w;
                        if (!rect4.isEmpty()) {
                            Iterator<cil> it = this.c.iterator();
                            while (it.hasNext()) {
                                it.next().e(rect3, rect4);
                            }
                        }
                    }
                }
            }
        } else if (popupWindow3.isShowing() || popupWindow2.isShowing()) {
            popupWindow3.dismiss();
            popupWindow2.dismiss();
        }
    }

    public final void setTextLayoutEnable(boolean z) {
        this.d.getClass();
    }

    public final void setTextToolVisible(boolean z) {
        this.d.r = z;
    }

    public final void setToolBarContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "toolBarContainer");
        this.h = frameLayout;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        setViewVisible(z);
    }

    public final void t(float f, float f2) {
        boolean z;
        if (o()) {
            if (this.E || this.e.a()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.F = true;
                this.y.show(f, f2);
                this.C = p(f, f2, this.v);
                this.D = p(f, f2, this.w);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attr");
        Context context2 = getContext();
        this.f16019a = context2;
        xil xil = new xil(this);
        this.d = xil;
        Intrinsics.checkNotNullExpressionValue(context2, "mContext");
        this.e = new vhl(context2, xil, this);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.f = new a(this, context3, xil);
        this.k = context2.getResources().getDimensionPixelSize(R$dimen.dp_40);
        this.p = context2.getResources().getDimension(R$dimen.dp_90);
        shl shl = new shl();
        LinkType linkType = LinkType.Phone;
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        ArrayList<LinkType> arrayList = shl.f9932a;
        if (!arrayList.contains(linkType)) {
            arrayList.add(linkType);
        }
        LinkType linkType2 = LinkType.Email;
        Intrinsics.checkNotNullParameter(linkType2, "linkType");
        if (!arrayList.contains(linkType2)) {
            arrayList.add(linkType2);
        }
        LinkType linkType3 = LinkType.Web;
        Intrinsics.checkNotNullParameter(linkType3, "linkType");
        if (!arrayList.contains(linkType3)) {
            arrayList.add(linkType3);
        }
        shl.b = false;
        this.s = shl;
        a aVar = new a(true);
        a aVar2 = new a(false);
        PopupWindow m = m(aVar);
        this.t = m;
        this.u = m(aVar2);
        this.v = new Rect();
        this.w = new Rect();
        this.x = m;
        Magnifier build = new Magnifier.Builder(this).setCornerRadius((float) context2.getResources().getDimensionPixelSize(R$dimen.dp_8)).setDefaultSourceToMagnifierOffset(0, -context2.getResources().getDimensionPixelSize(R$dimen.dp_48)).build();
        Intrinsics.checkNotNull(build);
        this.y = build;
        this.z = context2.getResources().getDimensionPixelSize(R$dimen.dp_27);
        this.A = new Handler(Looper.getMainLooper());
        this.G = true;
        this.H = new PointF();
        this.Q = new Path();
        this.R = true;
        this.T = LazyKt.lazy(new b(this));
        setForceDarkAllowed(false);
        this.U = new bk3(this, 10);
    }
}
