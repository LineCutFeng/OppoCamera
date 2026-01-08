package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkProcessor.kt */
@SourceDebugExtension({"SMAP\nWatermarkProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor$removeWatermarkAsync$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,193:1\n29#2:194\n81#3:195\n*S KotlinDebug\n*F\n+ 1 WatermarkProcessor.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/WatermarkProcessor$removeWatermarkAsync$1\n*L\n149#1:194\n149#1:195\n*E\n"})
/* loaded from: classes10.dex */
public final class nyn extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $captureBitmap;
    final /* synthetic */ Function1<pqn, Unit> $removeFunc;
    final /* synthetic */ Bitmap $srcBitmap;
    final /* synthetic */ jsn $watermarkInfo;
    final /* synthetic */ myn this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.pqn, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nyn(myn myn, Function1<? super pqn, Unit> function1, Bitmap bitmap, jsn jsn, Bitmap bitmap2) {
        super(0);
        this.this$0 = myn;
        this.$removeFunc = function1;
        this.$srcBitmap = bitmap;
        this.$watermarkInfo = jsn;
        this.$captureBitmap = bitmap2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002c, code lost:
        if (r1 == null) goto L_0x0036;
     */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r11 = this;
            com.oplus.aiunit.vision.myn r0 = r11.this$0
            android.content.Context r0 = r0.f7383a
            android.content.Context r0 = r0.getApplicationContext()
            boolean r1 = r0 instanceof com.oplus.gallery.framework.app.GalleryApplication
            r2 = 0
            if (r1 == 0) goto L_0x0010
            com.oplus.gallery.framework.app.GalleryApplication r0 = (com.oplus.gallery.framework.app.GalleryApplication) r0
            goto L_0x0011
        L_0x0010:
            r0 = r2
        L_0x0011:
            if (r0 == 0) goto L_0x001a
            java.lang.Class<com.oplus.aiunit.vision.aqa> r1 = com.oplus.aiunit.vision.aqa.class
            java.lang.AutoCloseable r0 = r0.a(r1)
            goto L_0x001b
        L_0x001a:
            r0 = r2
        L_0x001b:
            com.oplus.aiunit.vision.aqa r0 = (com.oplus.aiunit.vision.aqa) r0
            if (r0 == 0) goto L_0x0036
            android.graphics.Bitmap r1 = r11.$srcBitmap
            com.oplus.aiunit.vision.jsn r3 = r11.$watermarkInfo
            android.graphics.Bitmap r4 = r11.$captureBitmap
            com.oplus.aiunit.vision.pqn r1 = r0.y(r1, r3, r4)     // Catch: all -> 0x002f
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r2)
            if (r1 != 0) goto L_0x0045
            goto L_0x0036
        L_0x002f:
            r11 = move-exception
            throw r11     // Catch: all -> 0x0031
        L_0x0031:
            r1 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r0, r11)
            throw r1
        L_0x0036:
            com.oplus.aiunit.vision.pqn r1 = new com.oplus.aiunit.vision.pqn
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 126(0x7e, float:1.77E-43)
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
        L_0x0045:
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.pqn, kotlin.Unit> r11 = r11.$removeFunc
            if (r11 == 0) goto L_0x004c
            r11.invoke(r1)
        L_0x004c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nyn.invoke():void");
    }
}
