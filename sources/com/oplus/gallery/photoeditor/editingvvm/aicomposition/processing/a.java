package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xzb;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.UniformValue;
import com.oplus.vfxsdk.common.e;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoeViewAnimationManager.kt */
@SuppressLint({"NewApi"})
@SourceDebugExtension({"SMAP\nCoeViewAnimationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoeViewAnimationManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/CoeViewAnimationManager\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,653:1\n68#2,4:654\n40#2:658\n56#2:659\n75#2:660\n68#2,4:673\n40#2:677\n56#2:678\n75#2:679\n215#3,2:661\n13309#4:663\n13309#4:664\n11115#4:665\n11450#4,3:666\n13310#4:671\n13310#4:672\n37#5,2:669\n*S KotlinDebug\n*F\n+ 1 CoeViewAnimationManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/CoeViewAnimationManager\n*L\n247#1:654,4\n247#1:658\n247#1:659\n247#1:660\n562#1:673,4\n562#1:677\n562#1:678\n562#1:679\n362#1:661,2\n377#1:663\n378#1:664\n380#1:665\n380#1:666,3\n378#1:671\n377#1:672\n380#1:669,2\n*E\n"})
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public COEView f14721a;
    public float e;
    public float f;
    public float g;
    public int l;
    public Function0<Unit> m;
    public Function0<Unit> n;
    public b r;
    public final String[] b = {"CutCenter", "Cutsize", "lineSize", "r", "crop02AnimProgress"};
    public int c = 1;
    public int d = 1;
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public RectF j = new RectF();
    public String k = "default";
    public final Matrix o = new Matrix();
    public final float[] p = new float[16];
    public final e q = new e(this);

    /* compiled from: CoeViewAnimationManager.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static abstract class AbstractC0912a implements b {
    }

    /* compiled from: CoeViewAnimationManager.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a(float f, float f2, RectF rectF);
    }

    /* compiled from: CoeViewAnimationManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "bindContainer. coeView is already in container, skip.";
        }
    }

    /* compiled from: CoeViewAnimationManager.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "bindContainer. coeView is NULL, skip.";
        }
    }

    /* compiled from: CoeViewAnimationManager.kt */
    /* loaded from: classes10.dex */
    public static final class e implements COERenderer.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f14722a;

        public e(a aVar) {
            this.f14722a = aVar;
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void a(String str, float... fArr) {
            float f;
            COERenderer renderer;
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(fArr, "values");
            kg8.b("CoeViewAnimationManager", 3, "[onAnimUpdate] " + str);
            a aVar = this.f14722a;
            Function0<Unit> function0 = aVar.m;
            if (function0 != null) {
                int i = aVar.l;
                if (i >= 3) {
                    function0.invoke();
                    aVar.m = null;
                } else {
                    aVar.l = i + 1;
                }
            }
            switch (str.hashCode()) {
                case 100571:
                    if (str.equals("end")) {
                        a.a(aVar, fArr);
                        return;
                    }
                    return;
                case 336650556:
                    if (!str.equals("loading")) {
                        return;
                    }
                    break;
                case 1038166623:
                    if (!str.equals("crop-02")) {
                        return;
                    }
                    break;
                case 1544803905:
                    if (!str.equals("default")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Float orNull = ArraysKt.getOrNull(fArr, 6);
            if (orNull != null) {
                f = orNull.floatValue();
            } else {
                f = 1.0f;
            }
            Matrix matrix = aVar.o;
            matrix.reset();
            TiltTransform tiltTransform = new TiltTransform((-aVar.e) * f, (-aVar.f) * f, (float) aVar.c, (float) aVar.d, true);
            matrix.rotate((-aVar.g) * f, 0.0f, 0.0f);
            matrix.preConcat(tiltTransform.getTransform());
            int i2 = aVar.c;
            int i3 = aVar.d;
            AABBBox aABBBox = new AABBBox(new RectF(((float) (-i2)) / 2.0f, ((float) (-i3)) / 2.0f, ((float) i2) / 2.0f, ((float) i3) / 2.0f));
            aABBBox.mapByMatrix(matrix);
            RectF outBound = aABBBox.getOutBound();
            Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
            RectF rectF = aVar.h;
            RectF g = xzb.g(outBound, rectF.width() / ((float) aVar.c));
            float width = xzb.b(g, rectF).width() / g.width();
            float centerX = g.centerX();
            float centerY = g.centerY();
            Matrix matrix2 = new Matrix();
            matrix2.scale(width, width, 1.0f);
            matrix2.translate(-centerX, -centerY);
            matrix.postConcat(matrix2);
            float[] fArr2 = aVar.p;
            matrix.getMatrix(fArr2);
            COEView cOEView = aVar.f14721a;
            if (!(cOEView == null || (renderer = cOEView.getRenderer(0)) == null)) {
                renderer.setParameter(1, "PicTransform", fArr2);
            }
            a.a(aVar, fArr);
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void onAnimEnd(String str) {
            COERenderer renderer;
            COERenderer renderer2;
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.b("CoeViewAnimationManager", 3, "[onAnimEnd] " + str);
            int hashCode = str.hashCode();
            a aVar = this.f14722a;
            switch (hashCode) {
                case 100571:
                    if (str.equals("end")) {
                        Function0<Unit> function0 = aVar.n;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        aVar.n = null;
                        aVar.h();
                        return;
                    }
                    return;
                case 1038166622:
                    if (str.equals("crop-01")) {
                        aVar.f("crop-02", aVar.j);
                        aVar.g("crop-02", aVar.h);
                        COEView cOEView = aVar.f14721a;
                        if (!(cOEView == null || (renderer = cOEView.getRenderer(0)) == null)) {
                            e.a.a(renderer, "crop-02", false, null, 6);
                        }
                        aVar.k = "crop-02";
                        return;
                    }
                    return;
                case 1038166623:
                    if (str.equals("crop-02")) {
                        RectF b = xzb.b(aVar.j, aVar.i);
                        aVar.f("end", b);
                        float width = b.width() / aVar.j.width();
                        float centerX = b.centerX() - (aVar.j.centerX() * width);
                        float centerY = b.centerY() - (aVar.j.centerY() * width);
                        RectF rectF = aVar.h;
                        aVar.g("end", new RectF((rectF.left * width) + centerX, (rectF.top * width) + centerY, (rectF.right * width) + centerX, (rectF.bottom * width) + centerY));
                        COEView cOEView2 = aVar.f14721a;
                        if (!(cOEView2 == null || (renderer2 = cOEView2.getRenderer(0)) == null)) {
                            e.a.a(renderer2, "end", false, null, 6);
                        }
                        aVar.k = "end";
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        @Override // com.oplus.vfxsdk.naive.parse.COERenderer.d
        public final void onAnimStart(String str) {
            COERenderer renderer;
            COERenderer renderer2;
            COERenderer renderer3;
            COERenderer renderer4;
            Intrinsics.checkNotNullParameter(str, "key");
            kg8.b("CoeViewAnimationManager", 3, "[onAnimStart] " + str);
            boolean areEqual = Intrinsics.areEqual(str, "crop-02");
            a aVar = this.f14722a;
            if (areEqual) {
                COEView cOEView = aVar.f14721a;
                if (!(cOEView == null || (renderer4 = cOEView.getRenderer(0)) == null)) {
                    renderer4.setParameter(1, "needTransformPic", 1);
                }
                COEView cOEView2 = aVar.f14721a;
                if (cOEView2 != null && (renderer3 = cOEView2.getRenderer(0)) != null) {
                    renderer3.setParameter(1, "needScaleByCenter", 0);
                }
            } else if (Intrinsics.areEqual(str, "end")) {
                COEView cOEView3 = aVar.f14721a;
                if (!(cOEView3 == null || (renderer2 = cOEView3.getRenderer(0)) == null)) {
                    renderer2.setParameter(1, "needTransformPic", 1);
                }
                COEView cOEView4 = aVar.f14721a;
                if (cOEView4 != null && (renderer = cOEView4.getRenderer(0)) != null) {
                    renderer.setParameter(1, "needScaleByCenter", 1);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a r7, float[] r8) {
        /*
            r7.getClass()
            r0 = 0
            java.lang.Float r1 = kotlin.collections.ArraysKt.getOrNull(r8, r0)
            if (r1 == 0) goto L_0x0048
            float r1 = r1.floatValue()
            r2 = 1
            java.lang.Float r2 = kotlin.collections.ArraysKt.getOrNull(r8, r2)
            if (r2 == 0) goto L_0x0048
            float r2 = r2.floatValue()
            r3 = 2
            java.lang.Float r4 = kotlin.collections.ArraysKt.getOrNull(r8, r3)
            if (r4 == 0) goto L_0x0048
            float r4 = r4.floatValue()
            r5 = 3
            java.lang.Float r5 = kotlin.collections.ArraysKt.getOrNull(r8, r5)
            if (r5 == 0) goto L_0x0048
            float r5 = r5.floatValue()
            com.oplus.vfxsdk.naive.parse.COEView r6 = r7.f14721a
            if (r6 == 0) goto L_0x0037
            int r0 = r6.getHeight()
        L_0x0037:
            float r0 = (float) r0
            float r0 = r0 - r2
            android.graphics.RectF r2 = new android.graphics.RectF
            float r3 = (float) r3
            float r4 = r4 / r3
            float r6 = r1 - r4
            float r5 = r5 / r3
            float r3 = r0 - r5
            float r1 = r1 + r4
            float r0 = r0 + r5
            r2.<init>(r6, r3, r1, r0)
            goto L_0x0049
        L_0x0048:
            r2 = 0
        L_0x0049:
            if (r2 == 0) goto L_0x0087
            r0 = 4
            java.lang.Float r0 = kotlin.collections.ArraysKt.getOrNull(r8, r0)
            r1 = 0
            if (r0 == 0) goto L_0x0058
            float r0 = r0.floatValue()
            goto L_0x0059
        L_0x0058:
            r0 = r1
        L_0x0059:
            com.oplus.vfxsdk.naive.parse.COEView r3 = r7.f14721a
            if (r3 == 0) goto L_0x0072
            android.content.Context r3 = r3.getContext()
            if (r3 == 0) goto L_0x0072
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L_0x0072
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            if (r3 == 0) goto L_0x0072
            float r3 = r3.density
            goto L_0x0074
        L_0x0072:
            r3 = 1065353216(0x3f800000, float:1.0)
        L_0x0074:
            float r0 = r0 * r3
            r3 = 5
            java.lang.Float r8 = kotlin.collections.ArraysKt.getOrNull(r8, r3)
            if (r8 == 0) goto L_0x0080
            float r1 = r8.floatValue()
        L_0x0080:
            com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a$b r7 = r7.r
            if (r7 == 0) goto L_0x0087
            r7.a(r1, r0, r2)
        L_0x0087:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a.a(com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.a, float[]):void");
    }

    public static final void b(a aVar) {
        COERenderer renderer;
        COEView cOEView = aVar.f14721a;
        if (cOEView != null) {
            cOEView.setFPS(30);
        }
        RectF rectF = aVar.h;
        aVar.f("default", rectF);
        aVar.g("default", rectF);
        COEView cOEView2 = aVar.f14721a;
        if (cOEView2 != null && (renderer = cOEView2.getRenderer(0)) != null) {
            e.a.a(renderer, "default", true, null, 4);
        }
    }

    public static final void c(a aVar) {
        COERenderer renderer;
        COEView cOEView = aVar.f14721a;
        if (cOEView != null) {
            cOEView.setFPS(30);
        }
        RectF rectF = aVar.h;
        aVar.f("loading", rectF);
        aVar.g("loading", rectF);
        COEView cOEView2 = aVar.f14721a;
        if (!(cOEView2 == null || (renderer = cOEView2.getRenderer(0)) == null)) {
            e.a.a(renderer, "loading", false, null, 6);
        }
        aVar.k = "loading";
    }

    public final void d(View view) {
        Unit unit;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
        COEView cOEView = this.f14721a;
        if (cOEView != null) {
            int i = R$id.coe_view_container;
            if (Intrinsics.areEqual(cOEView.getParent(), (ViewGroup) view.findViewById(i))) {
                kg8.c("CoeViewAnimationManager", 3, c.INSTANCE);
                return;
            }
            ViewParent parent = cOEView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(cOEView);
            }
            ((ViewGroup) view.findViewById(i)).addView(cOEView);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.s("CoeViewAnimationManager", 3, null, d.INSTANCE, 4);
        }
    }

    public final float[] e(RectF rectF) {
        int i;
        float f = (float) 2;
        float width = (rectF.width() / f) + rectF.left;
        COEView cOEView = this.f14721a;
        if (cOEView != null) {
            i = cOEView.getHeight();
        } else {
            i = 0;
        }
        return new float[]{width, (((float) i) - rectF.top) - (rectF.height() / f)};
    }

    public final void f(String str, RectF rectF) {
        float[] e2 = e(rectF);
        i(str, "CutCenter", e2[0], e2[1]);
        i(str, "Cutsize", rectF.width(), rectF.height());
    }

    public final void g(String str, RectF rectF) {
        float[] e2 = e(rectF);
        float width = rectF.width() / ((float) this.c);
        i(str, "PicCenter", e2[0], e2[1]);
        i(str, "scale", width);
    }

    public final void h() {
        COERenderer renderer;
        COEView cOEView = this.f14721a;
        if (cOEView != null) {
            cOEView.setVisibility(8);
        }
        COEView cOEView2 = this.f14721a;
        if (!(cOEView2 == null || (renderer = cOEView2.getRenderer(0)) == null)) {
            renderer.setAnimListener(null);
        }
        COEView cOEView3 = this.f14721a;
        if (cOEView3 != null) {
            cOEView3.releaseEngine();
        }
        COEView cOEView4 = this.f14721a;
        if (cOEView4 != null) {
            cOEView4.onDestroy();
        }
    }

    public final void i(String str, String str2, float... fArr) {
        COERenderer renderer;
        PassParams[] triger;
        COEView cOEView = this.f14721a;
        if (!(cOEView == null || (renderer = cOEView.getRenderer(0)) == null || (triger = renderer.getTriger(str)) == null)) {
            for (PassParams passParams : triger) {
                UniformValue[] uniformPrams = passParams.getUniformPrams();
                for (UniformValue uniformValue : uniformPrams) {
                    if (Intrinsics.areEqual(uniformValue.getName(), str2)) {
                        ArrayList arrayList = new ArrayList(fArr.length);
                        for (float f : fArr) {
                            arrayList.add(Float.valueOf(f));
                        }
                        uniformValue.setValues(arrayList.toArray(new Object[0]));
                        return;
                    }
                }
            }
        }
    }

    public final void j(Bitmap bitmap, String str) {
        Texture texture;
        COERenderer renderer;
        Bitmap copy = bitmap.copy(a42.f(bitmap), true);
        TexCreateInfo texCreateInfo = new TexCreateInfo();
        texCreateInfo.setFlipY(true);
        texCreateInfo.setBitmap(copy);
        texCreateInfo.setWrapMode(TexCreateInfo.WrapMode.BORDER);
        COEView cOEView = this.f14721a;
        COERenderer cOERenderer = null;
        if (cOEView != null) {
            texture = cOEView.createTexture(texCreateInfo);
        } else {
            texture = null;
        }
        if (copy != null) {
            copy.recycle();
        }
        COEView cOEView2 = this.f14721a;
        if (cOEView2 != null) {
            cOERenderer = cOEView2.getRenderer(0);
        }
        if (cOERenderer != null) {
            cOERenderer.setEnable(true);
        }
        COEView cOEView3 = this.f14721a;
        if (cOEView3 != null && (renderer = cOEView3.getRenderer(0)) != null) {
            renderer.setParameter(1, str, texture);
        }
    }
}
