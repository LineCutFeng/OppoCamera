package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.ConnectedControllersManager;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.PlayerInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MediaSessionStub extends IMediaSession.Stub {
    private static final String TAG = "MediaSessionStub";
    public static final int VERSION_INT = 1;
    private final ConnectedControllersManager<IBinder> connectedControllersManager;
    private final Set<MediaSession.ControllerInfo> pendingControllers = Collections.synchronizedSet(new HashSet());
    private final WeakReference<MediaSessionImpl> sessionImpl;
    private final MediaSessionManager sessionManager;

    /* loaded from: classes.dex */
    public static final class Controller2Cb implements MediaSession.ControllerCb {
        private final IMediaController iController;

        public Controller2Cb(IMediaController iMediaController) {
            this.iController = iMediaController;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != Controller2Cb.class) {
                return false;
            }
            return Util.areEqual(getCallbackBinder(), ((Controller2Cb) obj).getCallbackBinder());
        }

        public IBinder getCallbackBinder() {
            return this.iController.asBinder();
        }

        public int hashCode() {
            return ObjectsCompat.hash(getCallbackBinder());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
            this.iController.onAvailableCommandsChangedFromPlayer(i, commands.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onAvailableCommandsChangedFromSession(int i, SessionCommands sessionCommands, Player.Commands commands) {
            this.iController.onAvailableCommandsChangedFromSession(i, sessionCommands.toBundle(), commands.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onChildrenChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
            Bundle bundle;
            IMediaController iMediaController = this.iController;
            if (libraryParams == null) {
                bundle = null;
            } else {
                bundle = libraryParams.toBundle();
            }
            iMediaController.onChildrenChanged(i, str, i2, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onDisconnected(int i) {
            this.iController.onDisconnected(i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onLibraryResult(int i, LibraryResult<?> libraryResult) {
            this.iController.onLibraryResult(i, libraryResult.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2) {
            this.iController.onPeriodicSessionPositionInfoChanged(i, sessionPositionInfo.toBundle(z, z2));
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onPlayerInfoChanged(int i, PlayerInfo playerInfo, Player.Commands commands, boolean z, boolean z2, int i2) {
            boolean z3;
            boolean z4;
            boolean z5 = false;
            if (i2 != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            Assertions.checkState(z3);
            if (z || !commands.contains(17)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z2 || !commands.contains(30)) {
                z5 = true;
            }
            if (i2 >= 2) {
                this.iController.onPlayerInfoChangedWithExclusions(i, playerInfo.toBundle(commands, z, z2), new PlayerInfo.BundlingExclusions(z4, z5).toBundle());
            } else {
                this.iController.onPlayerInfoChanged(i, playerInfo.toBundle(commands, z, true), z4);
            }
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onRenderedFirstFrame(int i) {
            this.iController.onRenderedFirstFrame(i);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSearchResultChanged(int i, String str, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
            Bundle bundle;
            IMediaController iMediaController = this.iController;
            if (libraryParams == null) {
                bundle = null;
            } else {
                bundle = libraryParams.toBundle();
            }
            iMediaController.onSearchResultChanged(i, str, i2, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSessionExtrasChanged(int i, Bundle bundle) {
            this.iController.onExtrasChanged(i, bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void onSessionResult(int i, SessionResult sessionResult) {
            this.iController.onSessionResult(i, sessionResult.toBundle());
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void sendCustomCommand(int i, SessionCommand sessionCommand, Bundle bundle) {
            this.iController.onCustomCommand(i, sessionCommand.toBundle(), bundle);
        }

        @Override // androidx.media3.session.MediaSession.ControllerCb
        public void setCustomLayout(int i, List<CommandButton> list) {
            this.iController.onSetCustomLayout(i, BundleableUtil.toBundleList(list));
        }
    }

    /* loaded from: classes.dex */
    public interface ControllerPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo);
    }

    /* loaded from: classes.dex */
    public interface MediaItemPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List<MediaItem> list);
    }

    /* loaded from: classes.dex */
    public interface MediaItemsWithStartPositionPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition);
    }

    /* loaded from: classes.dex */
    public interface SessionTask<T, K extends MediaSessionImpl> {
        T run(K k, MediaSession.ControllerInfo controllerInfo, int i);
    }

    public MediaSessionStub(MediaSessionImpl mediaSessionImpl) {
        this.sessionImpl = new WeakReference<>(mediaSessionImpl);
        this.sessionManager = MediaSessionManager.getSessionManager(mediaSessionImpl.getContext());
        this.connectedControllersManager = new ConnectedControllersManager<>(mediaSessionImpl);
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, int i2, SessionTask<ListenableFuture<Void>, K> sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i, null, i2, sessionTask);
    }

    private static <K extends MediaSessionImpl> SessionTask<ListenableFuture<SessionResult>, K> handleMediaItemsWhenReady(SessionTask<ListenableFuture<List<MediaItem>>, K> sessionTask, MediaItemPlayerTask mediaItemPlayerTask) {
        return new SessionTask(mediaItemPlayerTask) { // from class: androidx.media3.session.u8
            public final /* synthetic */ MediaSessionStub.MediaItemPlayerTask b;

            {
                this.b = r2;
            }

            @Override // androidx.media3.session.MediaSessionStub.SessionTask
            public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
                return MediaSessionStub.lambda$handleMediaItemsWhenReady$6(MediaSessionStub.SessionTask.this, this.b, mediaSessionImpl, controllerInfo, i);
            }
        };
    }

    private static <K extends MediaSessionImpl> SessionTask<ListenableFuture<SessionResult>, K> handleMediaItemsWithStartPositionWhenReady(SessionTask<ListenableFuture<MediaSession.MediaItemsWithStartPosition>, K> sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask) {
        return new SessionTask(mediaItemsWithStartPositionPlayerTask) { // from class: androidx.media3.session.d9
            public final /* synthetic */ MediaSessionStub.MediaItemsWithStartPositionPlayerTask b;

            {
                this.b = r2;
            }

            @Override // androidx.media3.session.MediaSessionStub.SessionTask
            public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
                return MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$9(MediaSessionStub.SessionTask.this, this.b, mediaSessionImpl, controllerInfo, i);
            }
        };
    }

    private static <T, K extends MediaSessionImpl> ListenableFuture<Void> handleSessionTaskWhenReady(K k, MediaSession.ControllerInfo controllerInfo, int i, SessionTask<ListenableFuture<T>, K> sessionTask, Consumer<ListenableFuture<T>> consumer) {
        if (k.isReleased()) {
            return Futures.immediateVoidFuture();
        }
        ListenableFuture<T> run = sessionTask.run(k, controllerInfo, i);
        SettableFuture create = SettableFuture.create();
        run.addListener(new Runnable(create, consumer, run) { // from class: androidx.media3.session.r8
            public final /* synthetic */ SettableFuture b;
            public final /* synthetic */ Consumer c;
            public final /* synthetic */ ListenableFuture d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.lambda$handleSessionTaskWhenReady$15(MediaSessionImpl.this, this.b, this.c, this.d);
            }
        }, MoreExecutors.directExecutor());
        return create;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItem$34(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, ImmutableList.of(mediaItem));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItemWithIndex$36(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return mediaSessionImpl.onAddMediaItemsOnHandler(controllerInfo, ImmutableList.of(mediaItem));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$addMediaItemWithIndex$37(int i, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        playerWrapper.addMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i), list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$addMediaItemsWithIndex$41(int i, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        playerWrapper.addMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i), list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$16(MediaSession.ControllerInfo controllerInfo, MediaSessionImpl mediaSessionImpl, IMediaController iMediaController) {
        boolean z;
        Throwable th;
        try {
            this.pendingControllers.remove(controllerInfo);
            if (mediaSessionImpl.isReleased()) {
                try {
                    iMediaController.onDisconnected(0);
                } catch (RemoteException unused) {
                }
            } else {
                IBinder callbackBinder = ((Controller2Cb) Assertions.checkStateNotNull((Controller2Cb) controllerInfo.getControllerCb())).getCallbackBinder();
                MediaSession.ConnectionResult onConnectOnHandler = mediaSessionImpl.onConnectOnHandler(controllerInfo);
                if (onConnectOnHandler.isAccepted || controllerInfo.isTrusted()) {
                    if (!onConnectOnHandler.isAccepted) {
                        onConnectOnHandler = MediaSession.ConnectionResult.accept(SessionCommands.EMPTY, Player.Commands.EMPTY);
                    }
                    if (this.connectedControllersManager.isConnected(controllerInfo)) {
                        Log.w(TAG, "Controller " + controllerInfo + " has sent connection request multiple times");
                    }
                    this.connectedControllersManager.addController(callbackBinder, controllerInfo, onConnectOnHandler.availableSessionCommands, onConnectOnHandler.availablePlayerCommands);
                    SequencedFutureManager sequencedFutureManager = (SequencedFutureManager) Assertions.checkStateNotNull(this.connectedControllersManager.getSequencedFutureManager(controllerInfo));
                    PlayerWrapper playerWrapper = mediaSessionImpl.getPlayerWrapper();
                    ConnectionState connectionState = new ConnectionState(MediaLibraryInfo.VERSION_INT, 1, this, mediaSessionImpl.getSessionActivity(), onConnectOnHandler.availableSessionCommands, onConnectOnHandler.availablePlayerCommands, playerWrapper.getAvailableCommands(), mediaSessionImpl.getToken().getExtras(), playerWrapper.createPlayerInfoForBundling());
                    if (mediaSessionImpl.isReleased()) {
                        try {
                            iMediaController.onDisconnected(0);
                        } catch (RemoteException unused2) {
                        }
                    } else {
                        try {
                            iMediaController.onConnected(sequencedFutureManager.obtainNextSequenceNumber(), connectionState.toBundle());
                            z = true;
                        } catch (RemoteException unused3) {
                            z = false;
                        }
                        try {
                            mediaSessionImpl.onPostConnectOnHandler(controllerInfo);
                            if (!z) {
                                try {
                                    iMediaController.onDisconnected(0);
                                } catch (RemoteException unused4) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (!z) {
                                try {
                                    iMediaController.onDisconnected(0);
                                } catch (RemoteException unused5) {
                                }
                            }
                            throw th;
                        }
                    }
                } else {
                    try {
                        iMediaController.onDisconnected(0);
                    } catch (RemoteException unused6) {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$dispatchSessionTaskWithSessionCommand$14(MediaSession.ControllerInfo controllerInfo, SessionCommand sessionCommand, int i, int i2, SessionTask sessionTask, MediaSessionImpl mediaSessionImpl) {
        if (this.connectedControllersManager.isConnected(controllerInfo)) {
            if (sessionCommand != null) {
                if (!this.connectedControllersManager.isSessionCommandAvailable(controllerInfo, sessionCommand)) {
                    sendSessionResult(controllerInfo, i, new SessionResult(-4));
                    return;
                }
            } else if (!this.connectedControllersManager.isSessionCommandAvailable(controllerInfo, i2)) {
                sendSessionResult(controllerInfo, i, new SessionResult(-4));
                return;
            }
            sessionTask.run(mediaSessionImpl, controllerInfo, i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$flushCommandQueue$53(MediaSession.ControllerInfo controllerInfo) {
        this.connectedControllersManager.flushCommandQueue(controllerInfo);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMediaItemsWhenReady$4(MediaSessionImpl mediaSessionImpl, MediaItemPlayerTask mediaItemPlayerTask, MediaSession.ControllerInfo controllerInfo, List list) {
        if (!mediaSessionImpl.isReleased()) {
            mediaItemPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), controllerInfo, list);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWhenReady$5(MediaSessionImpl mediaSessionImpl, MediaItemPlayerTask mediaItemPlayerTask, MediaSession.ControllerInfo controllerInfo, List list) {
        return Util.postOrRunWithCompletion(mediaSessionImpl.getApplicationHandler(), new Runnable(mediaItemPlayerTask, controllerInfo, list) { // from class: androidx.media3.session.p8
            public final /* synthetic */ MediaSessionStub.MediaItemPlayerTask b;
            public final /* synthetic */ MediaSession.ControllerInfo c;
            public final /* synthetic */ List d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.lambda$handleMediaItemsWhenReady$4(MediaSessionImpl.this, this.b, this.c, this.d);
            }
        }, new SessionResult(0));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWhenReady$6(SessionTask sessionTask, MediaItemPlayerTask mediaItemPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        if (mediaSessionImpl.isReleased()) {
            return Futures.immediateFuture(new SessionResult(-100));
        }
        return Util.transformFutureAsync((ListenableFuture) sessionTask.run(mediaSessionImpl, controllerInfo, i), new AsyncFunction(mediaItemPlayerTask, controllerInfo) { // from class: androidx.media3.session.y8
            public final /* synthetic */ MediaSessionStub.MediaItemPlayerTask b;
            public final /* synthetic */ MediaSession.ControllerInfo c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public final ListenableFuture apply(Object obj) {
                return MediaSessionStub.lambda$handleMediaItemsWhenReady$5(MediaSessionImpl.this, this.b, this.c, (List) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMediaItemsWithStartPositionWhenReady$7(MediaSessionImpl mediaSessionImpl, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        if (!mediaSessionImpl.isReleased()) {
            mediaItemsWithStartPositionPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), mediaItemsWithStartPosition);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWithStartPositionWhenReady$8(MediaSessionImpl mediaSessionImpl, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        return Util.postOrRunWithCompletion(mediaSessionImpl.getApplicationHandler(), new Runnable(mediaItemsWithStartPositionPlayerTask, mediaItemsWithStartPosition) { // from class: androidx.media3.session.q9
            public final /* synthetic */ MediaSessionStub.MediaItemsWithStartPositionPlayerTask b;
            public final /* synthetic */ MediaSession.MediaItemsWithStartPosition c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$7(MediaSessionImpl.this, this.b, this.c);
            }
        }, new SessionResult(0));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWithStartPositionWhenReady$9(SessionTask sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        if (mediaSessionImpl.isReleased()) {
            return Futures.immediateFuture(new SessionResult(-100));
        }
        return Util.transformFutureAsync((ListenableFuture) sessionTask.run(mediaSessionImpl, controllerInfo, i), new AsyncFunction(mediaItemsWithStartPositionPlayerTask) { // from class: androidx.media3.session.x7
            public final /* synthetic */ MediaSessionStub.MediaItemsWithStartPositionPlayerTask b;

            {
                this.b = r2;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public final ListenableFuture apply(Object obj) {
                return MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$8(MediaSessionImpl.this, this.b, (MediaSession.MediaItemsWithStartPosition) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleSessionTaskWhenReady$15(MediaSessionImpl mediaSessionImpl, SettableFuture settableFuture, Consumer consumer, ListenableFuture listenableFuture) {
        if (mediaSessionImpl.isReleased()) {
            settableFuture.set(null);
            return;
        }
        try {
            consumer.accept(listenableFuture);
            settableFuture.set(null);
        } catch (Throwable th) {
            settableFuture.setException(th);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$play$19(PlayerWrapper playerWrapper) {
        MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
        if (mediaSessionImpl != null && !mediaSessionImpl.isReleased() && mediaSessionImpl.onPlayRequested()) {
            playerWrapper.play();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$queueSessionTaskWithPlayerCommand$12(SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return (ListenableFuture) sessionTask.run(mediaSessionImpl, controllerInfo, i);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queueSessionTaskWithPlayerCommand$13(MediaSession.ControllerInfo controllerInfo, int i, int i2, MediaSessionImpl mediaSessionImpl, SessionTask sessionTask) {
        if (!this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, i)) {
            sendSessionResult(controllerInfo, i2, new SessionResult(-4));
            return;
        }
        int onPlayerCommandRequestOnHandler = mediaSessionImpl.onPlayerCommandRequestOnHandler(controllerInfo, i);
        if (onPlayerCommandRequestOnHandler != 0) {
            sendSessionResult(controllerInfo, i2, new SessionResult(onPlayerCommandRequestOnHandler));
        } else if (i == 27) {
            sessionTask.run(mediaSessionImpl, controllerInfo, i2);
        } else {
            this.connectedControllersManager.addToCommandQueue(controllerInfo, new ConnectedControllersManager.AsyncCommand(mediaSessionImpl, controllerInfo, i2) { // from class: androidx.media3.session.l8
                public final /* synthetic */ MediaSessionImpl b;
                public final /* synthetic */ MediaSession.ControllerInfo c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // androidx.media3.session.ConnectedControllersManager.AsyncCommand
                public final ListenableFuture run() {
                    return MediaSessionStub.lambda$queueSessionTaskWithPlayerCommand$12(MediaSessionStub.SessionTask.this, this.b, this.c, this.d);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$release$18(IMediaController iMediaController) {
        this.connectedControllersManager.removeController((ConnectedControllersManager<IBinder>) iMediaController.asBinder());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$removeMediaItem$42(int i, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.removeMediaItem(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$removeMediaItems$43(int i, int i2, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.removeMediaItems(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i), maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$seekToDefaultPositionWithMediaItemIndex$21(int i, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.seekToDefaultPosition(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$seekToWithMediaItemIndex$23(int i, long j, PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        playerWrapper.seekTo(maybeCorrectMediaItemIndex(controllerInfo, playerWrapper, i), j);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendLibraryResultWhenReady$10(MediaSession.ControllerInfo controllerInfo, int i, ListenableFuture listenableFuture) {
        LibraryResult libraryResult;
        try {
            libraryResult = (LibraryResult) Assertions.checkNotNull((LibraryResult) listenableFuture.get(), "LibraryResult must not be null");
        } catch (InterruptedException | ExecutionException unused) {
            libraryResult = LibraryResult.ofError(-1);
        } catch (CancellationException unused2) {
            libraryResult = LibraryResult.ofError(1);
        }
        sendLibraryResult(controllerInfo, i, libraryResult);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$sendLibraryResultWhenReady$11(SessionTask sessionTask, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return handleSessionTaskWhenReady(mediaLibrarySessionImpl, controllerInfo, i, sessionTask, new Consumer(i) { // from class: androidx.media3.session.i8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                MediaSessionStub.lambda$sendLibraryResultWhenReady$10(MediaSession.ControllerInfo.this, this.b, (ListenableFuture) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$sendSessionResultSuccess$1(ControllerPlayerTask controllerPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        if (mediaSessionImpl.isReleased()) {
            return Futures.immediateVoidFuture();
        }
        controllerPlayerTask.run(mediaSessionImpl.getPlayerWrapper(), controllerInfo);
        sendSessionResult(controllerInfo, i, new SessionResult(0));
        return Futures.immediateVoidFuture();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendSessionResultWhenReady$2(MediaSession.ControllerInfo controllerInfo, int i, ListenableFuture listenableFuture) {
        SessionResult sessionResult;
        int i2;
        try {
            sessionResult = (SessionResult) Assertions.checkNotNull((SessionResult) listenableFuture.get(), "SessionResult must not be null");
        } catch (InterruptedException | ExecutionException e) {
            if (e.getCause() instanceof UnsupportedOperationException) {
                i2 = -6;
            } else {
                i2 = -1;
            }
            sessionResult = new SessionResult(i2);
        } catch (CancellationException unused) {
            sessionResult = new SessionResult(1);
        }
        sendSessionResult(controllerInfo, i, sessionResult);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$sendSessionResultWhenReady$3(SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return handleSessionTaskWhenReady(mediaSessionImpl, controllerInfo, i, sessionTask, new Consumer(i) { // from class: androidx.media3.session.m8
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                MediaSessionStub.lambda$sendSessionResultWhenReady$2(MediaSession.ControllerInfo.this, this.b, (ListenableFuture) obj);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemWithResetPosition$30(MediaItem mediaItem, boolean z, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        int i2;
        long j;
        ImmutableList of = ImmutableList.of(mediaItem);
        if (z) {
            i2 = -1;
        } else {
            i2 = mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex();
        }
        if (z) {
            j = -9223372036854775807L;
        } else {
            j = mediaSessionImpl.getPlayerWrapper().getCurrentPosition();
        }
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, of, i2, j);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemWithStartPosition$29(MediaItem mediaItem, long j, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, ImmutableList.of(mediaItem), 0, j);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemsWithResetPosition$31(List list, boolean z, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        int i2;
        long j;
        if (z) {
            i2 = -1;
        } else {
            i2 = mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex();
        }
        if (z) {
            j = -9223372036854775807L;
        } else {
            j = mediaSessionImpl.getPlayerWrapper().getCurrentPosition();
        }
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, list, i2, j);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemsWithStartIndex$32(List list, int i, long j, MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
        int i3;
        if (i == -1) {
            i3 = mediaSessionImpl.getPlayerWrapper().getCurrentMediaItemIndex();
        } else {
            i3 = i;
        }
        if (i == -1) {
            j = mediaSessionImpl.getPlayerWrapper().getCurrentPosition();
        }
        return mediaSessionImpl.onSetMediaItemsOnHandler(controllerInfo, list, i3, j);
    }

    private int maybeCorrectMediaItemIndex(MediaSession.ControllerInfo controllerInfo, PlayerWrapper playerWrapper, int i) {
        if (!playerWrapper.isCommandAvailable(17) || this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 17) || !this.connectedControllersManager.isPlayerCommandAvailable(controllerInfo, 16)) {
            return i;
        }
        return i + playerWrapper.getCurrentMediaItemIndex();
    }

    private <K extends MediaSessionImpl> void queueSessionTaskWithPlayerCommand(IMediaController iMediaController, int i, int i2, SessionTask<ListenableFuture<Void>, K> sessionTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller != null) {
                    Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new Runnable(controller, i2, i, mediaSessionImpl, sessionTask) { // from class: androidx.media3.session.w8
                        public final /* synthetic */ MediaSession.ControllerInfo b;
                        public final /* synthetic */ int c;
                        public final /* synthetic */ int d;
                        public final /* synthetic */ MediaSessionImpl e;
                        public final /* synthetic */ MediaSessionStub.SessionTask f;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaSessionStub.this.lambda$queueSessionTaskWithPlayerCommand$13(this.b, this.c, this.d, this.e, this.f);
                        }
                    });
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private static void sendLibraryResult(MediaSession.ControllerInfo controllerInfo, int i, LibraryResult<?> libraryResult) {
        try {
            ((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).onLibraryResult(i, libraryResult);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send result to browser " + controllerInfo, e);
        }
    }

    private static <V, K extends MediaLibrarySessionImpl> SessionTask<ListenableFuture<Void>, K> sendLibraryResultWhenReady(SessionTask<ListenableFuture<LibraryResult<V>>, K> sessionTask) {
        return new g4(sessionTask);
    }

    private static void sendSessionResult(MediaSession.ControllerInfo controllerInfo, int i, SessionResult sessionResult) {
        try {
            ((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb())).onSessionResult(i, sessionResult);
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send result to controller " + controllerInfo, e);
        }
    }

    private static <K extends MediaSessionImpl> SessionTask<ListenableFuture<Void>, K> sendSessionResultSuccess(Consumer<PlayerWrapper> consumer) {
        return sendSessionResultSuccess(new r2(consumer));
    }

    private static <K extends MediaSessionImpl> SessionTask<ListenableFuture<Void>, K> sendSessionResultWhenReady(SessionTask<ListenableFuture<SessionResult>, K> sessionTask) {
        return new r6(sessionTask);
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItem(@Nullable IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new c1(MediaItem.CREATOR.fromBundle(bundle)), new k9())));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemWithIndex(@Nullable IMediaController iMediaController, int i, int i2, Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new SessionTask() { // from class: androidx.media3.session.n9
                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i3) {
                        return MediaSessionStub.lambda$addMediaItemWithIndex$36(MediaItem.this, mediaSessionImpl, controllerInfo, i3);
                    }
                }, new MediaItemPlayerTask(i2) { // from class: androidx.media3.session.o9
                    public final /* synthetic */ int b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
                    public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
                        MediaSessionStub.this.lambda$addMediaItemWithIndex$37(this.b, playerWrapper, controllerInfo, list);
                    }
                })));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItems(@Nullable IMediaController iMediaController, int i, @Nullable IBinder iBinder) {
        if (iMediaController != null && iBinder != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new p3(BundleableUtil.fromBundleList(MediaItem.CREATOR, BundleListRetriever.getList(iBinder))), new e9())));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemsWithIndex(@Nullable IMediaController iMediaController, int i, int i2, @Nullable IBinder iBinder) {
        if (iMediaController != null && iBinder != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(new j0(BundleableUtil.fromBundleList(MediaItem.CREATOR, BundleListRetriever.getList(iBinder))), new m7(this, i2))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void clearMediaItems(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new x9()));
        }
    }

    public void connect(IMediaController iMediaController, int i, int i2, String str, int i3, int i4, Bundle bundle) {
        MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(str, i3, i4);
        MediaSession.ControllerInfo controllerInfo = new MediaSession.ControllerInfo(remoteUserInfo, i, i2, this.sessionManager.isTrustedForMediaControl(remoteUserInfo), new Controller2Cb(iMediaController), bundle);
        MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
        if (mediaSessionImpl == null || mediaSessionImpl.isReleased()) {
            try {
                iMediaController.onDisconnected(0);
            } catch (RemoteException unused) {
            }
        } else {
            this.pendingControllers.add(controllerInfo);
            Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new Runnable(controllerInfo, mediaSessionImpl, iMediaController) { // from class: androidx.media3.session.c8
                public final /* synthetic */ MediaSession.ControllerInfo b;
                public final /* synthetic */ MediaSessionImpl c;
                public final /* synthetic */ IMediaController d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MediaSessionStub.this.lambda$connect$16(this.b, this.c, this.d);
                }
            });
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void decreaseDeviceVolume(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new d8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void flushCommandQueue(@Nullable IMediaController iMediaController) {
        if (iMediaController != null) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
                if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                    MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                    if (controller != null) {
                        Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new c5(1, this, controller));
                    }
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void getChildren(@Nullable IMediaController iMediaController, int i, String str, int i2, int i3, @Nullable Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParams;
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "getChildren(): Ignoring empty parentId");
            } else if (i2 < 0) {
                Log.w(TAG, "getChildren(): Ignoring negative page");
            } else if (i3 < 1) {
                Log.w(TAG, "getChildren(): Ignoring pageSize less than 1");
            } else {
                if (bundle == null) {
                    libraryParams = null;
                } else {
                    libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
                }
                dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_LIBRARY_GET_CHILDREN, sendLibraryResultWhenReady(new SessionTask(str, i2, i3, libraryParams) { // from class: androidx.media3.session.x8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f299a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ MediaLibraryService.LibraryParams d;

                    {
                        this.f299a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
                        return ((MediaLibrarySessionImpl) mediaSessionImpl).onGetChildrenOnHandler(controllerInfo, this.f299a, this.b, this.c, this.d);
                    }
                }));
            }
        }
    }

    public ConnectedControllersManager<IBinder> getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    @Override // androidx.media3.session.IMediaSession
    public void getItem(@Nullable IMediaController iMediaController, int i, @Nullable String str) {
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "getItem(): Ignoring empty mediaId");
            } else {
                dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_LIBRARY_GET_ITEM, sendLibraryResultWhenReady(new a1(str)));
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void getLibraryRoot(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParams;
        if (iMediaController != null) {
            if (bundle == null) {
                libraryParams = null;
            } else {
                libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
            }
            dispatchSessionTaskWithSessionCommand(iMediaController, i, 50000, sendLibraryResultWhenReady(new i4(libraryParams)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void getSearchResult(@Nullable IMediaController iMediaController, int i, String str, int i2, int i3, @Nullable Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParams;
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "getSearchResult(): Ignoring empty query");
            } else if (i2 < 0) {
                Log.w(TAG, "getSearchResult(): Ignoring negative page");
            } else if (i3 < 1) {
                Log.w(TAG, "getSearchResult(): Ignoring pageSize less than 1");
            } else {
                if (bundle == null) {
                    libraryParams = null;
                } else {
                    libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
                }
                dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_LIBRARY_GET_SEARCH_RESULT, sendLibraryResultWhenReady(new SessionTask(str, i2, i3, libraryParams) { // from class: androidx.media3.session.a8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f65a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ MediaLibraryService.LibraryParams d;

                    {
                        this.f65a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
                        return ((MediaLibrarySessionImpl) mediaSessionImpl).onGetSearchResultOnHandler(controllerInfo, this.f65a, this.b, this.c, this.d);
                    }
                }));
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void increaseDeviceVolume(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new j8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItem(@Nullable IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new Consumer(i2, i3) { // from class: androidx.media3.session.s9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f248a;
                public final /* synthetic */ int b;

                {
                    this.f248a = r1;
                    this.b = r2;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).moveMediaItem(this.f248a, this.b);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItems(@Nullable IMediaController iMediaController, int i, int i2, int i3, int i4) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new Consumer(i2, i3, i4) { // from class: androidx.media3.session.f8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f115a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.f115a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).moveMediaItems(this.f115a, this.b, this.c);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void onControllerResult(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                SessionResult fromBundle = SessionResult.CREATOR.fromBundle(bundle);
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    SequencedFutureManager sequencedFutureManager = this.connectedControllersManager.getSequencedFutureManager((ConnectedControllersManager<IBinder>) iMediaController.asBinder());
                    if (sequencedFutureManager != null) {
                        sequencedFutureManager.setFutureResult(i, fromBundle);
                    }
                } finally {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                }
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void onCustomCommand(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle, @Nullable Bundle bundle2) {
        if (iMediaController != null && bundle != null && bundle2 != null) {
            try {
                SessionCommand fromBundle = SessionCommand.CREATOR.fromBundle(bundle);
                dispatchSessionTaskWithSessionCommand(iMediaController, i, fromBundle, sendSessionResultWhenReady(new SessionTask(bundle2) { // from class: androidx.media3.session.g8
                    public final /* synthetic */ Bundle b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                        return mediaSessionImpl.onCustomCommandOnHandler(controllerInfo, SessionCommand.this, this.b);
                    }
                }));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void pause(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 1, sendSessionResultSuccess(new s8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void play(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 1, sendSessionResultSuccess(new h0(this)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void prepare(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 2, sendSessionResultSuccess(new i9()));
        }
    }

    public void release() {
        for (MediaSession.ControllerInfo controllerInfo : this.connectedControllersManager.getConnectedControllers()) {
            MediaSession.ControllerCb controllerCb = controllerInfo.getControllerCb();
            if (controllerCb != null) {
                try {
                    controllerCb.onDisconnected(0);
                } catch (RemoteException unused) {
                }
            }
        }
        for (MediaSession.ControllerInfo controllerInfo2 : this.pendingControllers) {
            MediaSession.ControllerCb controllerCb2 = controllerInfo2.getControllerCb();
            if (controllerCb2 != null) {
                try {
                    controllerCb2.onDisconnected(0);
                } catch (RemoteException unused2) {
                }
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItem(@Nullable IMediaController iMediaController, int i, int i2) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new q(this, i2)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItems(@Nullable IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new ControllerPlayerTask(i2, i3) { // from class: androidx.media3.session.u9
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
                public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
                    MediaSessionStub.this.lambda$removeMediaItems$43(this.b, this.c, playerWrapper, controllerInfo);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void search(@Nullable IMediaController iMediaController, int i, String str, @Nullable Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParams;
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "search(): Ignoring empty query");
                return;
            }
            if (bundle == null) {
                libraryParams = null;
            } else {
                libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
            }
            dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_LIBRARY_SEARCH, sendLibraryResultWhenReady(new SessionTask(str, libraryParams) { // from class: androidx.media3.session.v8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f277a;
                public final /* synthetic */ MediaLibraryService.LibraryParams b;

                {
                    this.f277a = r1;
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaSessionStub.SessionTask
                public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                    return ((MediaLibrarySessionImpl) mediaSessionImpl).onSearchOnHandler(controllerInfo, this.f277a, this.b);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekBack(IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 11, sendSessionResultSuccess(new c9()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekForward(IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 12, sendSessionResultSuccess(new q8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekTo(@Nullable IMediaController iMediaController, int i, long j) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 5, sendSessionResultSuccess(new Consumer(j) { // from class: androidx.media3.session.z7

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f318a;

                {
                    this.f318a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).seekTo(this.f318a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPosition(IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 4, sendSessionResultSuccess(new n8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 10, sendSessionResultSuccess(new ControllerPlayerTask(i2) { // from class: androidx.media3.session.y9
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
                public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
                    MediaSessionStub.this.lambda$seekToDefaultPositionWithMediaItemIndex$21(this.b, playerWrapper, controllerInfo);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNext(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 9, sendSessionResultSuccess(new b8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNextMediaItem(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 8, sendSessionResultSuccess(new t8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPrevious(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 7, sendSessionResultSuccess(new b9()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPreviousMediaItem(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 6, sendSessionResultSuccess(new k8()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 10, sendSessionResultSuccess(new ControllerPlayerTask(i2, j) { // from class: androidx.media3.session.f9
                public final /* synthetic */ int b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
                public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
                    MediaSessionStub.this.lambda$seekToWithMediaItemIndex$23(this.b, this.c, playerWrapper, controllerInfo);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceMuted(@Nullable IMediaController iMediaController, int i, boolean z) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new Consumer(z) { // from class: androidx.media3.session.j9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f157a;

                {
                    this.f157a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setDeviceMuted(this.f157a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceVolume(@Nullable IMediaController iMediaController, int i, int i2) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 25, sendSessionResultSuccess(new Consumer(i2) { // from class: androidx.media3.session.h8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f137a;

                {
                    this.f137a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setDeviceVolume(this.f137a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItem(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        setMediaItemWithResetPosition(iMediaController, i, bundle, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithResetPosition(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle, boolean z) {
        if (iMediaController != null && bundle != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new SessionTask(z) { // from class: androidx.media3.session.p9
                    public final /* synthetic */ boolean b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                        return MediaSessionStub.lambda$setMediaItemWithResetPosition$30(MediaItem.this, this.b, mediaSessionImpl, controllerInfo, i2);
                    }
                }, new v9(0))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithStartPosition(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle, long j) {
        if (iMediaController != null && bundle != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new SessionTask(j) { // from class: androidx.media3.session.g9
                    public final /* synthetic */ long b;

                    {
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                        return MediaSessionStub.lambda$setMediaItemWithStartPosition$29(MediaItem.this, this.b, mediaSessionImpl, controllerInfo, i2);
                    }
                }, new h9())));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItems(@Nullable IMediaController iMediaController, int i, @Nullable IBinder iBinder) {
        setMediaItemsWithResetPosition(iMediaController, i, iBinder, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithResetPosition(@Nullable IMediaController iMediaController, int i, @Nullable IBinder iBinder, boolean z) {
        if (iMediaController != null && iBinder != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new SessionTask(BundleableUtil.fromBundleList(MediaItem.CREATOR, BundleListRetriever.getList(iBinder)), z) { // from class: androidx.media3.session.z9

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f320a;
                    public final /* synthetic */ boolean b;

                    {
                        this.f320a = r1;
                        this.b = r2;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                        return MediaSessionStub.lambda$setMediaItemsWithResetPosition$31(this.f320a, this.b, mediaSessionImpl, controllerInfo, i2);
                    }
                }, new y7())));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithStartIndex(@Nullable IMediaController iMediaController, int i, @Nullable IBinder iBinder, int i2, long j) {
        if (iMediaController != null && iBinder != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(new SessionTask(BundleableUtil.fromBundleList(MediaItem.CREATOR, BundleListRetriever.getList(iBinder)), i2, j) { // from class: androidx.media3.session.m9

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f188a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ long c;

                    {
                        this.f188a = r1;
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i3) {
                        return MediaSessionStub.lambda$setMediaItemsWithStartIndex$32(this.f188a, this.b, this.c, mediaSessionImpl, controllerInfo, i3);
                    }
                }, new h9())));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlayWhenReady(@Nullable IMediaController iMediaController, int i, boolean z) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 1, sendSessionResultSuccess(new Consumer(z) { // from class: androidx.media3.session.e8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f105a;

                {
                    this.f105a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setPlayWhenReady(this.f105a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackParameters(@Nullable IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(new k2(PlaybackParameters.CREATOR.fromBundle(bundle))));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackSpeed(@Nullable IMediaController iMediaController, int i, float f) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(new Consumer(f) { // from class: androidx.media3.session.z8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ float f319a;

                {
                    this.f319a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setPlaybackSpeed(this.f319a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaylistMetadata(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 19, sendSessionResultSuccess(new x(MediaMetadata.CREATOR.fromBundle(bundle))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaMetadata", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRating(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_SESSION_SET_RATING, sendSessionResultWhenReady(new f2(Rating.CREATOR.fromBundle(bundle))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for Rating", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRatingWithMediaId(@Nullable IMediaController iMediaController, int i, String str, @Nullable Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "setRatingWithMediaId(): Ignoring empty mediaId");
                return;
            }
            try {
                dispatchSessionTaskWithSessionCommand(iMediaController, i, SessionCommand.COMMAND_CODE_SESSION_SET_RATING, sendSessionResultWhenReady(new d6(str, Rating.CREATOR.fromBundle(bundle))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for Rating", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRepeatMode(@Nullable IMediaController iMediaController, int i, int i2) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 15, sendSessionResultSuccess(new p6(i2)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setShuffleModeEnabled(@Nullable IMediaController iMediaController, int i, boolean z) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 14, sendSessionResultSuccess(new Consumer(z) { // from class: androidx.media3.session.w9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f289a;

                {
                    this.f289a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setShuffleModeEnabled(this.f289a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setTrackSelectionParameters(@Nullable IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController != null) {
            try {
                queueSessionTaskWithPlayerCommand(iMediaController, i, 29, sendSessionResultSuccess(new z1(TrackSelectionParameters.fromBundle(bundle))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for TrackSelectionParameters", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVideoSurface(@Nullable IMediaController iMediaController, int i, @Nullable Surface surface) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 27, sendSessionResultSuccess(new s(surface)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVolume(@Nullable IMediaController iMediaController, int i, float f) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 24, sendSessionResultSuccess(new Consumer(f) { // from class: androidx.media3.session.o8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ float f207a;

                {
                    this.f207a = r1;
                }

                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    ((PlayerWrapper) obj).setVolume(this.f207a);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void stop(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 3, sendSessionResultSuccess(new a9()));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void subscribe(@Nullable IMediaController iMediaController, int i, String str, @Nullable Bundle bundle) {
        MediaLibraryService.LibraryParams libraryParams;
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "subscribe(): Ignoring empty parentId");
                return;
            }
            if (bundle == null) {
                libraryParams = null;
            } else {
                libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
            }
            dispatchSessionTaskWithSessionCommand(iMediaController, i, 50001, sendLibraryResultWhenReady(new SessionTask(str, libraryParams) { // from class: androidx.media3.session.t9

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f258a;
                public final /* synthetic */ MediaLibraryService.LibraryParams b;

                {
                    this.f258a = r1;
                    this.b = r2;
                }

                @Override // androidx.media3.session.MediaSessionStub.SessionTask
                public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                    return ((MediaLibrarySessionImpl) mediaSessionImpl).onSubscribeOnHandler(controllerInfo, this.f258a, this.b);
                }
            }));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void unsubscribe(@Nullable IMediaController iMediaController, int i, String str) {
        if (iMediaController != null) {
            if (TextUtils.isEmpty(str)) {
                Log.w(TAG, "unsubscribe(): Ignoring empty parentId");
            } else {
                dispatchSessionTaskWithSessionCommand(iMediaController, i, 50002, sendLibraryResultWhenReady(new SessionTask(str) { // from class: androidx.media3.session.r9

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f239a;

                    {
                        this.f239a = r1;
                    }

                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i2) {
                        return ((MediaLibrarySessionImpl) mediaSessionImpl).onUnsubscribeOnHandler(controllerInfo, this.f239a);
                    }
                }));
            }
        }
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, SessionCommand sessionCommand, SessionTask<ListenableFuture<Void>, K> sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i, sessionCommand, 0, sessionTask);
    }

    private static <K extends MediaSessionImpl> SessionTask<ListenableFuture<Void>, K> sendSessionResultSuccess(ControllerPlayerTask controllerPlayerTask) {
        return new y0(controllerPlayerTask);
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, @Nullable SessionCommand sessionCommand, int i2, SessionTask<ListenableFuture<Void>, K> sessionTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
            if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                MediaSession.ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller != null) {
                    Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new Runnable(controller, sessionCommand, i, i2, sessionTask, mediaSessionImpl) { // from class: androidx.media3.session.l9
                        public final /* synthetic */ MediaSession.ControllerInfo b;
                        public final /* synthetic */ SessionCommand c;
                        public final /* synthetic */ int d;
                        public final /* synthetic */ int e;
                        public final /* synthetic */ MediaSessionStub.SessionTask f;
                        public final /* synthetic */ MediaSessionImpl g;

                        {
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                            this.g = r7;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            MediaSessionStub.this.lambda$dispatchSessionTaskWithSessionCommand$14(this.b, this.c, this.d, this.e, this.f, this.g);
                        }
                    });
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void release(@Nullable IMediaController iMediaController, int i) {
        if (iMediaController != null) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                MediaSessionImpl mediaSessionImpl = this.sessionImpl.get();
                if (mediaSessionImpl != null && !mediaSessionImpl.isReleased()) {
                    Util.postOrRun(mediaSessionImpl.getApplicationHandler(), new f(1, this, iMediaController));
                }
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void connect(@Nullable IMediaController iMediaController, int i, @Nullable Bundle bundle) {
        if (iMediaController != null && bundle != null) {
            try {
                ConnectionRequest fromBundle = ConnectionRequest.CREATOR.fromBundle(bundle);
                int callingUid = Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                long clearCallingIdentity = Binder.clearCallingIdentity();
                if (callingPid == 0) {
                    callingPid = fromBundle.pid;
                }
                try {
                    connect(iMediaController, fromBundle.libraryVersion, fromBundle.controllerInterfaceVersion, fromBundle.packageName, callingPid, callingUid, fromBundle.connectionHints);
                } finally {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                }
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for ConnectionRequest", e);
            }
        }
    }
}
