package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.Renderer;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PictureEditTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackAiIDPhotoLoadingSuccess$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPictureEditTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper$trackAiIDPhotoLoadingSuccess$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,687:1\n1#2:688\n*E\n"})
/* loaded from: classes10.dex */
public final class x8h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $code;
    final /* synthetic */ boolean $fromCamera;
    final /* synthetic */ String $loadingTotalTime;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x8h(boolean z, int i, String str, Continuation<? super x8h> continuation) {
        super(2, continuation);
        this.$fromCamera = z;
        this.$code = i;
        this.$loadingTotalTime = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x8h(this.$fromCamera, this.$code, this.$loadingTotalTime, continuation);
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
            linkedHashMap.put("idPhoto_enterEdit", str3);
            int i = this.$code;
            if (i != 10000) {
                switch (i) {
                    case 11000:
                        str2 = "4";
                        break;
                    case Renderer.MSG_ENABLE_VIDEO_RENDER_STUCK_DETECTOR:
                    case Renderer.MSG_SURFACE_VIEW_DESTROY:
                    case 11003:
                    case 11004:
                    case 11006:
                    case 11007:
                        str2 = TrackHelper.VALUE_SOURCE_QQ_0;
                        break;
                    case 11005:
                        str2 = TrackHelper.VALUE_SOURCE_QQ_1;
                        break;
                    default:
                        str2 = null;
                        break;
                }
            } else {
                str2 = "0";
            }
            if (str2 != null) {
                linkedHashMap.put("idphoto_regularity", str2);
            }
            switch (this.$code) {
                case 11000:
                case 11005:
                    break;
                case Renderer.MSG_ENABLE_VIDEO_RENDER_STUCK_DETECTOR:
                case Renderer.MSG_SURFACE_VIEW_DESTROY:
                case 11003:
                case 11004:
                case 11006:
                case 11007:
                    str3 = "2";
                    break;
                default:
                    str3 = null;
                    break;
            }
            if (str3 != null) {
                linkedHashMap.put("idphoto_toast", str3);
            }
            linkedHashMap.put("idphoto_statusCode", String.valueOf(this.$code));
            linkedHashMap.put("idphoto_loadingTime", this.$loadingTotalTime);
            c9h.a("aiidphoto_loading", linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x8h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
