package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import com.oplus.aiunit.vision.kim;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkError$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$handleNetworkError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ErrorCode $errCode;
    int label;

    /* compiled from: ResourceManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ErrorCode.values().length];
            try {
                iArr[ErrorCode.NO_NETWORK_WHEN_DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ErrorCode.NO_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$handleNetworkError$1(ErrorCode errorCode, Continuation<? super ResourceManager$handleNetworkError$1> continuation) {
        super(2, continuation);
        this.$errCode = errorCode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$handleNetworkError$1(this.$errCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ErrorCode errorCode = this.$errCode;
            if (!(errorCode == ErrorCode.NOT_PRIVACY_AUTHORIZATION || errorCode == ErrorCode.NO_ALLOW_OPEN_NETWORK)) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()];
                if (i2 == 1) {
                    i = R$string.videoeditor_download_network_disconnect;
                } else if (i2 != 2) {
                    i = R$string.videoeditor_download_fail;
                } else {
                    i = R$string.videoeditor_editor_no_network;
                }
                kim.g(i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$handleNetworkError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
