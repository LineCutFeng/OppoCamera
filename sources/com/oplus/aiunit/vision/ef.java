package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.c;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AILogoVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoVM$saveLogo$1", f = "AILogoVM.kt", i = {0}, l = {269, ModuleType.TYPE_CALLRECORD}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAILogoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoVM$saveLogo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,485:1\n1#2:486\n*E\n"})
/* loaded from: classes10.dex */
public final class ef extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ hca.a<Bundle, Unit> $chain;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* compiled from: AILogoVM.kt */
    @SourceDebugExtension({"SMAP\nAILogoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoVM$saveLogo$1$overlapTexture$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,485:1\n1#2:486\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<r52> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final r52 invoke() {
            r52 r52 = new r52(this.$bitmap, true);
            r52.load();
            return r52;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ef(c cVar, hca.a<Bundle, Unit> aVar, Bitmap bitmap, Continuation<? super ef> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chain = aVar;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ef efVar = new ef(this.this$0, this.$chain, this.$bitmap, continuation);
        efVar.L$0 = obj;
        return efVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ze zeVar;
        Float f;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EditingVM editingVM = this.this$0.f9810a;
            a aVar = new a(this.$bitmap);
            this.L$0 = (CoroutineScope) this.L$0;
            this.label = 1;
            obj = editingVM.y(aVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            hca.a<Bundle, Unit> aVar2 = this.$chain;
            aVar2.proceed(aVar2.getParam());
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r52 r52 = (r52) obj;
        if (r52 == null) {
            return Unit.INSTANCE;
        }
        c cVar = this.this$0;
        List<Integer> list = c.r;
        xpa xpa = cVar.c;
        if (xpa != null) {
            zeVar = (ze) han.b(xpa, "AILogoVM/AILogoState");
        } else {
            zeVar = null;
        }
        if (zeVar != null) {
            f = Boxing.boxFloat(zeVar.d);
        } else {
            f = null;
        }
        this.L$0 = null;
        this.label = 2;
        kg8.b("AILogoVM", 3, "[emitAiLogoRecord]");
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(cVar, Dispatchers.getMain(), null, new af(cVar, r52, f, safeContinuation, null), 2, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        if (orThrow != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            orThrow = Unit.INSTANCE;
        }
        if (orThrow == coroutine_suspended) {
            return coroutine_suspended;
        }
        hca.a<Bundle, Unit> aVar2 = this.$chain;
        aVar2.proceed(aVar2.getParam());
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ef) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
