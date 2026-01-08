package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PreviewPreCheckSection.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection$initPreCheck$1", f = "PreviewPreCheckSection.kt", i = {0}, l = {124}, m = "invokeSuspend", n = {"index"}, s = {"I$0"})
/* loaded from: classes10.dex */
public final class luh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    int I$0;
    int label;
    final /* synthetic */ PreviewPreCheckSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public luh(Uri uri, PreviewPreCheckSection previewPreCheckSection, Continuation<? super luh> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.this$0 = previewPreCheckSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new luh(this.$uri, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0066, code lost:
        if (r1 < 6) goto L_0x001e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0050  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001a
            if (r1 != r3) goto L_0x0012
            int r1 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0064
        L_0x0012:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x001a:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r2
        L_0x001e:
            com.oplus.aiunit.vision.xsg$a r9 = com.oplus.aiunit.vision.xsg.c
            android.net.Uri r4 = r8.$uri
            r9.getClass()
            com.oplus.aiunit.vision.qlc r9 = com.oplus.aiunit.vision.xsg.a.a(r4)
            if (r9 != 0) goto L_0x0034
            r9 = 0
            java.lang.String r4 = "PhotoPreDetect"
            java.lang.String r5 = "init mediaItem is null."
            com.oplus.aiunit.vision.kg8.o(r4, r5, r9)
            goto L_0x004c
        L_0x0034:
            int r4 = r9.R()
            if (r4 <= 0) goto L_0x004c
            int r4 = r9.y()
            if (r4 <= 0) goto L_0x004c
            long r4 = r9.x()
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x004c
            r9 = r3
            goto L_0x004d
        L_0x004c:
            r9 = r2
        L_0x004d:
            if (r9 == 0) goto L_0x0050
            goto L_0x0068
        L_0x0050:
            if (r1 != 0) goto L_0x0057
            android.net.Uri r9 = r8.$uri
            com.oplus.aiunit.vision.xsg.a.a(r9)
        L_0x0057:
            r8.I$0 = r1
            r8.label = r3
            r4 = 150(0x96, double:7.4E-322)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)
            if (r9 != r0) goto L_0x0064
            return r0
        L_0x0064:
            int r1 = r1 + r3
            r9 = 6
            if (r1 < r9) goto L_0x001e
        L_0x0068:
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.d90 r9 = r9.c
            android.net.Uri r0 = r8.$uri
            r9.d(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.x30 r9 = r9.e
            android.net.Uri r0 = r8.$uri
            r9.d(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.zz1 r9 = r9.d
            android.net.Uri r0 = r8.$uri
            r9.d(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.w4d r9 = r9.h
            android.net.Uri r0 = r8.$uri
            r9.d(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.vn6 r0 = r9.b
            com.oplus.aiunit.vision.vn6$g r0 = r0.b
            com.oplus.gallery.photoeditor.screennail.PreviewScreenNail r0 = r0.b
            com.oplus.aiunit.vision.d90 r9 = r9.c
            r9.c(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.x30 r9 = r9.e
            r9.c(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r9 = r8.this$0
            com.oplus.aiunit.vision.zz1 r9 = r9.d
            r9.c(r0)
            com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection r8 = r8.this$0
            com.oplus.aiunit.vision.w4d r8 = r8.h
            r8.c(r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.luh.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((luh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
