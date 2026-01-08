package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.Player;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaController;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.PlayerInfo;
import com.oplus.aiunit.vision.vic;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class MediaControllerStub extends IMediaController.Stub {
    private static final String TAG;
    public static final int VERSION_INT;
    private final WeakReference<MediaControllerImplBase> controller;

    /* loaded from: classes.dex */
    public interface ControllerTask<T extends MediaControllerImplBase> {
        void run(T t);
    }

    public MediaControllerStub(MediaControllerImplBase mediaControllerImplBase) {
        this.controller = new WeakReference<>(mediaControllerImplBase);
    }

    private <T extends MediaControllerImplBase> void dispatchControllerTaskOnHandler(ControllerTask<T> controllerTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase != null) {
                Util.postOrRun(mediaControllerImplBase.getInstance().applicationHandler, new Runnable(controllerTask) { // from class: androidx.media3.session.p4
                    public final /* synthetic */ MediaControllerStub.ControllerTask b;

                    {
                        this.b = r2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        MediaControllerStub.lambda$dispatchControllerTaskOnHandler$11(MediaControllerImplBase.this, this.b);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public static /* synthetic */ void lambda$dispatchControllerTaskOnHandler$11(MediaControllerImplBase mediaControllerImplBase, ControllerTask controllerTask) {
        if (!mediaControllerImplBase.isReleased()) {
            controllerTask.run(mediaControllerImplBase);
        }
    }

    public static /* synthetic */ void lambda$onChildrenChanged$10(String str, int i, Bundle bundle, MediaBrowserImplBase mediaBrowserImplBase) {
        MediaLibraryService.LibraryParams libraryParams;
        if (bundle == null) {
            libraryParams = null;
        } else {
            libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
        }
        mediaBrowserImplBase.notifyChildrenChanged(str, i, libraryParams);
    }

    public static /* synthetic */ void lambda$onDisconnected$1(MediaControllerImplBase mediaControllerImplBase) {
        MediaController instance = mediaControllerImplBase.getInstance();
        MediaController instance2 = mediaControllerImplBase.getInstance();
        Objects.requireNonNull(instance2);
        instance.runOnApplicationLooper(new vic(instance2));
    }

    public static /* synthetic */ void lambda$onSearchResultChanged$9(String str, int i, Bundle bundle, MediaBrowserImplBase mediaBrowserImplBase) {
        MediaLibraryService.LibraryParams libraryParams;
        if (bundle == null) {
            libraryParams = null;
        } else {
            libraryParams = MediaLibraryService.LibraryParams.CREATOR.fromBundle(bundle);
        }
        mediaBrowserImplBase.notifySearchResultChanged(str, i, libraryParams);
    }

    private <T> void setControllerFutureResult(int i, T t) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase != null) {
                mediaControllerImplBase.setFutureResult(i, t);
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public void destroy() {
        this.controller.clear();
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromPlayer(int i, Bundle bundle) {
        try {
            dispatchControllerTaskOnHandler(new p2(Player.Commands.CREATOR.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromSession(int i, Bundle bundle, Bundle bundle2) {
        try {
            try {
                dispatchControllerTaskOnHandler(new v2(SessionCommands.CREATOR.fromBundle(bundle), Player.Commands.CREATOR.fromBundle(bundle2)));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for Commands", e);
            }
        } catch (RuntimeException e2) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommands", e2);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onChildrenChanged(int i, String str, int i2, @Nullable Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onChildrenChanged(): Ignoring empty parentId");
        } else if (i2 < 0) {
            Log.w(TAG, "onChildrenChanged(): Ignoring negative itemCount: " + i2);
        } else {
            dispatchControllerTaskOnHandler(new ControllerTask(str, i2, bundle) { // from class: androidx.media3.session.o4

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f203a;
                public final /* synthetic */ int b;
                public final /* synthetic */ Bundle c;

                {
                    this.f203a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerStub.ControllerTask
                public final void run(MediaControllerImplBase mediaControllerImplBase) {
                    MediaControllerStub.lambda$onChildrenChanged$10(this.f203a, this.b, this.c, (MediaBrowserImplBase) mediaControllerImplBase);
                }
            });
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onConnected(int i, Bundle bundle) {
        try {
            dispatchControllerTaskOnHandler(new o2(ConnectionState.CREATOR.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            onDisconnected(i);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onCustomCommand(int i, Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            Log.w(TAG, "Ignoring custom command with null args.");
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new ControllerTask(i, SessionCommand.CREATOR.fromBundle(bundle), bundle2) { // from class: androidx.media3.session.q4

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f225a;
                public final /* synthetic */ SessionCommand b;
                public final /* synthetic */ Bundle c;

                {
                    this.f225a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // androidx.media3.session.MediaControllerStub.ControllerTask
                public final void run(MediaControllerImplBase mediaControllerImplBase) {
                    mediaControllerImplBase.onCustomCommand(this.f225a, this.b, this.c);
                }
            });
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onDisconnected(int i) {
        dispatchControllerTaskOnHandler(new s4());
    }

    @Override // androidx.media3.session.IMediaController
    public void onExtrasChanged(int i, Bundle bundle) {
        dispatchControllerTaskOnHandler(new l3(bundle));
    }

    @Override // androidx.media3.session.IMediaController
    public void onLibraryResult(int i, Bundle bundle) {
        try {
            setControllerFutureResult(i, LibraryResult.UNKNOWN_TYPE_CREATOR.fromBundle(bundle));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onPeriodicSessionPositionInfoChanged(int i, Bundle bundle) {
        try {
            dispatchControllerTaskOnHandler(new s(SessionPositionInfo.CREATOR.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    @Deprecated
    public void onPlayerInfoChanged(int i, Bundle bundle, boolean z) {
        onPlayerInfoChangedWithExclusions(i, bundle, new PlayerInfo.BundlingExclusions(z, true).toBundle());
    }

    @Override // androidx.media3.session.IMediaController
    public void onPlayerInfoChangedWithExclusions(int i, Bundle bundle, Bundle bundle2) {
        try {
            try {
                dispatchControllerTaskOnHandler(new m2(PlayerInfo.CREATOR.fromBundle(bundle), PlayerInfo.BundlingExclusions.CREATOR.fromBundle(bundle2)));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            Log.w(TAG, "Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onRenderedFirstFrame(int i) {
        dispatchControllerTaskOnHandler(new n4());
    }

    @Override // androidx.media3.session.IMediaController
    public void onSearchResultChanged(int i, String str, int i2, @Nullable Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onSearchResultChanged(): Ignoring empty query");
        } else if (i2 < 0) {
            Log.w(TAG, "onSearchResultChanged(): Ignoring negative itemCount: " + i2);
        } else {
            dispatchControllerTaskOnHandler(new r4(str, i2, bundle));
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSessionResult(int i, Bundle bundle) {
        try {
            setControllerFutureResult(i, SessionResult.CREATOR.fromBundle(bundle));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSetCustomLayout(int i, List<Bundle> list) {
        try {
            dispatchControllerTaskOnHandler(new j1(i, BundleableUtil.fromBundleList(CommandButton.CREATOR, list)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for CommandButton", e);
        }
    }
}
