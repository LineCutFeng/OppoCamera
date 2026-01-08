package com.oplus.gallery.framework.push;

import android.content.Context;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.service.DataMessageCallbackService;
import com.oplus.aiunit.vision.g9i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.business_lib.api.IPushDM;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GalleryDataMessageCallbackService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/push/GalleryDataMessageCallbackService;", "Lcom/heytap/msp/push/service/DataMessageCallbackService;", "<init>", "()V", "pushability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GalleryDataMessageCallbackService extends DataMessageCallbackService {

    /* compiled from: GalleryDataMessageCallbackService.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.push.GalleryDataMessageCallbackService$processMessage$1", f = "GalleryDataMessageCallbackService.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DataMessage $dataMessage;
        int label;
        final /* synthetic */ GalleryDataMessageCallbackService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(DataMessage dataMessage, GalleryDataMessageCallbackService galleryDataMessageCallbackService, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$dataMessage = dataMessage;
            this.this$0 = galleryDataMessageCallbackService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$dataMessage, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            DataMessage dataMessage = this.$dataMessage;
            if (dataMessage != null) {
                GalleryDataMessageCallbackService galleryDataMessageCallbackService = this.this$0;
                kg8.e("GalleryPushService", "processMessage: " + dataMessage.getGlobalId() + ", delay time 1000 ms", null);
                try {
                    String globalId = dataMessage.getGlobalId();
                    Intrinsics.checkNotNullExpressionValue(globalId, "getGlobalId(...)");
                    String content = dataMessage.getContent();
                    Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
                    IPushDM.b bVar = new IPushDM.b(globalId, content);
                    g9i g9i = g9i.f4482a;
                    Context applicationContext = galleryDataMessageCallbackService.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    g9i.getClass();
                    g9i.b(applicationContext, dataMessage, bVar);
                } catch (Exception e) {
                    mq1.b("processMessage: err=", e, "GalleryPushService", null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.heytap.msp.push.service.DataMessageCallbackService, com.heytap.msp.push.callback.IDataMessageCallBackService
    public final void processMessage(Context context, DataMessage dataMessage) {
        super.processMessage(context, dataMessage);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(dataMessage, this, null), 2, null);
    }
}
