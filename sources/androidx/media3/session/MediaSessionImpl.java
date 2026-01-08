package androidx.media3.session;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import androidx.annotation.FloatRange;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaSession;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.SequencedFutureManager;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MediaSessionImpl {
    private static final long DEFAULT_SESSION_POSITION_UPDATE_DELAY_MS = 3000;
    public static final String TAG = "MSImplBase";
    private static final String WRONG_THREAD_ERROR_MESSAGE = "Player callback method is called from a wrong thread. See javadoc of MediaSession for details.";
    @GuardedBy("STATIC_LOCK")
    private static boolean componentNamesInitialized = false;
    @Nullable
    @GuardedBy("STATIC_LOCK")
    private static ComponentName serviceComponentName;
    private final Handler applicationHandler;
    private final BitmapLoader bitmapLoader;
    @Nullable
    private final BroadcastReceiver broadcastReceiver;
    @Nullable
    @GuardedBy("lock")
    private MediaSessionServiceLegacyStub browserServiceLegacyStub;
    private final MediaSession.Callback callback;
    @GuardedBy("lock")
    private boolean closed;
    private final Context context;
    private final MediaSession instance;
    private final PendingIntent mediaButtonIntent;
    @Nullable
    private MediaSession.Listener mediaSessionListener;
    private final PlayerInfoChangedHandler onPlayerInfoChangedHandler;
    private final Runnable periodicSessionPositionInfoUpdateRunnable;
    @Nullable
    private PlayerListener playerListener;
    private PlayerWrapper playerWrapper;
    @Nullable
    private final PendingIntent sessionActivity;
    private final String sessionId;
    private final MediaSessionLegacyStub sessionLegacyStub;
    private long sessionPositionUpdateDelayMs;
    private final MediaSessionStub sessionStub;
    private final SessionToken sessionToken;
    private final Uri sessionUri;
    private static final Object STATIC_LOCK = new Object();
    private static final SessionResult RESULT_WHEN_CLOSED = new SessionResult(1);
    protected final Object lock = new Object();
    private PlayerInfo playerInfo = PlayerInfo.DEFAULT;

    /* loaded from: classes.dex */
    public final class MediaButtonReceiver extends BroadcastReceiver {
        private MediaButtonReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            KeyEvent keyEvent;
            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) && Util.areEqual(intent.getData(), MediaSessionImpl.this.sessionUri) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                MediaSessionImpl.this.getSessionCompat().getController().dispatchMediaButtonEvent(keyEvent);
            }
        }
    }

    /* loaded from: classes.dex */
    public class PlayerInfoChangedHandler extends Handler {
        private static final int MSG_PLAYER_INFO_CHANGED = 1;
        private boolean excludeTimeline = true;
        private boolean excludeTracks = true;

        public PlayerInfoChangedHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                MediaSessionImpl mediaSessionImpl = MediaSessionImpl.this;
                mediaSessionImpl.playerInfo = mediaSessionImpl.playerInfo.copyWithTimelineAndSessionPositionInfo(MediaSessionImpl.this.getPlayerWrapper().getCurrentTimelineWithCommandCheck(), MediaSessionImpl.this.getPlayerWrapper().createSessionPositionInfoForBundling());
                MediaSessionImpl mediaSessionImpl2 = MediaSessionImpl.this;
                mediaSessionImpl2.dispatchOnPlayerInfoChanged(mediaSessionImpl2.playerInfo, this.excludeTimeline, this.excludeTracks);
                this.excludeTimeline = true;
                this.excludeTracks = true;
                return;
            }
            throw new IllegalStateException("Invalid message what=" + message.what);
        }

        public void sendPlayerInfoChangedMessage(boolean z, boolean z2) {
            boolean z3;
            boolean z4 = false;
            if (!this.excludeTimeline || !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.excludeTimeline = z3;
            if (this.excludeTracks && z2) {
                z4 = true;
            }
            this.excludeTracks = z4;
            if (!MediaSessionImpl.this.onPlayerInfoChangedHandler.hasMessages(1)) {
                MediaSessionImpl.this.onPlayerInfoChangedHandler.sendEmptyMessage(1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class PlayerListener implements Player.Listener {
        private final WeakReference<PlayerWrapper> player;
        private final WeakReference<MediaSessionImpl> session;

        public PlayerListener(MediaSessionImpl mediaSessionImpl, PlayerWrapper playerWrapper) {
            this.session = new WeakReference<>(mediaSessionImpl);
            this.player = new WeakReference<>(playerWrapper);
        }

        @Nullable
        private MediaSessionImpl getSession() {
            return this.session.get();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$onAvailableCommandsChanged$21(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerCb controllerCb, int i) {
            controllerCb.onDeviceInfoChanged(i, mediaSessionImpl.playerInfo.deviceInfo);
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$onPlaybackStateChanged$4(int i, PlayerWrapper playerWrapper, MediaSession.ControllerCb controllerCb, int i2) {
            controllerCb.onPlaybackStateChanged(i2, i, playerWrapper.getPlayerError());
        }

        @Override // androidx.media3.common.Player.Listener
        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithAudioAttributes(audioAttributes);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new p2(audioAttributes));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onAvailableCommandsChanged(Player.Commands commands) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, !commands.contains(30));
                    session.dispatchRemoteControllerTaskWithoutReturn(new q6(commands));
                    session.dispatchRemoteControllerTaskToLegacyStub(new w2(session));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onCues(CueGroup cueGroup) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = new PlayerInfo.Builder(session.playerInfo).setCues(cueGroup).build();
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithDeviceInfo(deviceInfo);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new y3(deviceInfo));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onDeviceVolumeChanged(int i, boolean z) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithDeviceVolume(i, z);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new y6(i, z));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsLoadingChanged(boolean z) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithIsLoading(z);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new s6(z));
                    session.schedulePeriodicSessionPositionInfoChanges();
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onIsPlayingChanged(boolean z) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithIsPlaying(z);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new o6(z));
                    session.schedulePeriodicSessionPositionInfoChanges();
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMaxSeekToPreviousPositionChanged(long j) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithMaxSeekToPreviousPositionMs(j);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMediaItemTransition(@Nullable MediaItem mediaItem, int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithMediaItemTransitionReason(i);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new u6(mediaItem, i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithMediaMetadata(mediaMetadata);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new x6(mediaMetadata));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithPlayWhenReady(z, i, session.playerInfo.playbackSuppressionReason);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new w6(z, i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithPlaybackParameters(playbackParameters);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new n0(playbackParameters));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackStateChanged(int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                PlayerWrapper playerWrapper = this.player.get();
                if (playerWrapper != null) {
                    session.playerInfo = session.playerInfo.copyWithPlaybackState(i, playerWrapper.getPlayerError());
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new t6(i, playerWrapper));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackSuppressionReasonChanged(int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithPlayWhenReady(session.playerInfo.playWhenReady, session.playerInfo.playWhenReadyChangedReason, i);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new n6(i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayerError(PlaybackException playbackException) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithPlayerError(playbackException);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new h2(playbackException));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                session.playerInfo = session.playerInfo.copyWithPlaylistMetadata(mediaMetadata);
                session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                session.dispatchRemoteControllerTaskToLegacyStub(new y0(mediaMetadata));
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithPositionInfos(positionInfo, positionInfo2, i);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new r4(positionInfo, positionInfo2, i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onRenderedFirstFrame() {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                session.dispatchRemoteControllerTaskWithoutReturn(new v6());
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onRepeatModeChanged(int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithRepeatMode(i);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new p6(i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSeekBackIncrementChanged(long j) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithSeekBackIncrement(j);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new z6(j));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onSeekForwardIncrementChanged(long j) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithSeekForwardIncrement(j);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new l6(j));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onShuffleModeEnabledChanged(boolean z) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithShuffleModeEnabled(z);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new b7(z));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTimelineChanged(Timeline timeline, int i) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                PlayerWrapper playerWrapper = this.player.get();
                if (playerWrapper != null) {
                    session.playerInfo = session.playerInfo.copyWithTimelineAndSessionPositionInfo(timeline, playerWrapper.createSessionPositionInfoForBundling());
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, true);
                    session.dispatchRemoteControllerTaskToLegacyStub(new y(timeline, i));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithTrackSelectionParameters(trackSelectionParameters);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    session.dispatchRemoteControllerTaskWithoutReturn(new r6(trackSelectionParameters));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onTracksChanged(Tracks tracks) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                if (this.player.get() != null) {
                    session.playerInfo = session.playerInfo.copyWithCurrentTracks(tracks);
                    session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, false);
                    session.dispatchRemoteControllerTaskWithoutReturn(new a7(tracks));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onVideoSizeChanged(VideoSize videoSize) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                session.playerInfo = session.playerInfo.copyWithVideoSize(videoSize);
                session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                session.dispatchRemoteControllerTaskToLegacyStub(new u2(videoSize));
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public void onVolumeChanged(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            MediaSessionImpl session = getSession();
            if (session != null) {
                session.verifyApplicationThread();
                session.playerInfo = session.playerInfo.copyWithVolume(f);
                session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                session.dispatchRemoteControllerTaskToLegacyStub(new m6(f));
            }
        }
    }

    /* loaded from: classes.dex */
    public interface RemoteControllerTask {
        void run(MediaSession.ControllerCb controllerCb, int i);
    }

    public MediaSessionImpl(MediaSession mediaSession, Context context, String str, Player player, @Nullable PendingIntent pendingIntent, MediaSession.Callback callback, Bundle bundle, BitmapLoader bitmapLoader) {
        ComponentName componentName;
        int i;
        this.context = context;
        this.instance = mediaSession;
        MediaSessionStub mediaSessionStub = new MediaSessionStub(this);
        this.sessionStub = mediaSessionStub;
        this.sessionActivity = pendingIntent;
        Handler handler = new Handler(player.getApplicationLooper());
        this.applicationHandler = handler;
        this.callback = callback;
        this.bitmapLoader = bitmapLoader;
        this.onPlayerInfoChangedHandler = new PlayerInfoChangedHandler(player.getApplicationLooper());
        this.sessionId = str;
        Uri build = new Uri.Builder().scheme(MediaSessionImpl.class.getName()).appendPath(str).appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.sessionUri = build;
        this.sessionToken = new SessionToken(Process.myUid(), 0, MediaLibraryInfo.VERSION_INT, 1, context.getPackageName(), mediaSessionStub, bundle);
        synchronized (STATIC_LOCK) {
            if (!componentNamesInitialized) {
                ComponentName serviceComponentByAction = getServiceComponentByAction(context, MediaLibraryService.SERVICE_INTERFACE);
                serviceComponentName = serviceComponentByAction;
                if (serviceComponentByAction == null) {
                    serviceComponentName = getServiceComponentByAction(context, MediaSessionService.SERVICE_INTERFACE);
                }
                componentNamesInitialized = true;
            }
            componentName = serviceComponentName;
        }
        int i2 = Util.SDK_INT;
        if (i2 >= 31) {
            i = CastModeFlagInfo.MODE_SINGLE_APP_CAST;
        } else {
            i = 0;
        }
        if (componentName == null) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", build);
            intent.setPackage(context.getPackageName());
            this.mediaButtonIntent = PendingIntent.getBroadcast(context, 0, intent, i);
            componentName = new ComponentName(context, context.getClass());
            MediaButtonReceiver mediaButtonReceiver = new MediaButtonReceiver();
            this.broadcastReceiver = mediaButtonReceiver;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme((String) Util.castNonNull(build.getScheme()));
            Util.registerReceiverNotExported(context, mediaButtonReceiver, intentFilter);
        } else {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", build);
            intent2.setComponent(componentName);
            if (i2 >= 26) {
                this.mediaButtonIntent = PendingIntent.getForegroundService(context, 0, intent2, i);
            } else {
                this.mediaButtonIntent = PendingIntent.getService(context, 0, intent2, i);
            }
            this.broadcastReceiver = null;
        }
        this.sessionLegacyStub = new MediaSessionLegacyStub(this, componentName, this.mediaButtonIntent, handler);
        PlayerWrapper playerWrapper = new PlayerWrapper(player);
        this.playerWrapper = playerWrapper;
        Util.postOrRun(handler, new Runnable(playerWrapper) { // from class: androidx.media3.session.e6
            public final /* synthetic */ PlayerWrapper b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionImpl.this.setPlayerInternal(null, this.b);
            }
        });
        this.sessionPositionUpdateDelayMs = 3000;
        this.periodicSessionPositionInfoUpdateRunnable = new Runnable() { // from class: androidx.media3.session.f6
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionImpl.this.notifyPeriodicSessionPositionInfoChangesOnHandler();
            }
        };
        Util.postOrRun(handler, new g6(this, 0));
    }

    private void dispatchOnPeriodicSessionPositionInfoChanged(SessionPositionInfo sessionPositionInfo) {
        ConnectedControllersManager<IBinder> connectedControllersManager = this.sessionStub.getConnectedControllersManager();
        ImmutableList<MediaSession.ControllerInfo> connectedControllers = this.sessionStub.getConnectedControllersManager().getConnectedControllers();
        for (int i = 0; i < connectedControllers.size(); i++) {
            MediaSession.ControllerInfo controllerInfo = connectedControllers.get(i);
            dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new RemoteControllerTask(connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 16), connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 17)) { // from class: androidx.media3.session.h6
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
                public final void run(MediaSession.ControllerCb controllerCb, int i2) {
                    controllerCb.onPeriodicSessionPositionInfoChanged(i2, SessionPositionInfo.this, this.b, this.c);
                }
            });
        }
        try {
            this.sessionLegacyStub.getControllerLegacyCbForBroadcast().onPeriodicSessionPositionInfoChanged(0, sessionPositionInfo, true, true);
        } catch (RemoteException e) {
            Log.e(TAG, "Exception in using media1 API", e);
        }
    }

    /* access modifiers changed from: private */
    public void dispatchOnPlayerInfoChanged(PlayerInfo playerInfo, boolean z, boolean z2) {
        int i;
        ImmutableList<MediaSession.ControllerInfo> connectedControllers = this.sessionStub.getConnectedControllersManager().getConnectedControllers();
        for (int i2 = 0; i2 < connectedControllers.size(); i2++) {
            MediaSession.ControllerInfo controllerInfo = connectedControllers.get(i2);
            try {
                ConnectedControllersManager<IBinder> connectedControllersManager = this.sessionStub.getConnectedControllersManager();
                SequencedFutureManager sequencedFutureManager = connectedControllersManager.getSequencedFutureManager(controllerInfo);
                if (sequencedFutureManager != null) {
                    i = sequencedFutureManager.obtainNextSequenceNumber();
                } else if (isConnected(controllerInfo)) {
                    i = 0;
                } else {
                    return;
                }
                ((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).onPlayerInfoChanged(i, playerInfo, MediaUtils.intersect(connectedControllersManager.getAvailablePlayerCommands(controllerInfo), getPlayerWrapper().getAvailableCommands()), z, z2, controllerInfo.getInterfaceVersion());
            } catch (DeadObjectException unused) {
                onDeadObjectException(controllerInfo);
            } catch (RemoteException e) {
                Log.w(TAG, "Exception in " + controllerInfo.toString(), e);
            }
        }
    }

    private ListenableFuture<SessionResult> dispatchRemoteControllerTask(MediaSession.ControllerInfo controllerInfo, RemoteControllerTask remoteControllerTask) {
        int i;
        SequencedFutureManager.SequencedFuture sequencedFuture;
        try {
            SequencedFutureManager sequencedFutureManager = this.sessionStub.getConnectedControllersManager().getSequencedFutureManager(controllerInfo);
            if (sequencedFutureManager != null) {
                SequencedFutureManager.SequencedFuture createSequencedFuture = sequencedFutureManager.createSequencedFuture(RESULT_WHEN_CLOSED);
                i = createSequencedFuture.getSequenceNumber();
                sequencedFuture = createSequencedFuture;
            } else if (!isConnected(controllerInfo)) {
                return Futures.immediateFuture(new SessionResult(-100));
            } else {
                i = 0;
                sequencedFuture = Futures.immediateFuture(new SessionResult(0));
            }
            MediaSession.ControllerCb controllerCb = controllerInfo.getControllerCb();
            if (controllerCb != null) {
                remoteControllerTask.run(controllerCb, i);
            }
            return sequencedFuture;
        } catch (DeadObjectException unused) {
            onDeadObjectException(controllerInfo);
            return Futures.immediateFuture(new SessionResult(-100));
        } catch (RemoteException e) {
            Log.w(TAG, "Exception in " + controllerInfo.toString(), e);
            return Futures.immediateFuture(new SessionResult(-1));
        }
    }

    /* access modifiers changed from: private */
    public void dispatchRemoteControllerTaskToLegacyStub(RemoteControllerTask remoteControllerTask) {
        try {
            remoteControllerTask.run(this.sessionLegacyStub.getControllerLegacyCbForBroadcast(), 0);
        } catch (RemoteException e) {
            Log.e(TAG, "Exception in using media1 API", e);
        }
    }

    @Nullable
    private static ComponentName getServiceComponentByAction(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2() {
        PlayerListener playerListener = this.playerListener;
        if (playerListener != null) {
            this.playerWrapper.removeListener(playerListener);
        }
    }

    /* access modifiers changed from: private */
    public void notifyPeriodicSessionPositionInfoChangesOnHandler() {
        synchronized (this.lock) {
            if (!this.closed) {
                dispatchOnPeriodicSessionPositionInfoChanged(this.playerWrapper.createSessionPositionInfoForBundling());
                schedulePeriodicSessionPositionInfoChanges();
            }
        }
    }

    private void onDeadObjectException(MediaSession.ControllerInfo controllerInfo) {
        this.sessionStub.getConnectedControllersManager().removeController(controllerInfo);
    }

    /* access modifiers changed from: private */
    public void schedulePeriodicSessionPositionInfoChanges() {
        this.applicationHandler.removeCallbacks(this.periodicSessionPositionInfoUpdateRunnable);
        if (this.sessionPositionUpdateDelayMs <= 0) {
            return;
        }
        if (this.playerWrapper.isPlaying() || this.playerWrapper.isLoading()) {
            this.applicationHandler.postDelayed(this.periodicSessionPositionInfoUpdateRunnable, this.sessionPositionUpdateDelayMs);
        }
    }

    /* access modifiers changed from: private */
    public void setPlayerInternal(@Nullable PlayerWrapper playerWrapper, PlayerWrapper playerWrapper2) {
        this.playerWrapper = playerWrapper2;
        if (playerWrapper != null) {
            playerWrapper.removeListener((Player.Listener) Assertions.checkStateNotNull(this.playerListener));
        }
        PlayerListener playerListener = new PlayerListener(this, playerWrapper2);
        playerWrapper2.addListener(playerListener);
        this.playerListener = playerListener;
        dispatchRemoteControllerTaskToLegacyStub(new RemoteControllerTask(playerWrapper2) { // from class: androidx.media3.session.k6
            public final /* synthetic */ PlayerWrapper b;

            {
                this.b = r2;
            }

            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i) {
                controllerCb.onPlayerChanged(i, PlayerWrapper.this, this.b);
            }
        });
        if (playerWrapper == null) {
            this.sessionLegacyStub.start();
        }
        this.playerInfo = playerWrapper2.createPlayerInfoForBundling();
        this.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, false);
    }

    /* access modifiers changed from: private */
    public void verifyApplicationThread() {
        if (Looper.myLooper() != this.applicationHandler.getLooper()) {
            throw new IllegalStateException(WRONG_THREAD_ERROR_MESSAGE);
        }
    }

    public void broadcastCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        dispatchRemoteControllerTaskWithoutReturn(new r3(sessionCommand, bundle));
    }

    public void clearMediaSessionListener() {
        this.mediaSessionListener = null;
    }

    public void connectFromService(IMediaController iMediaController, int i, int i2, String str, int i3, int i4, Bundle bundle) {
        this.sessionStub.connect(iMediaController, i, i2, str, i3, i4, (Bundle) Assertions.checkStateNotNull(bundle));
    }

    public MediaSessionServiceLegacyStub createLegacyBrowserService(MediaSessionCompat.Token token) {
        MediaSessionServiceLegacyStub mediaSessionServiceLegacyStub = new MediaSessionServiceLegacyStub(this);
        mediaSessionServiceLegacyStub.initialize(token);
        return mediaSessionServiceLegacyStub;
    }

    public void dispatchRemoteControllerTaskWithoutReturn(RemoteControllerTask remoteControllerTask) {
        ImmutableList<MediaSession.ControllerInfo> connectedControllers = this.sessionStub.getConnectedControllersManager().getConnectedControllers();
        for (int i = 0; i < connectedControllers.size(); i++) {
            dispatchRemoteControllerTaskWithoutReturn(connectedControllers.get(i), remoteControllerTask);
        }
        try {
            remoteControllerTask.run(this.sessionLegacyStub.getControllerLegacyCbForBroadcast(), 0);
        } catch (RemoteException e) {
            Log.e(TAG, "Exception in using media1 API", e);
        }
    }

    public Handler getApplicationHandler() {
        return this.applicationHandler;
    }

    public BitmapLoader getBitmapLoader() {
        return this.bitmapLoader;
    }

    public List<MediaSession.ControllerInfo> getConnectedControllers() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.sessionStub.getConnectedControllersManager().getConnectedControllers());
        arrayList.addAll(this.sessionLegacyStub.getConnectedControllersManager().getConnectedControllers());
        return arrayList;
    }

    public Context getContext() {
        return this.context;
    }

    public String getId() {
        return this.sessionId;
    }

    @Nullable
    public MediaSessionServiceLegacyStub getLegacyBrowserService() {
        MediaSessionServiceLegacyStub mediaSessionServiceLegacyStub;
        synchronized (this.lock) {
            mediaSessionServiceLegacyStub = this.browserServiceLegacyStub;
        }
        return mediaSessionServiceLegacyStub;
    }

    public IBinder getLegacyBrowserServiceBinder() {
        MediaSessionServiceLegacyStub mediaSessionServiceLegacyStub;
        synchronized (this.lock) {
            if (this.browserServiceLegacyStub == null) {
                this.browserServiceLegacyStub = createLegacyBrowserService(this.instance.getSessionCompat().getSessionToken());
            }
            mediaSessionServiceLegacyStub = this.browserServiceLegacyStub;
        }
        return mediaSessionServiceLegacyStub.onBind(new Intent(MediaBrowserServiceCompat.SERVICE_INTERFACE));
    }

    public PlayerWrapper getPlayerWrapper() {
        return this.playerWrapper;
    }

    @Nullable
    public PendingIntent getSessionActivity() {
        return this.sessionActivity;
    }

    public MediaSessionCompat getSessionCompat() {
        return this.sessionLegacyStub.getSessionCompat();
    }

    public SessionToken getToken() {
        return this.sessionToken;
    }

    public Uri getUri() {
        return this.sessionUri;
    }

    public boolean isConnected(MediaSession.ControllerInfo controllerInfo) {
        if (this.sessionStub.getConnectedControllersManager().isConnected(controllerInfo) || this.sessionLegacyStub.getConnectedControllersManager().isConnected(controllerInfo)) {
            return true;
        }
        return false;
    }

    public boolean isReleased() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed;
        }
        return z;
    }

    public ListenableFuture<List<MediaItem>> onAddMediaItemsOnHandler(MediaSession.ControllerInfo controllerInfo, List<MediaItem> list) {
        return (ListenableFuture) Assertions.checkNotNull(this.callback.onAddMediaItems(this.instance, controllerInfo, list), "onAddMediaItems must return a non-null future");
    }

    public MediaSession.ConnectionResult onConnectOnHandler(MediaSession.ControllerInfo controllerInfo) {
        return (MediaSession.ConnectionResult) Assertions.checkNotNull(this.callback.onConnect(this.instance, controllerInfo), "onConnect must return non-null future");
    }

    public ListenableFuture<SessionResult> onCustomCommandOnHandler(MediaSession.ControllerInfo controllerInfo, SessionCommand sessionCommand, Bundle bundle) {
        return (ListenableFuture) Assertions.checkNotNull(this.callback.onCustomCommand(this.instance, controllerInfo, sessionCommand, bundle), "onCustomCommandOnHandler must return non-null future");
    }

    public void onDisconnectedOnHandler(MediaSession.ControllerInfo controllerInfo) {
        this.callback.onDisconnected(this.instance, controllerInfo);
    }

    public void onNotificationRefreshRequired() {
        MediaSession.Listener listener = this.mediaSessionListener;
        if (listener != null) {
            listener.onNotificationRefreshRequired(this.instance);
        }
    }

    public boolean onPlayRequested() {
        MediaSession.Listener listener = this.mediaSessionListener;
        if (listener != null) {
            return listener.onPlayRequested(this.instance);
        }
        return true;
    }

    public int onPlayerCommandRequestOnHandler(MediaSession.ControllerInfo controllerInfo, int i) {
        return this.callback.onPlayerCommandRequest(this.instance, controllerInfo, i);
    }

    public void onPostConnectOnHandler(MediaSession.ControllerInfo controllerInfo) {
        this.callback.onPostConnect(this.instance, controllerInfo);
    }

    public ListenableFuture<MediaSession.MediaItemsWithStartPosition> onSetMediaItemsOnHandler(MediaSession.ControllerInfo controllerInfo, List<MediaItem> list, int i, long j) {
        return (ListenableFuture) Assertions.checkNotNull(this.callback.onSetMediaItems(this.instance, controllerInfo, list, i, j), "onSetMediaItems must return a non-null future");
    }

    public ListenableFuture<SessionResult> onSetRatingOnHandler(MediaSession.ControllerInfo controllerInfo, String str, Rating rating) {
        return (ListenableFuture) Assertions.checkNotNull(this.callback.onSetRating(this.instance, controllerInfo, str, rating), "onSetRating must return non-null future");
    }

    public void release() {
        synchronized (this.lock) {
            if (!this.closed) {
                this.closed = true;
                this.applicationHandler.removeCallbacksAndMessages(null);
                try {
                    Util.postOrRun(this.applicationHandler, new Runnable() { // from class: androidx.media3.session.i6
                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaSessionImpl.this.lambda$release$2();
                        }
                    });
                } catch (Exception e) {
                    Log.w(TAG, "Exception thrown while closing", e);
                }
                this.sessionLegacyStub.release();
                this.mediaButtonIntent.cancel();
                BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
                if (broadcastReceiver != null) {
                    this.context.unregisterReceiver(broadcastReceiver);
                }
                this.sessionStub.release();
            }
        }
    }

    public ListenableFuture<SessionResult> sendCustomCommand(MediaSession.ControllerInfo controllerInfo, SessionCommand sessionCommand, Bundle bundle) {
        return dispatchRemoteControllerTask(controllerInfo, new d6(sessionCommand, bundle));
    }

    public void setAvailableCommands(MediaSession.ControllerInfo controllerInfo, SessionCommands sessionCommands, Player.Commands commands) {
        if (this.sessionStub.getConnectedControllersManager().isConnected(controllerInfo)) {
            this.sessionStub.getConnectedControllersManager().updateCommandsFromSession(controllerInfo, sessionCommands, commands);
            dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new RemoteControllerTask(commands) { // from class: androidx.media3.session.j6
                public final /* synthetic */ Player.Commands b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
                public final void run(MediaSession.ControllerCb controllerCb, int i) {
                    controllerCb.onAvailableCommandsChangedFromSession(i, SessionCommands.this, this.b);
                }
            });
            this.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, false);
            return;
        }
        this.sessionLegacyStub.getConnectedControllersManager().updateCommandsFromSession(controllerInfo, sessionCommands, commands);
    }

    public ListenableFuture<SessionResult> setCustomLayout(MediaSession.ControllerInfo controllerInfo, List<CommandButton> list) {
        return dispatchRemoteControllerTask(controllerInfo, new h4(list));
    }

    public void setLegacyControllerConnectionTimeoutMs(long j) {
        this.sessionLegacyStub.setLegacyControllerDisconnectTimeoutMs(j);
    }

    public void setMediaSessionListener(MediaSession.Listener listener) {
        this.mediaSessionListener = listener;
    }

    public void setPlayer(Player player) {
        if (player != this.playerWrapper.getWrappedPlayer()) {
            setPlayerInternal(this.playerWrapper, new PlayerWrapper(player));
        }
    }

    public void setSessionExtras(Bundle bundle) {
        dispatchRemoteControllerTaskWithoutReturn(new s3(bundle));
    }

    public void setSessionPositionUpdateDelayMsOnHandler(long j) {
        verifyApplicationThread();
        this.sessionPositionUpdateDelayMs = j;
        schedulePeriodicSessionPositionInfoChanges();
    }

    public void setCustomLayout(List<CommandButton> list) {
        this.playerWrapper.setCustomLayout(ImmutableList.copyOf((Collection) list));
        dispatchRemoteControllerTaskWithoutReturn(new x1(list));
    }

    public void setSessionExtras(MediaSession.ControllerInfo controllerInfo, Bundle bundle) {
        if (this.sessionStub.getConnectedControllersManager().isConnected(controllerInfo)) {
            dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new s1(bundle));
        }
    }

    public ListenableFuture<SessionResult> onSetRatingOnHandler(MediaSession.ControllerInfo controllerInfo, Rating rating) {
        return (ListenableFuture) Assertions.checkNotNull(this.callback.onSetRating(this.instance, controllerInfo, rating), "onSetRating must return non-null future");
    }

    public void dispatchRemoteControllerTaskWithoutReturn(MediaSession.ControllerInfo controllerInfo, RemoteControllerTask remoteControllerTask) {
        int i;
        try {
            SequencedFutureManager sequencedFutureManager = this.sessionStub.getConnectedControllersManager().getSequencedFutureManager(controllerInfo);
            if (sequencedFutureManager != null) {
                i = sequencedFutureManager.obtainNextSequenceNumber();
            } else if (isConnected(controllerInfo)) {
                i = 0;
            } else {
                return;
            }
            MediaSession.ControllerCb controllerCb = controllerInfo.getControllerCb();
            if (controllerCb != null) {
                remoteControllerTask.run(controllerCb, i);
            }
        } catch (DeadObjectException unused) {
            onDeadObjectException(controllerInfo);
        } catch (RemoteException e) {
            Log.w(TAG, "Exception in " + controllerInfo.toString(), e);
        }
    }
}
