package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Player;
import androidx.media3.common.text.CueGroup;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.MediaSession;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import com.oplus.tbl.exoplayer2.util.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ib5 implements DefaultMediaNotificationProvider.NotificationIdProvider, Bundleable.Creator, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5414a;

    public /* synthetic */ ib5(int i) {
        this.f5414a = i;
    }

    @Override // com.oplus.tbl.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmSessionAcquired();
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f5414a) {
            case 0:
                return Player.PositionInfo.fromBundle(bundle);
            default:
                return CueGroup.fromBundle(bundle);
        }
    }

    @Override // androidx.media3.session.DefaultMediaNotificationProvider.NotificationIdProvider
    public int getNotificationId(MediaSession mediaSession) {
        return DefaultMediaNotificationProvider.Builder.lambda$setNotificationId$1(this.f5414a, mediaSession);
    }
}
