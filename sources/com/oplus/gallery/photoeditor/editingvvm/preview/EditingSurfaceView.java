package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.content.Context;
import android.graphics.Color;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.SurfaceView;
import androidx.graphics.opengl.GLFrameBufferRenderer;
import androidx.graphics.opengl.GLRenderer;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.krg;
import com.oplus.aiunit.vision.seb;
import com.oplus.aiunit.vision.t3o;
import com.oplus.gallery.photoeditor.renderer.RendererAdapter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditingSurfaceView.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J/\u0010\f\u001a\u00020\u00052%\u0010\u000b\u001a!\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\nH\u0016J/\u0010\r\u001a\u00020\u00052%\u0010\u000b\u001a!\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\nH\u0016R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/EditingSurfaceView;", "Landroid/view/SurfaceView;", "", "", "color", "", "setGLClearColor", "Lkotlin/Function1;", "", "Lcom/oplus/aiunit/vision/seb;", "Lkotlin/ExtensionFunctionType;", "func", "setDatasAndRender", "setData", "Landroid/view/Choreographer;", "e", "Landroid/view/Choreographer;", "getChoreographer", "()Landroid/view/Choreographer;", "choreographer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditingSurfaceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingSurfaceView.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/EditingSurfaceView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,316:1\n260#2:317\n*S KotlinDebug\n*F\n+ 1 EditingSurfaceView.kt\ncom/oplus/gallery/photoeditor/editingvvm/preview/EditingSurfaceView\n*L\n48#1:317\n*E\n"})
/* loaded from: classes10.dex */
public final class EditingSurfaceView extends SurfaceView {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final krg f14973a;
    public GLRenderer b;
    public GLFrameBufferRenderer c;
    public RendererAdapter d;
    public final Choreographer e;

    /* compiled from: EditingSurfaceView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<GLRenderer, Unit> {
        final /* synthetic */ EditingSurfaceView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditingSurfaceView editingSurfaceView) {
            super(1);
            this.this$0 = editingSurfaceView;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GLRenderer gLRenderer) {
            invoke(gLRenderer);
            return Unit.INSTANCE;
        }

        public final void invoke(GLRenderer gLRenderer) {
            Intrinsics.checkNotNullParameter(gLRenderer, "it");
            kg8.b("EditingSurfaceView", 3, "[onDetachedFromWindow] render:" + this.this$0.b + " stop complete");
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditingSurfaceView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "task");
        GLRenderer gLRenderer = this.b;
        if (gLRenderer != null) {
            gLRenderer.execute(new t3o(runnable, 5));
        }
    }

    public final void b() {
        Choreographer choreographer = this.e;
        krg krg = this.f14973a;
        choreographer.removeFrameCallback(krg);
        choreographer.postFrameCallback(krg);
    }

    public final <T> void c(seb seb, T t) {
        Intrinsics.checkNotNullParameter(seb, "keyName");
        Intrinsics.checkNotNullParameter(seb, "keyName");
        RendererAdapter rendererAdapter = this.d;
        if (rendererAdapter != null) {
            rendererAdapter.c(seb, t);
        }
        b();
    }

    public final Choreographer getChoreographer() {
        return this.e;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kg8.w("EditingSurfaceView", 3, "[onAttachedToWindow]");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        Unit unit;
        Unit unit2;
        GLRenderer gLRenderer;
        super.onDetachedFromWindow();
        kg8.b("EditingSurfaceView", 3, "[onDetachedFromWindow] glRenderer:" + this.b + ", rendererAdapter:" + this.d);
        GLFrameBufferRenderer gLFrameBufferRenderer = this.c;
        if (gLFrameBufferRenderer != null) {
            GLFrameBufferRenderer.release$default(gLFrameBufferRenderer, true, null, 2, null);
        }
        RendererAdapter rendererAdapter = this.d;
        if (rendererAdapter != null) {
            getHolder().removeCallback(rendererAdapter);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("EditingSurfaceView", "[onDetachedFromWindow] rendererAdapter is null!", null);
        }
        GLRenderer gLRenderer2 = this.b;
        if (gLRenderer2 != null) {
            gLRenderer2.stop(false, new a(this));
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            StringBuilder sb = new StringBuilder("[onDetachedFromWindow] glRenderer is null! rendererAdapter.glRenderer:");
            RendererAdapter rendererAdapter2 = this.d;
            if (rendererAdapter2 != null) {
                gLRenderer = rendererAdapter2.b;
            } else {
                gLRenderer = null;
            }
            sb.append(gLRenderer);
            kg8.o("EditingSurfaceView", sb.toString(), null);
        }
        this.c = null;
        this.d = null;
        this.b = null;
    }

    public void setData(Function1<? super Map<seb, Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "func");
        RendererAdapter rendererAdapter = this.d;
        if (rendererAdapter != null) {
            ArrayMap arrayMap = new ArrayMap();
            function1.invoke(arrayMap);
            Intrinsics.checkNotNullParameter(arrayMap, "values");
            synchronized (rendererAdapter.d) {
                for (Map.Entry entry : arrayMap.entrySet()) {
                    rendererAdapter.c((seb) entry.getKey(), entry.getValue());
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public void setDatasAndRender(Function1<? super Map<seb, Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "func");
        setData(function1);
        b();
    }

    public final void setGLClearColor(int i) {
        RendererAdapter rendererAdapter = this.d;
        if (rendererAdapter != null) {
            Color valueOf = Color.valueOf(i);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            Intrinsics.checkNotNullParameter(valueOf, "<set-?>");
            rendererAdapter.h = valueOf;
        }
        b();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EditingSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14973a = new krg(this, 1);
        Choreographer instance = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        this.e = instance;
    }
}
