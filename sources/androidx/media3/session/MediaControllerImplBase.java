package androidx.media3.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaBrowserCompat;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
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
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.IMediaSessionService;
import androidx.media3.session.MediaController;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.SequencedFutureManager;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.aiunit.vision.vic;
import com.oplus.aiunit.vision.wic;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class MediaControllerImplBase implements MediaController.MediaControllerImpl {
    private static final long RELEASE_TIMEOUT_MS;
    public static final String TAG;
    @Nullable
    private SessionToken connectedToken;
    private final Bundle connectionHints;
    private final Context context;
    private long currentPositionMs;
    private final FlushCommandQueueHandler flushCommandQueueHandler;
    @Nullable
    private IMediaSession iSession;
    private final MediaController instance;
    private Player.Commands intersectedPlayerCommands;
    private long lastSetPlayWhenReadyCalledTimeMs;
    private final ListenerSet<Player.Listener> listeners;
    @Nullable
    private PlayerInfo.BundlingExclusions pendingBundlingExclusions;
    @Nullable
    private PlayerInfo pendingPlayerInfo;
    private Player.Commands playerCommandsFromPlayer;
    private Player.Commands playerCommandsFromSession;
    private boolean released;
    @Nullable
    private SessionServiceConnection serviceConnection;
    @Nullable
    private PendingIntent sessionActivity;
    private final SessionToken token;
    @Nullable
    private Surface videoSurface;
    @Nullable
    private SurfaceHolder videoSurfaceHolder;
    @Nullable
    private TextureView videoTextureView;
    private PlayerInfo playerInfo = PlayerInfo.DEFAULT;
    private Size surfaceSize = Size.UNKNOWN;
    private SessionCommands sessionCommands = SessionCommands.EMPTY;
    protected final SequencedFutureManager sequencedFutureManager = new SequencedFutureManager();
    protected final MediaControllerStub controllerStub = new MediaControllerStub(this);
    private final ArraySet<Integer> pendingMaskingSequencedFutureNumbers = new ArraySet<>();
    private final IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.media3.session.j2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            MediaControllerImplBase.this.lambda$new$1();
        }
    };
    private final SurfaceCallback surfaceCallback = new SurfaceCallback();

    /* loaded from: classes.dex */
    public class FlushCommandQueueHandler {
        private static final int MSG_FLUSH_COMMAND_QUEUE;
        private final Handler handler;

        public FlushCommandQueueHandler(Looper looper) {
            MediaControllerImplBase.this = r2;
            this.handler = new Handler(looper, new m3(this));
        }

        private void flushCommandQueue() {
            try {
                MediaControllerImplBase.this.iSession.flushCommandQueue(MediaControllerImplBase.this.controllerStub);
            } catch (RemoteException unused) {
                Log.w(MediaControllerImplBase.TAG, "Error in sending flushCommandQueue");
            }
        }

        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                flushCommandQueue();
            }
            return true;
        }

        public void release() {
            if (this.handler.hasMessages(1)) {
                flushCommandQueue();
            }
            this.handler.removeCallbacksAndMessages(null);
        }

        public void sendFlushCommandQueueMessage() {
            if (MediaControllerImplBase.this.iSession != null && !this.handler.hasMessages(1)) {
                this.handler.sendEmptyMessage(1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class PeriodInfo {
        private final int index;
        private final long periodPositionUs;

        public PeriodInfo(int i, long j) {
            this.index = i;
            this.periodPositionUs = j;
        }
    }

    /* loaded from: classes.dex */
    public interface RemoteSessionTask {
        void run(IMediaSession iMediaSession, int i);
    }

    /* loaded from: classes.dex */
    public class SessionServiceConnection implements ServiceConnection {
        private final Bundle connectionHints;

        public SessionServiceConnection(Bundle bundle) {
            MediaControllerImplBase.this = r1;
            this.connectionHints = bundle;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            MediaController instance = MediaControllerImplBase.this.getInstance();
            MediaController instance2 = MediaControllerImplBase.this.getInstance();
            Objects.requireNonNull(instance2);
            instance.runOnApplicationLooper(new vic(instance2));
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (!MediaControllerImplBase.this.token.getPackageName().equals(componentName.getPackageName())) {
                    Log.e(MediaControllerImplBase.TAG, "Expected connection to " + MediaControllerImplBase.this.token.getPackageName() + " but is connected to " + componentName);
                    return;
                }
                IMediaSessionService asInterface = IMediaSessionService.Stub.asInterface(iBinder);
                if (asInterface == null) {
                    Log.e(MediaControllerImplBase.TAG, "Service interface is missing.");
                    return;
                }
                asInterface.connect(MediaControllerImplBase.this.controllerStub, new ConnectionRequest(MediaControllerImplBase.this.getContext().getPackageName(), Process.myPid(), this.connectionHints).toBundle());
            } catch (RemoteException unused) {
                Log.w(MediaControllerImplBase.TAG, "Service " + componentName + " has died prematurely");
            } finally {
                MediaController instance = MediaControllerImplBase.this.getInstance();
                MediaController instance2 = MediaControllerImplBase.this.getInstance();
                Objects.requireNonNull(instance2);
                instance.runOnApplicationLooper(new vic(instance2));
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MediaController instance = MediaControllerImplBase.this.getInstance();
            MediaController instance2 = MediaControllerImplBase.this.getInstance();
            Objects.requireNonNull(instance2);
            instance.runOnApplicationLooper(new vic(instance2));
        }
    }

    public MediaControllerImplBase(Context context, MediaController mediaController, SessionToken sessionToken, Bundle bundle, Looper looper) {
        Player.Commands commands = Player.Commands.EMPTY;
        this.playerCommandsFromSession = commands;
        this.playerCommandsFromPlayer = commands;
        this.intersectedPlayerCommands = commands;
        this.listeners = new ListenerSet<>(looper, Clock.DEFAULT, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.session.i2
            @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
            public final void invoke(Object obj, FlagSet flagSet) {
                MediaControllerImplBase.this.lambda$new$0((Player.Listener) obj, flagSet);
            }
        });
        this.instance = mediaController;
        Assertions.checkNotNull(context, "context must not be null");
        Assertions.checkNotNull(sessionToken, "token must not be null");
        this.context = context;
        this.token = sessionToken;
        this.connectionHints = bundle;
        SessionServiceConnection sessionServiceConnection = null;
        this.serviceConnection = sessionToken.getType() != 0 ? new SessionServiceConnection(bundle) : sessionServiceConnection;
        this.flushCommandQueueHandler = new FlushCommandQueueHandler(looper);
        this.currentPositionMs = -9223372036854775807L;
        this.lastSetPlayWhenReadyCalledTimeMs = -9223372036854775807L;
    }

    private void addMediaItemsInternal(int i, List<MediaItem> list) {
        int i2;
        if (!list.isEmpty()) {
            int min = Math.min(i, this.playerInfo.timeline.getWindowCount());
            Timeline timeline = this.playerInfo.timeline;
            ArrayList arrayList = new ArrayList();
            List<Timeline.Period> arrayList2 = new ArrayList<>();
            int i3 = 0;
            for (int i4 = 0; i4 < timeline.getWindowCount(); i4++) {
                arrayList.add(timeline.getWindow(i4, new Timeline.Window()));
            }
            for (int i5 = 0; i5 < list.size(); i5++) {
                arrayList.add(i5 + min, createNewWindow(list.get(i5)));
            }
            rebuildPeriods(timeline, arrayList, arrayList2);
            Timeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
            if (this.playerInfo.timeline.isEmpty()) {
                i2 = 0;
            } else {
                int i6 = this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
                if (i6 >= min) {
                    i6 += list.size();
                }
                int i7 = this.playerInfo.sessionPositionInfo.positionInfo.periodIndex;
                if (i7 >= min) {
                    i7 += list.size();
                }
                i2 = i7;
                i3 = i6;
            }
            updatePlayerInfo(maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i3, i2, 5), 0, 1, false, 5, timeline.isEmpty(), 3);
        }
    }

    private void clearSurfacesAndCallbacks() {
        TextureView textureView = this.videoTextureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.videoTextureView = null;
        }
        SurfaceHolder surfaceHolder = this.videoSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.surfaceCallback);
            this.videoSurfaceHolder = null;
        }
        if (this.videoSurface != null) {
            this.videoSurface = null;
        }
    }

    private static int convertRepeatModeForNavigation(int i) {
        if (i == 1) {
            return 0;
        }
        return i;
    }

    private Timeline createMaskingTimeline(List<Timeline.Window> list, List<Timeline.Period> list2) {
        return new Timeline.RemotableTimeline(new ImmutableList.Builder().addAll((Iterable) list).build(), new ImmutableList.Builder().addAll((Iterable) list2).build(), MediaUtils.generateUnshuffledIndices(list.size()));
    }

    private static Timeline.Period createNewPeriod(int i) {
        return new Timeline.Period().set(null, null, i, -9223372036854775807L, 0, AdPlaybackState.NONE, true);
    }

    private static Timeline.Window createNewWindow(MediaItem mediaItem) {
        return new Timeline.Window().set(0, mediaItem, null, 0, 0, 0, true, false, null, 0, -9223372036854775807L, -1, -1, 0);
    }

    private ListenableFuture<SessionResult> dispatchRemoteSessionTask(@Nullable IMediaSession iMediaSession, RemoteSessionTask remoteSessionTask, boolean z) {
        if (iMediaSession == null) {
            return Futures.immediateFuture(new SessionResult(-4));
        }
        SequencedFutureManager.SequencedFuture createSequencedFuture = this.sequencedFutureManager.createSequencedFuture(new SessionResult(1));
        int sequenceNumber = createSequencedFuture.getSequenceNumber();
        if (z) {
            this.pendingMaskingSequencedFutureNumbers.add(Integer.valueOf(sequenceNumber));
        }
        try {
            remoteSessionTask.run(iMediaSession, sequenceNumber);
        } catch (RemoteException e) {
            Log.w(TAG, "Cannot connect to the service or the session is gone", e);
            this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(sequenceNumber));
            this.sequencedFutureManager.setFutureResult(sequenceNumber, new SessionResult(-100));
        }
        return createSequencedFuture;
    }

    private void dispatchRemoteSessionTaskWithPlayerCommand(RemoteSessionTask remoteSessionTask) {
        this.flushCommandQueueHandler.sendFlushCommandQueueMessage();
        dispatchRemoteSessionTask(this.iSession, remoteSessionTask, true);
    }

    public void dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(RemoteSessionTask remoteSessionTask) {
        ListenableFuture<SessionResult> dispatchRemoteSessionTask = dispatchRemoteSessionTask(this.iSession, remoteSessionTask, true);
        try {
            MediaUtils.getFutureResult(dispatchRemoteSessionTask, 3000);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        } catch (TimeoutException e2) {
            if (dispatchRemoteSessionTask instanceof SequencedFutureManager.SequencedFuture) {
                int sequenceNumber = ((SequencedFutureManager.SequencedFuture) dispatchRemoteSessionTask).getSequenceNumber();
                this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(sequenceNumber));
                this.sequencedFutureManager.setFutureResult(sequenceNumber, new SessionResult(-1));
            }
            Log.w(TAG, "Synchronous command takes too long on the session side.", e2);
        }
    }

    private ListenableFuture<SessionResult> dispatchRemoteSessionTaskWithSessionCommand(int i, RemoteSessionTask remoteSessionTask) {
        return dispatchRemoteSessionTaskWithSessionCommandInternal(i, null, remoteSessionTask);
    }

    private ListenableFuture<SessionResult> dispatchRemoteSessionTaskWithSessionCommandInternal(int i, @Nullable SessionCommand sessionCommand, RemoteSessionTask remoteSessionTask) {
        IMediaSession iMediaSession;
        if (sessionCommand != null) {
            iMediaSession = getSessionInterfaceWithSessionCommandIfAble(sessionCommand);
        } else {
            iMediaSession = getSessionInterfaceWithSessionCommandIfAble(i);
        }
        return dispatchRemoteSessionTask(iMediaSession, remoteSessionTask, false);
    }

    private int getNewPeriodIndexWithoutRemovedPeriods(Timeline timeline, int i, int i2, int i3) {
        if (i == -1) {
            return i;
        }
        while (i2 < i3) {
            Timeline.Window window = new Timeline.Window();
            timeline.getWindow(i2, window);
            i -= (window.lastPeriodIndex - window.firstPeriodIndex) + 1;
            i2++;
        }
        return i;
    }

    @Nullable
    private PeriodInfo getPeriodInfo(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(getShuffleModeEnabled());
            j = timeline.getWindow(i, window).getDefaultPositionMs();
        }
        return getPeriodInfo(timeline, window, period, i, Util.msToUs(j));
    }

    private Timeline.Period getPeriodWithNewWindowIndex(Timeline timeline, int i, int i2) {
        Timeline.Period period = new Timeline.Period();
        timeline.getPeriod(i, period);
        period.windowIndex = i2;
        return period;
    }

    private boolean isPlayerCommandAvailable(int i) {
        if (this.intersectedPlayerCommands.contains(i)) {
            return true;
        }
        Log.w(TAG, "Controller isn't allowed to call command= " + i);
        return false;
    }

    public /* synthetic */ void lambda$addMediaItem$30(MediaItem mediaItem, IMediaSession iMediaSession, int i) {
        iMediaSession.addMediaItem(this.controllerStub, i, mediaItem.toBundle());
    }

    public /* synthetic */ void lambda$addMediaItem$31(int i, MediaItem mediaItem, IMediaSession iMediaSession, int i2) {
        iMediaSession.addMediaItemWithIndex(this.controllerStub, i2, i, mediaItem.toBundle());
    }

    public /* synthetic */ void lambda$addMediaItems$32(List list, IMediaSession iMediaSession, int i) {
        iMediaSession.addMediaItems(this.controllerStub, i, new BundleListRetriever(BundleableUtil.toBundleList(list)));
    }

    public /* synthetic */ void lambda$addMediaItems$33(int i, List list, IMediaSession iMediaSession, int i2) {
        iMediaSession.addMediaItemsWithIndex(this.controllerStub, i2, i, new BundleListRetriever(BundleableUtil.toBundleList(list)));
    }

    public /* synthetic */ void lambda$clearMediaItems$36(IMediaSession iMediaSession, int i) {
        iMediaSession.clearMediaItems(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$clearVideoSurface$57(IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, null);
    }

    public /* synthetic */ void lambda$decreaseDeviceVolume$53(IMediaSession iMediaSession, int i) {
        iMediaSession.decreaseDeviceVolume(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$decreaseDeviceVolume$54(int i, Player.Listener listener) {
        listener.onDeviceVolumeChanged(i, this.playerInfo.deviceMuted);
    }

    public /* synthetic */ void lambda$increaseDeviceVolume$51(IMediaSession iMediaSession, int i) {
        iMediaSession.increaseDeviceVolume(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$increaseDeviceVolume$52(int i, Player.Listener listener) {
        listener.onDeviceVolumeChanged(i, this.playerInfo.deviceMuted);
    }

    public /* synthetic */ void lambda$moveMediaItem$37(int i, int i2, IMediaSession iMediaSession, int i3) {
        iMediaSession.moveMediaItem(this.controllerStub, i3, i, i2);
    }

    public /* synthetic */ void lambda$moveMediaItems$38(int i, int i2, int i3, IMediaSession iMediaSession, int i4) {
        iMediaSession.moveMediaItems(this.controllerStub, i4, i, i2, i3);
    }

    public /* synthetic */ void lambda$new$0(Player.Listener listener, FlagSet flagSet) {
        listener.onEvents(getInstance(), new Player.Events(flagSet));
    }

    public /* synthetic */ void lambda$new$1() {
        MediaController instance = getInstance();
        MediaController instance2 = getInstance();
        Objects.requireNonNull(instance2);
        instance.runOnApplicationLooper(new vic(instance2));
    }

    public /* synthetic */ void lambda$onAvailableCommandsChangedFromPlayer$105(Player.Listener listener) {
        listener.onAvailableCommandsChanged(this.intersectedPlayerCommands);
    }

    public /* synthetic */ void lambda$onAvailableCommandsChangedFromSession$103(Player.Listener listener) {
        listener.onAvailableCommandsChanged(this.intersectedPlayerCommands);
    }

    public /* synthetic */ void lambda$onAvailableCommandsChangedFromSession$104(SessionCommands sessionCommands, MediaController.Listener listener) {
        listener.onAvailableSessionCommandsChanged(getInstance(), sessionCommands);
    }

    public /* synthetic */ void lambda$onCustomCommand$75(SessionCommand sessionCommand, Bundle bundle, int i, MediaController.Listener listener) {
        sendControllerResultWhenReady(i, (ListenableFuture) Assertions.checkNotNull(listener.onCustomCommand(getInstance(), sessionCommand, bundle), "ControllerCallback#onCustomCommand() must not return null"));
    }

    public /* synthetic */ void lambda$onExtrasChanged$107(Bundle bundle, MediaController.Listener listener) {
        listener.onExtrasChanged(getInstance(), bundle);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$100(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onSeekForwardIncrementChanged(playerInfo.seekForwardIncrementMs);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$101(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onMaxSeekToPreviousPositionChanged(playerInfo.maxSeekToPreviousPositionMs);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$102(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onTrackSelectionParametersChanged(playerInfo.trackSelectionParameters);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$76(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlayerErrorChanged(playerInfo.playerError);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$77(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlayerError(playerInfo.playerError);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$78(MediaItem mediaItem, PlayerInfo playerInfo, Player.Listener listener) {
        listener.onMediaItemTransition(mediaItem, playerInfo.mediaItemTransitionReason);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$79(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onTracksChanged(playerInfo.currentTracks);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$80(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaybackParametersChanged(playerInfo.playbackParameters);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$81(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onRepeatModeChanged(playerInfo.repeatMode);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$82(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onShuffleModeEnabledChanged(playerInfo.shuffleModeEnabled);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$83(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onTimelineChanged(playerInfo.timeline, 1);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$84(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaylistMetadataChanged(playerInfo.playlistMetadata);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$85(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onVolumeChanged(playerInfo.volume);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$86(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onAudioAttributesChanged(playerInfo.audioAttributes);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$87(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onCues(playerInfo.cueGroup.cues);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$88(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onCues(playerInfo.cueGroup);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$89(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onDeviceInfoChanged(playerInfo.deviceInfo);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$90(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onDeviceVolumeChanged(playerInfo.deviceVolume, playerInfo.deviceMuted);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$91(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(playerInfo.playWhenReady, playerInfo.playWhenReadyChangedReason);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$92(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(playerInfo.playbackSuppressionReason);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$93(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaybackStateChanged(playerInfo.playbackState);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$94(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onIsPlayingChanged(playerInfo.isPlaying);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$95(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onIsLoadingChanged(playerInfo.isLoading);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$96(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onVideoSizeChanged(playerInfo.videoSize);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$97(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPositionDiscontinuity(playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$98(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onMediaMetadataChanged(playerInfo.mediaMetadata);
    }

    public static /* synthetic */ void lambda$onPlayerInfoChanged$99(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onSeekBackIncrementChanged(playerInfo.seekBackIncrementMs);
    }

    public /* synthetic */ void lambda$onSetCustomLayout$106(List list, int i, MediaController.Listener listener) {
        sendControllerResultWhenReady(i, (ListenableFuture) Assertions.checkNotNull(listener.onSetCustomLayout(getInstance(), list), "MediaController.Listener#onSetCustomLayout() must not return null"));
    }

    public /* synthetic */ void lambda$pause$6(IMediaSession iMediaSession, int i) {
        iMediaSession.pause(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$play$5(IMediaSession iMediaSession, int i) {
        iMediaSession.play(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$prepare$7(IMediaSession iMediaSession, int i) {
        iMediaSession.prepare(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$release$4() {
        SessionServiceConnection sessionServiceConnection = this.serviceConnection;
        if (sessionServiceConnection != null) {
            this.context.unbindService(sessionServiceConnection);
            this.serviceConnection = null;
        }
        this.controllerStub.destroy();
    }

    public /* synthetic */ void lambda$removeMediaItem$34(int i, IMediaSession iMediaSession, int i2) {
        iMediaSession.removeMediaItem(this.controllerStub, i2, i);
    }

    public /* synthetic */ void lambda$removeMediaItems$35(int i, int i2, IMediaSession iMediaSession, int i3) {
        iMediaSession.removeMediaItems(this.controllerStub, i3, i, i2);
    }

    public /* synthetic */ void lambda$seekBack$12(IMediaSession iMediaSession, int i) {
        iMediaSession.seekBack(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekForward$13(IMediaSession iMediaSession, int i) {
        iMediaSession.seekForward(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekTo$10(long j, IMediaSession iMediaSession, int i) {
        iMediaSession.seekTo(this.controllerStub, i, j);
    }

    public /* synthetic */ void lambda$seekTo$11(int i, long j, IMediaSession iMediaSession, int i2) {
        iMediaSession.seekToWithMediaItemIndex(this.controllerStub, i2, i, j);
    }

    public /* synthetic */ void lambda$seekToDefaultPosition$8(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToDefaultPosition(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekToDefaultPosition$9(int i, IMediaSession iMediaSession, int i2) {
        iMediaSession.seekToDefaultPositionWithMediaItemIndex(this.controllerStub, i2, i);
    }

    public /* synthetic */ void lambda$seekToNext$42(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToNext(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekToNextMediaItem$40(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToNextMediaItem(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekToPrevious$41(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToPrevious(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$seekToPreviousMediaItem$39(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToPreviousMediaItem(this.controllerStub, i);
    }

    public /* synthetic */ void lambda$sendControllerResultWhenReady$74(ListenableFuture listenableFuture, int i) {
        SessionResult sessionResult;
        try {
            sessionResult = (SessionResult) Assertions.checkNotNull((SessionResult) listenableFuture.get(), "SessionResult must not be null");
        } catch (InterruptedException | ExecutionException unused) {
            sessionResult = new SessionResult(-1);
        } catch (CancellationException unused2) {
            sessionResult = new SessionResult(1);
        }
        sendControllerResult(i, sessionResult);
    }

    public /* synthetic */ void lambda$sendCustomCommand$21(SessionCommand sessionCommand, Bundle bundle, IMediaSession iMediaSession, int i) {
        iMediaSession.onCustomCommand(this.controllerStub, i, sessionCommand.toBundle(), bundle);
    }

    public /* synthetic */ void lambda$setDeviceMuted$55(boolean z, IMediaSession iMediaSession, int i) {
        iMediaSession.setDeviceMuted(this.controllerStub, i, z);
    }

    public /* synthetic */ void lambda$setDeviceMuted$56(boolean z, Player.Listener listener) {
        listener.onDeviceVolumeChanged(this.playerInfo.deviceVolume, z);
    }

    public /* synthetic */ void lambda$setDeviceVolume$49(int i, IMediaSession iMediaSession, int i2) {
        iMediaSession.setDeviceVolume(this.controllerStub, i2, i);
    }

    public /* synthetic */ void lambda$setDeviceVolume$50(int i, Player.Listener listener) {
        listener.onDeviceVolumeChanged(i, this.playerInfo.deviceMuted);
    }

    public /* synthetic */ void lambda$setFutureResult$73(int i) {
        this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(i));
    }

    public /* synthetic */ void lambda$setMediaItem$22(MediaItem mediaItem, IMediaSession iMediaSession, int i) {
        iMediaSession.setMediaItem(this.controllerStub, i, mediaItem.toBundle());
    }

    public /* synthetic */ void lambda$setMediaItem$23(MediaItem mediaItem, long j, IMediaSession iMediaSession, int i) {
        iMediaSession.setMediaItemWithStartPosition(this.controllerStub, i, mediaItem.toBundle(), j);
    }

    public /* synthetic */ void lambda$setMediaItem$24(MediaItem mediaItem, boolean z, IMediaSession iMediaSession, int i) {
        iMediaSession.setMediaItemWithResetPosition(this.controllerStub, i, mediaItem.toBundle(), z);
    }

    public /* synthetic */ void lambda$setMediaItems$25(List list, IMediaSession iMediaSession, int i) {
        iMediaSession.setMediaItems(this.controllerStub, i, new BundleListRetriever(BundleableUtil.toBundleList(list)));
    }

    public /* synthetic */ void lambda$setMediaItems$26(List list, boolean z, IMediaSession iMediaSession, int i) {
        iMediaSession.setMediaItemsWithResetPosition(this.controllerStub, i, new BundleListRetriever(BundleableUtil.toBundleList(list)), z);
    }

    public /* synthetic */ void lambda$setMediaItems$27(List list, int i, long j, IMediaSession iMediaSession, int i2) {
        iMediaSession.setMediaItemsWithStartIndex(this.controllerStub, i2, new BundleListRetriever(BundleableUtil.toBundleList(list)), i, j);
    }

    public /* synthetic */ void lambda$setPlayWhenReady$14(boolean z, IMediaSession iMediaSession, int i) {
        iMediaSession.setPlayWhenReady(this.controllerStub, i, z);
    }

    public /* synthetic */ void lambda$setPlaybackParameters$15(PlaybackParameters playbackParameters, IMediaSession iMediaSession, int i) {
        iMediaSession.setPlaybackParameters(this.controllerStub, i, playbackParameters.toBundle());
    }

    public /* synthetic */ void lambda$setPlaybackSpeed$17(float f, IMediaSession iMediaSession, int i) {
        iMediaSession.setPlaybackSpeed(this.controllerStub, i, f);
    }

    public /* synthetic */ void lambda$setPlaylistMetadata$28(MediaMetadata mediaMetadata, IMediaSession iMediaSession, int i) {
        iMediaSession.setPlaylistMetadata(this.controllerStub, i, mediaMetadata.toBundle());
    }

    public /* synthetic */ void lambda$setRating$19(String str, Rating rating, IMediaSession iMediaSession, int i) {
        iMediaSession.setRatingWithMediaId(this.controllerStub, i, str, rating.toBundle());
    }

    public /* synthetic */ void lambda$setRating$20(Rating rating, IMediaSession iMediaSession, int i) {
        iMediaSession.setRating(this.controllerStub, i, rating.toBundle());
    }

    public /* synthetic */ void lambda$setRepeatMode$43(int i, IMediaSession iMediaSession, int i2) {
        iMediaSession.setRepeatMode(this.controllerStub, i2, i);
    }

    public /* synthetic */ void lambda$setShuffleModeEnabled$45(boolean z, IMediaSession iMediaSession, int i) {
        iMediaSession.setShuffleModeEnabled(this.controllerStub, i, z);
    }

    public /* synthetic */ void lambda$setTrackSelectionParameters$63(TrackSelectionParameters trackSelectionParameters, IMediaSession iMediaSession, int i) {
        iMediaSession.setTrackSelectionParameters(this.controllerStub, i, trackSelectionParameters.toBundle());
    }

    public /* synthetic */ void lambda$setVideoSurface$58(Surface surface, IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, surface);
    }

    public /* synthetic */ void lambda$setVideoSurfaceHolder$59(Surface surface, IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, surface);
    }

    public /* synthetic */ void lambda$setVideoSurfaceHolder$60(IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, null);
    }

    public /* synthetic */ void lambda$setVideoTextureView$61(IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, null);
    }

    public /* synthetic */ void lambda$setVideoTextureView$62(IMediaSession iMediaSession, int i) {
        iMediaSession.setVideoSurface(this.controllerStub, i, this.videoSurface);
    }

    public /* synthetic */ void lambda$setVolume$47(float f, IMediaSession iMediaSession, int i) {
        iMediaSession.setVolume(this.controllerStub, i, f);
    }

    public /* synthetic */ void lambda$stop$2(IMediaSession iMediaSession, int i) {
        iMediaSession.stop(this.controllerStub, i);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$65(PlayerInfo playerInfo, int i, Player.Listener listener) {
        listener.onMediaItemTransition(playerInfo.getCurrentMediaItem(), i);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$66(PlayerInfo playerInfo, int i, Player.Listener listener) {
        listener.onPositionDiscontinuity(playerInfo.oldPositionInfo, playerInfo.newPositionInfo, i);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$67(PlayerInfo playerInfo, int i, Player.Listener listener) {
        listener.onTimelineChanged(playerInfo.timeline, i);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$68(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaybackStateChanged(playerInfo.playbackState);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$69(PlayerInfo playerInfo, int i, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(playerInfo.playWhenReady, i);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$70(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(playerInfo.playbackSuppressionReason);
    }

    public static /* synthetic */ void lambda$updatePlayerInfo$71(PlayerInfo playerInfo, Player.Listener listener) {
        listener.onIsPlayingChanged(playerInfo.isPlaying);
    }

    private PlayerInfo maskPositionInfo(PlayerInfo playerInfo, Timeline timeline, PeriodInfo periodInfo) {
        boolean z;
        int i = playerInfo.sessionPositionInfo.positionInfo.periodIndex;
        int i2 = periodInfo.index;
        Timeline.Period period = new Timeline.Period();
        timeline.getPeriod(i, period);
        Timeline.Period period2 = new Timeline.Period();
        timeline.getPeriod(i2, period2);
        boolean z2 = false;
        if (i != i2) {
            z = true;
        } else {
            z = false;
        }
        long j = periodInfo.periodPositionUs;
        long msToUs = Util.msToUs(getCurrentPosition()) - period.getPositionInWindowUs();
        if (!z && j == msToUs) {
            return playerInfo;
        }
        if (playerInfo.sessionPositionInfo.positionInfo.adGroupIndex == -1) {
            z2 = true;
        }
        Assertions.checkState(z2);
        Player.PositionInfo positionInfo = new Player.PositionInfo(null, period.windowIndex, playerInfo.sessionPositionInfo.positionInfo.mediaItem, null, i, Util.usToMs(period.positionInWindowUs + msToUs), Util.usToMs(period.positionInWindowUs + msToUs), -1, -1);
        timeline.getPeriod(i2, period2);
        Timeline.Window window = new Timeline.Window();
        timeline.getWindow(period2.windowIndex, window);
        Player.PositionInfo positionInfo2 = new Player.PositionInfo(null, period2.windowIndex, window.mediaItem, null, i2, Util.usToMs(period2.positionInWindowUs + j), Util.usToMs(period2.positionInWindowUs + j), -1, -1);
        PlayerInfo copyWithPositionInfos = playerInfo.copyWithPositionInfos(positionInfo, positionInfo2, 1);
        if (z || j < msToUs) {
            return copyWithPositionInfos.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo2, false, SystemClock.elapsedRealtime(), window.getDurationMs(), Util.usToMs(period2.positionInWindowUs + j), MediaUtils.calculateBufferedPercentage(Util.usToMs(period2.positionInWindowUs + j), window.getDurationMs()), 0, -9223372036854775807L, -9223372036854775807L, Util.usToMs(period2.positionInWindowUs + j)));
        }
        long max = Math.max(0L, Util.msToUs(copyWithPositionInfos.sessionPositionInfo.totalBufferedDurationMs) - (j - msToUs));
        long j2 = j + max;
        return copyWithPositionInfos.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo2, false, SystemClock.elapsedRealtime(), window.getDurationMs(), Util.usToMs(j2), MediaUtils.calculateBufferedPercentage(Util.usToMs(j2), window.getDurationMs()), Util.usToMs(max), -9223372036854775807L, -9223372036854775807L, Util.usToMs(j2)));
    }

    private PlayerInfo maskTimelineAndPositionInfo(PlayerInfo playerInfo, Timeline timeline, int i, int i2, int i3) {
        MediaItem mediaItem = timeline.getWindow(i, new Timeline.Window()).mediaItem;
        Player.PositionInfo positionInfo = playerInfo.sessionPositionInfo.positionInfo;
        Player.PositionInfo positionInfo2 = new Player.PositionInfo(null, i, mediaItem, null, i2, positionInfo.positionMs, positionInfo.contentPositionMs, positionInfo.adGroupIndex, positionInfo.adIndexInAdGroup);
        boolean z = playerInfo.sessionPositionInfo.isPlayingAd;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        return maskTimelineAndPositionInfo(playerInfo, timeline, positionInfo2, new SessionPositionInfo(positionInfo2, z, elapsedRealtime, sessionPositionInfo.durationMs, sessionPositionInfo.bufferedPositionMs, sessionPositionInfo.bufferedPercentage, sessionPositionInfo.totalBufferedDurationMs, sessionPositionInfo.currentLiveOffsetMs, sessionPositionInfo.contentDurationMs, sessionPositionInfo.contentBufferedPositionMs), i3);
    }

    public void maybeNotifySurfaceSizeChanged(int i, int i2) {
        if (this.surfaceSize.getWidth() != i || this.surfaceSize.getHeight() != i2) {
            this.surfaceSize = new Size(i, i2);
            this.listeners.sendEvent(24, new ListenerSet.Event(i, i2) { // from class: androidx.media3.session.g3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f121a;
                public final /* synthetic */ int b;

                {
                    this.f121a = r1;
                    this.b = r2;
                }

                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSurfaceSizeChanged(this.f121a, this.b);
                }
            });
        }
    }

    private void maybeUpdateCurrentPositionMs() {
        boolean z;
        long j;
        long j2 = this.lastSetPlayWhenReadyCalledTimeMs;
        PlayerInfo playerInfo = this.playerInfo;
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        if (j2 < sessionPositionInfo.eventTimeMs) {
            z = true;
        } else {
            z = false;
        }
        if (!playerInfo.isPlaying) {
            if (z || this.currentPositionMs == -9223372036854775807L) {
                this.currentPositionMs = sessionPositionInfo.positionInfo.positionMs;
            }
        } else if (z || this.currentPositionMs == -9223372036854775807L) {
            if (getInstance().getTimeDiffMs() != -9223372036854775807L) {
                j = getInstance().getTimeDiffMs();
            } else {
                j = SystemClock.elapsedRealtime() - this.playerInfo.sessionPositionInfo.eventTimeMs;
            }
            PlayerInfo playerInfo2 = this.playerInfo;
            SessionPositionInfo sessionPositionInfo2 = playerInfo2.sessionPositionInfo;
            long j3 = sessionPositionInfo2.positionInfo.positionMs + ((long) (((float) j) * playerInfo2.playbackParameters.speed));
            long j4 = sessionPositionInfo2.durationMs;
            if (j4 != -9223372036854775807L) {
                j3 = Math.min(j3, j4);
            }
            this.currentPositionMs = j3;
        }
    }

    private void moveMediaItemsInternal(int i, int i2, int i3) {
        int i4;
        int i5;
        Timeline timeline = this.playerInfo.timeline;
        int windowCount = timeline.getWindowCount();
        int min = Math.min(i2, windowCount);
        int i6 = min - i;
        int min2 = Math.min(i3, windowCount - i6);
        if (!(i >= windowCount || i == min || i == min2)) {
            ArrayList arrayList = new ArrayList();
            List<Timeline.Period> arrayList2 = new ArrayList<>();
            for (int i7 = 0; i7 < windowCount; i7++) {
                arrayList.add(timeline.getWindow(i7, new Timeline.Window()));
            }
            Util.moveItems(arrayList, i, min, min2);
            rebuildPeriods(timeline, arrayList, arrayList2);
            Timeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
            if (!createMaskingTimeline.isEmpty()) {
                int currentMediaItemIndex = getCurrentMediaItemIndex();
                if (currentMediaItemIndex >= i && currentMediaItemIndex < min) {
                    i5 = (currentMediaItemIndex - i) + min2;
                } else if (min > currentMediaItemIndex || min2 <= currentMediaItemIndex) {
                    if (min <= currentMediaItemIndex || min2 > currentMediaItemIndex) {
                        i4 = currentMediaItemIndex;
                    } else {
                        i4 = i6 + currentMediaItemIndex;
                    }
                    Timeline.Window window = new Timeline.Window();
                    updatePlayerInfo(maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i4, (this.playerInfo.sessionPositionInfo.positionInfo.periodIndex - timeline.getWindow(currentMediaItemIndex, window).firstPeriodIndex) + createMaskingTimeline.getWindow(i4, window).firstPeriodIndex, 5), 0, 1, false, 5, false, 0);
                } else {
                    i5 = currentMediaItemIndex - i6;
                }
                i4 = i5;
                Timeline.Window window = new Timeline.Window();
                updatePlayerInfo(maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i4, (this.playerInfo.sessionPositionInfo.positionInfo.periodIndex - timeline.getWindow(currentMediaItemIndex, window).firstPeriodIndex) + createMaskingTimeline.getWindow(i4, window).firstPeriodIndex, 5), 0, 1, false, 5, false, 0);
            }
        }
    }

    private void rebuildPeriods(Timeline timeline, List<Timeline.Window> list, List<Timeline.Period> list2) {
        for (int i = 0; i < list.size(); i++) {
            Timeline.Window window = list.get(i);
            int i2 = window.firstPeriodIndex;
            int i3 = window.lastPeriodIndex;
            if (i2 == -1 || i3 == -1) {
                window.firstPeriodIndex = list2.size();
                window.lastPeriodIndex = list2.size();
                list2.add(createNewPeriod(i));
            } else {
                window.firstPeriodIndex = list2.size();
                window.lastPeriodIndex = (i3 - i2) + list2.size();
                while (i2 <= i3) {
                    list2.add(getPeriodWithNewWindowIndex(timeline, i2, i));
                    i2++;
                }
            }
        }
    }

    private void removeMediaItemsInternal(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        PlayerInfo playerInfo;
        boolean z2;
        Timeline timeline = this.playerInfo.timeline;
        int windowCount = timeline.getWindowCount();
        int min = Math.min(i2, windowCount);
        if (i < windowCount && i != min) {
            ArrayList arrayList = new ArrayList();
            List<Timeline.Period> arrayList2 = new ArrayList<>();
            boolean z3 = false;
            for (int i5 = 0; i5 < timeline.getWindowCount(); i5++) {
                if (i5 < i || i5 >= min) {
                    arrayList.add(timeline.getWindow(i5, new Timeline.Window()));
                }
            }
            rebuildPeriods(timeline, arrayList, arrayList2);
            Timeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            int i6 = this.playerInfo.sessionPositionInfo.positionInfo.periodIndex;
            if (getCurrentMediaItemIndex() < i || getCurrentMediaItemIndex() >= min) {
                z = false;
            } else {
                z = true;
            }
            Timeline.Window window = new Timeline.Window();
            if (!timeline.isEmpty()) {
                if (createMaskingTimeline.isEmpty()) {
                    i3 = 0;
                    i4 = -1;
                } else if (z) {
                    int resolveSubsequentMediaItemIndex = resolveSubsequentMediaItemIndex(getRepeatMode(), getShuffleModeEnabled(), currentMediaItemIndex, timeline, i, min);
                    if (resolveSubsequentMediaItemIndex == -1) {
                        resolveSubsequentMediaItemIndex = createMaskingTimeline.getFirstWindowIndex(getShuffleModeEnabled());
                    } else if (resolveSubsequentMediaItemIndex >= min) {
                        resolveSubsequentMediaItemIndex -= min - i;
                    }
                    i4 = resolveSubsequentMediaItemIndex;
                    i3 = createMaskingTimeline.getWindow(resolveSubsequentMediaItemIndex, window).firstPeriodIndex;
                } else {
                    if (currentMediaItemIndex >= min) {
                        currentMediaItemIndex -= min - i;
                        i6 = getNewPeriodIndexWithoutRemovedPeriods(timeline, i6, i, min);
                    }
                    i3 = i6;
                    i4 = currentMediaItemIndex;
                }
                if (!z) {
                    playerInfo = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i4, i3, 4);
                } else if (i4 == -1) {
                    playerInfo = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, SessionPositionInfo.DEFAULT_POSITION_INFO, SessionPositionInfo.DEFAULT, 4);
                } else {
                    Timeline.Window window2 = createMaskingTimeline.getWindow(i4, new Timeline.Window());
                    long defaultPositionMs = window2.getDefaultPositionMs();
                    long durationMs = window2.getDurationMs();
                    Player.PositionInfo positionInfo = new Player.PositionInfo(null, i4, window2.mediaItem, null, i3, defaultPositionMs, defaultPositionMs, -1, -1);
                    playerInfo = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, positionInfo, new SessionPositionInfo(positionInfo, false, SystemClock.elapsedRealtime(), durationMs, defaultPositionMs, MediaUtils.calculateBufferedPercentage(defaultPositionMs, durationMs), 0, -9223372036854775807L, durationMs, defaultPositionMs), 4);
                }
                int i7 = playerInfo.playbackState;
                if (i7 == 1 || i7 == 4 || i >= min || min != timeline.getWindowCount() || getCurrentMediaItemIndex() < i) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    playerInfo = playerInfo.copyWithPlaybackState(4, null);
                }
                int i8 = this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
                if (i8 >= i && i8 < min) {
                    z3 = true;
                }
                updatePlayerInfo(playerInfo, 0, 1, z, 4, z3, 3);
            }
        }
    }

    private boolean requestConnectToService() {
        int i;
        if (Util.SDK_INT >= 29) {
            i = 4097;
        } else {
            i = 1;
        }
        Intent intent = new Intent(MediaSessionService.SERVICE_INTERFACE);
        intent.setClassName(this.token.getPackageName(), this.token.getServiceName());
        if (this.context.bindService(intent, this.serviceConnection, i)) {
            return true;
        }
        Log.w(TAG, "bind to " + this.token + " failed");
        return false;
    }

    private boolean requestConnectToSession(Bundle bundle) {
        try {
            IMediaSession.Stub.asInterface((IBinder) Assertions.checkStateNotNull(this.token.getBinder())).connect(this.controllerStub, this.sequencedFutureManager.obtainNextSequenceNumber(), new ConnectionRequest(this.context.getPackageName(), Process.myPid(), bundle).toBundle());
            return true;
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to call connection request.", e);
            return false;
        }
    }

    private static int resolveSubsequentMediaItemIndex(int i, boolean z, int i2, Timeline timeline, int i3, int i4) {
        int windowCount = timeline.getWindowCount();
        for (int i5 = 0; i5 < windowCount && (i2 = timeline.getNextWindowIndex(i2, i, z)) != -1; i5++) {
            if (i2 < i3 || i2 >= i4) {
                return i2;
            }
        }
        return -1;
    }

    private void seekToInternal(int i, long j) {
        int i2;
        boolean z;
        PlayerInfo playerInfo;
        MediaControllerImplBase mediaControllerImplBase;
        boolean z2;
        boolean z3;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        Timeline timeline = this.playerInfo.timeline;
        if ((timeline.isEmpty() || i < timeline.getWindowCount()) && !isPlayingAd()) {
            if (getPlaybackState() == 1) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            PlayerInfo playerInfo2 = this.playerInfo;
            PlayerInfo copyWithPlaybackState = playerInfo2.copyWithPlaybackState(i2, playerInfo2.playerError);
            PeriodInfo periodInfo = getPeriodInfo(timeline, i, j);
            if (periodInfo == null) {
                int i3 = (j > -9223372036854775807L ? 1 : (j == -9223372036854775807L ? 0 : -1));
                if (i3 == 0) {
                    j2 = 0;
                } else {
                    j2 = j;
                }
                if (i3 == 0) {
                    j3 = 0;
                } else {
                    j3 = j;
                }
                Player.PositionInfo positionInfo = new Player.PositionInfo(null, i, null, null, 0, j2, j3, -1, -1);
                PlayerInfo playerInfo3 = this.playerInfo;
                Timeline timeline2 = playerInfo3.timeline;
                boolean z4 = this.playerInfo.sessionPositionInfo.isPlayingAd;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
                long j7 = sessionPositionInfo.durationMs;
                if (i3 == 0) {
                    j4 = 0;
                } else {
                    j4 = j;
                }
                long j8 = sessionPositionInfo.currentLiveOffsetMs;
                long j9 = sessionPositionInfo.contentDurationMs;
                if (i3 == 0) {
                    j6 = j9;
                    j5 = 0;
                } else {
                    j5 = j;
                    j6 = j9;
                }
                z = true;
                playerInfo = maskTimelineAndPositionInfo(playerInfo3, timeline2, positionInfo, new SessionPositionInfo(positionInfo, z4, elapsedRealtime, j7, j4, 0, 0, j8, j6, j5), 1);
                mediaControllerImplBase = this;
            } else {
                mediaControllerImplBase = this;
                z = true;
                playerInfo = mediaControllerImplBase.maskPositionInfo(copyWithPlaybackState, timeline, periodInfo);
            }
            if (mediaControllerImplBase.playerInfo.timeline.isEmpty() || playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex == mediaControllerImplBase.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex) {
                z2 = false;
            } else {
                z2 = z;
            }
            if (z2 || playerInfo.sessionPositionInfo.positionInfo.positionMs != mediaControllerImplBase.playerInfo.sessionPositionInfo.positionInfo.positionMs) {
                z3 = z;
            } else {
                z3 = false;
            }
            if (z3) {
                updatePlayerInfo(playerInfo, 0, 1, z3, 1, z2, 2);
            }
        }
    }

    private void seekToInternalByOffset(long j) {
        long currentPosition = getCurrentPosition() + j;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekToInternal(getCurrentMediaItemIndex(), Math.max(currentPosition, 0L));
    }

    private void sendControllerResult(int i, SessionResult sessionResult) {
        IMediaSession iMediaSession = this.iSession;
        if (iMediaSession != null) {
            try {
                iMediaSession.onControllerResult(this.controllerStub, i, sessionResult.toBundle());
            } catch (RemoteException unused) {
                Log.w(TAG, "Error in sending");
            }
        }
    }

    private void sendControllerResultWhenReady(int i, ListenableFuture<SessionResult> listenableFuture) {
        listenableFuture.addListener(new Runnable(listenableFuture, i) { // from class: androidx.media3.session.m1
            public final /* synthetic */ ListenableFuture b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaControllerImplBase.this.lambda$sendControllerResultWhenReady$74(this.b, this.c);
            }
        }, MoreExecutors.directExecutor());
    }

    private void setMediaItemsInternal(List<MediaItem> list, int i, long j, boolean z) {
        boolean z2;
        int i2;
        long j2;
        SessionPositionInfo sessionPositionInfo;
        Player.PositionInfo positionInfo;
        long j3;
        long j4;
        long j5;
        long j6;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(MediaUtils.convertToWindow(list.get(i3), i3));
            arrayList2.add(MediaUtils.convertToPeriod(i3));
        }
        Timeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
        if (createMaskingTimeline.isEmpty() || i < createMaskingTimeline.getWindowCount()) {
            boolean z3 = true;
            if (z) {
                i2 = createMaskingTimeline.getFirstWindowIndex(this.playerInfo.shuffleModeEnabled);
                j2 = -9223372036854775807L;
                z2 = false;
            } else if (i == -1) {
                Player.PositionInfo positionInfo2 = this.playerInfo.sessionPositionInfo.positionInfo;
                int i4 = positionInfo2.mediaItemIndex;
                long j7 = positionInfo2.positionMs;
                if (i4 >= createMaskingTimeline.getWindowCount()) {
                    i2 = createMaskingTimeline.getFirstWindowIndex(this.playerInfo.shuffleModeEnabled);
                    j2 = -9223372036854775807L;
                    z2 = true;
                } else {
                    i2 = i4;
                    z2 = false;
                    j2 = j7;
                }
            } else {
                z2 = false;
                i2 = i;
                j2 = j;
            }
            PeriodInfo periodInfo = getPeriodInfo(createMaskingTimeline, i2, j2);
            if (periodInfo == null) {
                int i5 = (j2 > -9223372036854775807L ? 1 : (j2 == -9223372036854775807L ? 0 : -1));
                if (i5 == 0) {
                    j3 = 0;
                } else {
                    j3 = j2;
                }
                if (i5 == 0) {
                    j4 = 0;
                } else {
                    j4 = j2;
                }
                Player.PositionInfo positionInfo3 = new Player.PositionInfo(null, i2, null, null, 0, j3, j4, -1, -1);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (i5 == 0) {
                    j5 = 0;
                } else {
                    j5 = j2;
                }
                if (i5 == 0) {
                    j6 = 0;
                } else {
                    j6 = j2;
                }
                sessionPositionInfo = new SessionPositionInfo(positionInfo3, false, elapsedRealtime, -9223372036854775807L, j5, 0, 0, -9223372036854775807L, -9223372036854775807L, j6);
                positionInfo = positionInfo3;
            } else {
                Player.PositionInfo positionInfo4 = new Player.PositionInfo(null, i2, list.get(i2), null, periodInfo.index, Util.usToMs(periodInfo.periodPositionUs), Util.usToMs(periodInfo.periodPositionUs), -1, -1);
                sessionPositionInfo = new SessionPositionInfo(positionInfo4, false, SystemClock.elapsedRealtime(), -9223372036854775807L, Util.usToMs(periodInfo.periodPositionUs), 0, 0, -9223372036854775807L, -9223372036854775807L, Util.usToMs(periodInfo.periodPositionUs));
                positionInfo = positionInfo4;
            }
            PlayerInfo maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, positionInfo, sessionPositionInfo, 4);
            int i6 = maskTimelineAndPositionInfo.playbackState;
            if (!(i2 == -1 || i6 == 1)) {
                i6 = (createMaskingTimeline.isEmpty() || z2) ? 4 : 2;
            }
            PlayerInfo copyWithPlaybackState = maskTimelineAndPositionInfo.copyWithPlaybackState(i6, this.playerInfo.playerError);
            boolean z4 = !this.playerInfo.timeline.isEmpty();
            if (this.playerInfo.timeline.isEmpty() && copyWithPlaybackState.timeline.isEmpty()) {
                z3 = false;
            }
            updatePlayerInfo(copyWithPlaybackState, 0, 1, z4, 4, z3, 3);
            return;
        }
        throw new IllegalSeekPositionException(createMaskingTimeline, i, j);
    }

    private void updatePlayerInfo(PlayerInfo playerInfo, int i, int i2, boolean z, int i3, boolean z2, int i4) {
        PlayerInfo playerInfo2 = this.playerInfo;
        this.playerInfo = playerInfo;
        if (z2) {
            this.listeners.queueEvent(1, new j1(playerInfo, i4));
        }
        if (z) {
            this.listeners.queueEvent(11, new ListenerSet.Event(i3) { // from class: androidx.media3.session.t1
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    MediaControllerImplBase.lambda$updatePlayerInfo$66(PlayerInfo.this, this.b, (Player.Listener) obj);
                }
            });
        }
        if (!playerInfo2.timeline.equals(playerInfo.timeline)) {
            this.listeners.queueEvent(0, new ListenerSet.Event(i) { // from class: androidx.media3.session.e2
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    MediaControllerImplBase.lambda$updatePlayerInfo$67(PlayerInfo.this, this.b, (Player.Listener) obj);
                }
            });
        }
        if (playerInfo2.playbackState != playerInfo.playbackState) {
            this.listeners.queueEvent(4, new p2(playerInfo));
        }
        if (playerInfo2.playWhenReady != playerInfo.playWhenReady) {
            this.listeners.queueEvent(5, new ListenerSet.Event(i2) { // from class: androidx.media3.session.a3
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    MediaControllerImplBase.lambda$updatePlayerInfo$69(PlayerInfo.this, this.b, (Player.Listener) obj);
                }
            });
        }
        if (playerInfo2.playbackSuppressionReason != playerInfo.playbackSuppressionReason) {
            this.listeners.queueEvent(6, new l3(playerInfo));
        }
        if (playerInfo2.isPlaying != playerInfo.isPlaying) {
            this.listeners.queueEvent(7, new s(playerInfo));
        }
        this.listeners.flushEvents();
    }

    private void updateSessionPositionInfoIfNeeded(SessionPositionInfo sessionPositionInfo) {
        if (this.pendingMaskingSequencedFutureNumbers.isEmpty()) {
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.sessionPositionInfo.eventTimeMs < sessionPositionInfo.eventTimeMs) {
                this.playerInfo = playerInfo.copyWithSessionPositionInfo(sessionPositionInfo);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addListener(Player.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItem(MediaItem mediaItem) {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new v2(this, mediaItem));
            addMediaItemsInternal(getCurrentTimeline().getWindowCount(), Collections.singletonList(mediaItem));
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItems(List<MediaItem> list) {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(list) { // from class: androidx.media3.session.q2
                public final /* synthetic */ List b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$addMediaItems$32(this.b, iMediaSession, i);
                }
            });
            addMediaItemsInternal(getCurrentTimeline().getWindowCount(), list);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearMediaItems() {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new r1(this));
            removeMediaItemsInternal(0, Integer.MAX_VALUE);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurface() {
        if (isPlayerCommandAvailable(27)) {
            clearSurfacesAndCallbacks();
            dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new f2(this));
            maybeNotifySurfaceSizeChanged(0, 0);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        if (isPlayerCommandAvailable(27) && surfaceHolder != null && this.videoSurfaceHolder == surfaceHolder) {
            clearVideoSurface();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        SurfaceHolder surfaceHolder;
        if (isPlayerCommandAvailable(27)) {
            if (surfaceView == null) {
                surfaceHolder = null;
            } else {
                surfaceHolder = surfaceView.getHolder();
            }
            clearVideoSurfaceHolder(surfaceHolder);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoTextureView(@Nullable TextureView textureView) {
        if (isPlayerCommandAvailable(27) && textureView != null && this.videoTextureView == textureView) {
            clearVideoSurface();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void connect() {
        boolean z;
        if (this.token.getType() == 0) {
            this.serviceConnection = null;
            z = requestConnectToSession(this.connectionHints);
        } else {
            this.serviceConnection = new SessionServiceConnection(this.connectionHints);
            z = requestConnectToService();
        }
        if (!z) {
            MediaController instance = getInstance();
            MediaController instance2 = getInstance();
            Objects.requireNonNull(instance2);
            instance.runOnApplicationLooper(new g6(instance2, 1));
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void decreaseDeviceVolume() {
        if (isPlayerCommandAvailable(26)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new x(this));
            int i = this.playerInfo.deviceVolume - 1;
            if (i >= getDeviceInfo().minVolume) {
                PlayerInfo playerInfo = this.playerInfo;
                this.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                this.listeners.queueEvent(30, new y(this, i));
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public AudioAttributes getAudioAttributes() {
        return this.playerInfo.audioAttributes;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Player.Commands getAvailableCommands() {
        return this.intersectedPlayerCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionCommands getAvailableSessionCommands() {
        return this.sessionCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Nullable
    public MediaBrowserCompat getBrowserCompat() {
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getBufferedPercentage() {
        return this.playerInfo.sessionPositionInfo.bufferedPercentage;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getBufferedPosition() {
        return this.playerInfo.sessionPositionInfo.bufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Nullable
    public SessionToken getConnectedToken() {
        return this.connectedToken;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentBufferedPosition() {
        return this.playerInfo.sessionPositionInfo.contentBufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentDuration() {
        return this.playerInfo.sessionPositionInfo.contentDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentPosition() {
        SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
        if (!sessionPositionInfo.isPlayingAd) {
            return getCurrentPosition();
        }
        return sessionPositionInfo.positionInfo.contentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Context getContext() {
        return this.context;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdGroupIndex() {
        return this.playerInfo.sessionPositionInfo.positionInfo.adGroupIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdIndexInAdGroup() {
        return this.playerInfo.sessionPositionInfo.positionInfo.adIndexInAdGroup;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public CueGroup getCurrentCues() {
        return this.playerInfo.cueGroup;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentLiveOffset() {
        return this.playerInfo.sessionPositionInfo.currentLiveOffsetMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentMediaItemIndex() {
        int i = this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentPeriodIndex() {
        return this.playerInfo.sessionPositionInfo.positionInfo.periodIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentPosition() {
        maybeUpdateCurrentPositionMs();
        return this.currentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Timeline getCurrentTimeline() {
        return this.playerInfo.timeline;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Tracks getCurrentTracks() {
        return this.playerInfo.currentTracks;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public DeviceInfo getDeviceInfo() {
        return this.playerInfo.deviceInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getDeviceVolume() {
        return this.playerInfo.deviceVolume;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getDuration() {
        return this.playerInfo.sessionPositionInfo.durationMs;
    }

    public MediaController getInstance() {
        return this.instance;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getMaxSeekToPreviousPosition() {
        return this.playerInfo.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getMediaMetadata() {
        return this.playerInfo.mediaMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getNextMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        return this.playerInfo.timeline.getNextWindowIndex(getCurrentMediaItemIndex(), convertRepeatModeForNavigation(this.playerInfo.repeatMode), this.playerInfo.shuffleModeEnabled);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getPlayWhenReady() {
        return this.playerInfo.playWhenReady;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackParameters getPlaybackParameters() {
        return this.playerInfo.playbackParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackState() {
        return this.playerInfo.playbackState;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackSuppressionReason() {
        return this.playerInfo.playbackSuppressionReason;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Nullable
    public PlaybackException getPlayerError() {
        return this.playerInfo.playerError;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getPlaylistMetadata() {
        return this.playerInfo.playlistMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPreviousMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        return this.playerInfo.timeline.getPreviousWindowIndex(getCurrentMediaItemIndex(), convertRepeatModeForNavigation(this.playerInfo.repeatMode), this.playerInfo.shuffleModeEnabled);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getRepeatMode() {
        return this.playerInfo.repeatMode;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekBackIncrement() {
        return this.playerInfo.seekBackIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekForwardIncrement() {
        return this.playerInfo.seekForwardIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PendingIntent getSessionActivity() {
        return this.sessionActivity;
    }

    @Nullable
    public IMediaSession getSessionInterfaceWithSessionCommandIfAble(int i) {
        Assertions.checkArgument(i != 0);
        if (this.sessionCommands.contains(i)) {
            return this.iSession;
        }
        Log.w(TAG, "Controller isn't allowed to call command, commandCode=" + i);
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getShuffleModeEnabled() {
        return this.playerInfo.shuffleModeEnabled;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Size getSurfaceSize() {
        return this.surfaceSize;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getTotalBufferedDuration() {
        return this.playerInfo.sessionPositionInfo.totalBufferedDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public TrackSelectionParameters getTrackSelectionParameters() {
        return this.playerInfo.trackSelectionParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public VideoSize getVideoSize() {
        return this.playerInfo.videoSize;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public float getVolume() {
        return this.playerInfo.volume;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean hasNextMediaItem() {
        if (getNextMediaItemIndex() != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean hasPreviousMediaItem() {
        if (getPreviousMediaItemIndex() != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void increaseDeviceVolume() {
        if (isPlayerCommandAvailable(26)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new r2(this));
            int i = this.playerInfo.deviceVolume + 1;
            if (i <= getDeviceInfo().maxVolume) {
                PlayerInfo playerInfo = this.playerInfo;
                this.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                this.listeners.queueEvent(30, new ListenerSet.Event(i) { // from class: androidx.media3.session.s2
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.this.lambda$increaseDeviceVolume$52(this.b, (Player.Listener) obj);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isConnected() {
        if (this.iSession != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isDeviceMuted() {
        return this.playerInfo.deviceMuted;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isLoading() {
        return this.playerInfo.isLoading;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isPlaying() {
        return this.playerInfo.isPlaying;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean isPlayingAd() {
        return this.playerInfo.sessionPositionInfo.isPlayingAd;
    }

    public boolean isReleased() {
        return this.released;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void moveMediaItem(int i, int i2) {
        boolean z;
        if (isPlayerCommandAvailable(20)) {
            if (i < 0 || i2 < 0) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, i2) { // from class: androidx.media3.session.w1
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i3) {
                    MediaControllerImplBase.this.lambda$moveMediaItem$37(this.b, this.c, iMediaSession, i3);
                }
            });
            moveMediaItemsInternal(i, i + 1, i2);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void moveMediaItems(int i, int i2, int i3) {
        boolean z;
        if (isPlayerCommandAvailable(20)) {
            if (i < 0 || i > i2 || i3 < 0) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, i2, i3) { // from class: androidx.media3.session.o1
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i4) {
                    MediaControllerImplBase.this.lambda$moveMediaItems$38(this.b, this.c, this.d, iMediaSession, i4);
                }
            });
            moveMediaItemsInternal(i, i2, i3);
        }
    }

    public void notifyPeriodicSessionPositionInfoChanged(SessionPositionInfo sessionPositionInfo) {
        if (isConnected()) {
            updateSessionPositionInfoIfNeeded(sessionPositionInfo);
        }
    }

    public void onAvailableCommandsChangedFromPlayer(Player.Commands commands) {
        if (isConnected() && !Util.areEqual(this.playerCommandsFromPlayer, commands)) {
            this.playerCommandsFromPlayer = commands;
            Player.Commands commands2 = this.intersectedPlayerCommands;
            Player.Commands intersect = MediaUtils.intersect(this.playerCommandsFromSession, commands);
            this.intersectedPlayerCommands = intersect;
            if (!Util.areEqual(intersect, commands2)) {
                this.listeners.sendEvent(13, new x1(this));
            }
        }
    }

    public void onAvailableCommandsChangedFromSession(SessionCommands sessionCommands, Player.Commands commands) {
        boolean z;
        if (isConnected()) {
            boolean z2 = !Util.areEqual(this.playerCommandsFromSession, commands);
            boolean z3 = !Util.areEqual(this.sessionCommands, sessionCommands);
            if (z2 || z3) {
                if (z2) {
                    this.playerCommandsFromSession = commands;
                    Player.Commands commands2 = this.intersectedPlayerCommands;
                    Player.Commands intersect = MediaUtils.intersect(commands, this.playerCommandsFromPlayer);
                    this.intersectedPlayerCommands = intersect;
                    z = !Util.areEqual(intersect, commands2);
                } else {
                    z = false;
                }
                if (z3) {
                    this.sessionCommands = sessionCommands;
                }
                if (z) {
                    this.listeners.sendEvent(13, new ListenerSet.Event() { // from class: androidx.media3.session.y2
                        @Override // androidx.media3.common.util.ListenerSet.Event
                        public final void invoke(Object obj) {
                            MediaControllerImplBase.this.lambda$onAvailableCommandsChangedFromSession$103((Player.Listener) obj);
                        }
                    });
                }
                if (z3) {
                    getInstance().notifyControllerListener(new Consumer(sessionCommands) { // from class: androidx.media3.session.z2
                        public final /* synthetic */ SessionCommands b;

                        {
                            this.b = r2;
                        }

                        @Override // androidx.media3.common.util.Consumer
                        public final void accept(Object obj) {
                            MediaControllerImplBase.this.lambda$onAvailableCommandsChangedFromSession$104(this.b, (MediaController.Listener) obj);
                        }
                    });
                }
            }
        }
    }

    public void onConnected(ConnectionState connectionState) {
        if (this.iSession != null) {
            Log.e(TAG, "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            getInstance().release();
            return;
        }
        this.iSession = connectionState.sessionBinder;
        this.sessionActivity = connectionState.sessionActivity;
        this.sessionCommands = connectionState.sessionCommands;
        Player.Commands commands = connectionState.playerCommandsFromSession;
        this.playerCommandsFromSession = commands;
        Player.Commands commands2 = connectionState.playerCommandsFromPlayer;
        this.playerCommandsFromPlayer = commands2;
        this.intersectedPlayerCommands = MediaUtils.intersect(commands, commands2);
        this.playerInfo = connectionState.playerInfo;
        try {
            connectionState.sessionBinder.asBinder().linkToDeath(this.deathRecipient, 0);
            this.connectedToken = new SessionToken(this.token.getUid(), 0, connectionState.libraryVersion, connectionState.sessionInterfaceVersion, this.token.getPackageName(), connectionState.sessionBinder, connectionState.tokenExtras);
            getInstance().notifyAccepted();
        } catch (RemoteException unused) {
            getInstance().release();
        }
    }

    public void onCustomCommand(int i, SessionCommand sessionCommand, Bundle bundle) {
        if (isConnected()) {
            getInstance().notifyControllerListener(new Consumer(i, sessionCommand, bundle, this) { // from class: androidx.media3.session.c2

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplBase f79a;
                public final /* synthetic */ SessionCommand b;
                public final /* synthetic */ Bundle c;
                public final /* synthetic */ int d;

                {
                    this.f79a = r4;
                    this.b = r2;
                    this.c = r3;
                    this.d = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    this.f79a.lambda$onCustomCommand$75(this.b, this.c, this.d, (MediaController.Listener) obj);
                }
            });
        }
    }

    public void onExtrasChanged(Bundle bundle) {
        if (isConnected()) {
            getInstance().notifyControllerListener(new v(this, bundle));
        }
    }

    public void onPlayerInfoChanged(PlayerInfo playerInfo, PlayerInfo.BundlingExclusions bundlingExclusions) {
        boolean z;
        PlayerInfo.BundlingExclusions bundlingExclusions2;
        if (isConnected()) {
            PlayerInfo playerInfo2 = this.pendingPlayerInfo;
            if (!(playerInfo2 == null || (bundlingExclusions2 = this.pendingBundlingExclusions) == null)) {
                Pair<PlayerInfo, PlayerInfo.BundlingExclusions> mergePlayerInfo = MediaUtils.mergePlayerInfo(playerInfo2, bundlingExclusions2, playerInfo, bundlingExclusions, this.intersectedPlayerCommands);
                PlayerInfo playerInfo3 = (PlayerInfo) mergePlayerInfo.first;
                bundlingExclusions = (PlayerInfo.BundlingExclusions) mergePlayerInfo.second;
                playerInfo = playerInfo3;
            }
            this.pendingPlayerInfo = null;
            this.pendingBundlingExclusions = null;
            if (!this.pendingMaskingSequencedFutureNumbers.isEmpty()) {
                this.pendingPlayerInfo = playerInfo;
                this.pendingBundlingExclusions = bundlingExclusions;
                return;
            }
            PlayerInfo playerInfo4 = this.playerInfo;
            PlayerInfo playerInfo5 = (PlayerInfo) MediaUtils.mergePlayerInfo(playerInfo4, PlayerInfo.BundlingExclusions.NONE, playerInfo, bundlingExclusions, this.intersectedPlayerCommands).first;
            this.playerInfo = playerInfo5;
            PlaybackException playbackException = playerInfo4.playerError;
            PlaybackException playbackException2 = playerInfo5.playerError;
            if (playbackException == playbackException2 || (playbackException != null && playbackException.errorInfoEquals(playbackException2))) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.session.b0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$76(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
                if (playerInfo5.playerError != null) {
                    this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.session.o0
                        @Override // androidx.media3.common.util.ListenerSet.Event
                        public final void invoke(Object obj) {
                            MediaControllerImplBase.lambda$onPlayerInfoChanged$77(PlayerInfo.this, (Player.Listener) obj);
                        }
                    });
                }
            }
            MediaItem currentMediaItem = playerInfo4.getCurrentMediaItem();
            MediaItem currentMediaItem2 = playerInfo5.getCurrentMediaItem();
            if (!Util.areEqual(currentMediaItem, currentMediaItem2)) {
                this.listeners.queueEvent(1, new ListenerSet.Event(playerInfo5) { // from class: androidx.media3.session.w0
                    public final /* synthetic */ PlayerInfo b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$78(MediaItem.this, this.b, (Player.Listener) obj);
                    }
                });
            }
            if (!Util.areEqual(playerInfo4.currentTracks, playerInfo5.currentTracks)) {
                this.listeners.queueEvent(2, new x0(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.playbackParameters, playerInfo5.playbackParameters)) {
                this.listeners.queueEvent(12, new z0(playerInfo5));
            }
            if (playerInfo4.repeatMode != playerInfo5.repeatMode) {
                this.listeners.queueEvent(8, new a1(playerInfo5));
            }
            if (playerInfo4.shuffleModeEnabled != playerInfo5.shuffleModeEnabled) {
                this.listeners.queueEvent(9, new ListenerSet.Event() { // from class: androidx.media3.session.b1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$82(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (!Util.areEqual(playerInfo4.timeline, playerInfo5.timeline)) {
                this.listeners.queueEvent(0, new c1(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.playlistMetadata, playerInfo5.playlistMetadata)) {
                this.listeners.queueEvent(15, new d1(playerInfo5));
            }
            if (playerInfo4.volume != playerInfo5.volume) {
                this.listeners.queueEvent(22, new e1(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.audioAttributes, playerInfo5.audioAttributes)) {
                this.listeners.queueEvent(20, new ListenerSet.Event() { // from class: androidx.media3.session.d0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$86(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (!playerInfo4.cueGroup.cues.equals(playerInfo5.cueGroup.cues)) {
                this.listeners.queueEvent(27, new e0(playerInfo5));
                this.listeners.queueEvent(27, new f0(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.deviceInfo, playerInfo5.deviceInfo)) {
                this.listeners.queueEvent(29, new ListenerSet.Event() { // from class: androidx.media3.session.g0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$89(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (!(playerInfo4.deviceVolume == playerInfo5.deviceVolume && playerInfo4.deviceMuted == playerInfo5.deviceMuted)) {
                this.listeners.queueEvent(30, new h0(playerInfo5));
            }
            if (playerInfo4.playWhenReady != playerInfo5.playWhenReady) {
                this.listeners.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.session.i0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$91(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (playerInfo4.playbackSuppressionReason != playerInfo5.playbackSuppressionReason) {
                this.listeners.queueEvent(6, new j0(playerInfo5));
            }
            if (playerInfo4.playbackState != playerInfo5.playbackState) {
                this.listeners.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.session.k0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$93(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (playerInfo4.isPlaying != playerInfo5.isPlaying) {
                this.listeners.queueEvent(7, new l0(playerInfo5));
            }
            if (playerInfo4.isLoading != playerInfo5.isLoading) {
                this.listeners.queueEvent(3, new m0(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.videoSize, playerInfo5.videoSize)) {
                this.listeners.queueEvent(25, new p0(playerInfo5, 0));
            }
            if (!Util.areEqual(playerInfo4.oldPositionInfo, playerInfo5.oldPositionInfo) || !Util.areEqual(playerInfo4.newPositionInfo, playerInfo5.newPositionInfo)) {
                this.listeners.queueEvent(11, new q0(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.mediaMetadata, playerInfo5.mediaMetadata)) {
                this.listeners.queueEvent(14, new ListenerSet.Event() { // from class: androidx.media3.session.r0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$98(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (playerInfo4.seekBackIncrementMs != playerInfo5.seekBackIncrementMs) {
                this.listeners.queueEvent(16, new ListenerSet.Event() { // from class: androidx.media3.session.s0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$99(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            if (playerInfo4.seekForwardIncrementMs != playerInfo5.seekForwardIncrementMs) {
                this.listeners.queueEvent(17, new t0(playerInfo5));
            }
            if (playerInfo4.maxSeekToPreviousPositionMs != playerInfo5.maxSeekToPreviousPositionMs) {
                this.listeners.queueEvent(18, new u0(playerInfo5));
            }
            if (!Util.areEqual(playerInfo4.trackSelectionParameters, playerInfo5.trackSelectionParameters)) {
                this.listeners.queueEvent(19, new ListenerSet.Event() { // from class: androidx.media3.session.v0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.lambda$onPlayerInfoChanged$102(PlayerInfo.this, (Player.Listener) obj);
                    }
                });
            }
            this.listeners.flushEvents();
        }
    }

    public void onRenderedFirstFrame() {
        this.listeners.sendEvent(26, new wic());
    }

    public void onSetCustomLayout(int i, List<CommandButton> list) {
        SessionCommand sessionCommand;
        int i2;
        if (isConnected()) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < list.size(); i3++) {
                CommandButton commandButton = list.get(i3);
                if (this.intersectedPlayerCommands.contains(commandButton.playerCommand) || (((sessionCommand = commandButton.sessionCommand) != null && this.sessionCommands.contains(sessionCommand)) || ((i2 = commandButton.playerCommand) != -1 && this.sessionCommands.contains(i2)))) {
                    arrayList.add(commandButton);
                }
            }
            getInstance().notifyControllerListener(new Consumer(i, arrayList, this) { // from class: androidx.media3.session.d2

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplBase f89a;
                public final /* synthetic */ List b;
                public final /* synthetic */ int c;

                {
                    this.f89a = r3;
                    this.b = r2;
                    this.c = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    this.f89a.lambda$onSetCustomLayout$106(this.b, this.c, (MediaController.Listener) obj);
                }
            });
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void pause() {
        if (isPlayerCommandAvailable(1)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new y0(this));
            setPlayWhenReady(false, 0, 1);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void play() {
        if (isPlayerCommandAvailable(1)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new w2(this));
            setPlayWhenReady(true, 0, 1);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void prepare() {
        int i = 2;
        if (isPlayerCommandAvailable(2)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask() { // from class: androidx.media3.session.y1
                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$prepare$7(iMediaSession, i2);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.playbackState == 1) {
                if (playerInfo.timeline.isEmpty()) {
                    i = 4;
                }
                updatePlayerInfo(playerInfo.copyWithPlaybackState(i, null), 0, 1, false, 5, false, 0);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void release() {
        IMediaSession iMediaSession = this.iSession;
        if (!this.released) {
            this.released = true;
            this.connectedToken = null;
            this.flushCommandQueueHandler.release();
            this.iSession = null;
            if (iMediaSession != null) {
                int obtainNextSequenceNumber = this.sequencedFutureManager.obtainNextSequenceNumber();
                try {
                    iMediaSession.asBinder().unlinkToDeath(this.deathRecipient, 0);
                    iMediaSession.release(this.controllerStub, obtainNextSequenceNumber);
                } catch (RemoteException unused) {
                }
            }
            this.listeners.release();
            this.sequencedFutureManager.lazyRelease(30000, new Runnable() { // from class: androidx.media3.session.c3
                @Override // java.lang.Runnable
                public final void run() {
                    MediaControllerImplBase.this.lambda$release$4();
                }
            });
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeListener(Player.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeMediaItem(int i) {
        boolean z;
        if (isPlayerCommandAvailable(20)) {
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            Assertions.checkArgument(z);
            dispatchRemoteSessionTaskWithPlayerCommand(new h3(this, i));
            removeMediaItemsInternal(i, i + 1);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void removeMediaItems(int i, int i2) {
        boolean z;
        if (isPlayerCommandAvailable(20)) {
            if (i < 0 || i2 < i) {
                z = false;
            } else {
                z = true;
            }
            Assertions.checkArgument(z);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, i2) { // from class: androidx.media3.session.f3
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i3) {
                    MediaControllerImplBase.this.lambda$removeMediaItems$35(this.b, this.c, iMediaSession, i3);
                }
            });
            removeMediaItemsInternal(i, i2);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekBack() {
        if (isPlayerCommandAvailable(11)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new h2(this));
            seekToInternalByOffset(-getSeekBackIncrement());
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekForward() {
        if (isPlayerCommandAvailable(12)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new k2(this));
            seekToInternalByOffset(getSeekForwardIncrement());
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekTo(long j) {
        if (isPlayerCommandAvailable(5)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(j) { // from class: androidx.media3.session.b2
                public final /* synthetic */ long b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$seekTo$10(this.b, iMediaSession, i);
                }
            });
            seekToInternal(getCurrentMediaItemIndex(), j);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToDefaultPosition() {
        if (isPlayerCommandAvailable(4)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new z1(this));
            seekToInternal(getCurrentMediaItemIndex(), -9223372036854775807L);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToNext() {
        if (isPlayerCommandAvailable(9)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new q0(this));
            Timeline currentTimeline = getCurrentTimeline();
            if (!currentTimeline.isEmpty() && !isPlayingAd()) {
                if (hasNextMediaItem()) {
                    seekToInternal(getNextMediaItemIndex(), -9223372036854775807L);
                    return;
                }
                Timeline.Window window = currentTimeline.getWindow(getCurrentMediaItemIndex(), new Timeline.Window());
                if (window.isDynamic && window.isLive()) {
                    seekToInternal(getCurrentMediaItemIndex(), -9223372036854775807L);
                }
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToNextMediaItem() {
        if (isPlayerCommandAvailable(8)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new a2(this));
            if (getNextMediaItemIndex() != -1) {
                seekToInternal(getNextMediaItemIndex(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToPrevious() {
        if (isPlayerCommandAvailable(7)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new u2(this));
            Timeline currentTimeline = getCurrentTimeline();
            if (!currentTimeline.isEmpty() && !isPlayingAd()) {
                boolean hasPreviousMediaItem = hasPreviousMediaItem();
                Timeline.Window window = currentTimeline.getWindow(getCurrentMediaItemIndex(), new Timeline.Window());
                if (!window.isDynamic || !window.isLive()) {
                    if (!hasPreviousMediaItem || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
                        seekToInternal(getCurrentMediaItemIndex(), 0);
                    } else {
                        seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
                    }
                } else if (hasPreviousMediaItem) {
                    seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
                }
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToPreviousMediaItem() {
        if (isPlayerCommandAvailable(6)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new n0(this));
            if (getPreviousMediaItemIndex() != -1) {
                seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ListenableFuture<SessionResult> sendCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        return dispatchRemoteSessionTaskWithSessionCommand(sessionCommand, new RemoteSessionTask(sessionCommand, bundle) { // from class: androidx.media3.session.l2
            public final /* synthetic */ SessionCommand b;
            public final /* synthetic */ Bundle c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
            public final void run(IMediaSession iMediaSession, int i) {
                MediaControllerImplBase.this.lambda$sendCustomCommand$21(this.b, this.c, iMediaSession, i);
            }
        });
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setDeviceMuted(boolean z) {
        if (isPlayerCommandAvailable(26)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(z) { // from class: androidx.media3.session.p1
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setDeviceMuted$55(this.b, iMediaSession, i);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.deviceMuted != z) {
                this.playerInfo = playerInfo.copyWithDeviceVolume(playerInfo.deviceVolume, z);
                this.listeners.queueEvent(30, new ListenerSet.Event(z) { // from class: androidx.media3.session.q1
                    public final /* synthetic */ boolean b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        MediaControllerImplBase.this.lambda$setDeviceMuted$56(this.b, (Player.Listener) obj);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setDeviceVolume(int i) {
        if (isPlayerCommandAvailable(25)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i) { // from class: androidx.media3.session.p
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$setDeviceVolume$49(this.b, iMediaSession, i2);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.deviceVolume != i) {
                this.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                this.listeners.queueEvent(30, new q(this, i));
                this.listeners.flushEvents();
            }
        }
    }

    public <T> void setFutureResult(int i, T t) {
        this.sequencedFutureManager.setFutureResult(i, t);
        getInstance().runOnApplicationLooper(new Runnable(i) { // from class: androidx.media3.session.d3
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaControllerImplBase.this.lambda$setFutureResult$73(this.b);
            }
        });
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem) {
        if (isPlayerCommandAvailable(31)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(mediaItem) { // from class: androidx.media3.session.b3
                public final /* synthetic */ MediaItem b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setMediaItem$22(this.b, iMediaSession, i);
                }
            });
            setMediaItemsInternal(Collections.singletonList(mediaItem), -1, -9223372036854775807L, true);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list) {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new m2(this, list));
            setMediaItemsInternal(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlayWhenReady(boolean z) {
        if (isPlayerCommandAvailable(1)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(z) { // from class: androidx.media3.session.u
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setPlayWhenReady$14(this.b, iMediaSession, i);
                }
            });
            setPlayWhenReady(z, 0, 1);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (isPlayerCommandAvailable(13)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(playbackParameters) { // from class: androidx.media3.session.h1
                public final /* synthetic */ PlaybackParameters b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setPlaybackParameters$15(this.b, iMediaSession, i);
                }
            });
            if (!this.playerInfo.playbackParameters.equals(playbackParameters)) {
                this.playerInfo = this.playerInfo.copyWithPlaybackParameters(playbackParameters);
                this.listeners.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.session.i1
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onPlaybackParametersChanged(PlaybackParameters.this);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackSpeed(float f) {
        if (isPlayerCommandAvailable(13)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(f) { // from class: androidx.media3.session.n2
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setPlaybackSpeed$17(this.b, iMediaSession, i);
                }
            });
            PlaybackParameters playbackParameters = this.playerInfo.playbackParameters;
            if (playbackParameters.speed != f) {
                PlaybackParameters withSpeed = playbackParameters.withSpeed(f);
                this.playerInfo = this.playerInfo.copyWithPlaybackParameters(withSpeed);
                this.listeners.queueEvent(12, new o2(withSpeed));
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        if (isPlayerCommandAvailable(19)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(mediaMetadata) { // from class: androidx.media3.session.k3
                public final /* synthetic */ MediaMetadata b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setPlaylistMetadata$28(this.b, iMediaSession, i);
                }
            });
            if (!this.playerInfo.playlistMetadata.equals(mediaMetadata)) {
                this.playerInfo = this.playerInfo.copyWithPlaylistMetadata(mediaMetadata);
                this.listeners.queueEvent(15, new p0(mediaMetadata, 1));
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ListenableFuture<SessionResult> setRating(String str, Rating rating) {
        return dispatchRemoteSessionTaskWithSessionCommand(SessionCommand.COMMAND_CODE_SESSION_SET_RATING, new o(this, rating, str));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setRepeatMode(int i) {
        if (isPlayerCommandAvailable(15)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i) { // from class: androidx.media3.session.z
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$setRepeatMode$43(this.b, iMediaSession, i2);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.repeatMode != i) {
                this.playerInfo = playerInfo.copyWithRepeatMode(i);
                this.listeners.queueEvent(8, new ListenerSet.Event(i) { // from class: androidx.media3.session.a0

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ int f57a;

                    {
                        this.f57a = r1;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onRepeatModeChanged(this.f57a);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setShuffleModeEnabled(boolean z) {
        if (isPlayerCommandAvailable(14)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(z) { // from class: androidx.media3.session.i3
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setShuffleModeEnabled$45(this.b, iMediaSession, i);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.shuffleModeEnabled != z) {
                this.playerInfo = playerInfo.copyWithShuffleModeEnabled(z);
                this.listeners.queueEvent(9, new ListenerSet.Event(z) { // from class: androidx.media3.session.j3

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f152a;

                    {
                        this.f152a = r1;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onShuffleModeEnabledChanged(this.f152a);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        if (isPlayerCommandAvailable(29)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(trackSelectionParameters) { // from class: androidx.media3.session.f1
                public final /* synthetic */ TrackSelectionParameters b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setTrackSelectionParameters$63(this.b, iMediaSession, i);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (trackSelectionParameters != playerInfo.trackSelectionParameters) {
                this.playerInfo = playerInfo.copyWithTrackSelectionParameters(trackSelectionParameters);
                this.listeners.queueEvent(19, new g1(trackSelectionParameters));
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurface(@Nullable Surface surface) {
        int i;
        if (isPlayerCommandAvailable(27)) {
            clearSurfacesAndCallbacks();
            this.videoSurface = surface;
            dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new RemoteSessionTask(surface) { // from class: androidx.media3.session.g2
                public final /* synthetic */ Surface b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$setVideoSurface$58(this.b, iMediaSession, i2);
                }
            });
            if (surface == null) {
                i = 0;
            } else {
                i = -1;
            }
            maybeNotifySurfaceSizeChanged(i, i);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceHolder(@Nullable SurfaceHolder surfaceHolder) {
        if (isPlayerCommandAvailable(27)) {
            if (surfaceHolder == null) {
                clearVideoSurface();
            } else if (this.videoSurfaceHolder != surfaceHolder) {
                clearSurfacesAndCallbacks();
                this.videoSurfaceHolder = surfaceHolder;
                surfaceHolder.addCallback(this.surfaceCallback);
                Surface surface = surfaceHolder.getSurface();
                if (surface == null || !surface.isValid()) {
                    this.videoSurface = null;
                    dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new f0(this));
                    maybeNotifySurfaceSizeChanged(0, 0);
                    return;
                }
                this.videoSurface = surface;
                dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new RemoteSessionTask(surface) { // from class: androidx.media3.session.e3
                    public final /* synthetic */ Surface b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                    public final void run(IMediaSession iMediaSession, int i) {
                        MediaControllerImplBase.this.lambda$setVideoSurfaceHolder$59(this.b, iMediaSession, i);
                    }
                });
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceView(@Nullable SurfaceView surfaceView) {
        SurfaceHolder surfaceHolder;
        if (isPlayerCommandAvailable(27)) {
            if (surfaceView == null) {
                surfaceHolder = null;
            } else {
                surfaceHolder = surfaceView.getHolder();
            }
            setVideoSurfaceHolder(surfaceHolder);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoTextureView(@Nullable TextureView textureView) {
        if (isPlayerCommandAvailable(27)) {
            if (textureView == null) {
                clearVideoSurface();
            } else if (this.videoTextureView != textureView) {
                clearSurfacesAndCallbacks();
                this.videoTextureView = textureView;
                textureView.setSurfaceTextureListener(this.surfaceCallback);
                SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                if (surfaceTexture == null) {
                    dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new l0(this));
                    maybeNotifySurfaceSizeChanged(0, 0);
                    return;
                }
                this.videoSurface = new Surface(surfaceTexture);
                dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new m0(this));
                maybeNotifySurfaceSizeChanged(textureView.getWidth(), textureView.getHeight());
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVolume(float f) {
        if (isPlayerCommandAvailable(24)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(f) { // from class: androidx.media3.session.k1
                public final /* synthetic */ float b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setVolume$47(this.b, iMediaSession, i);
                }
            });
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.volume != f) {
                this.playerInfo = playerInfo.copyWithVolume(f);
                this.listeners.queueEvent(22, new ListenerSet.Event(f) { // from class: androidx.media3.session.l1

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ float f169a;

                    {
                        this.f169a = r1;
                    }

                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onVolumeChanged(this.f169a);
                    }
                });
                this.listeners.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void stop() {
        if (isPlayerCommandAvailable(3)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new s1(this));
            PlayerInfo playerInfo = this.playerInfo;
            SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
            Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
            boolean z = sessionPositionInfo.isPlayingAd;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            SessionPositionInfo sessionPositionInfo2 = this.playerInfo.sessionPositionInfo;
            long j = sessionPositionInfo2.durationMs;
            long j2 = sessionPositionInfo2.positionInfo.positionMs;
            int calculateBufferedPercentage = MediaUtils.calculateBufferedPercentage(j2, j);
            SessionPositionInfo sessionPositionInfo3 = this.playerInfo.sessionPositionInfo;
            PlayerInfo copyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo, z, elapsedRealtime, j, j2, calculateBufferedPercentage, 0, sessionPositionInfo3.currentLiveOffsetMs, sessionPositionInfo3.contentDurationMs, sessionPositionInfo3.positionInfo.positionMs));
            this.playerInfo = copyWithSessionPositionInfo;
            if (copyWithSessionPositionInfo.playbackState != 1) {
                this.playerInfo = copyWithSessionPositionInfo.copyWithPlaybackState(1, copyWithSessionPositionInfo.playerError);
                this.listeners.queueEvent(4, new u1());
                this.listeners.flushEvents();
            }
        }
    }

    private ListenableFuture<SessionResult> dispatchRemoteSessionTaskWithSessionCommand(SessionCommand sessionCommand, RemoteSessionTask remoteSessionTask) {
        return dispatchRemoteSessionTaskWithSessionCommandInternal(0, sessionCommand, remoteSessionTask);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ListenableFuture<SessionResult> setRating(Rating rating) {
        return dispatchRemoteSessionTaskWithSessionCommand(SessionCommand.COMMAND_CODE_SESSION_SET_RATING, new v(this, rating));
    }

    private void setPlayWhenReady(boolean z, int i, int i2) {
        PlayerInfo playerInfo = this.playerInfo;
        if (playerInfo.playWhenReady != z || playerInfo.playbackSuppressionReason != i) {
            maybeUpdateCurrentPositionMs();
            this.lastSetPlayWhenReadyCalledTimeMs = SystemClock.elapsedRealtime();
            updatePlayerInfo(this.playerInfo.copyWithPlayWhenReady(z, i2, i), 0, i2, false, 5, false, 0);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItems(int i, List<MediaItem> list) {
        if (isPlayerCommandAvailable(20)) {
            Assertions.checkArgument(i >= 0);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, list, this) { // from class: androidx.media3.session.w

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ MediaControllerImplBase f279a;
                public final /* synthetic */ int b;
                public final /* synthetic */ List c;

                {
                    this.f279a = r3;
                    this.b = r1;
                    this.c = r2;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    this.f279a.lambda$addMediaItems$33(this.b, this.c, iMediaSession, i2);
                }
            });
            addMediaItemsInternal(i, list);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekTo(int i, long j) {
        if (isPlayerCommandAvailable(10)) {
            Assertions.checkArgument(i >= 0);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, j) { // from class: androidx.media3.session.t2
                public final /* synthetic */ int b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$seekTo$11(this.b, this.c, iMediaSession, i2);
                }
            });
            seekToInternal(i, j);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void seekToDefaultPosition(int i) {
        if (isPlayerCommandAvailable(10)) {
            Assertions.checkArgument(i >= 0);
            dispatchRemoteSessionTaskWithPlayerCommand(new j1(this, i));
            seekToInternal(i, -9223372036854775807L);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list, boolean z) {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(list, z) { // from class: androidx.media3.session.v1
                public final /* synthetic */ List b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setMediaItems$26(this.b, this.c, iMediaSession, i);
                }
            });
            setMediaItemsInternal(list, -1, -9223372036854775807L, z);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void addMediaItem(int i, MediaItem mediaItem) {
        if (isPlayerCommandAvailable(20)) {
            Assertions.checkArgument(i >= 0);
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(i, mediaItem) { // from class: androidx.media3.session.n1
                public final /* synthetic */ int b;
                public final /* synthetic */ MediaItem c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$addMediaItem$31(this.b, this.c, iMediaSession, i2);
                }
            });
            addMediaItemsInternal(i, Collections.singletonList(mediaItem));
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void clearVideoSurface(@Nullable Surface surface) {
        if (isPlayerCommandAvailable(27) && surface != null && this.videoSurface == surface) {
            clearVideoSurface();
        }
    }

    @Nullable
    public IMediaSession getSessionInterfaceWithSessionCommandIfAble(SessionCommand sessionCommand) {
        Assertions.checkArgument(sessionCommand.commandCode == 0);
        if (this.sessionCommands.contains(sessionCommand)) {
            return this.iSession;
        }
        Log.w(TAG, "Controller isn't allowed to call custom session command:" + sessionCommand.customAction);
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem, long j) {
        if (isPlayerCommandAvailable(31)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(mediaItem, j) { // from class: androidx.media3.session.t
                public final /* synthetic */ MediaItem b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setMediaItem$23(this.b, this.c, iMediaSession, i);
                }
            });
            setMediaItemsInternal(Collections.singletonList(mediaItem), -1, j, false);
        }
    }

    private PlayerInfo maskTimelineAndPositionInfo(PlayerInfo playerInfo, Timeline timeline, Player.PositionInfo positionInfo, SessionPositionInfo sessionPositionInfo, int i) {
        return new PlayerInfo.Builder(playerInfo).setTimeline(timeline).setOldPositionInfo(playerInfo.sessionPositionInfo.positionInfo).setNewPositionInfo(positionInfo).setSessionPositionInfo(sessionPositionInfo).setDiscontinuityReason(i).build();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list, int i, long j) {
        if (isPlayerCommandAvailable(20)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(list, i, j) { // from class: androidx.media3.session.c0
                public final /* synthetic */ List b;
                public final /* synthetic */ int c;
                public final /* synthetic */ long d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    MediaControllerImplBase.this.lambda$setMediaItems$27(this.b, this.c, this.d, iMediaSession, i2);
                }
            });
            setMediaItemsInternal(list, i, j, false);
        }
    }

    @Nullable
    private PeriodInfo getPeriodInfo(Timeline timeline, Timeline.Window window, Timeline.Period period, int i, long j) {
        Assertions.checkIndex(i, 0, timeline.getWindowCount());
        timeline.getWindow(i, window);
        if (j == -9223372036854775807L) {
            j = window.getDefaultPositionUs();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = window.firstPeriodIndex;
        timeline.getPeriod(i2, period);
        while (i2 < window.lastPeriodIndex && period.positionInWindowUs != j) {
            int i3 = i2 + 1;
            if (timeline.getPeriod(i3, period).positionInWindowUs > j) {
                break;
            }
            i2 = i3;
        }
        timeline.getPeriod(i2, period);
        return new PeriodInfo(i2, j - period.positionInWindowUs);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem, boolean z) {
        if (isPlayerCommandAvailable(31)) {
            dispatchRemoteSessionTaskWithPlayerCommand(new RemoteSessionTask(mediaItem, z) { // from class: androidx.media3.session.x2
                public final /* synthetic */ MediaItem b;
                public final /* synthetic */ boolean c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase.this.lambda$setMediaItem$24(this.b, this.c, iMediaSession, i);
                }
            });
            setMediaItemsInternal(Collections.singletonList(mediaItem), -1, -9223372036854775807L, z);
        }
    }

    /* loaded from: classes.dex */
    public class SurfaceCallback implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        private SurfaceCallback() {
            MediaControllerImplBase.this = r1;
        }

        public /* synthetic */ void lambda$onSurfaceTextureAvailable$2(IMediaSession iMediaSession, int i) {
            MediaControllerImplBase mediaControllerImplBase = MediaControllerImplBase.this;
            iMediaSession.setVideoSurface(mediaControllerImplBase.controllerStub, i, mediaControllerImplBase.videoSurface);
        }

        public /* synthetic */ void lambda$onSurfaceTextureDestroyed$3(IMediaSession iMediaSession, int i) {
            iMediaSession.setVideoSurface(MediaControllerImplBase.this.controllerStub, i, null);
        }

        public /* synthetic */ void lambda$surfaceCreated$0(IMediaSession iMediaSession, int i) {
            MediaControllerImplBase mediaControllerImplBase = MediaControllerImplBase.this;
            iMediaSession.setVideoSurface(mediaControllerImplBase.controllerStub, i, mediaControllerImplBase.videoSurface);
        }

        public /* synthetic */ void lambda$surfaceDestroyed$1(IMediaSession iMediaSession, int i) {
            iMediaSession.setVideoSurface(MediaControllerImplBase.this.controllerStub, i, null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            if (MediaControllerImplBase.this.videoTextureView != null && MediaControllerImplBase.this.videoTextureView.getSurfaceTexture() == surfaceTexture) {
                MediaControllerImplBase.this.videoSurface = new Surface(surfaceTexture);
                MediaControllerImplBase.this.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new d1(this));
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (MediaControllerImplBase.this.videoTextureView != null && MediaControllerImplBase.this.videoTextureView.getSurfaceTexture() == surfaceTexture) {
                MediaControllerImplBase.this.videoSurface = null;
                MediaControllerImplBase.this.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new n3(this));
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(0, 0);
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            if (MediaControllerImplBase.this.videoTextureView != null && MediaControllerImplBase.this.videoTextureView.getSurfaceTexture() == surfaceTexture) {
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(i, i2);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (MediaControllerImplBase.this.videoSurfaceHolder == surfaceHolder) {
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(i2, i3);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (MediaControllerImplBase.this.videoSurfaceHolder == surfaceHolder) {
                MediaControllerImplBase.this.videoSurface = surfaceHolder.getSurface();
                MediaControllerImplBase.this.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new g1(this));
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (MediaControllerImplBase.this.videoSurfaceHolder == surfaceHolder) {
                MediaControllerImplBase.this.videoSurface = null;
                MediaControllerImplBase.this.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(new e1(this));
                MediaControllerImplBase.this.maybeNotifySurfaceSizeChanged(0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
