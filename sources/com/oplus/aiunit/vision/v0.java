package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.rsview.COERuntimeShaderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeCoreViewManager.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeCoreViewManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,643:1\n68#2,4:644\n40#2:648\n56#2:649\n75#2:650\n68#2,4:669\n40#2:673\n56#2:674\n75#2:675\n1855#3,2:651\n1855#3,2:653\n1855#3,2:667\n215#4,2:655\n215#4,2:665\n1#5:657\n526#6:658\n511#6,6:659\n*S KotlinDebug\n*F\n+ 1 AIBestTakeCoreViewManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeCoreViewManager\n*L\n228#1:644,4\n228#1:648\n228#1:649\n228#1:650\n453#1:669,4\n453#1:673\n453#1:674\n453#1:675\n262#1:651,2\n299#1:653,2\n443#1:667,2\n352#1:655,2\n364#1:665,2\n364#1:658\n364#1:659,6\n*E\n"})
/* loaded from: classes10.dex */
public final class v0 {

    /* renamed from: a  reason: collision with root package name */
    public FrameLayout f11046a;
    public AIBestTakeCOEView b;
    public Function0<Unit> e;
    public int h;
    public final LinkedHashMap c = new LinkedHashMap();
    public final String[] d = {"PicTexture", "PicCenter", "PicSize", "PicScale"};
    public SizeF f = new SizeF(0.0f, 0.0f);
    public String g = "default";
    public RectF i = new RectF();
    public final b j = new b(this);

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "bindContainer animation container has in parent container, skip.";
        }
    }

    /* compiled from: AIBestTakeCoreViewManager.kt */
    /* loaded from: classes10.dex */
    public static final class b implements COERenderer.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v0 f11047a;

        /* compiled from: AIBestTakeCoreViewManager.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$key = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onAnimEnd] " + this.$key;
            }
        }

        /* compiled from: AIBestTakeCoreViewManager.kt */
        /* renamed from: com.oplus.aiunit.vision.v0$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0503b extends Lambda implements Function0<String> {
            final /* synthetic */ String $key;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0503b(String str) {
                super(0);
                this.$key = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onAnimStart] " + this.$key;
            }
        }

        public b(v0 v0Var) {
            this.f11047a = v0Var;
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void a(String str, float... fArr) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(fArr, "values");
            v0 v0Var = this.f11047a;
            Function0<Unit> function0 = v0Var.e;
            if (function0 != null) {
                int i = v0Var.h;
                if (i >= 3) {
                    function0.invoke();
                    v0Var.e = null;
                    return;
                }
                v0Var.h = i + 1;
            }
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void onAnimEnd(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.c("AIBestTakeCoreViewManager", 3, new a(str));
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void onAnimStart(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.c("AIBestTakeCoreViewManager", 3, new C0503b(str));
        }
    }

    public static final void a(v0 v0Var, Function0 function0) {
        AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
        if (aIBestTakeCOEView != null) {
            aIBestTakeCOEView.e("PicCenter", v0Var.f()[0], v0Var.f()[1]);
            aIBestTakeCOEView.e("PicSize", v0Var.g()[0], v0Var.g()[1]);
            aIBestTakeCOEView.e("PicScale", 1.0f);
            AIBestTakeCOEView.d(aIBestTakeCOEView, "default", true, null, 4);
            y0 y0Var = new y0(function0);
            Intrinsics.checkNotNullParameter("init", "animName");
            COERenderer renderer = aIBestTakeCOEView.getRenderer(0);
            if (renderer != null) {
                renderer.onTriger("init", false, y0Var);
            }
            aIBestTakeCOEView.start();
        }
    }

    public static final void b(v0 v0Var, boolean z) {
        AIBestTakeCOEView aIBestTakeCOEView = v0Var.b;
        if (aIBestTakeCOEView != null) {
            if (z) {
                aIBestTakeCOEView.e("PicCenter", v0Var.f()[0], v0Var.f()[1]);
                aIBestTakeCOEView.e("PicSize", v0Var.g()[0], v0Var.g()[1]);
            }
            AIBestTakeCOEView.d(aIBestTakeCOEView, "start-loading", false, null, 4);
            v0Var.g = "start-loading";
        }
    }

    @RequiresApi(33)
    public final void c(RectF rectF, Context context, boolean z, Function1<? super COERuntimeShaderView, Unit> function1) {
        float f;
        COERuntimeShaderView cOERuntimeShaderView = new COERuntimeShaderView(context);
        cOERuntimeShaderView.b("face_optimizing.coz", true, false, new e8j(30));
        if (z) {
            cOERuntimeShaderView.setFPS(30);
        }
        float width = rectF.width();
        float height = rectF.height();
        Rect rect = ogj.f8043a;
        float p = ogj.p(tgc.B(width, 2));
        if (p <= 24.0f) {
            f = 1.2f;
        } else {
            f = ((p - 24.0f) * 0.0116f * ((float) Math.log((double) (p / 24.0f)))) + 1.2f;
        }
        float f2 = 3.0f;
        if (f <= 3.0f) {
            f2 = tgc.B(f, 2);
        }
        r6.f9293a = f2;
        float f3 = ogj.i;
        float f4 = 0.01f * p * f3;
        float f5 = p * 0.25f * f3;
        float f6 = r6.f9293a;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) (width * 1.2f), (int) (1.2f * height));
        cOERuntimeShaderView.setLayoutParams(marginLayoutParams);
        FrameLayout frameLayout = this.f11046a;
        if (frameLayout != null) {
            frameLayout.addView(cOERuntimeShaderView, marginLayoutParams);
        }
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        pi2.a(cOERuntimeShaderView, "FocusSize", width, height);
        cOERuntimeShaderView.c("FocusSize", Float.valueOf(width), Float.valueOf(height));
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        pi2.a(cOERuntimeShaderView, "lineSize", f6);
        cOERuntimeShaderView.c("lineSize", Float.valueOf(f6));
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        pi2.a(cOERuntimeShaderView, "FocusRadius", f4);
        cOERuntimeShaderView.c("FocusRadius", Float.valueOf(f4));
        Intrinsics.checkNotNullParameter(cOERuntimeShaderView, "rsView");
        pi2.a(cOERuntimeShaderView, "FocusCornerSize", f5);
        cOERuntimeShaderView.c("FocusCornerSize", Float.valueOf(f5));
        boolean e = ResourceUtils.e(context);
        ViewGroup.LayoutParams layoutParams = cOERuntimeShaderView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        if (e) {
            int[] b2 = md5.b();
            if (b2 != null) {
                marginLayoutParams2.rightMargin = b2[0] - ((marginLayoutParams2.width / 2) + ((int) rectF.centerX()));
            }
        } else {
            marginLayoutParams2.leftMargin = ((int) rectF.centerX()) - (marginLayoutParams2.width / 2);
        }
        marginLayoutParams2.topMargin = ((int) rectF.centerY()) - (marginLayoutParams2.height / 2);
        cOERuntimeShaderView.setLayoutParams(marginLayoutParams2);
        function1.invoke(cOERuntimeShaderView);
    }

    public final void d(View view) {
        ViewParent viewParent;
        ViewParent viewParent2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
        if ((Intrinsics.areEqual(this.g, "start-focus") || Intrinsics.areEqual(this.g, "end")) && (frameLayout = this.f11046a) != null) {
            ArrayList arrayList = new ArrayList();
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = frameLayout.getChildAt(i);
                if (COERuntimeShaderView.class.isInstance(childAt)) {
                    Intrinsics.checkNotNull(childAt);
                    arrayList.add(childAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                frameLayout.removeView((View) it.next());
            }
        }
        FrameLayout frameLayout2 = this.f11046a;
        ViewGroup viewGroup2 = null;
        if (frameLayout2 != null) {
            viewParent = frameLayout2.getParent();
        } else {
            viewParent = null;
        }
        if (Intrinsics.areEqual(viewParent, view)) {
            kg8.c("AIBestTakeCoreViewManager", 3, a.INSTANCE);
            return;
        }
        FrameLayout frameLayout3 = this.f11046a;
        if (frameLayout3 != null) {
            viewParent2 = frameLayout3.getParent();
        } else {
            viewParent2 = null;
        }
        if (viewParent2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent2;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.f11046a);
        }
        FrameLayout frameLayout4 = new FrameLayout(view.getContext());
        this.f11046a = frameLayout4;
        if (view instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) view;
        }
        if (viewGroup2 != null) {
            viewGroup2.addView(frameLayout4);
        }
    }

    public final RectF e() {
        return xzb.b(new RectF(0.0f, 0.0f, this.f.getWidth(), this.f.getHeight()), this.i);
    }

    public final float[] f() {
        float f;
        RectF e = e();
        float f2 = (float) 2;
        float width = (e.width() / f2) + e.left;
        AIBestTakeCOEView aIBestTakeCOEView = this.b;
        if (aIBestTakeCOEView != null) {
            aIBestTakeCOEView.getWidth();
        }
        AIBestTakeCOEView aIBestTakeCOEView2 = this.b;
        if (aIBestTakeCOEView2 != null) {
            f = (float) aIBestTakeCOEView2.getHeight();
        } else {
            f = 0.0f;
        }
        return new float[]{width, (f - e.top) - (e.height() / f2)};
    }

    public final float[] g() {
        return new float[]{e().width(), e().height()};
    }

    public final void h(boolean z) {
        AIBestTakeCOEView aIBestTakeCOEView = this.b;
        if (aIBestTakeCOEView != null) {
            if (z) {
                aIBestTakeCOEView.e("PicCenter", f()[0], f()[1]);
                aIBestTakeCOEView.e("PicSize", g()[0], g()[1]);
            }
            AIBestTakeCOEView.d(aIBestTakeCOEView, "start-focus", false, null, 4);
            this.g = "start-focus";
        }
    }

    public final void i() {
        ViewParent viewParent;
        FrameLayout frameLayout = this.f11046a;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        FrameLayout frameLayout2 = this.f11046a;
        ViewGroup viewGroup = null;
        if (frameLayout2 != null) {
            viewParent = frameLayout2.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.f11046a);
        }
    }
}
