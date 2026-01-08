package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.view.Surface;
import androidx.media3.common.Player;
import androidx.media3.session.MediaController;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.wzj;
import com.oplus.aiunit.vision.xzj;
import com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class d implements FutureCallback<MediaController> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionPlayerWrapper f15550a;
    public final /* synthetic */ ListenableFuture<MediaController> b;

    public d(SessionPlayerWrapper sessionPlayerWrapper, ListenableFuture<MediaController> listenableFuture) {
        this.f15550a = sessionPlayerWrapper;
        this.b = listenableFuture;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "thrown");
        kg8.e("SessionPlayerWrapper", "[onFailure]", null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onSuccess(MediaController mediaController) {
        Object[] objArr;
        MediaController mediaController2 = mediaController;
        if (mediaController2 == null) {
            kg8.i("SessionPlayerWrapper", wzj.INSTANCE, 2);
            return;
        }
        SessionPlayerWrapper sessionPlayerWrapper = this.f15550a;
        if (sessionPlayerWrapper.k == SessionPlayerWrapper.c.END) {
            kg8.i("SessionPlayerWrapper", xzj.INSTANCE, 2);
            MediaController.releaseFuture(this.b);
            mediaController2.release();
            return;
        }
        kg8.i("SessionPlayerWrapper", new c(sessionPlayerWrapper), 2);
        sessionPlayerWrapper.m = mediaController2;
        g gVar = sessionPlayerWrapper.j;
        if (gVar != null) {
            gVar.removeCallbacksAndMessages(null);
        }
        sessionPlayerWrapper.j = new g(sessionPlayerWrapper, mediaController2.getApplicationLooper());
        SessionPlayerWrapper.a aVar = sessionPlayerWrapper.c;
        mediaController2.setRepeatMode(aVar.f15545a ? 1 : 0);
        float f = aVar.b;
        boolean z = true;
        if (f == -1.0f) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (objArr == null) {
            mediaController2.setVolume(f);
        }
        float f2 = aVar.c;
        if (f2 != -1.0f) {
            z = false;
        }
        if (!z) {
            mediaController2.setPlaybackSpeed(f2);
        }
        Lazy lazy = sessionPlayerWrapper.n;
        mediaController2.removeListener((Player.Listener) lazy.getValue());
        mediaController2.addListener((Player.Listener) lazy.getValue());
        Surface surface = sessionPlayerWrapper.g;
        if (surface != null) {
            sessionPlayerWrapper.h(surface);
        }
        sessionPlayerWrapper.h = null;
    }
}
