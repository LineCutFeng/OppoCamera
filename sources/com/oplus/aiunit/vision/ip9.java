package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.fq9;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.pictureeditorpage.app.preview.section.CropPosition;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageClipAndRotateProxy.kt */
/* loaded from: classes10.dex */
public final class ip9 implements tra {

    /* renamed from: a  reason: collision with root package name */
    public final vn6 f5588a;
    public final fq9 b;
    public final tra c;
    public final Lazy d = LazyKt.lazy(new jp9(this));
    public final boolean e;

    /* compiled from: HdrImageClipAndRotateProxy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<yyl, Bitmap, Unit> {
        final /* synthetic */ RectF $imageClipRect;
        final /* synthetic */ Matrix $imageMatrix;
        final /* synthetic */ Pose $imagePose;
        final /* synthetic */ Function2<yyl, Bitmap, Unit> $onDone;
        final /* synthetic */ ip9 this$0;

        /* compiled from: HdrImageClipAndRotateProxy.kt */
        /* renamed from: com.oplus.aiunit.vision.ip9$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0257a extends Lambda implements Function2<yyl, Bitmap, Unit> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ Function2<yyl, Bitmap, Unit> $onDone;
            final /* synthetic */ yyl $texture;
            final /* synthetic */ ip9 this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.yyl, ? super android.graphics.Bitmap, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0257a(ip9 ip9, Bitmap bitmap, Function2<? super yyl, ? super Bitmap, Unit> function2, yyl yyl) {
                super(2);
                this.this$0 = ip9;
                this.$bitmap = bitmap;
                this.$onDone = function2;
                this.$texture = yyl;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(yyl yyl, Bitmap bitmap) {
                invoke(yyl, bitmap);
                return Unit.INSTANCE;
            }

            public final void invoke(yyl yyl, Bitmap bitmap) {
                IHdrMetadataPack iHdrMetadataPack;
                if (yyl != null) {
                    yyl.i();
                }
                up9 up9 = null;
                if (bitmap == null) {
                    Function2<yyl, Bitmap, Unit> function2 = this.$onDone;
                    yyl yyl2 = this.$texture;
                    Bitmap bitmap2 = this.$bitmap;
                    kg8.o("HdrImageClipAndRotateProxy", "[clipAndRotate] error, grayBitmap is null", null);
                    function2.invoke(yyl2, bitmap2);
                    return;
                }
                fq9 fq9 = this.this$0.b;
                Bitmap bitmap3 = this.$bitmap;
                fq9.getClass();
                Intrinsics.checkNotNullParameter(bitmap3, "imageBitmap");
                Intrinsics.checkNotNullParameter(bitmap, "grayBitmap");
                gr9 s = fq9.s();
                if (s != null) {
                    kg8.b("HdrImageEditScene", 3, "[updateHdrImageDrawable] isFrameTypeWatermark: " + fq9.t() + ", " + s);
                    if (fq9.t()) {
                        float width = ((float) bitmap3.getWidth()) / ((float) bitmap3.getHeight());
                        CropPosition cropPosition = s.h;
                        int width2 = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        Rect rect = new Rect(0, 0, width2, height);
                        if (width2 > 0 && height > 0) {
                            int i = fq9.a.f4241a[cropPosition.ordinal()];
                            if (i == 1) {
                                rect.top = 0;
                                rect.bottom = (int) (((float) width2) / width);
                            } else if (i == 2) {
                                int i2 = (int) (((float) height) * width);
                                rect.left = i2 - width2;
                                rect.right = i2;
                            } else if (i == 3) {
                                rect.left = 0;
                                rect.right = (int) (((float) height) * width);
                            } else if (i == 4) {
                                int i3 = (int) (((float) width2) / width);
                                rect.top = i3 - height;
                                rect.bottom = i3;
                            }
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(rect.right, rect.bottom, Bitmap.Config.ALPHA_8);
                        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                        new Canvas(createBitmap).drawBitmap(bitmap, (float) rect.left, (float) rect.top, (Paint) null);
                        up9 up92 = s.f4714a;
                        if (up92 != null) {
                            s.f4714a = new up9(createBitmap, up92.b);
                            up9 up93 = s.b;
                            if (up93 != null) {
                                up9 = new up9(bitmap, up93.b);
                            }
                            s.b = up9;
                            int i4 = rect.left;
                            s.g.set(i4, rect.top, bitmap.getWidth() + i4, bitmap.getHeight() + rect.top);
                            fq9.u(s);
                        }
                    } else {
                        up9 up94 = s.f4714a;
                        if (!(up94 == null || (iHdrMetadataPack = up94.b) == null)) {
                            up9 = new up9(bitmap, iHdrMetadataPack);
                        }
                        s.f4714a = up9;
                        fq9.u(s);
                    }
                }
                this.$onDone.invoke(this.$texture, this.$bitmap);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.yyl, ? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function2<? super yyl, ? super Bitmap, Unit> function2, ip9 ip9, Matrix matrix, RectF rectF, Pose pose) {
            super(2);
            this.$onDone = function2;
            this.this$0 = ip9;
            this.$imageMatrix = matrix;
            this.$imageClipRect = rectF;
            this.$imagePose = pose;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(yyl yyl, Bitmap bitmap) {
            invoke(yyl, bitmap);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0050  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.yyl r9, android.graphics.Bitmap r10) {
            /*
                r8 = this;
                r0 = 0
                if (r10 == 0) goto L_0x0067
                com.oplus.aiunit.vision.ip9 r1 = r8.this$0
                com.oplus.gallery.foundation.opengl.transform.Matrix r4 = r8.$imageMatrix
                android.graphics.RectF r5 = r8.$imageClipRect
                com.oplus.gallery.foundation.opengl.transform.Pose r6 = r8.$imagePose
                kotlin.jvm.functions.Function2<com.oplus.aiunit.vision.yyl, android.graphics.Bitmap, kotlin.Unit> r8 = r8.$onDone
                boolean r2 = r1.e
                com.oplus.aiunit.vision.vn6 r3 = r1.f5588a
                if (r2 == 0) goto L_0x002c
                com.oplus.aiunit.vision.vn6$g r2 = r3.b
                com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType r3 = com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType.HDR_IMAGE
                com.oplus.aiunit.vision.h16 r2 = r2.c(r3)
                boolean r3 = r2 instanceof com.oplus.aiunit.vision.gr9
                if (r3 == 0) goto L_0x0022
                com.oplus.aiunit.vision.gr9 r2 = (com.oplus.aiunit.vision.gr9) r2
                goto L_0x0023
            L_0x0022:
                r2 = r0
            L_0x0023:
                if (r2 == 0) goto L_0x0045
                com.oplus.aiunit.vision.up9 r2 = r2.b
                if (r2 == 0) goto L_0x0045
                android.graphics.Bitmap r2 = r2.f10921a
                goto L_0x0046
            L_0x002c:
                com.oplus.aiunit.vision.vn6$g r2 = r3.b
                com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType r3 = com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType.HDR_IMAGE
                com.oplus.aiunit.vision.h16 r2 = r2.c(r3)
                boolean r3 = r2 instanceof com.oplus.aiunit.vision.gr9
                if (r3 == 0) goto L_0x003b
                com.oplus.aiunit.vision.gr9 r2 = (com.oplus.aiunit.vision.gr9) r2
                goto L_0x003c
            L_0x003b:
                r2 = r0
            L_0x003c:
                if (r2 == 0) goto L_0x0045
                com.oplus.aiunit.vision.up9 r2 = r2.f4714a
                if (r2 == 0) goto L_0x0045
                android.graphics.Bitmap r2 = r2.f10921a
                goto L_0x0046
            L_0x0045:
                r2 = r0
            L_0x0046:
                if (r2 != 0) goto L_0x0050
                java.lang.String r8 = "HdrImageClipAndRotateProxy"
                java.lang.String r9 = "[clipAndRotate] can't clip because grayImage is null"
                com.oplus.aiunit.vision.kg8.o(r8, r9, r0)
                return
            L_0x0050:
                kotlin.Lazy r0 = r1.d
                java.lang.Object r0 = r0.getValue()
                com.oplus.aiunit.vision.hp9 r0 = (com.oplus.aiunit.vision.hp9) r0
                com.oplus.aiunit.vision.yyl r3 = new com.oplus.aiunit.vision.yyl
                r3.<init>(r2)
                com.oplus.aiunit.vision.ip9$a$a r7 = new com.oplus.aiunit.vision.ip9$a$a
                r7.<init>(r1, r10, r8, r9)
                r2 = r0
                r2.a(r3, r4, r5, r6, r7)
                goto L_0x006c
            L_0x0067:
                kotlin.jvm.functions.Function2<com.oplus.aiunit.vision.yyl, android.graphics.Bitmap, kotlin.Unit> r8 = r8.$onDone
                r8.invoke(r9, r0)
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ip9.a.invoke(com.oplus.aiunit.vision.yyl, android.graphics.Bitmap):void");
        }
    }

    public ip9(vn6 vn6, fq9 fq9, rc3 rc3) {
        isn isn;
        WatermarkPattern watermarkPattern;
        boolean z;
        jsn jsn;
        t90 t90;
        jsn jsn2;
        nwn nwn;
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(fq9, "hdrImageEditScene");
        Intrinsics.checkNotNullParameter(rc3, "subject");
        this.f5588a = vn6;
        this.b = fq9;
        this.c = rc3;
        sua sua = vn6.b.f11340a;
        isn isn2 = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (isn == null || (jsn2 = isn.e) == null || (nwn = jsn2.b) == null) {
            watermarkPattern = null;
        } else {
            watermarkPattern = nwn.f7819a;
        }
        boolean z2 = true;
        if (!ssn.b(watermarkPattern)) {
            sua sua2 = vn6.b.f11340a;
            isn2 = sua2 instanceof isn ? (isn) sua2 : isn2;
            if (isn2 == null || (jsn = isn2.e) == null || (t90 = jsn.j) == null || !t90.d()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                z2 = false;
            }
        }
        this.e = z2;
    }

    @Override // com.oplus.aiunit.vision.tra
    public final boolean a(yyl yyl, Matrix matrix, RectF rectF, Pose pose, Function2<? super yyl, ? super Bitmap, Unit> function2) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Intrinsics.checkNotNullParameter(rectF, "imageClipRect");
        Intrinsics.checkNotNullParameter(pose, "imagePose");
        Intrinsics.checkNotNullParameter(function2, "onDone");
        return this.c.a(yyl, matrix, rectF, pose, new a(function2, this, matrix, rectF, pose));
    }
}
