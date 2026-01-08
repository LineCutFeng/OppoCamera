package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrVideoFrameInputParamsConverter.kt */
@SourceDebugExtension({"SMAP\nHdrVideoFrameInputParamsConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrVideoFrameInputParamsConverter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/input/converters/HdrVideoFrameInputParamsConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* loaded from: classes10.dex */
public final class xt9 implements gca {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f12259a;

    /* compiled from: HdrVideoFrameInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert], no need to perform down transform";
        }
    }

    /* compiled from: HdrVideoFrameInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $inputFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<Bitmap> objectRef) {
            super(0);
            this.$inputFrame = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] inputFrame before=" + this.$inputFrame.element + " config=" + this.$inputFrame.element.getConfig() + " cs=" + this.$inputFrame.element.getColorSpace();
        }
    }

    /* compiled from: HdrVideoFrameInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<ke8, Unit> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $inputFrame;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.ObjectRef<Bitmap> objectRef) {
            super(1);
            this.$inputFrame = objectRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ke8 ke8) {
            invoke(ke8);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.Bitmap] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.ke8 r5) {
            /*
                r4 = this;
                java.lang.String r0 = "$this$runOnGLContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.oplus.aiunit.vision.lri r5 = com.oplus.aiunit.vision.lri.f6888a
                r5.getClass()
                com.oplus.aiunit.vision.eri r5 = com.oplus.aiunit.vision.lri.b()
                com.oplus.aiunit.vision.r52 r0 = new com.oplus.aiunit.vision.r52
                kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r1 = r4.$inputFrame
                T r1 = r1.element
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                r2 = 0
                r0.<init>(r1, r2)
                r0.load()
                android.graphics.ColorSpace$Rgb r1 = com.oplus.aiunit.vision.yk4.e()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r3 = 0
                com.oplus.aiunit.vision.ioa r0 = com.oplus.aiunit.vision.lri.g(r5, r0, r1, r3)
                kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r4 = r4.$inputFrame
                r1 = 3
                android.graphics.Bitmap r0 = com.oplus.aiunit.vision.ioa.b.a(r0, r2, r1)
                com.oplus.aiunit.vision.lri.d(r5)
                r4.element = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xt9.c.invoke(com.oplus.aiunit.vision.ke8):void");
        }
    }

    /* compiled from: HdrVideoFrameInputParamsConverter.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[convert] check your code, srcData convert fail. return null";
        }
    }

    public xt9(Bitmap bitmap) {
        this.f12259a = bitmap;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.gca
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor.a convert(java.lang.Object r28) {
        /*
        // Method dump skipped, instructions count: 247
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xt9.convert(java.lang.Object):com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor$a");
    }
}
