package com.oplus.aiunit.vision;

import android.app.Activity;
import android.net.Uri;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LaunchExitPopupTrackHelper.kt */
/* loaded from: classes9.dex */
public final class qkb extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ WeakReference<Activity> $activityRef;
    final /* synthetic */ String $enterPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qkb(String str, WeakReference<Activity> weakReference) {
        super(1);
        this.$enterPage = str;
        this.$activityRef = weakReference;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
        singleTrack.putProperty("enter_page", this.$enterPage);
        rkb rkb = rkb.f9520a;
        Activity activity = this.$activityRef.get();
        rkb.getClass();
        String str = null;
        if (activity == null || activity.getIntent() == null) {
            kg8.o("LaunchExitPopupTrackHelper", "getCallPackage--activity or intent is null", null);
        } else {
            Uri referrer = activity.getReferrer();
            if (referrer != null) {
                str = referrer.getAuthority();
            }
        }
        if (str != null) {
            singleTrack.putProperty("call_package", que.b.a(str));
        }
        singleTrack.save();
    }
}
