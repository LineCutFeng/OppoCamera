package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AISceneryVM.kt */
/* loaded from: classes10.dex */
public final class qg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $block;
    final /* synthetic */ long $start;
    final /* synthetic */ pg this$0;

    /* compiled from: AISceneryVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
        final /* synthetic */ Ref.ObjectRef<IAvSink> $bitmapSink;
        final /* synthetic */ Function1<Bitmap, Unit> $block;
        final /* synthetic */ Ref.IntRef $requestCode;
        final /* synthetic */ long $start;
        final /* synthetic */ pg this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.IntRef intRef, long j, Function1<? super Bitmap, Unit> function1, pg pgVar, Ref.ObjectRef<IAvSink> objectRef) {
            super(4);
            this.$requestCode = intRef;
            this.$start = j;
            this.$block = function1;
            this.this$0 = pgVar;
            this.$bitmapSink = objectRef;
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
                StringBuilder sb = new StringBuilder("[downloadPreviewBitmap] cost time ");
                long j = this.$start;
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - j);
                sb.append(" ms, bitmap:");
                sb.append(bitmap);
                kg8.e("AIRepairVM", sb.toString(), null);
                this.$block.invoke(bitmap);
                this.this$0.f9810a.b.K(IAvSink.AvSinkType.BITMAP, this.$bitmapSink.element);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qg(long j, pg pgVar, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.$start = j;
        this.this$0 = pgVar;
        this.$block = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: com.oplus.aiunit.vision.a0k */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.oplus.gallery.framework.abilities.editing.sink.c] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.oplus.gallery.framework.abilities.editing.sink.IAvSink, com.oplus.gallery.framework.abilities.editing.sink.a] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(boolean r12) {
        /*
            r11 = this;
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "[downloadPreviewBitmap] wait preview cost time:"
            r12.<init>(r0)
            long r0 = r11.$start
            com.oplus.aiunit.vision.kg8 r2 = com.oplus.aiunit.vision.kg8.f6299a
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r0
            r12.append(r2)
            java.lang.String r0 = " ms"
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r0 = 5
            java.lang.String r1 = "AIRepairVM"
            com.oplus.aiunit.vision.kg8.b(r1, r0, r12)
            com.oplus.aiunit.vision.pg r12 = r11.this$0
            boolean r12 = r12.g
            if (r12 == 0) goto L_0x002f
            r11 = 3
            java.lang.String r12 = "[downloadPreviewBitmap] unnecessary download because vm is destroy"
            com.oplus.aiunit.vision.kg8.b(r1, r11, r12)
            return
        L_0x002f:
            kotlin.jvm.internal.Ref$IntRef r12 = new kotlin.jvm.internal.Ref$IntRef
            r12.<init>()
            r0 = -1
            r12.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.gallery.framework.abilities.editing.sink.c r1 = com.oplus.aiunit.vision.b77.b()
            r0.element = r1
            com.oplus.gallery.framework.abilities.editing.sink.a r1 = new com.oplus.gallery.framework.abilities.editing.sink.a
            int r9 = com.oplus.aiunit.vision.wp4.b.d
            com.oplus.aiunit.vision.qg$a r10 = new com.oplus.aiunit.vision.qg$a
            long r4 = r11.$start
            kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> r6 = r11.$block
            com.oplus.aiunit.vision.pg r7 = r11.this$0
            r2 = r10
            r3 = r12
            r8 = r0
            r2.<init>(r3, r4, r6, r7, r8)
            r1.<init>(r9, r9, r10)
            r0.element = r1
            com.oplus.aiunit.vision.pg r11 = r11.this$0
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r11 = r11.f9810a
            com.oplus.aiunit.vision.a0k r11 = r11.b
            com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r0 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
            java.lang.Integer r11 = r11.c(r0, r1)
            if (r11 == 0) goto L_0x006c
            int r11 = r11.intValue()
            goto L_0x006d
        L_0x006c:
            r11 = 0
        L_0x006d:
            r12.element = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qg.invoke(boolean):void");
    }
}
