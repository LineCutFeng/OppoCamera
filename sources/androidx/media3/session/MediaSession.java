package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media.MediaSessionManager;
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
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.SessionCommands;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Longs;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.oplus.aiunit.vision.smc;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class MediaSession {
    private final MediaSessionImpl impl;
    private static final Object STATIC_LOCK = new Object();
    @GuardedBy("STATIC_LOCK")
    private static final HashMap<String, MediaSession> SESSION_ID_TO_SESSION_MAP = new HashMap<>();

    /* loaded from: classes.dex */
    public static final class Builder extends BuilderBase<MediaSession, Builder, Callback> {
        public Builder(Context context, Player player) {
            super(context, player, new Callback() { // from class: androidx.media3.session.MediaSession.Builder.1
            });
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        public MediaSession build() {
            if (this.bitmapLoader == null) {
                this.bitmapLoader = new CacheBitmapLoader(new SimpleBitmapLoader());
            }
            return new MediaSession(this.context, this.id, this.player, this.sessionActivity, this.callback, this.extras, (BitmapLoader) Assertions.checkNotNull(this.bitmapLoader));
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        @UnstableApi
        public Builder setBitmapLoader(BitmapLoader bitmapLoader) {
            return (Builder) super.setBitmapLoader(bitmapLoader);
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        public Builder setCallback(Callback callback) {
            return (Builder) super.setCallback((Builder) callback);
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        public Builder setExtras(Bundle bundle) {
            return (Builder) super.setExtras(bundle);
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        public Builder setId(String str) {
            return (Builder) super.setId(str);
        }

        @Override // androidx.media3.session.MediaSession.BuilderBase
        public Builder setSessionActivity(PendingIntent pendingIntent) {
            return (Builder) super.setSessionActivity(pendingIntent);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class BuilderBase<T extends MediaSession, U extends BuilderBase<T, U, C>, C extends Callback> {
        BitmapLoader bitmapLoader;
        C callback;
        final Context context;
        final Player player;
        @Nullable
        PendingIntent sessionActivity;
        String id = "";
        Bundle extras = Bundle.EMPTY;

        public BuilderBase(Context context, Player player, C c) {
            this.context = (Context) Assertions.checkNotNull(context);
            this.player = (Player) Assertions.checkNotNull(player);
            Assertions.checkArgument(player.canAdvertiseSession());
            this.callback = c;
        }

        public abstract T build();

        public U setBitmapLoader(BitmapLoader bitmapLoader) {
            this.bitmapLoader = bitmapLoader;
            return this;
        }

        public U setCallback(C c) {
            this.callback = (C) ((Callback) Assertions.checkNotNull(c));
            return this;
        }

        public U setExtras(Bundle bundle) {
            this.extras = new Bundle((Bundle) Assertions.checkNotNull(bundle));
            return this;
        }

        public U setId(String str) {
            this.id = (String) Assertions.checkNotNull(str);
            return this;
        }

        public U setSessionActivity(PendingIntent pendingIntent) {
            this.sessionActivity = (PendingIntent) Assertions.checkNotNull(pendingIntent);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface Callback {
        /* access modifiers changed from: private */
        static /* synthetic */ ListenableFuture lambda$onSetMediaItems$0(int i, long j, List list) {
            return Futures.immediateFuture(new MediaItemsWithStartPosition(list, i, j));
        }

        default ListenableFuture<List<MediaItem>> onAddMediaItems(MediaSession mediaSession, ControllerInfo controllerInfo, List<MediaItem> list) {
            return Futures.immediateFailedFuture(new UnsupportedOperationException());
        }

        default ConnectionResult onConnect(MediaSession mediaSession, ControllerInfo controllerInfo) {
            return ConnectionResult.accept(new SessionCommands.Builder().addAllSessionCommands().build(), new Player.Commands.Builder().addAllCommands().build());
        }

        default ListenableFuture<SessionResult> onCustomCommand(MediaSession mediaSession, ControllerInfo controllerInfo, SessionCommand sessionCommand, Bundle bundle) {
            return Futures.immediateFuture(new SessionResult(-6));
        }

        default int onPlayerCommandRequest(MediaSession mediaSession, ControllerInfo controllerInfo, int i) {
            return 0;
        }

        @UnstableApi
        default ListenableFuture<MediaItemsWithStartPosition> onSetMediaItems(MediaSession mediaSession, ControllerInfo controllerInfo, List<MediaItem> list, int i, long j) {
            return Util.transformFutureAsync(onAddMediaItems(mediaSession, controllerInfo, list), new smc(i, j));
        }

        default ListenableFuture<SessionResult> onSetRating(MediaSession mediaSession, ControllerInfo controllerInfo, String str, Rating rating) {
            return Futures.immediateFuture(new SessionResult(-6));
        }

        default ListenableFuture<SessionResult> onSetRating(MediaSession mediaSession, ControllerInfo controllerInfo, Rating rating) {
            return Futures.immediateFuture(new SessionResult(-6));
        }

        default void onDisconnected(MediaSession mediaSession, ControllerInfo controllerInfo) {
        }

        default void onPostConnect(MediaSession mediaSession, ControllerInfo controllerInfo) {
        }
    }

    /* loaded from: classes.dex */
    public static final class ConnectionResult {
        public final Player.Commands availablePlayerCommands;
        public final SessionCommands availableSessionCommands;
        public final boolean isAccepted;

        private ConnectionResult(boolean z, SessionCommands sessionCommands, Player.Commands commands) {
            this.isAccepted = z;
            this.availableSessionCommands = (SessionCommands) Assertions.checkNotNull(sessionCommands);
            this.availablePlayerCommands = (Player.Commands) Assertions.checkNotNull(commands);
        }

        public static ConnectionResult accept(SessionCommands sessionCommands, Player.Commands commands) {
            return new ConnectionResult(true, sessionCommands, commands);
        }

        public static ConnectionResult reject() {
            return new ConnectionResult(false, SessionCommands.EMPTY, Player.Commands.EMPTY);
        }
    }

    /* loaded from: classes.dex */
    public static final class ControllerInfo {
        @UnstableApi
        public static final int LEGACY_CONTROLLER_INTERFACE_VERSION = 0;
        public static final int LEGACY_CONTROLLER_VERSION = 0;
        private final Bundle connectionHints;
        @Nullable
        private final ControllerCb controllerCb;
        private final int interfaceVersion;
        private final boolean isTrusted;
        private final int libraryVersion;
        private final MediaSessionManager.RemoteUserInfo remoteUserInfo;

        public ControllerInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo, int i, int i2, boolean z, @Nullable ControllerCb controllerCb, Bundle bundle) {
            this.remoteUserInfo = remoteUserInfo;
            this.libraryVersion = i;
            this.interfaceVersion = i2;
            this.isTrusted = z;
            this.controllerCb = controllerCb;
            this.connectionHints = bundle;
        }

        public static ControllerInfo createLegacyControllerInfo() {
            return new ControllerInfo(new MediaSessionManager.RemoteUserInfo(MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER, -1, -1), 0, 0, false, null, Bundle.EMPTY);
        }

        @VisibleForTesting(otherwise = 2)
        public static ControllerInfo createTestOnlyControllerInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo, int i, int i2, boolean z, Bundle bundle) {
            return new ControllerInfo(remoteUserInfo, i, i2, z, null, bundle);
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof ControllerInfo)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ControllerInfo controllerInfo = (ControllerInfo) obj;
            ControllerCb controllerCb = this.controllerCb;
            if (controllerCb == null && controllerInfo.controllerCb == null) {
                return this.remoteUserInfo.equals(controllerInfo.remoteUserInfo);
            }
            return Util.areEqual(controllerCb, controllerInfo.controllerCb);
        }

        public Bundle getConnectionHints() {
            return new Bundle(this.connectionHints);
        }

        @Nullable
        public ControllerCb getControllerCb() {
            return this.controllerCb;
        }

        public int getControllerVersion() {
            return this.libraryVersion;
        }

        @UnstableApi
        public int getInterfaceVersion() {
            return this.interfaceVersion;
        }

        public String getPackageName() {
            return this.remoteUserInfo.getPackageName();
        }

        public MediaSessionManager.RemoteUserInfo getRemoteUserInfo() {
            return this.remoteUserInfo;
        }

        public int getUid() {
            return this.remoteUserInfo.getUid();
        }

        public int hashCode() {
            return Objects.hashCode(this.controllerCb, this.remoteUserInfo);
        }

        public boolean isTrusted() {
            return this.isTrusted;
        }

        public String toString() {
            return "ControllerInfo {pkg=" + this.remoteUserInfo.getPackageName() + ", uid=" + this.remoteUserInfo.getUid() + "})";
        }
    }

    /* loaded from: classes.dex */
    public interface Listener {
        void onNotificationRefreshRequired(MediaSession mediaSession);

        boolean onPlayRequested(MediaSession mediaSession);
    }

    @UnstableApi
    /* loaded from: classes.dex */
    public static final class MediaItemsWithStartPosition {
        public final ImmutableList<MediaItem> mediaItems;
        public final int startIndex;
        public final long startPositionMs;

        public MediaItemsWithStartPosition(List<MediaItem> list, int i, long j) {
            this.mediaItems = ImmutableList.copyOf((Collection) list);
            this.startIndex = i;
            this.startPositionMs = j;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemsWithStartPosition)) {
                return false;
            }
            MediaItemsWithStartPosition mediaItemsWithStartPosition = (MediaItemsWithStartPosition) obj;
            if (!this.mediaItems.equals(mediaItemsWithStartPosition.mediaItems) || !Util.areEqual(Integer.valueOf(this.startIndex), Integer.valueOf(mediaItemsWithStartPosition.startIndex)) || !Util.areEqual(Long.valueOf(this.startPositionMs), Long.valueOf(mediaItemsWithStartPosition.startPositionMs))) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return Longs.hashCode(this.startPositionMs) + (((this.mediaItems.hashCode() * 31) + this.startIndex) * 31);
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.session");
    }

    public MediaSession(Context context, String str, Player player, @Nullable PendingIntent pendingIntent, Callback callback, Bundle bundle, BitmapLoader bitmapLoader) {
        synchronized (STATIC_LOCK) {
            HashMap<String, MediaSession> hashMap = SESSION_ID_TO_SESSION_MAP;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
        }
        this.impl = createImpl(context, str, player, pendingIntent, callback, bundle, bitmapLoader);
    }

    @Nullable
    public static MediaSession getSession(Uri uri) {
        synchronized (STATIC_LOCK) {
            for (MediaSession mediaSession : SESSION_ID_TO_SESSION_MAP.values()) {
                if (Util.areEqual(mediaSession.getUri(), uri)) {
                    return mediaSession;
                }
            }
            return null;
        }
    }

    private Uri getUri() {
        return this.impl.getUri();
    }

    public void broadcastCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        boolean z;
        Assertions.checkNotNull(sessionCommand);
        Assertions.checkNotNull(bundle);
        if (sessionCommand.commandCode == 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "command must be a custom command");
        this.impl.broadcastCustomCommand(sessionCommand, bundle);
    }

    public void clearListener() {
        this.impl.clearMediaSessionListener();
    }

    public MediaSessionImpl createImpl(Context context, String str, Player player, @Nullable PendingIntent pendingIntent, Callback callback, Bundle bundle, BitmapLoader bitmapLoader) {
        return new MediaSessionImpl(this, context, str, player, pendingIntent, callback, bundle, bitmapLoader);
    }

    @UnstableApi
    public BitmapLoader getBitmapLoader() {
        return this.impl.getBitmapLoader();
    }

    public List<ControllerInfo> getConnectedControllers() {
        return this.impl.getConnectedControllers();
    }

    public String getId() {
        return this.impl.getId();
    }

    public MediaSessionImpl getImpl() {
        return this.impl;
    }

    public IBinder getLegacyBrowserServiceBinder() {
        return this.impl.getLegacyBrowserServiceBinder();
    }

    public Player getPlayer() {
        return this.impl.getPlayerWrapper().getWrappedPlayer();
    }

    @Nullable
    public PendingIntent getSessionActivity() {
        return this.impl.getSessionActivity();
    }

    public MediaSessionCompat getSessionCompat() {
        return this.impl.getSessionCompat();
    }

    @UnstableApi
    public MediaSessionCompat.Token getSessionCompatToken() {
        return this.impl.getSessionCompat().getSessionToken();
    }

    public SessionToken getToken() {
        return this.impl.getToken();
    }

    public void handleControllerConnectionFromService(IMediaController iMediaController, int i, int i2, String str, int i3, int i4, Bundle bundle) {
        this.impl.connectFromService(iMediaController, i, i2, str, i3, i4, bundle);
    }

    public boolean isReleased() {
        return this.impl.isReleased();
    }

    public void release() {
        try {
            synchronized (STATIC_LOCK) {
                SESSION_ID_TO_SESSION_MAP.remove(this.impl.getId());
            }
            this.impl.release();
        } catch (Exception unused) {
        }
    }

    public ListenableFuture<SessionResult> sendCustomCommand(ControllerInfo controllerInfo, SessionCommand sessionCommand, Bundle bundle) {
        boolean z;
        Assertions.checkNotNull(controllerInfo);
        Assertions.checkNotNull(sessionCommand);
        Assertions.checkNotNull(bundle);
        if (sessionCommand.commandCode == 0) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z, "command must be a custom command");
        return this.impl.sendCustomCommand(controllerInfo, sessionCommand, bundle);
    }

    public void setAvailableCommands(ControllerInfo controllerInfo, SessionCommands sessionCommands, Player.Commands commands) {
        Assertions.checkNotNull(controllerInfo, "controller must not be null");
        Assertions.checkNotNull(sessionCommands, "sessionCommands must not be null");
        Assertions.checkNotNull(commands, "playerCommands must not be null");
        this.impl.setAvailableCommands(controllerInfo, sessionCommands, commands);
    }

    public ListenableFuture<SessionResult> setCustomLayout(ControllerInfo controllerInfo, List<CommandButton> list) {
        Assertions.checkNotNull(controllerInfo, "controller must not be null");
        Assertions.checkNotNull(list, "layout must not be null");
        return this.impl.setCustomLayout(controllerInfo, list);
    }

    public void setLegacyControllerConnectionTimeoutMs(long j) {
        this.impl.setLegacyControllerConnectionTimeoutMs(j);
    }

    public void setListener(Listener listener) {
        this.impl.setMediaSessionListener(listener);
    }

    public void setPlayer(Player player) {
        boolean z;
        Assertions.checkNotNull(player);
        Assertions.checkArgument(player.canAdvertiseSession());
        boolean z2 = true;
        if (player.getApplicationLooper() == getPlayer().getApplicationLooper()) {
            z = true;
        } else {
            z = false;
        }
        Assertions.checkArgument(z);
        if (player.getApplicationLooper() != Looper.myLooper()) {
            z2 = false;
        }
        Assertions.checkState(z2);
        this.impl.setPlayer(player);
    }

    public void setSessionExtras(Bundle bundle) {
        Assertions.checkNotNull(bundle);
        this.impl.setSessionExtras(bundle);
    }

    @VisibleForTesting
    public void setSessionPositionUpdateDelayMs(long j) {
        this.impl.setSessionPositionUpdateDelayMsOnHandler(j);
    }

    public void setSessionExtras(ControllerInfo controllerInfo, Bundle bundle) {
        Assertions.checkNotNull(controllerInfo, "controller must not be null");
        Assertions.checkNotNull(bundle);
        this.impl.setSessionExtras(controllerInfo, bundle);
    }

    public void setCustomLayout(List<CommandButton> list) {
        Assertions.checkNotNull(list, "layout must not be null");
        this.impl.setCustomLayout(list);
    }

    /* loaded from: classes.dex */
    public interface ControllerCb {
        default void onDisconnected(int i) {
        }

        default void onRenderedFirstFrame(int i) {
        }

        default void onAudioAttributesChanged(int i, AudioAttributes audioAttributes) {
        }

        default void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
        }

        default void onDeviceInfoChanged(int i, DeviceInfo deviceInfo) {
        }

        default void onIsLoadingChanged(int i, boolean z) {
        }

        default void onIsPlayingChanged(int i, boolean z) {
        }

        default void onLibraryResult(int i, LibraryResult<?> libraryResult) {
        }

        default void onMediaMetadataChanged(int i, MediaMetadata mediaMetadata) {
        }

        default void onPlaybackParametersChanged(int i, PlaybackParameters playbackParameters) {
        }

        default void onPlaybackSuppressionReasonChanged(int i, int i2) {
        }

        default void onPlayerError(int i, @Nullable PlaybackException playbackException) {
        }

        default void onPlaylistMetadataChanged(int i, MediaMetadata mediaMetadata) {
        }

        default void onRepeatModeChanged(int i, int i2) {
        }

        default void onSeekBackIncrementChanged(int i, long j) {
        }

        default void onSeekForwardIncrementChanged(int i, long j) {
        }

        default void onSessionExtrasChanged(int i, Bundle bundle) {
        }

        default void onSessionResult(int i, SessionResult sessionResult) {
        }

        default void onShuffleModeEnabledChanged(int i, boolean z) {
        }

        default void onTrackSelectionParametersChanged(int i, TrackSelectionParameters trackSelectionParameters) {
        }

        default void onTracksChanged(int i, Tracks tracks) {
        }

        default void onVideoSizeChanged(int i, VideoSize videoSize) {
        }

        default void onVolumeChanged(int i, float f) {
        }

        default void setCustomLayout(int i, List<CommandButton> list) {
        }

        default void onAvailableCommandsChangedFromSession(int i, SessionCommands sessionCommands, Player.Commands commands) {
        }

        default void onDeviceVolumeChanged(int i, int i2, boolean z) {
        }

        default void onMediaItemTransition(int i, @Nullable MediaItem mediaItem, int i2) {
        }

        default void onPlayWhenReadyChanged(int i, boolean z, int i2) {
        }

        default void onPlaybackStateChanged(int i, int i2, @Nullable PlaybackException playbackException) {
        }

        default void onPlayerChanged(int i, @Nullable PlayerWrapper playerWrapper, PlayerWrapper playerWrapper2) {
        }

        default void onTimelineChanged(int i, Timeline timeline, int i2) {
        }

        default void sendCustomCommand(int i, SessionCommand sessionCommand, Bundle bundle) {
        }

        default void onChildrenChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        }

        default void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2) {
        }

        default void onPositionDiscontinuity(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i2) {
        }

        default void onSearchResultChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        }

        default void onPlayerInfoChanged(int i, PlayerInfo playerInfo, Player.Commands commands, boolean z, boolean z2, int i2) {
        }
    }
}
