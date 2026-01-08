package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class owa extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $block;
    final /* synthetic */ long $start;
    final /* synthetic */ fwa this$0;

    /* compiled from: ImageQualityEnhanceVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
        final /* synthetic */ Function1<Bitmap, Unit> $block;
        final /* synthetic */ Ref.IntRef $requestCode;
        final /* synthetic */ Ref.ObjectRef<IAvSink> $sink;
        final /* synthetic */ long $start;
        final /* synthetic */ fwa this$0;

        /* compiled from: ImageQualityEnhanceVM.kt */
        /* renamed from: com.oplus.aiunit.vision.owa$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0379a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ long $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0379a(long j, Bitmap bitmap) {
                super(0);
                this.$start = j;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[downloadPreviewBitmap] cost time ");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                edo.a(j, sb, " ms, bitmap:");
                sb.append(this.$bitmap);
                return sb.toString();
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, Function1<? super Bitmap, Unit> function1, fwa fwa, Ref.ObjectRef<IAvSink> objectRef, long j) {
            super(4);
            this.$requestCode = intRef;
            this.$block = function1;
            this.this$0 = fwa;
            this.$sink = objectRef;
            this.$start = j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
            invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (this.$requestCode.element == i3) {
                kg8.c("ImageQualityEnhanceVM", 3, new C0379a(this.$start, bitmap));
                this.$block.invoke(bitmap);
                this.this$0.f9810a.b.K(this.$sink.element.c(), this.$sink.element);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public owa(fwa fwa, Function1<? super Bitmap, Unit> function1, long j) {
        super(1);
        this.this$0 = fwa;
        this.$block = function1;
        this.$start = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.oplus.gallery.framework.abilities.editing.sink.c] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.oplus.gallery.framework.abilities.editing.sink.IAvSink, com.oplus.gallery.framework.abilities.editing.sink.a] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(boolean r12) {
        /*
            r11 = this;
            kotlin.jvm.internal.Ref$IntRef r12 = new kotlin.jvm.internal.Ref$IntRef
            r12.<init>()
            r0 = -1
            r12.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            com.oplus.gallery.framework.abilities.editing.sink.c r0 = com.oplus.aiunit.vision.b77.b()
            r7.element = r0
            com.oplus.gallery.framework.abilities.editing.sink.a r8 = new com.oplus.gallery.framework.abilities.editing.sink.a
            int r9 = com.oplus.aiunit.vision.wp4.b.b
            com.oplus.aiunit.vision.owa$a r10 = new com.oplus.aiunit.vision.owa$a
            kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> r2 = r11.$block
            com.oplus.aiunit.vision.fwa r3 = r11.this$0
            long r5 = r11.$start
            r0 = r10
            r1 = r12
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8.<init>(r9, r9, r10)
            r7.element = r8
            com.oplus.aiunit.vision.fwa r11 = r11.this$0
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r11 = r11.f9810a
            com.oplus.aiunit.vision.a0k r11 = r11.b
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r0 = r8.c()
            T r1 = r7.element
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink r1 = (com.oplus.gallery.framework.abilities.editing.sink.IAvSink) r1
            java.lang.Integer r11 = r11.c(r0, r1)
            if (r11 == 0) goto L_0x0043
            int r11 = r11.intValue()
            goto L_0x0044
        L_0x0043:
            r11 = 0
        L_0x0044:
            r12.element = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.owa.invoke(boolean):void");
    }
}
