package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoMenuEditActionRule.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuEditActionRule$getWatermarkExtras$2", f = "PhotoMenuEditActionRule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class s7g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s7g(x6g x6g, qlc qlc, Continuation<? super s7g> continuation) {
        super(2, continuation);
        this.this$0 = x6g;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s7g(this.this$0, this.$mediaItem, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: com.oplus.aiunit.vision.orn */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, android.util.Size] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            if (r0 != 0) goto L_0x007e
            kotlin.ResultKt.throwOnFailure(r7)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            com.oplus.aiunit.vision.x6g r0 = r6.this$0
            com.oplus.aiunit.vision.qlc r6 = r6.$mediaItem
            com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper r1 = com.oplus.aiunit.vision.x6g.z
            kotlin.Lazy r0 = r0.s
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.aqa r0 = (com.oplus.aiunit.vision.aqa) r0
            if (r0 == 0) goto L_0x007d
            android.net.Uri r6 = r6.e()
            java.lang.String r1 = "getContentUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            com.oplus.aiunit.vision.eqa r6 = com.oplus.aiunit.vision.aqa.a.a(r0, r6)
            if (r6 == 0) goto L_0x007d
            r0 = r6
            com.oplus.aiunit.vision.orn r0 = (com.oplus.aiunit.vision.orn) r0     // Catch: all -> 0x0076
            r1 = 0
            com.oplus.aiunit.vision.jsn r0 = r0.f8(r1)     // Catch: all -> 0x0076
            com.oplus.aiunit.vision.rpn r2 = r0.f6031a     // Catch: all -> 0x0076
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0042
            boolean r5 = r2.f9571a     // Catch: all -> 0x0076
            if (r5 != r3) goto L_0x0042
            r5 = r3
            goto L_0x0043
        L_0x0042:
            r5 = r4
        L_0x0043:
            if (r2 == 0) goto L_0x004b
            boolean r2 = r2.f9571a     // Catch: all -> 0x0076
            if (r2 != r3) goto L_0x004b
            r2 = r3
            goto L_0x004c
        L_0x004b:
            r2 = r4
        L_0x004c:
            if (r2 == 0) goto L_0x005c
            com.oplus.aiunit.vision.nwn r0 = r0.b     // Catch: all -> 0x0076
            if (r0 == 0) goto L_0x0055
            com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern r0 = r0.f7819a     // Catch: all -> 0x0076
            goto L_0x0056
        L_0x0055:
            r0 = r1
        L_0x0056:
            com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern r2 = com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern.PATTERN_FRAME     // Catch: all -> 0x0076
            if (r0 != r2) goto L_0x005c
            r0 = r3
            goto L_0x005d
        L_0x005c:
            r0 = r4
        L_0x005d:
            java.lang.String r2 = "hassel_watermark_editable"
            if (r5 == 0) goto L_0x0063
            r5 = r3
            goto L_0x0064
        L_0x0063:
            r5 = r4
        L_0x0064:
            r7.putBoolean(r2, r5)     // Catch: all -> 0x0076
            java.lang.String r2 = "has_hassel_watermark"
            if (r0 == 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r3 = r4
        L_0x006d:
            r7.putBoolean(r2, r3)     // Catch: all -> 0x0076
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0076
            kotlin.io.CloseableKt.closeFinally(r6, r1)
            goto L_0x007d
        L_0x0076:
            r7 = move-exception
            throw r7     // Catch: all -> 0x0078
        L_0x0078:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r7)
            throw r0
        L_0x007d:
            return r7
        L_0x007e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s7g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
        return ((s7g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
