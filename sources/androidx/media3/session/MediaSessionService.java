package androidx.media3.session;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.view.KeyEvent;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.MediaSessionManager;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.session.DefaultMediaNotificationProvider;
import androidx.media3.session.IMediaSessionService;
import androidx.media3.session.MediaNotification;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class MediaSessionService extends Service {
    public static final String SERVICE_INTERFACE;
    private static final String TAG;
    @GuardedBy("lock")
    private DefaultActionFactory actionFactory;
    @Nullable
    @GuardedBy("lock")
    private Listener listener;
    @GuardedBy("lock")
    private MediaNotificationManager mediaNotificationManager;
    @GuardedBy("lock")
    private MediaNotification.Provider mediaNotificationProvider;
    @Nullable
    @GuardedBy("lock")
    private MediaSessionServiceStub stub;
    private final Object lock = new Object();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    @GuardedBy("lock")
    private final Map<String, MediaSession> sessions = new ArrayMap();
    @GuardedBy("lock")
    private boolean defaultMethodCalled = false;

    @RequiresApi(31)
    /* loaded from: classes.dex */
    public static final class Api31 {
        private Api31() {
        }

        @DoNotInline
        public static boolean instanceOfForegroundServiceStartNotAllowedException(IllegalStateException illegalStateException) {
            return illegalStateException instanceof ForegroundServiceStartNotAllowedException;
        }
    }

    /* loaded from: classes.dex */
    public final class MediaSessionListener implements MediaSession.Listener {
        private MediaSessionListener() {
            MediaSessionService.this = r1;
        }

        @Override // androidx.media3.session.MediaSession.Listener
        public void onNotificationRefreshRequired(MediaSession mediaSession) {
            MediaSessionService.this.onUpdateNotificationInternal(mediaSession, false);
        }

        @Override // androidx.media3.session.MediaSession.Listener
        public boolean onPlayRequested(MediaSession mediaSession) {
            int i = Util.SDK_INT;
            if (i < 31 || i >= 33 || MediaSessionService.this.getMediaNotificationManager().isStartedInForeground()) {
                return true;
            }
            return MediaSessionService.this.onUpdateNotificationInternal(mediaSession, true);
        }
    }

    /* loaded from: classes.dex */
    public static final class MediaSessionServiceStub extends IMediaSessionService.Stub {
        private final Handler handler;
        private final MediaSessionManager mediaSessionManager;
        private final Set<IMediaController> pendingControllers = Collections.synchronizedSet(new HashSet());
        private final WeakReference<MediaSessionService> serviceReference;

        public MediaSessionServiceStub(MediaSessionService mediaSessionService) {
            this.serviceReference = new WeakReference<>(mediaSessionService);
            Context applicationContext = mediaSessionService.getApplicationContext();
            this.handler = new Handler(applicationContext.getMainLooper());
            this.mediaSessionManager = MediaSessionManager.getSessionManager(applicationContext);
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ void lambda$connect$0(androidx.media3.session.IMediaController r18, androidx.media.MediaSessionManager.RemoteUserInfo r19, androidx.media3.session.ConnectionRequest r20, boolean r21, int r22, int r23) {
            /*
                r17 = this;
                r0 = r17
                r8 = r18
                r1 = r20
                java.util.Set<androidx.media3.session.IMediaController> r2 = r0.pendingControllers
                r2.remove(r8)
                r9 = 0
                r2 = 1
                java.lang.ref.WeakReference<androidx.media3.session.MediaSessionService> r0 = r0.serviceReference     // Catch: all -> 0x0065
                java.lang.Object r0 = r0.get()     // Catch: all -> 0x0065
                androidx.media3.session.MediaSessionService r0 = (androidx.media3.session.MediaSessionService) r0     // Catch: all -> 0x0065
                if (r0 != 0) goto L_0x001b
                r8.onDisconnected(r9)     // Catch: RemoteException -> 0x001a
            L_0x001a:
                return
            L_0x001b:
                androidx.media3.session.MediaSession$ControllerInfo r3 = new androidx.media3.session.MediaSession$ControllerInfo     // Catch: all -> 0x0065
                int r12 = r1.libraryVersion     // Catch: all -> 0x0065
                int r13 = r1.controllerInterfaceVersion     // Catch: all -> 0x0065
                r15 = 0
                android.os.Bundle r4 = r1.connectionHints     // Catch: all -> 0x0065
                r10 = r3
                r11 = r19
                r14 = r21
                r16 = r4
                r10.<init>(r11, r12, r13, r14, r15, r16)     // Catch: all -> 0x0065
                androidx.media3.session.MediaSession r3 = r0.onGetSession(r3)     // Catch: Exception -> 0x0057, all -> 0x0065
                if (r3 != 0) goto L_0x0038
                r8.onDisconnected(r9)     // Catch: RemoteException -> 0x0037
            L_0x0037:
                return
            L_0x0038:
                r0.addSession(r3)     // Catch: Exception -> 0x0057, all -> 0x0065
                int r2 = r1.libraryVersion     // Catch: Exception -> 0x0054, all -> 0x0051
                int r4 = r1.controllerInterfaceVersion     // Catch: Exception -> 0x0054, all -> 0x0051
                java.lang.String r5 = r1.packageName     // Catch: Exception -> 0x0054, all -> 0x0051
                android.os.Bundle r7 = r1.connectionHints     // Catch: Exception -> 0x0054, all -> 0x0051
                r0 = r3
                r1 = r18
                r3 = r4
                r4 = r5
                r5 = r22
                r6 = r23
                r0.handleControllerConnectionFromService(r1, r2, r3, r4, r5, r6, r7)     // Catch: Exception -> 0x0054, all -> 0x0051
                r2 = r9
                goto L_0x005f
            L_0x0051:
                r0 = move-exception
                r2 = r9
                goto L_0x0066
            L_0x0054:
                r0 = move-exception
                r2 = r9
                goto L_0x0058
            L_0x0057:
                r0 = move-exception
            L_0x0058:
                java.lang.String r1 = "MSSImpl"
                java.lang.String r3 = "Failed to add a session to session service"
                androidx.media3.common.util.Log.w(r1, r3, r0)     // Catch: all -> 0x0065
            L_0x005f:
                if (r2 == 0) goto L_0x0064
                r8.onDisconnected(r9)     // Catch: RemoteException -> 0x0064
            L_0x0064:
                return
            L_0x0065:
                r0 = move-exception
            L_0x0066:
                if (r2 == 0) goto L_0x006b
                r8.onDisconnected(r9)     // Catch: RemoteException -> 0x006b
            L_0x006b:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaSessionService.MediaSessionServiceStub.lambda$connect$0(androidx.media3.session.IMediaController, androidx.media.MediaSessionManager$RemoteUserInfo, androidx.media3.session.ConnectionRequest, boolean, int, int):void");
        }

        @Override // androidx.media3.session.IMediaSessionService
        public void connect(@Nullable IMediaController iMediaController, @Nullable Bundle bundle) {
            if (iMediaController != null && bundle != null) {
                try {
                    ConnectionRequest fromBundle = ConnectionRequest.CREATOR.fromBundle(bundle);
                    if (this.serviceReference.get() == null) {
                        try {
                            iMediaController.onDisconnected(0);
                        } catch (RemoteException unused) {
                        }
                    } else {
                        int callingPid = Binder.getCallingPid();
                        int callingUid = Binder.getCallingUid();
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = fromBundle.pid;
                        }
                        MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(fromBundle.packageName, callingPid, callingUid);
                        boolean isTrustedForMediaControl = this.mediaSessionManager.isTrustedForMediaControl(remoteUserInfo);
                        this.pendingControllers.add(iMediaController);
                        try {
                            this.handler.post(new v7(this, iMediaController, remoteUserInfo, fromBundle, isTrustedForMediaControl, callingPid, callingUid));
                        } finally {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    }
                } catch (RuntimeException e) {
                    Log.w(MediaSessionService.TAG, "Ignoring malformed Bundle for ConnectionRequest", e);
                }
            }
        }

        public void release() {
            this.serviceReference.clear();
            this.handler.removeCallbacksAndMessages(null);
            for (IMediaController iMediaController : this.pendingControllers) {
                try {
                    iMediaController.onDisconnected(0);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    private DefaultActionFactory getActionFactory() {
        DefaultActionFactory defaultActionFactory;
        synchronized (this.lock) {
            if (this.actionFactory == null) {
                this.actionFactory = new DefaultActionFactory(this);
            }
            defaultActionFactory = this.actionFactory;
        }
        return defaultActionFactory;
    }

    @Nullable
    private Listener getListener() {
        Listener listener;
        synchronized (this.lock) {
            listener = this.listener;
        }
        return listener;
    }

    public MediaNotificationManager getMediaNotificationManager() {
        MediaNotificationManager mediaNotificationManager;
        synchronized (this.lock) {
            if (this.mediaNotificationManager == null) {
                if (this.mediaNotificationProvider == null) {
                    this.mediaNotificationProvider = new DefaultMediaNotificationProvider.Builder(getApplicationContext()).build();
                }
                this.mediaNotificationManager = new MediaNotificationManager(this, this.mediaNotificationProvider, getActionFactory());
            }
            mediaNotificationManager = this.mediaNotificationManager;
        }
        return mediaNotificationManager;
    }

    private boolean isDefaultMethodCalled() {
        boolean z;
        synchronized (this.lock) {
            z = this.defaultMethodCalled;
        }
        return z;
    }

    public /* synthetic */ void lambda$onForegroundServiceStartNotAllowedException$2() {
        Listener listener = getListener();
        if (listener != null) {
            listener.onForegroundServiceStartNotAllowedException();
        }
    }

    @RequiresApi(31)
    private void onForegroundServiceStartNotAllowedException() {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.umc
            @Override // java.lang.Runnable
            public final void run() {
                MediaSessionService.this.lambda$onForegroundServiceStartNotAllowedException$2();
            }
        });
    }

    private void setDefaultMethodCalled(boolean z) {
        synchronized (this.lock) {
            this.defaultMethodCalled = z;
        }
    }

    public static boolean shouldRunInForeground(MediaSession mediaSession, boolean z) {
        Player player = mediaSession.getPlayer();
        if ((player.getPlayWhenReady() || z) && (player.getPlaybackState() == 3 || player.getPlaybackState() == 2)) {
            return true;
        }
        return false;
    }

    public final void addSession(MediaSession mediaSession) {
        MediaSession mediaSession2;
        Assertions.checkNotNull(mediaSession, "session must not be null");
        boolean z = true;
        Assertions.checkArgument(!mediaSession.isReleased(), "session is already released");
        synchronized (this.lock) {
            mediaSession2 = this.sessions.get(mediaSession.getId());
            if (!(mediaSession2 == null || mediaSession2 == mediaSession)) {
                z = false;
            }
            Assertions.checkArgument(z, "Session ID should be unique");
            this.sessions.put(mediaSession.getId(), mediaSession);
        }
        if (mediaSession2 == null) {
            Util.postOrRun(this.mainHandler, new Runnable(mediaSession) { // from class: androidx.media3.session.u7
                public final /* synthetic */ MediaSession b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MediaNotificationManager.this.addSession(this.b);
                }
            });
            mediaSession.setListener(new MediaSessionListener());
        }
    }

    @UnstableApi
    public final void clearListener() {
        synchronized (this.lock) {
            this.listener = null;
        }
    }

    public IBinder getServiceBinder() {
        IBinder asBinder;
        synchronized (this.lock) {
            asBinder = ((MediaSessionServiceStub) Assertions.checkStateNotNull(this.stub)).asBinder();
        }
        return asBinder;
    }

    public final List<MediaSession> getSessions() {
        ArrayList arrayList;
        synchronized (this.lock) {
            arrayList = new ArrayList(this.sessions.values());
        }
        return arrayList;
    }

    public final boolean isSessionAdded(MediaSession mediaSession) {
        boolean containsKey;
        synchronized (this.lock) {
            containsKey = this.sessions.containsKey(mediaSession.getId());
        }
        return containsKey;
    }

    @Override // android.app.Service
    @Nullable
    @CallSuper
    public IBinder onBind(@Nullable Intent intent) {
        String action;
        MediaSession onGetSession;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        if (action.equals(SERVICE_INTERFACE)) {
            return getServiceBinder();
        }
        if (!action.equals(MediaBrowserServiceCompat.SERVICE_INTERFACE) || (onGetSession = onGetSession(MediaSession.ControllerInfo.createLegacyControllerInfo())) == null) {
            return null;
        }
        addSession(onGetSession);
        return onGetSession.getLegacyBrowserServiceBinder();
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        super.onCreate();
        synchronized (this.lock) {
            this.stub = new MediaSessionServiceStub(this);
        }
    }

    @Override // android.app.Service
    @CallSuper
    public void onDestroy() {
        super.onDestroy();
        synchronized (this.lock) {
            MediaSessionServiceStub mediaSessionServiceStub = this.stub;
            if (mediaSessionServiceStub != null) {
                mediaSessionServiceStub.release();
                this.stub = null;
            }
        }
    }

    @Nullable
    public abstract MediaSession onGetSession(MediaSession.ControllerInfo controllerInfo);

    @Override // android.app.Service
    @CallSuper
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        MediaSession mediaSession;
        String customAction;
        if (intent == null) {
            return 1;
        }
        DefaultActionFactory actionFactory = getActionFactory();
        Uri data = intent.getData();
        if (data != null) {
            mediaSession = MediaSession.getSession(data);
        } else {
            mediaSession = null;
        }
        if (actionFactory.isMediaAction(intent)) {
            if (mediaSession == null) {
                mediaSession = onGetSession(MediaSession.ControllerInfo.createLegacyControllerInfo());
                if (mediaSession == null) {
                    return 1;
                }
                addSession(mediaSession);
            }
            KeyEvent keyEvent = actionFactory.getKeyEvent(intent);
            if (keyEvent != null) {
                mediaSession.getSessionCompat().getController().dispatchMediaButtonEvent(keyEvent);
            }
        } else if (mediaSession == null || !actionFactory.isCustomAction(intent) || (customAction = actionFactory.getCustomAction(intent)) == null) {
            return 1;
        } else {
            getMediaNotificationManager().onCustomAction(mediaSession, customAction, actionFactory.getCustomActionExtras(intent));
        }
        return 1;
    }

    public void onUpdateNotification(MediaSession mediaSession) {
        setDefaultMethodCalled(true);
    }

    public boolean onUpdateNotificationInternal(MediaSession mediaSession, boolean z) {
        try {
            onUpdateNotification(mediaSession, shouldRunInForeground(mediaSession, z));
            return true;
        } catch (IllegalStateException e) {
            if (Util.SDK_INT < 31 || !Api31.instanceOfForegroundServiceStartNotAllowedException(e)) {
                throw e;
            }
            Log.e(TAG, "Failed to start foreground", e);
            onForegroundServiceStartNotAllowedException();
            return false;
        }
    }

    public final void removeSession(MediaSession mediaSession) {
        Assertions.checkNotNull(mediaSession, "session must not be null");
        synchronized (this.lock) {
            Assertions.checkArgument(this.sessions.containsKey(mediaSession.getId()), "session not found");
            this.sessions.remove(mediaSession.getId());
        }
        Util.postOrRun(this.mainHandler, new a(1, getMediaNotificationManager(), mediaSession));
        mediaSession.clearListener();
    }

    @UnstableApi
    public final void setListener(Listener listener) {
        synchronized (this.lock) {
            this.listener = listener;
        }
    }

    @UnstableApi
    public final void setMediaNotificationProvider(MediaNotification.Provider provider) {
        Assertions.checkNotNull(provider);
        synchronized (this.lock) {
            this.mediaNotificationProvider = provider;
        }
    }

    @UnstableApi
    public void onUpdateNotification(MediaSession mediaSession, boolean z) {
        onUpdateNotification(mediaSession);
        if (isDefaultMethodCalled()) {
            getMediaNotificationManager().updateNotification(mediaSession, z);
        }
    }

    @UnstableApi
    /* loaded from: classes.dex */
    public interface Listener {
        @RequiresApi(31)
        default void onForegroundServiceStartNotAllowedException() {
        }
    }
}
