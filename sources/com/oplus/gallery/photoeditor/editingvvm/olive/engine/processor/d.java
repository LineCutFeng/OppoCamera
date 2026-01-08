package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.u8b;
import com.oplus.gallery.jni.UpScale;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UpScaleProcessorImpl.kt */
@SourceDebugExtension({"SMAP\nUpScaleProcessorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpScaleProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/UpScaleProcessorImpl\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,117:1\n17#2,6:118\n*S KotlinDebug\n*F\n+ 1 UpScaleProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/UpScaleProcessorImpl\n*L\n70#1:118,6\n*E\n"})
/* loaded from: classes10.dex */
public final class d implements IProcessor {

    /* compiled from: UpScaleProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends IProcessor.a {

        /* renamed from: a  reason: collision with root package name */
        public final long f14871a;
        public final long b;
        public final Bitmap c;
        public final float d;

        public a(long j, Bitmap bitmap, float f) {
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
            this.f14871a = j;
            this.b = currentTimeMillis;
            this.c = bitmap;
            this.d = f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f14871a == aVar.f14871a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Float.compare(this.d, aVar.d) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.d) + mi.a(this.c, u8b.a(this.b, Long.hashCode(this.f14871a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Params(id=");
            sb.append(this.f14871a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", inputBitmap=");
            sb.append(this.c);
            sb.append(", upScale=");
            return tue.b(sb, this.d, ')');
        }
    }

    /* compiled from: UpScaleProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $consuming;
        final /* synthetic */ Ref.BooleanRef $isSuccess;
        final /* synthetic */ a $params;
        final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.BooleanRef booleanRef, long j, a aVar, Ref.ObjectRef<Bitmap> objectRef) {
            super(0);
            this.$isSuccess = booleanRef;
            this.$consuming = j;
            this.$params = aVar;
            this.$resultBitmap = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestProcess] process finish. process success = " + this.$isSuccess.element + ", consuming = " + this.$consuming + "ms upScale = " + this.$params.d + "] inputBitmap = " + this.$params.c + '[' + a42.r(this.$params.c) + "] outputBitmap = " + this.$resultBitmap.element + '[' + a42.r(this.$resultBitmap.element) + ']';
        }
    }

    /* compiled from: UpScaleProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ a $params;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(0);
            this.$params = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            a aVar = this.$params;
            return UpScale.upScaleBitmap(aVar.c, aVar.d, 256, UpScale.ScaleMethod.BICUBIC, 4);
        }
    }

    /* compiled from: UpScaleProcessorImpl.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$d  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0942d extends Lambda implements Function0<Unit> {
        final /* synthetic */ a $params;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0942d(a aVar) {
            super(0);
            this.$params = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.o("UpScaleProcessorImpl", "[upScaleBitmap] failed. id: " + this.$params.f14871a, null);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final IProcessor.ProcessorType getType() {
        return IProcessor.ProcessorType.UP_SCALE;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final boolean init() {
        return true;
    }

    /* JADX DEBUG: Type inference failed for r9v5. Raw type applied. Possible types: T, ? super android.graphics.Bitmap */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z6(com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor.a r10, kotlin.jvm.functions.Function3<? super java.lang.Long, ? super android.graphics.Bitmap, ? super android.os.Bundle, kotlin.Unit> r11) {
        /*
            r9 = this;
            java.lang.String r9 = "requestParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r9)
            java.lang.String r9 = "responseCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r9)
            boolean r9 = r10 instanceof com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d.a
            r0 = 0
            if (r9 == 0) goto L_0x0012
            com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$a r10 = (com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d.a) r10
            goto L_0x0013
        L_0x0012:
            r10 = r0
        L_0x0013:
            if (r10 != 0) goto L_0x0016
            return
        L_0x0016:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            android.graphics.Bitmap r1 = r10.c
            r9.element = r1
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            long r3 = java.lang.System.currentTimeMillis()
            r5 = 0
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.String r6 = "ParamsV1Id"
            java.lang.String r5 = com.oplus.aiunit.vision.bd2.c(r6, r5)
            com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$c r6 = new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$c
            r6.<init>(r10)
            java.lang.String r7 = "UpScaleProcessorImpl"
            com.oplus.aiunit.vision.sgd r5 = com.oplus.aiunit.vision.os7.b(r6, r7, r5)
            com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$d r6 = new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$d
            r6.<init>(r10)
            r5.c(r6)
            java.lang.Object r5 = r5.a()
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 == 0) goto L_0x005d
            r6 = 1
            r2.element = r6
            android.graphics.ColorSpace r1 = r1.getColorSpace()
            java.lang.String r6 = "UpScaleProcessorImpl.requestProcess"
            com.oplus.aiunit.vision.w52.I(r5, r1, r6)
            r9.element = r5
        L_0x005d:
            long r5 = java.lang.System.currentTimeMillis()
            long r3 = r5 - r3
            com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$b r8 = new com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d$b
            r1 = r8
            r5 = r10
            r6 = r9
            r1.<init>(r2, r3, r5, r6)
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r7, r1, r8)
            long r1 = r10.f14871a
            java.lang.Long r10 = java.lang.Long.valueOf(r1)
            T r9 = r9.element
            r11.invoke(r10, r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.d.z6(com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor$a, kotlin.jvm.functions.Function3):void");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
