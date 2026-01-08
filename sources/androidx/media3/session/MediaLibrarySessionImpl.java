package androidx.media3.session;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MediaLibrarySessionImpl extends MediaSessionImpl {
    private final MediaLibraryService.MediaLibrarySession.Callback callback;
    private final MediaLibraryService.MediaLibrarySession instance;
    @GuardedBy("lock")
    private final ArrayMap<MediaSession.ControllerCb, Set<String>> subscriptions = new ArrayMap<>();

    public MediaLibrarySessionImpl(MediaLibraryService.MediaLibrarySession mediaLibrarySession, Context context, String str, Player player, @Nullable PendingIntent pendingIntent, MediaLibraryService.MediaLibrarySession.Callback callback, Bundle bundle, BitmapLoader bitmapLoader) {
        super(mediaLibrarySession, context, str, player, pendingIntent, callback, bundle, bitmapLoader);
        this.instance = mediaLibrarySession;
        this.callback = callback;
    }

    private boolean isSubscribed(MediaSession.ControllerCb controllerCb, String str) {
        synchronized (this.lock) {
            Set<String> set = this.subscriptions.get(controllerCb);
            if (set != null && set.contains(str)) {
                return true;
            }
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyChildrenChanged$0(String str, int i, MediaLibraryService.LibraryParams libraryParams, MediaSession.ControllerCb controllerCb, int i2) {
        if (isSubscribed(controllerCb, str)) {
            controllerCb.onChildrenChanged(i2, str, i, libraryParams);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyChildrenChanged$1(String str, int i, MediaLibraryService.LibraryParams libraryParams, MediaSession.ControllerCb controllerCb, int i2) {
        if (isSubscribed(controllerCb, str)) {
            controllerCb.onChildrenChanged(i2, str, i, libraryParams);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetChildrenOnHandler$5(ListenableFuture listenableFuture, int i) {
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult != null) {
            maybeUpdateLegacyErrorState(libraryResult);
            verifyResultItems(libraryResult, i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetChildrenOnHandler$6(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetItemOnHandler$7(ListenableFuture listenableFuture) {
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult != null) {
            maybeUpdateLegacyErrorState(libraryResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetItemOnHandler$8(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetLibraryRootOnHandler$3(ListenableFuture listenableFuture) {
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult != null) {
            maybeUpdateLegacyErrorState(libraryResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetLibraryRootOnHandler$4(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetSearchResultOnHandler$13(ListenableFuture listenableFuture, int i) {
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult != null) {
            maybeUpdateLegacyErrorState(libraryResult);
            verifyResultItems(libraryResult, i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onGetSearchResultOnHandler$14(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onSearchOnHandler$11(ListenableFuture listenableFuture) {
        LibraryResult<?> libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult != null) {
            maybeUpdateLegacyErrorState(libraryResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onSearchOnHandler$12(Runnable runnable) {
        Util.postOrRun(getApplicationHandler(), runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onSubscribeOnHandler$9(ListenableFuture listenableFuture, MediaSession.ControllerCb controllerCb, String str) {
        LibraryResult libraryResult = (LibraryResult) tryGetFutureResult(listenableFuture);
        if (libraryResult == null || libraryResult.resultCode != 0) {
            removeSubscription(controllerCb, str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onUnsubscribeOnHandler$10(MediaSession.ControllerInfo controllerInfo, String str) {
        removeSubscription((MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb()), str);
    }

    private void maybeUpdateLegacyErrorState(LibraryResult<?> libraryResult) {
        MediaLibraryService.LibraryParams libraryParams;
        PlayerWrapper playerWrapper = getPlayerWrapper();
        if (libraryResult.resultCode == -102 && (libraryParams = libraryResult.params) != null && libraryParams.extras.containsKey("android.media.extras.ERROR_RESOLUTION_ACTION_INTENT")) {
            MediaSessionCompat sessionCompat = getSessionCompat();
            if (playerWrapper.getLegacyStatusCode() != -102) {
                playerWrapper.setLegacyErrorStatus(3, getContext().getString(R.string.authentication_required), libraryResult.params.extras);
                sessionCompat.setPlaybackState(playerWrapper.createPlaybackStateCompat());
            }
        } else if (playerWrapper.getLegacyStatusCode() != 0) {
            playerWrapper.clearLegacyErrorStatus();
            getSessionCompat().setPlaybackState(playerWrapper.createPlaybackStateCompat());
        }
    }

    private void removeSubscription(MediaSession.ControllerCb controllerCb, String str) {
        synchronized (this.lock) {
            Set<String> set = this.subscriptions.get(controllerCb);
            if (set != null) {
                set.remove(str);
                if (set.isEmpty()) {
                    this.subscriptions.remove(controllerCb);
                }
            }
        }
    }

    @Nullable
    private static <T> T tryGetFutureResult(Future<T> future) {
        Assertions.checkState(future.isDone());
        try {
            return future.get();
        } catch (InterruptedException | CancellationException | ExecutionException unused) {
            return null;
        }
    }

    private static void verifyResultItems(LibraryResult<ImmutableList<MediaItem>> libraryResult, int i) {
        if (libraryResult.resultCode == 0) {
            List list = (List) Assertions.checkNotNull(libraryResult.value);
            if (list.size() > i) {
                throw new IllegalStateException("Invalid size=" + list.size() + ", pageSize=" + i);
            }
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public MediaSessionServiceLegacyStub createLegacyBrowserService(MediaSessionCompat.Token token) {
        MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = new MediaLibraryServiceLegacyStub(this);
        mediaLibraryServiceLegacyStub.initialize(token);
        return mediaLibraryServiceLegacyStub;
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public void dispatchRemoteControllerTaskWithoutReturn(MediaSessionImpl.RemoteControllerTask remoteControllerTask) {
        super.dispatchRemoteControllerTaskWithoutReturn(remoteControllerTask);
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null) {
            try {
                remoteControllerTask.run(legacyBrowserService.getBrowserLegacyCbForBroadcast(), 0);
            } catch (RemoteException e) {
                Log.e(MediaSessionImpl.TAG, "Exception in using media1 API", e);
            }
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public List<MediaSession.ControllerInfo> getConnectedControllers() {
        List<MediaSession.ControllerInfo> connectedControllers = super.getConnectedControllers();
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null) {
            connectedControllers.addAll(legacyBrowserService.getConnectedControllersManager().getConnectedControllers());
        }
        return connectedControllers;
    }

    @Override // androidx.media3.session.MediaSessionImpl
    public boolean isConnected(MediaSession.ControllerInfo controllerInfo) {
        if (super.isConnected(controllerInfo)) {
            return true;
        }
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService == null || !legacyBrowserService.getConnectedControllersManager().isConnected(controllerInfo)) {
            return false;
        }
        return true;
    }

    public void notifyChildrenChanged(String str, int i, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        dispatchRemoteControllerTaskWithoutReturn(new MediaSessionImpl.RemoteControllerTask(str, i, libraryParams) { // from class: androidx.media3.session.p5
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ MediaLibraryService.LibraryParams d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i2) {
                MediaLibrarySessionImpl.this.lambda$notifyChildrenChanged$0(this.b, this.c, this.d, controllerCb, i2);
            }
        });
    }

    public void notifySearchResultChanged(MediaSession.ControllerInfo controllerInfo, String str, int i, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new MediaSessionImpl.RemoteControllerTask(str, i, libraryParams) { // from class: androidx.media3.session.v5

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f275a;
            public final /* synthetic */ int b;
            public final /* synthetic */ MediaLibraryService.LibraryParams c;

            {
                this.f275a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i2) {
                controllerCb.onSearchResultChanged(i2, this.f275a, this.b, this.c);
            }
        });
    }

    public ListenableFuture<LibraryResult<ImmutableList<MediaItem>>> onGetChildrenOnHandler(MediaSession.ControllerInfo controllerInfo, String str, int i, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        ListenableFuture<LibraryResult<ImmutableList<MediaItem>>> onGetChildren = this.callback.onGetChildren(this.instance, controllerInfo, str, i, i2, libraryParams);
        onGetChildren.addListener(new Runnable(onGetChildren, i2) { // from class: androidx.media3.session.l5
            public final /* synthetic */ ListenableFuture b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onGetChildrenOnHandler$5(this.b, this.c);
            }
        }, new Executor() { // from class: androidx.media3.session.m5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                MediaLibrarySessionImpl.this.lambda$onGetChildrenOnHandler$6(runnable);
            }
        });
        return onGetChildren;
    }

    public ListenableFuture<LibraryResult<MediaItem>> onGetItemOnHandler(MediaSession.ControllerInfo controllerInfo, String str) {
        ListenableFuture<LibraryResult<MediaItem>> onGetItem = this.callback.onGetItem(this.instance, controllerInfo, str);
        onGetItem.addListener(new Runnable(onGetItem) { // from class: androidx.media3.session.n5
            public final /* synthetic */ ListenableFuture b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onGetItemOnHandler$7(this.b);
            }
        }, new o5(this, 0));
        return onGetItem;
    }

    public ListenableFuture<LibraryResult<MediaItem>> onGetLibraryRootOnHandler(MediaSession.ControllerInfo controllerInfo, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        ListenableFuture<LibraryResult<MediaItem>> onGetLibraryRoot = this.callback.onGetLibraryRoot(this.instance, controllerInfo, libraryParams);
        onGetLibraryRoot.addListener(new Runnable(onGetLibraryRoot) { // from class: androidx.media3.session.w5
            public final /* synthetic */ ListenableFuture b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onGetLibraryRootOnHandler$3(this.b);
            }
        }, new Executor() { // from class: androidx.media3.session.x5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                MediaLibrarySessionImpl.this.lambda$onGetLibraryRootOnHandler$4(runnable);
            }
        });
        return onGetLibraryRoot;
    }

    public ListenableFuture<LibraryResult<ImmutableList<MediaItem>>> onGetSearchResultOnHandler(MediaSession.ControllerInfo controllerInfo, String str, int i, int i2, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        ListenableFuture<LibraryResult<ImmutableList<MediaItem>>> onGetSearchResult = this.callback.onGetSearchResult(this.instance, controllerInfo, str, i, i2, libraryParams);
        onGetSearchResult.addListener(new Runnable(onGetSearchResult, i2) { // from class: androidx.media3.session.k5
            public final /* synthetic */ ListenableFuture b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onGetSearchResultOnHandler$13(this.b, this.c);
            }
        }, new Executor() { // from class: androidx.media3.session.q5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                MediaLibrarySessionImpl.this.lambda$onGetSearchResultOnHandler$14(runnable);
            }
        });
        return onGetSearchResult;
    }

    public ListenableFuture<LibraryResult<Void>> onSearchOnHandler(MediaSession.ControllerInfo controllerInfo, String str, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        ListenableFuture<LibraryResult<Void>> onSearch = this.callback.onSearch(this.instance, controllerInfo, str, libraryParams);
        onSearch.addListener(new Runnable(onSearch) { // from class: androidx.media3.session.s5
            public final /* synthetic */ ListenableFuture b;

            {
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onSearchOnHandler$11(this.b);
            }
        }, new Executor() { // from class: androidx.media3.session.t5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                MediaLibrarySessionImpl.this.lambda$onSearchOnHandler$12(runnable);
            }
        });
        return onSearch;
    }

    public ListenableFuture<LibraryResult<Void>> onSubscribeOnHandler(MediaSession.ControllerInfo controllerInfo, String str, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        MediaSession.ControllerCb controllerCb = (MediaSession.ControllerCb) Assertions.checkStateNotNull(controllerInfo.getControllerCb());
        synchronized (this.lock) {
            Set<String> set = this.subscriptions.get(controllerCb);
            if (set == null) {
                set = new HashSet<>();
                this.subscriptions.put(controllerCb, set);
            }
            set.add(str);
        }
        ListenableFuture<LibraryResult<Void>> listenableFuture = (ListenableFuture) Assertions.checkNotNull(this.callback.onSubscribe(this.instance, controllerInfo, str, libraryParams), "onSubscribe must return non-null future");
        listenableFuture.addListener(new Runnable(listenableFuture, controllerCb, str) { // from class: androidx.media3.session.r5
            public final /* synthetic */ ListenableFuture b;
            public final /* synthetic */ MediaSession.ControllerCb c;
            public final /* synthetic */ String d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onSubscribeOnHandler$9(this.b, this.c, this.d);
            }
        }, MoreExecutors.directExecutor());
        return listenableFuture;
    }

    public ListenableFuture<LibraryResult<Void>> onUnsubscribeOnHandler(MediaSession.ControllerInfo controllerInfo, String str) {
        ListenableFuture<LibraryResult<Void>> onUnsubscribe = this.callback.onUnsubscribe(this.instance, controllerInfo, str);
        onUnsubscribe.addListener(new Runnable(controllerInfo, str) { // from class: androidx.media3.session.y5
            public final /* synthetic */ MediaSession.ControllerInfo b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                MediaLibrarySessionImpl.this.lambda$onUnsubscribeOnHandler$10(this.b, this.c);
            }
        }, MoreExecutors.directExecutor());
        return onUnsubscribe;
    }

    @Override // androidx.media3.session.MediaSessionImpl
    @Nullable
    public MediaLibraryServiceLegacyStub getLegacyBrowserService() {
        return (MediaLibraryServiceLegacyStub) super.getLegacyBrowserService();
    }

    public void notifyChildrenChanged(MediaSession.ControllerInfo controllerInfo, String str, int i, @Nullable MediaLibraryService.LibraryParams libraryParams) {
        dispatchRemoteControllerTaskWithoutReturn(controllerInfo, new MediaSessionImpl.RemoteControllerTask(str, i, libraryParams) { // from class: androidx.media3.session.u5
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ MediaLibraryService.LibraryParams d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
            public final void run(MediaSession.ControllerCb controllerCb, int i2) {
                MediaLibrarySessionImpl.this.lambda$notifyChildrenChanged$1(this.b, this.c, this.d, controllerCb, i2);
            }
        });
    }
}
