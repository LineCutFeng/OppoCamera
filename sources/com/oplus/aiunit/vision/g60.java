package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiLightingCOEManager.kt */
@SourceDebugExtension({"SMAP\nAiLightingCOEManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingCOEManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingCOEManager\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,178:1\n68#2,4:179\n40#2:183\n56#2:184\n75#2:185\n*S KotlinDebug\n*F\n+ 1 AiLightingCOEManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingCOEManager\n*L\n87#1:179,4\n87#1:183\n87#1:184\n87#1:185\n*E\n"})
/* loaded from: classes10.dex */
public final class g60 {

    /* renamed from: a  reason: collision with root package name */
    public final fj2 f4433a;
    public final Function0<RectF> b;
    public final FrameLayout c;
    public final xi2 d = new xi2(0);
    public final aj2 e = new aj2(0);
    public final mi2 f;

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 AiLightingCOEManager.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailighting/ui/AiLightingCOEManager\n*L\n1#1,432:1\n72#2:433\n73#2:440\n89#3,6:434\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g60 f4434a;
        public final /* synthetic */ gl b;

        public a(g60 g60, gl glVar) {
            this.f4434a = g60;
            this.b = glVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            g60 g60 = this.f4434a;
            g60.b(g60, view);
            gl glVar = this.b;
            glVar.a(g60.d);
            g60.a(g60);
            fj2 fj2 = g60.f4433a;
            aj2 aj2 = g60.e;
            glVar.f(fj2, aj2);
            glVar.d(fj2, aj2);
        }
    }

    public g60(fj2 fj2, i70 i70) {
        Intrinsics.checkNotNullParameter(fj2, "coeViewWrapper");
        Intrinsics.checkNotNullParameter(i70, "previewRectF");
        this.f4433a = fj2;
        this.b = i70;
        COEView cOEView = fj2.f4161a;
        FrameLayout frameLayout = new FrameLayout(cOEView.getContext());
        frameLayout.addView(cOEView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setClickable(true);
        this.c = frameLayout;
        mi2 mi2 = new mi2();
        this.f = mi2;
        Intrinsics.checkNotNullParameter("photo_lighten_src_over.coz", "assetsFileName");
        Intrinsics.checkNotNullParameter(mi2, "animListener");
        cOEView.setAutoGC(false);
        cOEView.load("photo_lighten_src_over.coz", false);
        cOEView.setFPS(30);
        COERenderer renderer = cOEView.getRenderer();
        if (renderer != null) {
            renderer.setEnable(false);
            renderer.setAnimListener(mi2);
        }
    }

    public static final void a(g60 g60) {
        xi2 xi2 = g60.d;
        float[] fArr = xi2.b;
        float f = fArr[0];
        float f2 = fArr[1];
        RectF rectF = xi2.c;
        float f3 = f / f2;
        int i = (f3 > (rectF.width() / rectF.height()) ? 1 : (f3 == (rectF.width() / rectF.height()) ? 0 : -1));
        aj2 aj2 = g60.e;
        if (i > 0) {
            aj2.b[0] = rectF.width();
            aj2.b[1] = rectF.width() / f3;
        } else {
            aj2.b[1] = rectF.height();
            aj2.b[0] = rectF.height() * f3;
        }
        float[] fArr2 = aj2.f1950a;
        RectF rectF2 = xi2.f12129a;
        fArr2[0] = ((rectF.width() / 2.0f) + rectF.left) / rectF2.width();
        aj2.f1950a[1] = ((float) 1) - (((rectF.height() / 2.0f) + rectF.top) / rectF2.height());
    }

    public static final void b(g60 g60, View view) {
        xi2 xi2 = g60.d;
        xi2.f12129a.set((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom());
        xi2.c.set(g60.b.invoke());
    }

    public final void c(gl glVar) {
        Intrinsics.checkNotNullParameter(glVar, "animation");
        String str = glVar.f4621a;
        mi2 mi2 = this.f;
        mi2.getClass();
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(glVar, "absCOEAnimation");
        mi2.f7192a.put(str, glVar);
        fj2 fj2 = this.f4433a;
        COEView cOEView = fj2.f4161a;
        if (!ViewCompat.isLaidOut(cOEView) || cOEView.isLayoutRequested()) {
            cOEView.addOnLayoutChangeListener(new a(this, glVar));
            return;
        }
        b(this, cOEView);
        glVar.a(this.d);
        a(this);
        aj2 aj2 = this.e;
        glVar.f(fj2, aj2);
        glVar.d(fj2, aj2);
    }
}
