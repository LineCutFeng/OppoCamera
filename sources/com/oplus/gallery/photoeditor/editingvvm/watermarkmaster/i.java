package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$initStyleBlessTitle$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$initStyleBlessTitle$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3718:1\n1#2:3719\n*E\n"})
/* loaded from: classes10.dex */
public final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $styleId;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, g gVar, Continuation<? super i> continuation) {
        super(2, continuation);
        this.$styleId = str;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i(this.$styleId, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        if (r3 == null) goto L_0x0067;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            if (r0 != 0) goto L_0x006f
            kotlin.ResultKt.throwOnFailure(r4)
            java.lang.String r4 = r3.$styleId
            if (r4 != 0) goto L_0x0011
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x0011:
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Companion r0 = com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Companion
            boolean r0 = r0.isRemoteRestrictStyle(r4)
            if (r0 != 0) goto L_0x001c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x001c:
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r0 = r3.this$0
            java.util.LinkedHashMap r0 = r0.s0
            java.lang.Object r0 = r0.get(r4)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x002b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x002b:
            com.oplus.aiunit.vision.z1j r0 = com.oplus.aiunit.vision.z1j.f12808a
            r0.getClass()
            com.oplus.aiunit.vision.s1j r0 = com.oplus.aiunit.vision.z1j.b(r4)
            if (r0 == 0) goto L_0x004f
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L_0x004f
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r1 = r3.this$0
            com.oplus.aiunit.vision.t2j r2 = com.oplus.aiunit.vision.t2j.f10193a
            r2.getClass()
            java.lang.String r0 = com.oplus.aiunit.vision.t2j.c(r0)
            if (r0 == 0) goto L_0x004f
            java.util.LinkedHashMap r3 = r1.s0
            r3.put(r4, r0)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x004f:
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r3 = r3.this$0
            java.util.LinkedHashMap r0 = r3.s0
            android.app.Application r3 = r3.d
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L_0x0067
            int r1 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0
            int r1 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.b.a()
            java.lang.String r3 = r3.getString(r1)
            if (r3 != 0) goto L_0x0069
        L_0x0067:
            java.lang.String r3 = ""
        L_0x0069:
            r0.put(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x006f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
