package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveImageScene.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.scene.OliveImageScene$initialize$1", f = "OliveImageScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class m0e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $data;
    int label;
    final /* synthetic */ n0e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0e(n0e n0e, Bundle bundle, Continuation<? super m0e> continuation) {
        super(2, continuation);
        this.this$0 = n0e;
        this.$data = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m0e(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            god god = new god();
            String string = this.$data.getString("editor_image_path");
            long j = 0;
            if (string != null) {
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNullParameter(string, "filePath");
                xod xod = new xod(new tv7(string));
                god.b = xod;
                npd b = xod.b();
                if (b == null) {
                    b = null;
                } else if (b.i < 0) {
                    kg8.o("OliveImageScene", "[initialize] decode coverTimeInUs is invalid", null);
                    b.i = 0;
                }
                god.f4680a = b;
            }
            npd npd = god.f4680a;
            if (npd != null) {
                j = npd.i / ((long) 1000);
            }
            god.c = Boxing.boxLong(j);
            kg8.e("OliveImageScene", "[initialize] initOLiveCacheEntry: " + god, null);
            vn6.g gVar = this.this$0.f7402a.b;
            EditCacheType editCacheType = EditCacheType.OLIVE_PHOTO;
            god god2 = new god();
            god2.f4680a = god.f4680a;
            god2.c = god.c;
            gVar.b(editCacheType, god2);
            this.this$0.f7402a.b.a(editCacheType, god);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m0e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
