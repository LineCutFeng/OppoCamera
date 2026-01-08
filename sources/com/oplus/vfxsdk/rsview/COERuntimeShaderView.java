package com.oplus.vfxsdk.rsview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.RequiresApi;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.a8j;
import com.oplus.aiunit.vision.bj2;
import com.oplus.aiunit.vision.e8j;
import com.oplus.aiunit.vision.g58;
import com.oplus.aiunit.vision.rcd;
import com.oplus.aiunit.vision.v93;
import com.oplus.aiunit.vision.v9n;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.e;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COERuntimeShaderView.kt */
@RequiresApi(33)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cB\u001d\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001b\u0010\u001fB%\b\u0016\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b\u001b\u0010!J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0017\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0016@\u0016X.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/oplus/vfxsdk/rsview/COERuntimeShaderView;", "Landroid/view/View;", "Lcom/oplus/vfxsdk/common/e;", "Lcom/oplus/aiunit/vision/bj2;", "listener", "", "setRuntimeShaderListener", "Landroid/graphics/RuntimeShader;", "getShader", "", "getShaders", "Landroid/graphics/Paint;", "getPaint", "", NvsStreamingContext.COMPILE_FPS, "setFPS", "(Ljava/lang/Integer;)V", "Lcom/oplus/vfxsdk/common/a;", "b", "Lcom/oplus/vfxsdk/common/a;", "getAnimator", "()Lcom/oplus/vfxsdk/common/a;", "setAnimator", "(Lcom/oplus/vfxsdk/common/a;)V", "animator", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "rsview.1.2.2_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCOERuntimeShaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COERuntimeShaderView.kt\ncom/oplus/vfxsdk/rsview/COERuntimeShaderView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,250:1\n1855#2,2:251\n1855#2,2:253\n1855#2,2:257\n215#3,2:255\n*S KotlinDebug\n*F\n+ 1 COERuntimeShaderView.kt\ncom/oplus/vfxsdk/rsview/COERuntimeShaderView\n*L\n83#1:251,2\n175#1:253,2\n208#1:257,2\n194#1:255,2\n*E\n"})
/* loaded from: classes4.dex */
public class COERuntimeShaderView extends View implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f16234a;
    public com.oplus.vfxsdk.common.a b;
    public boolean c;
    public boolean e;
    public boolean g;
    public boolean h;
    public final v9n d = new v9n();
    public final g58 f = new g58();
    public final a i = new a(this);

    /* compiled from: COERuntimeShaderView.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ COERuntimeShaderView f16235a;

        public a(COERuntimeShaderView cOERuntimeShaderView) {
            this.f16235a = cOERuntimeShaderView;
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x014c  */
        @Override // android.view.Choreographer.FrameCallback
        @androidx.annotation.RequiresApi(33)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void doFrame(long r11) {
            /*
            // Method dump skipped, instructions count: 390
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.vfxsdk.rsview.COERuntimeShaderView.a.doFrame(long):void");
        }
    }

    public COERuntimeShaderView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f16234a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }

    public final void a(InputStream inputStream, boolean z, boolean z2, e8j e8j) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(e8j, "options");
        byte[] readBytes = ByteStreamsKt.readBytes(inputStream);
        Intrinsics.checkNotNullParameter(readBytes, "bytes");
        Intrinsics.checkNotNullParameter(e8j, "options");
        setAnimator(new rcd(new COEParse().parse(readBytes, z), e8j));
        for (RuntimeShader runtimeShader : getShaders()) {
            runtimeShader.setFloatUniform("u_resolution", (float) getWidth(), (float) getHeight());
        }
        Paint paint = this.f16234a;
        paint.setShader(getShader());
        if (e8j.d) {
            com.oplus.vfxsdk.common.a animator = getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.RuntimeShaderAnimator");
            paint.setXfermode(new PorterDuffXfermode(a8j.i((a8j) animator)));
        }
        if (z2) {
            d();
        }
        this.g = true;
    }

    @RequiresApi(33)
    public final void b(String str, boolean z, boolean z2, e8j e8j) {
        Intrinsics.checkNotNullParameter(str, "assetsFile");
        Intrinsics.checkNotNullParameter(e8j, "options");
        InputStream open = getContext().getAssets().open(str);
        try {
            Intrinsics.checkNotNull(open);
            a(open, z, z2, e8j);
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.aiunit.vision.rcd */
    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(33)
    public final <T> void c(String str, T... tArr) {
        Intrinsics.checkNotNullParameter(tArr, "value");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        ((rcd) animator).j(str, Arrays.copyOf(tArr, tArr.length));
    }

    public final void d() {
        if (!this.c) {
            this.c = true;
            Choreographer.getInstance().postFrameCallback(this.i);
        }
    }

    public final void e() {
        boolean z;
        v93 v93;
        String str;
        Collection<v93> values;
        Object obj;
        boolean z2;
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        if (((rcd) animator).n.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            com.oplus.vfxsdk.common.a animator2 = getAnimator();
            Intrinsics.checkNotNull(animator2, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
            rcd rcd = (rcd) animator2;
            int width = getWidth();
            int height = getHeight();
            rcd.getClass();
            ArrayList arrayList = new ArrayList();
            HashMap<Integer, HashMap<String, v93>> hashMap = rcd.d;
            HashMap<Integer, RuntimeShader> hashMap2 = rcd.n;
            RenderEffect renderEffect = null;
            if (hashMap2.size() > 1 && hashMap2.size() == hashMap.size()) {
                for (Map.Entry<Integer, RuntimeShader> entry : hashMap2.entrySet()) {
                    int intValue = entry.getKey().intValue();
                    RuntimeShader value = entry.getValue();
                    if (intValue > 0) {
                        HashMap<String, v93> hashMap3 = hashMap.get(Integer.valueOf(intValue));
                        if (hashMap3 == null || (values = hashMap3.values()) == null) {
                            v93 = null;
                        } else {
                            Intrinsics.checkNotNull(values);
                            Iterator<T> it = values.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (UniformType.UseFBO == ((v93) obj).b) {
                                    z2 = true;
                                    continue;
                                } else {
                                    z2 = false;
                                    continue;
                                }
                                if (z2) {
                                    break;
                                }
                            }
                            v93 = (v93) obj;
                        }
                        if (!(v93 == null || (str = v93.f11148a) == null)) {
                            value.setFloatUniform(str.concat(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE), (float) width, (float) height);
                            RenderEffect createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(value, v93.f11148a);
                            Intrinsics.checkNotNullExpressionValue(createRuntimeShaderEffect, "createRuntimeShaderEffect(...)");
                            arrayList.add(createRuntimeShaderEffect);
                        }
                    }
                }
            }
            if (arrayList.size() > 0) {
                renderEffect = (RenderEffect) arrayList.get(0);
                for (int i = 1; i < arrayList.size(); i++) {
                    renderEffect = RenderEffect.createChainEffect((RenderEffect) arrayList.get(i), renderEffect);
                    Intrinsics.checkNotNullExpressionValue(renderEffect, "createChainEffect(...)");
                    Log.d(rcd.k, "createChainEffect");
                }
            }
            setRenderEffect(renderEffect);
        }
    }

    @Override // com.oplus.vfxsdk.common.e
    public HashMap<String, PassParams[]> getAllTrigers() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.getAllTrigers();
        }
        return null;
    }

    @Override // com.oplus.vfxsdk.common.e
    public com.oplus.vfxsdk.common.a getAnimator() {
        com.oplus.vfxsdk.common.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    public HashMap<String, Animator> getAnimators() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.c;
        }
        return null;
    }

    public final Paint getPaint() {
        return this.f16234a;
    }

    @RequiresApi(33)
    public final RuntimeShader getShader() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        return ((rcd) animator).n.get(0);
    }

    @RequiresApi(33)
    public final List<RuntimeShader> getShaders() {
        com.oplus.vfxsdk.common.a animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        Collection<RuntimeShader> values = ((rcd) animator).n.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        return CollectionsKt.toList(values);
    }

    @Override // com.oplus.vfxsdk.common.e
    public final PassParams[] getTriger(String str) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            return animator.getTriger(str);
        }
        return null;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.i("VFX:COE_LOGGER", "COERuntimeShader=>onDetachedFromWindow");
        if (this.c) {
            this.c = false;
        }
        Choreographer.getInstance().removeFrameCallback(this.i);
        if (this.g) {
            HashMap<String, Animator> animators = getAnimators();
            if (animators != null) {
                for (Map.Entry<String, Animator> entry : animators.entrySet()) {
                    entry.getValue().stop();
                }
            }
            HashMap<String, Animator> animators2 = getAnimators();
            if (animators2 != null) {
                animators2.clear();
            }
        }
        this.f16234a.setShader(null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.g) {
            canvas.drawPaint(this.f16234a);
        }
    }

    @Override // android.view.View
    @RequiresApi(33)
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.g) {
            for (RuntimeShader runtimeShader : getShaders()) {
                runtimeShader.setFloatUniform("u_resolution", (float) getWidth(), (float) getHeight());
            }
            e();
        }
    }

    @Override // com.oplus.vfxsdk.common.e
    public final void onTriger(String str, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "stateKey");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            animator.onTriger(str, z, function0);
        }
    }

    public void setAnimator(com.oplus.vfxsdk.common.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.b = aVar;
    }

    public void setAnimatorEndCb(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(function0, "cb");
            animator.i = function0;
        }
    }

    public void setAnimatorStartCb(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        com.oplus.vfxsdk.common.a animator = getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(function0, "cb");
            animator.h = function0;
        }
    }

    public final void setFPS(Integer num) {
        g58 g58 = this.f;
        if (num != null) {
            g58.getClass();
            if (num.intValue() > 0) {
                Long valueOf = Long.valueOf(960000000 / ((long) num.intValue()));
                g58.f4425a = valueOf;
                Log.d("FpsControl", "fps:" + num + ", invalidateGap:" + valueOf);
                return;
            }
        }
        g58.f4425a = null;
        Log.d("FpsControl", "invalidateGap null");
    }

    public final void setRuntimeShaderListener(bj2 bj2) {
        Intrinsics.checkNotNullParameter(bj2, "listener");
    }

    public COERuntimeShaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f16234a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }

    public COERuntimeShaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.f16234a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
    }
}
