package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackAiIDPhotoLoadingFail$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class w8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $clickPositiveBtn;
    final /* synthetic */ int $code;
    final /* synthetic */ int $dialogType;
    final /* synthetic */ boolean $fromCamera;
    final /* synthetic */ String $loadingTotalTime;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w8h(boolean z, int i, int i2, boolean z2, String str, Continuation<? super w8h> continuation) {
        super(2, continuation);
        this.$fromCamera = z;
        this.$dialogType = i;
        this.$code = i2;
        this.$clickPositiveBtn = z2;
        this.$loadingTotalTime = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w8h(this.$fromCamera, this.$dialogType, this.$code, this.$clickPositiveBtn, this.$loadingTotalTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            kge<Integer> kge = c9h.f2690a;
            String str3 = "1";
            if (this.$fromCamera) {
                str = str3;
            } else {
                str = "2";
            }
            linkedHashMap.put("idphoto_sourcePath", str);
            linkedHashMap.put("idPhoto_enterEdit", "2");
            switch (this.$dialogType) {
                case 3:
                    str2 = "2";
                    break;
                case 4:
                    str2 = "3";
                    break;
                case 5:
                default:
                    str2 = "4";
                    break;
                case 6:
                    str2 = str3;
                    break;
                case 7:
                    str2 = TrackHelper.VALUE_SOURCE_QQ_0;
                    break;
                case 8:
                    str2 = TrackHelper.VALUE_SOURCE_QQ_1;
                    break;
                case 9:
                    str2 = "7";
                    break;
            }
            linkedHashMap.put("idphoto_abnormalDialog", str2);
            int i = this.$code;
            if (i > 0) {
                linkedHashMap.put("idphoto_statusCode", String.valueOf(i));
            }
            if (this.$clickPositiveBtn) {
                str3 = "2";
            }
            linkedHashMap.put("idphoto_abnormalClick", str3);
            linkedHashMap.put("idphoto_loadingTime", this.$loadingTotalTime);
            c9h.a("aiidphoto_loading", linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((w8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
