package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureTrackHelper.kt */
/* loaded from: classes8.dex */
public final class k9h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $actionResultValue;
    final /* synthetic */ String $actionTypeValue;
    final /* synthetic */ sia $pictureTrack;
    final /* synthetic */ String $touchEventValue;
    final /* synthetic */ Map<String, String> $values;
    final /* synthetic */ e9h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k9h(e9h e9h, sia sia, String str, String str2, String str3, Map<String, String> map) {
        super(1);
        this.this$0 = e9h;
        this.$pictureTrack = sia;
        this.$touchEventValue = str;
        this.$actionResultValue = str2;
        this.$actionTypeValue = str3;
        this.$values = map;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Object obj;
        lxb lxb;
        Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
        e9h e9h = this.this$0;
        sia sia = this.$pictureTrack;
        e9h.getClass();
        qlc a2 = sia.a();
        if (a2 != null && a2.G() == 3) {
            singleTrack.putProperty("touch_event", this.$touchEventValue);
            singleTrack.putProperty("act_result", this.$actionResultValue);
            singleTrack.putProperty("act_type", this.$actionTypeValue);
            singleTrack.putProperty("back_title", this.$pictureTrack.e());
            singleTrack.putProperty("call_package", this.$pictureTrack.g());
            qlc a3 = this.$pictureTrack.a();
            singleTrack.putProperty(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, a3 != null ? a3.w() : null);
            e9h e9h2 = this.this$0;
            qlc a4 = this.$pictureTrack.a();
            e9h2.getClass();
            HashMap hashMap = new HashMap();
            if (a4 != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    qlc B = vlc.B(a4);
                    lxb = B instanceof lxb ? (lxb) B : null;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (lxb != null) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    MediaMetadataRetriever a5 = e9h.a(context, lxb);
                    hashMap.put("video_hdr_type", e9h.b(a5, a4));
                    a5.release();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                    Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                    if (r2 != null) {
                        kg8.e("PictureTrackHelper", "trackHdrTypeMap, onFailure=" + r2, null);
                    }
                }
            }
            singleTrack.putProperties(hashMap);
            singleTrack.putProperties(this.$values);
            singleTrack.save();
        }
    }
}
