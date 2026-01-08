package com.oplus.gallery.standard_lib.codec.player.adapter;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.Player;
import androidx.media3.session.MediaController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class g extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SessionPlayerWrapper f15551a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(SessionPlayerWrapper sessionPlayerWrapper, Looper looper) {
        super(looper);
        this.f15551a = sessionPlayerWrapper;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long j;
        Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i = message.what;
        SessionPlayerWrapper sessionPlayerWrapper = this.f15551a;
        if (i == 10) {
            if (sessionPlayerWrapper.isPlaying()) {
                MediaController mediaController = sessionPlayerWrapper.m;
                if (mediaController != null) {
                    j = mediaController.getCurrentPosition();
                } else {
                    j = 0;
                }
                sessionPlayerWrapper.b.f15546a = j;
            }
            sendEmptyMessageDelayed(10, 15);
        } else if (i == 12) {
            ((Player.Listener) sessionPlayerWrapper.n.getValue()).onRenderedFirstFrame();
        }
    }
}
