package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$initOriginalBitmap$2", f = "OliveVM.kt", i = {}, l = {Const.CODE_INVALID_INPUT_MAP_COUNT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b5e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super z86>, Object> {
    final /* synthetic */ long $originalCoverTimeMs;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ vod $oldCoverItem;
        final /* synthetic */ vod $originalCoverItem;
        final /* synthetic */ long $startTime;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, vod vod, long j, vod vod2) {
            super(0);
            this.this$0 = hVar;
            this.$originalCoverItem = vod;
            this.$startTime = j;
            this.$oldCoverItem = vod2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("initOriginalBitmap downloadOriginalBitmap bitmap:");
            sb.append(h.p(this.this$0, this.$originalCoverItem.f11359a));
            sb.append(",gainMap:");
            sb.append(h.p(this.this$0, this.$originalCoverItem.c));
            sb.append(", coverTime:");
            sb.append(this.$originalCoverItem.b);
            sb.append("costTime = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, "ms, releaseOld:");
            sb.append(this.$oldCoverItem != null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b5e(h hVar, long j, long j2, Continuation<? super b5e> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$originalCoverTimeMs = j;
        this.$startTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b5e(this.this$0, this.$originalCoverTimeMs, this.$startTime, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006d, code lost:
        if (com.oplus.aiunit.vision.d61.c(r11) == false) goto L_0x006f;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
        // Method dump skipped, instructions count: 331
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b5e.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super z86> continuation) {
        return ((b5e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
