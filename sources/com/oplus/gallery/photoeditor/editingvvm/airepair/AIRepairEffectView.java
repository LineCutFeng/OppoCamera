package com.oplus.gallery.photoeditor.editingvvm.airepair;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEffectView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIRepairEffectView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002R>\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairEffectView;", "Lcom/oplus/gallery/photoeditor/editingvvm/eliminate/view/AIEffectView;", "Landroid/graphics/Bitmap;", "bitmap", "", "setImageBitmap", "mask", "setReflectionMask", "Lkotlin/Function0;", "Landroid/graphics/RectF;", "value", "e", "Lkotlin/jvm/functions/Function0;", "getContentDrawingOutBoundGetter", "()Lkotlin/jvm/functions/Function0;", "setContentDrawingOutBoundGetter", "(Lkotlin/jvm/functions/Function0;)V", "contentDrawingOutBoundGetter", "f", "getOnEffectEnd", "setOnEffectEnd", "onEffectEnd", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIRepairEffectView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRepairEffectView.kt\ncom/oplus/gallery/photoeditor/editingvvm/airepair/AIRepairEffectView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes10.dex */
public final class AIRepairEffectView extends AIEffectView {
    public static final /* synthetic */ int g = 0;
    public Function0<? extends RectF> e;
    public Function0<Unit> f;

    /* compiled from: AIRepairEffectView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RectF rectF) {
            super(0);
            this.$it = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateImageRect rect:" + this.$it;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIRepairEffectView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K() {
        /*
            r6 = this;
            kotlin.jvm.functions.Function0<? extends android.graphics.RectF> r0 = r6.e
            java.lang.String r1 = "AIRepairEffectView"
            r2 = 0
            if (r0 == 0) goto L_0x0067
            java.lang.Object r0 = r0.invoke()
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            if (r0 == 0) goto L_0x0067
            float r3 = r0.left
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0035
            float r3 = r0.top
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0035
            float r3 = r0.width()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0035
            float r3 = r0.height()
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L_0x0035
            r3 = 1
            goto L_0x0036
        L_0x0035:
            r3 = 0
        L_0x0036:
            if (r3 == 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r0 = r2
        L_0x003a:
            if (r0 == 0) goto L_0x0067
            com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairEffectView$a r3 = new com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairEffectView$a
            r3.<init>(r0)
            r4 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r3, r4)
            float r3 = r0.left
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r4 = r0.top
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            float r5 = r0.width()
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            float r0 = r0.height()
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            r6.l(r3, r4, r5, r0)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L_0x0068
        L_0x0067:
            r6 = r2
        L_0x0068:
            if (r6 != 0) goto L_0x0070
            java.lang.String r6 = "updateImageRect invalid displayRectGetter"
            com.oplus.aiunit.vision.kg8.K(r1, r6, r2)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairEffectView.K():void");
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function0<? extends android.graphics.RectF>, kotlin.jvm.functions.Function0<android.graphics.RectF> */
    public final Function0<RectF> getContentDrawingOutBoundGetter() {
        return this.e;
    }

    public final Function0<Unit> getOnEffectEnd() {
        return this.f;
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        super.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
        K();
    }

    @Override // com.oplus.vfxsdk.magicediteffect.VFXTextureView
    public final void p(int i, int i2) {
        kg8.e("AIRepairEffectView", cfi.a("[setOriginImageSize] width:", i, ", height:", i2), null);
        super.p(i, i2);
    }

    public final void setContentDrawingOutBoundGetter(Function0<? extends RectF> function0) {
        this.e = function0;
        kg8.e("AIRepairEffectView", "[displayRectGetter] setter, value is:" + function0, null);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            kg8.l("AIRepairEffectView", 3, "[setImageBitmap] can't set because bitmap is recycled", null);
        } else {
            setUnRepairedImage(bitmap);
        }
    }

    public final void setOnEffectEnd(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setReflectionMask(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "mask");
        if (bitmap.isRecycled()) {
            kg8.l("AIRepairEffectView", 3, "[setReflectionMask] can't set because bitmap is recycled", null);
            return;
        }
        kg8.e("AIRepairEffectView", "[setReflectionMask]", null);
        setReflectiveMask(bitmap);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIRepairEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
