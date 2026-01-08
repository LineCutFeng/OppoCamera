package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.bq4;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapQualityEnhanceProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class a implements IProcessor {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f14866a;
    public final boolean b;
    public final Lazy c = LazyKt.lazy(b.INSTANCE);
    public final Lazy d = LazyKt.lazy(new C0940a(this));

    /* compiled from: BitmapQualityEnhanceProcessorImpl.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0940a extends Lambda implements Function0<IProcessor> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0940a(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:30:0x0076  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x007c  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00bf  */
        /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor invoke() {
            /*
                r11 = this;
                com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a r11 = r11.this$0
                kotlin.Lazy r0 = r11.c
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                r1 = 3
                java.lang.String r2 = "BitmapQualityEnhanceProcessorImpl"
                r3 = 0
                if (r0 != 0) goto L_0x001b
                com.oplus.aiunit.vision.a52 r11 = com.oplus.aiunit.vision.a52.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r1, r11)
                goto L_0x00bd
            L_0x001b:
                r0 = 0
                kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0069
                com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r4 = new com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer     // Catch: all -> 0x0069
                r4.<init>()     // Catch: all -> 0x0069
                android.content.Context r5 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: all -> 0x005e
                if (r5 == 0) goto L_0x0029
                r6 = r5
                goto L_0x002f
            L_0x0029:
                java.lang.String r5 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)     // Catch: all -> 0x005e
                r6 = r3
            L_0x002f:
                android.net.Uri r7 = r11.f14866a     // Catch: all -> 0x005e
                r8 = 0
                r9 = 4
                r10 = 0
                r5 = r4
                boolean r5 = com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer.setDataSource$default(r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x005e
                if (r5 == 0) goto L_0x0050
                java.lang.String r5 = "capture.mode"
                byte[] r5 = r4.getExtensionData(r5)     // Catch: all -> 0x005e
                if (r5 == 0) goto L_0x0048
                java.lang.String r5 = com.oplus.aiunit.vision.u90.b(r5)     // Catch: all -> 0x005e
                goto L_0x0049
            L_0x0048:
                r5 = r3
            L_0x0049:
                java.lang.String r6 = "master"
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: all -> 0x005e
                goto L_0x0051
            L_0x0050:
                r5 = r0
            L_0x0051:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005c
                kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: all -> 0x0067
                kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0067
                kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0067
                goto L_0x0074
            L_0x005c:
                r6 = move-exception
                goto L_0x0061
            L_0x005e:
                r5 = move-exception
                r6 = r5
                r5 = r0
            L_0x0061:
                throw r6     // Catch: all -> 0x0062
            L_0x0062:
                r7 = move-exception
                kotlin.io.CloseableKt.closeFinally(r4, r6)     // Catch: all -> 0x0067
                throw r7     // Catch: all -> 0x0067
            L_0x0067:
                r4 = move-exception
                goto L_0x006b
            L_0x0069:
                r4 = move-exception
                r5 = r0
            L_0x006b:
                kotlin.Result$Companion r6 = kotlin.Result.Companion
                java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m99constructorimpl(r4)
            L_0x0074:
                if (r5 == 0) goto L_0x007c
                com.oplus.aiunit.vision.b52 r11 = com.oplus.aiunit.vision.b52.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r1, r11)
                goto L_0x00bd
            L_0x007c:
                com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.b r4 = new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.b
                boolean r11 = r11.b
                r4.<init>(r11)
                boolean r5 = r4.k()
                if (r5 != 0) goto L_0x008f
                com.oplus.aiunit.vision.c52 r11 = com.oplus.aiunit.vision.c52.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r1, r11)
                goto L_0x00bd
            L_0x008f:
                if (r11 == 0) goto L_0x00bc
                boolean r11 = r4.init()
                if (r11 != 0) goto L_0x00a0
                com.oplus.aiunit.vision.d52 r11 = com.oplus.aiunit.vision.d52.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r1, r11)
                r4.close()
                goto L_0x00bd
            L_0x00a0:
                com.oplus.aiunit.vision.nob r11 = r4.c()
                com.oplus.camera.livephoto.coverenhancer.CoverEnhancerJNI r11 = r11.f7684a
                long r5 = r11.getVersion()
                r7 = 20205(0x4eed, double:9.9826E-320)
                int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r11 < 0) goto L_0x00b1
                r0 = 1
            L_0x00b1:
                if (r0 != 0) goto L_0x00bc
                com.oplus.aiunit.vision.e52 r11 = com.oplus.aiunit.vision.e52.INSTANCE
                com.oplus.aiunit.vision.kg8.H(r2, r1, r11)
                r4.close()
                goto L_0x00bd
            L_0x00bc:
                r3 = r4
            L_0x00bd:
                if (r3 != 0) goto L_0x00c4
                com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d r3 = new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d
                r3.<init>()
            L_0x00c4:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.a.C0940a.invoke():com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor");
        }
    }

    /* compiled from: BitmapQualityEnhanceProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive_cover_frame_enhancer", false, 6));
        }
    }

    public a(Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.f14866a = uri;
        this.b = z;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ((IProcessor) this.d.getValue()).close();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final IProcessor.ProcessorType getType() {
        return ((IProcessor) this.d.getValue()).getType();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final boolean init() {
        return ((IProcessor) this.d.getValue()).init();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final void z6(IProcessor.a aVar, Function3<? super Long, ? super Bitmap, ? super Bundle, Unit> function3) {
        Intrinsics.checkNotNullParameter(aVar, "requestParams");
        Intrinsics.checkNotNullParameter(function3, "responseCallback");
        ((IProcessor) this.d.getValue()).z6(aVar, function3);
    }
}
