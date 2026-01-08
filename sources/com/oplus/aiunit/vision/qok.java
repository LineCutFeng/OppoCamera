package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.ListenerSet;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.xe6;
import com.oplus.aiunit.vision.y18;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.movehome.ams.api.AcAccountBackupManager;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class qok implements ListenerSet.Event, by2, n2l.a, fel.a, NvsStreamingContext.PlaybackCallback2, xe6.b, GlShaderProgram.ErrorListener, AcNetworkBase.RequestCallBack {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9088a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qok(Object obj, int i) {
        this.f9088a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        sx4 sx4 = (sx4) this.b;
        Intrinsics.checkNotNullParameter(sx4, "$downloadFinishListener");
        y18.a.a(sx4, false, 0, 6);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        int i = this.f9088a;
        Object obj = this.b;
        switch (i) {
            case 2:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
            default:
                Context context = (Context) obj;
                int i2 = mwe.f7357a;
                Intrinsics.checkNotNullParameter(context, "$context");
                new a7l.a((Object) context, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
        }
    }

    @Override // com.platform.usercenter.common.net.AcNetworkBase.RequestCallBack
    public final void call(AcApiResponse acApiResponse) {
        AcAccountBackupManager.a((AcCallback) this.b, acApiResponse);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onTracksChanged((Tracks) this.b);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.ErrorListener
    public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
        ((VideoFrameProcessor.Listener) this.b).onError(videoFrameProcessingException);
    }

    @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback2
    public final void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
        win win;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        cbh cbh = (cbh) this.b;
        Intrinsics.checkNotNullParameter(cbh, "this$0");
        sch sch = cbh.g;
        if (sch != null) {
            TrackType trackType = TrackType.VIDEO;
            wam wam = cbh.c;
            clm<?, ?> c = wam.c(trackType);
            win win2 = null;
            if (c instanceof win) {
                win = (win) c;
            } else {
                win = null;
            }
            boolean z4 = true;
            long j3 = 0;
            if (win == null) {
                j = 0;
            } else {
                if (!win.isEmpty()) {
                    Iterator it = win.iterator();
                    while (it.hasNext()) {
                        if (((dcn) it.next()).b.getPlayType() == PlayType.SLOW) {
                            z3 = true;
                            continue;
                        } else {
                            z3 = false;
                            continue;
                        }
                        if (z3) {
                            z2 = true;
                            break;
                        }
                    }
                }
                z2 = false;
                if (z2) {
                    j -= cbh.m(0, PlayType.SLOW);
                }
            }
            long j4 = cbh.d.f4582a.f4127a;
            clm<?, ?> c2 = wam.c(TrackType.VIDEO);
            if (c2 instanceof win) {
                win2 = (win) c2;
            }
            if (win2 != null) {
                if (!win2.isEmpty()) {
                    Iterator<dcn> it2 = win2.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().b.getPlayType() == PlayType.SLOW) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            break;
                        }
                    }
                }
                z4 = false;
                if (z4) {
                    PlayType playType = PlayType.SLOW;
                    long m = cbh.m(0, playType);
                    j2 = Math.min(wam.d(), cbh.m(m, playType)) - m;
                } else {
                    j2 = wam.d();
                }
                j3 = j2;
            }
            sch.b(j, j4, j3);
        }
    }
}
