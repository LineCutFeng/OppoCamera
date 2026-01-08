package androidx.media3.session;

import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaNotification;
import androidx.media3.session.MediaNotificationManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MediaNotificationManager {
    private static final String TAG = "MediaNtfMng";
    private final MediaNotification.ActionFactory actionFactory;
    @Nullable
    private MediaNotification mediaNotification;
    private final MediaNotification.Provider mediaNotificationProvider;
    private final MediaSessionService mediaSessionService;
    private final NotificationManagerCompat notificationManagerCompat;
    private final Intent startSelfIntent;
    private int totalNotificationCount;
    private final Executor mainExecutor = new Executor(new Handler(Looper.getMainLooper())) { // from class: androidx.media3.session.b6

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Handler f73a;

        {
            this.f73a = r1;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            Util.postOrRun(this.f73a, runnable);
        }
    };
    private final Map<MediaSession, ListenableFuture<MediaController>> controllerMap = new HashMap();
    private final Map<MediaSession, ImmutableList<CommandButton>> customLayoutMap = new HashMap();
    private boolean startedInForeground = false;

    @RequiresApi(24)
    /* loaded from: classes.dex */
    public static class Api24 {
        private Api24() {
        }

        @DoNotInline
        public static void stopForeground(MediaSessionService mediaSessionService, boolean z) {
            int i;
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            mediaSessionService.stopForeground(i);
        }
    }

    @RequiresApi(29)
    /* loaded from: classes.dex */
    public static class Api29 {
        private Api29() {
        }

        @DoNotInline
        public static void startForeground(MediaSessionService mediaSessionService, MediaNotification mediaNotification) {
            try {
                mediaSessionService.startForeground(mediaNotification.notificationId, mediaNotification.notification, 2);
            } catch (RuntimeException e) {
                Log.e(MediaNotificationManager.TAG, "The service must be declared with a foregroundServiceType that includes  mediaPlayback");
                throw e;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class MediaControllerListener implements MediaController.Listener, Player.Listener {
        private final Map<MediaSession, ImmutableList<CommandButton>> customLayoutMap;
        private final MediaSessionService mediaSessionService;
        private final MediaSession session;

        public MediaControllerListener(MediaSessionService mediaSessionService, MediaSession mediaSession, Map<MediaSession, ImmutableList<CommandButton>> map) {
            this.mediaSessionService = mediaSessionService;
            this.session = mediaSession;
            this.customLayoutMap = map;
        }

        public void onConnected() {
            if (MediaNotificationManager.shouldShowNotification(this.session)) {
                this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            }
        }

        @Override // androidx.media3.session.MediaController.Listener
        public void onDisconnected(MediaController mediaController) {
            this.mediaSessionService.removeSession(this.session);
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onEvents(Player player, Player.Events events) {
            if (events.containsAny(4, 5, 14, 0)) {
                this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            }
        }

        @Override // androidx.media3.session.MediaController.Listener
        public ListenableFuture<SessionResult> onSetCustomLayout(MediaController mediaController, List<CommandButton> list) {
            this.customLayoutMap.put(this.session, ImmutableList.copyOf((Collection) list));
            this.mediaSessionService.onUpdateNotificationInternal(this.session, false);
            return Futures.immediateFuture(new SessionResult(0));
        }
    }

    public MediaNotificationManager(MediaSessionService mediaSessionService, MediaNotification.Provider provider, MediaNotification.ActionFactory actionFactory) {
        this.mediaSessionService = mediaSessionService;
        this.mediaNotificationProvider = provider;
        this.actionFactory = actionFactory;
        this.notificationManagerCompat = NotificationManagerCompat.from(mediaSessionService);
        this.startSelfIntent = new Intent(mediaSessionService, mediaSessionService.getClass());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$addSession$1(ListenableFuture listenableFuture, MediaControllerListener mediaControllerListener, MediaSession mediaSession) {
        try {
            mediaControllerListener.onConnected();
            ((MediaController) listenableFuture.get(0, TimeUnit.MILLISECONDS)).addListener(mediaControllerListener);
        } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused) {
            this.mediaSessionService.removeSession(mediaSession);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNotification$3(int i, MediaSession mediaSession, MediaNotification mediaNotification) {
        this.mainExecutor.execute(new Runnable(i, mediaSession, mediaNotification) { // from class: androidx.media3.session.c6
            public final /* synthetic */ int b;
            public final /* synthetic */ MediaSession c;
            public final /* synthetic */ MediaNotification d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaNotificationManager.this.lambda$updateNotification$2(this.b, this.c, this.d);
            }
        });
    }

    private void maybeStopForegroundService(boolean z) {
        MediaNotification mediaNotification;
        List<MediaSession> sessions = this.mediaSessionService.getSessions();
        for (int i = 0; i < sessions.size(); i++) {
            if (MediaSessionService.shouldRunInForeground(sessions.get(i), false)) {
                return;
            }
        }
        stopForeground(z);
        if (z && (mediaNotification = this.mediaNotification) != null) {
            this.notificationManagerCompat.cancel(mediaNotification.notificationId);
            this.totalNotificationCount++;
            this.mediaNotification = null;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: onNotificationUpdated */
    public void lambda$updateNotification$2(int i, MediaSession mediaSession, MediaNotification mediaNotification) {
        if (i == this.totalNotificationCount) {
            updateNotificationInternal(mediaSession, mediaNotification, MediaSessionService.shouldRunInForeground(mediaSession, false));
        }
    }

    /* access modifiers changed from: private */
    public static boolean shouldShowNotification(MediaSession mediaSession) {
        Player player = mediaSession.getPlayer();
        if (player.getCurrentTimeline().isEmpty() || player.getPlaybackState() == 1) {
            return false;
        }
        return true;
    }

    private void startForeground(MediaNotification mediaNotification) {
        ContextCompat.startForegroundService(this.mediaSessionService, this.startSelfIntent);
        if (Util.SDK_INT >= 29) {
            Api29.startForeground(this.mediaSessionService, mediaNotification);
        } else {
            this.mediaSessionService.startForeground(mediaNotification.notificationId, mediaNotification.notification);
        }
        this.startedInForeground = true;
    }

    private void stopForeground(boolean z) {
        boolean z2;
        int i = Util.SDK_INT;
        if (i >= 24) {
            Api24.stopForeground(this.mediaSessionService, z);
        } else {
            MediaSessionService mediaSessionService = this.mediaSessionService;
            if (z || i < 21) {
                z2 = true;
            } else {
                z2 = false;
            }
            mediaSessionService.stopForeground(z2);
        }
        this.startedInForeground = false;
    }

    private void updateNotificationInternal(MediaSession mediaSession, MediaNotification mediaNotification, boolean z) {
        if (Util.SDK_INT >= 21) {
            mediaNotification.notification.extras.putParcelable(NotificationCompat.EXTRA_MEDIA_SESSION, (MediaSession.Token) mediaSession.getSessionCompat().getSessionToken().getToken());
        }
        this.mediaNotification = mediaNotification;
        if (z) {
            startForeground(mediaNotification);
            return;
        }
        this.notificationManagerCompat.notify(mediaNotification.notificationId, mediaNotification.notification);
        maybeStopForegroundService(false);
    }

    public void addSession(MediaSession mediaSession) {
        if (!this.controllerMap.containsKey(mediaSession)) {
            this.customLayoutMap.put(mediaSession, ImmutableList.of());
            MediaControllerListener mediaControllerListener = new MediaControllerListener(this.mediaSessionService, mediaSession, this.customLayoutMap);
            ListenableFuture<MediaController> buildAsync = new MediaController.Builder(this.mediaSessionService, mediaSession.getToken()).setListener(mediaControllerListener).setApplicationLooper(Looper.getMainLooper()).buildAsync();
            buildAsync.addListener(new Runnable(buildAsync, mediaControllerListener, mediaSession) { // from class: androidx.media3.session.a6
                public final /* synthetic */ ListenableFuture b;
                public final /* synthetic */ MediaNotificationManager.MediaControllerListener c;
                public final /* synthetic */ MediaSession d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MediaNotificationManager.this.lambda$addSession$1(this.b, this.c, this.d);
                }
            }, this.mainExecutor);
            this.controllerMap.put(mediaSession, buildAsync);
        }
    }

    public boolean isStartedInForeground() {
        return this.startedInForeground;
    }

    public void onCustomAction(MediaSession mediaSession, final String str, Bundle bundle) {
        SessionCommand sessionCommand;
        ListenableFuture<MediaController> listenableFuture = this.controllerMap.get(mediaSession);
        if (listenableFuture != null) {
            try {
                MediaController mediaController = (MediaController) Assertions.checkStateNotNull((MediaController) Futures.getDone(listenableFuture));
                if (!this.mediaNotificationProvider.handleCustomCommand(mediaSession, str, bundle)) {
                    UnmodifiableIterator<SessionCommand> it = mediaController.getAvailableSessionCommands().commands.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            sessionCommand = null;
                            break;
                        }
                        sessionCommand = it.next();
                        if (sessionCommand.commandCode == 0 && sessionCommand.customAction.equals(str)) {
                            break;
                        }
                    }
                    if (sessionCommand != null && mediaController.getAvailableSessionCommands().contains(sessionCommand)) {
                        Futures.addCallback(mediaController.sendCustomCommand(sessionCommand, Bundle.EMPTY), new FutureCallback<SessionResult>(this) { // from class: androidx.media3.session.MediaNotificationManager.1
                            @Override // com.google.common.util.concurrent.FutureCallback
                            public void onFailure(Throwable th) {
                                Log.w(MediaNotificationManager.TAG, "custom command " + str + " produced an error: " + th.getMessage(), th);
                            }

                            public void onSuccess(SessionResult sessionResult) {
                            }
                        }, MoreExecutors.directExecutor());
                    }
                }
            } catch (ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    public void removeSession(MediaSession mediaSession) {
        this.customLayoutMap.remove(mediaSession);
        ListenableFuture<MediaController> remove = this.controllerMap.remove(mediaSession);
        if (remove != null) {
            MediaController.releaseFuture(remove);
        }
    }

    public void updateNotification(MediaSession mediaSession, boolean z) {
        if (!this.mediaSessionService.isSessionAdded(mediaSession) || !shouldShowNotification(mediaSession)) {
            maybeStopForegroundService(true);
            return;
        }
        int i = this.totalNotificationCount + 1;
        this.totalNotificationCount = i;
        updateNotificationInternal(mediaSession, this.mediaNotificationProvider.createNotification(mediaSession, (ImmutableList) Assertions.checkStateNotNull(this.customLayoutMap.get(mediaSession)), this.actionFactory, new MediaNotification.Provider.Callback(i, mediaSession) { // from class: androidx.media3.session.z5
            public final /* synthetic */ int b;
            public final /* synthetic */ MediaSession c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // androidx.media3.session.MediaNotification.Provider.Callback
            public final void onNotificationChanged(MediaNotification mediaNotification) {
                MediaNotificationManager.this.lambda$updateNotification$3(this.b, this.c, mediaNotification);
            }
        }), z);
    }
}
