package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;
import com.oplus.vfxsdk.naive.coe.engine.Texture;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.oplus.vfxsdk.naive.parse.COEView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: COEViewWrapper.kt */
/* loaded from: classes10.dex */
public final class fj2 {

    /* renamed from: a  reason: collision with root package name */
    public final COEView f4161a;

    /* compiled from: COEViewWrapper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createCOETexture bitmap " + this.$bitmap;
        }
    }

    public fj2(Context context, ColorSpace colorSpace) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (Intrinsics.areEqual(colorSpace, yk4.c())) {
            i = 2;
        } else {
            i = 0;
        }
        this.f4161a = new COEView(applicationContext, i);
    }

    public final Texture a(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("COEViewWrapper", 3, new a(bitmap));
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            return null;
        }
        Bitmap copy = bitmap.copy(config, true);
        TexCreateInfo texCreateInfo = new TexCreateInfo();
        if (z) {
            texCreateInfo.setPixelFormat(TexCreateInfo.PixelFormat.RGBA16SFloat);
        }
        texCreateInfo.setFlipY(true);
        texCreateInfo.setBitmap(copy);
        texCreateInfo.setWrapMode(TexCreateInfo.WrapMode.BORDER);
        Texture createTexture = this.f4161a.createTexture(texCreateInfo);
        if (copy != null) {
            copy.recycle();
        }
        return createTexture;
    }

    public final void b(String str, float[] fArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(fArr, "values");
        COERenderer renderer = this.f4161a.getRenderer();
        if (renderer != null) {
            renderer.setParameter(1, str, Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
        }
    }

    public final void c(String str, float[] fArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(fArr, "values");
        COERenderer renderer = this.f4161a.getRenderer();
        if (renderer != null) {
            renderer.setParameter(1, str, Float.valueOf(fArr[0]), Float.valueOf(fArr[1]), Float.valueOf(fArr[2]));
        }
    }

    public final void d(String str, Texture texture) {
        Intrinsics.checkNotNullParameter(str, "paramsName");
        COERenderer renderer = this.f4161a.getRenderer();
        if (renderer != null) {
            renderer.setEnable(true);
            renderer.setParameter(1, str, texture);
        }
    }
}
