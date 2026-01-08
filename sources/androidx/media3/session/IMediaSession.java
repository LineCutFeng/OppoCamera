package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.Surface;
import androidx.media3.session.IMediaController;
import com.oplus.aiunit.vision.lda;

/* loaded from: classes.dex */
public interface IMediaSession extends IInterface {
    void addMediaItem(IMediaController iMediaController, int i, Bundle bundle);

    void addMediaItemWithIndex(IMediaController iMediaController, int i, int i2, Bundle bundle);

    void addMediaItems(IMediaController iMediaController, int i, IBinder iBinder);

    void addMediaItemsWithIndex(IMediaController iMediaController, int i, int i2, IBinder iBinder);

    void clearMediaItems(IMediaController iMediaController, int i);

    void connect(IMediaController iMediaController, int i, Bundle bundle);

    void decreaseDeviceVolume(IMediaController iMediaController, int i);

    void flushCommandQueue(IMediaController iMediaController);

    void getChildren(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle);

    void getItem(IMediaController iMediaController, int i, String str);

    void getLibraryRoot(IMediaController iMediaController, int i, Bundle bundle);

    void getSearchResult(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle);

    void increaseDeviceVolume(IMediaController iMediaController, int i);

    void moveMediaItem(IMediaController iMediaController, int i, int i2, int i3);

    void moveMediaItems(IMediaController iMediaController, int i, int i2, int i3, int i4);

    void onControllerResult(IMediaController iMediaController, int i, Bundle bundle);

    void onCustomCommand(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2);

    void pause(IMediaController iMediaController, int i);

    void play(IMediaController iMediaController, int i);

    void prepare(IMediaController iMediaController, int i);

    void release(IMediaController iMediaController, int i);

    void removeMediaItem(IMediaController iMediaController, int i, int i2);

    void removeMediaItems(IMediaController iMediaController, int i, int i2, int i3);

    void search(IMediaController iMediaController, int i, String str, Bundle bundle);

    void seekBack(IMediaController iMediaController, int i);

    void seekForward(IMediaController iMediaController, int i);

    void seekTo(IMediaController iMediaController, int i, long j);

    void seekToDefaultPosition(IMediaController iMediaController, int i);

    void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2);

    void seekToNext(IMediaController iMediaController, int i);

    void seekToNextMediaItem(IMediaController iMediaController, int i);

    void seekToPrevious(IMediaController iMediaController, int i);

    void seekToPreviousMediaItem(IMediaController iMediaController, int i);

    void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j);

    void setDeviceMuted(IMediaController iMediaController, int i, boolean z);

    void setDeviceVolume(IMediaController iMediaController, int i, int i2);

    void setMediaItem(IMediaController iMediaController, int i, Bundle bundle);

    void setMediaItemWithResetPosition(IMediaController iMediaController, int i, Bundle bundle, boolean z);

    void setMediaItemWithStartPosition(IMediaController iMediaController, int i, Bundle bundle, long j);

    void setMediaItems(IMediaController iMediaController, int i, IBinder iBinder);

    void setMediaItemsWithResetPosition(IMediaController iMediaController, int i, IBinder iBinder, boolean z);

    void setMediaItemsWithStartIndex(IMediaController iMediaController, int i, IBinder iBinder, int i2, long j);

    void setPlayWhenReady(IMediaController iMediaController, int i, boolean z);

    void setPlaybackParameters(IMediaController iMediaController, int i, Bundle bundle);

    void setPlaybackSpeed(IMediaController iMediaController, int i, float f);

    void setPlaylistMetadata(IMediaController iMediaController, int i, Bundle bundle);

    void setRating(IMediaController iMediaController, int i, Bundle bundle);

    void setRatingWithMediaId(IMediaController iMediaController, int i, String str, Bundle bundle);

    void setRepeatMode(IMediaController iMediaController, int i, int i2);

    void setShuffleModeEnabled(IMediaController iMediaController, int i, boolean z);

    void setTrackSelectionParameters(IMediaController iMediaController, int i, Bundle bundle);

    void setVideoSurface(IMediaController iMediaController, int i, Surface surface);

    void setVolume(IMediaController iMediaController, int i, float f);

    void stop(IMediaController iMediaController, int i);

    void subscribe(IMediaController iMediaController, int i, String str, Bundle bundle);

    void unsubscribe(IMediaController iMediaController, int i, String str);

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IMediaSession {
        private static final String DESCRIPTOR = "androidx.media3.session.IMediaSession";
        static final int TRANSACTION_addMediaItem = 3029;
        static final int TRANSACTION_addMediaItemWithIndex = 3030;
        static final int TRANSACTION_addMediaItems = 3031;
        static final int TRANSACTION_addMediaItemsWithIndex = 3032;
        static final int TRANSACTION_clearMediaItems = 3021;
        static final int TRANSACTION_connect = 3015;
        static final int TRANSACTION_decreaseDeviceVolume = 3005;
        static final int TRANSACTION_flushCommandQueue = 3045;
        static final int TRANSACTION_getChildren = 4003;
        static final int TRANSACTION_getItem = 4002;
        static final int TRANSACTION_getLibraryRoot = 4001;
        static final int TRANSACTION_getSearchResult = 4005;
        static final int TRANSACTION_increaseDeviceVolume = 3004;
        static final int TRANSACTION_moveMediaItem = 3022;
        static final int TRANSACTION_moveMediaItems = 3023;
        static final int TRANSACTION_onControllerResult = 3014;
        static final int TRANSACTION_onCustomCommand = 3016;
        static final int TRANSACTION_pause = 3025;
        static final int TRANSACTION_play = 3024;
        static final int TRANSACTION_prepare = 3026;
        static final int TRANSACTION_release = 3035;
        static final int TRANSACTION_removeMediaItem = 3019;
        static final int TRANSACTION_removeMediaItems = 3020;
        static final int TRANSACTION_search = 4004;
        static final int TRANSACTION_seekBack = 3040;
        static final int TRANSACTION_seekForward = 3041;
        static final int TRANSACTION_seekTo = 3038;
        static final int TRANSACTION_seekToDefaultPosition = 3036;
        static final int TRANSACTION_seekToDefaultPositionWithMediaItemIndex = 3037;
        static final int TRANSACTION_seekToNext = 3047;
        static final int TRANSACTION_seekToNextMediaItem = 3043;
        static final int TRANSACTION_seekToPrevious = 3046;
        static final int TRANSACTION_seekToPreviousMediaItem = 3042;
        static final int TRANSACTION_seekToWithMediaItemIndex = 3039;
        static final int TRANSACTION_setDeviceMuted = 3006;
        static final int TRANSACTION_setDeviceVolume = 3003;
        static final int TRANSACTION_setMediaItem = 3007;
        static final int TRANSACTION_setMediaItemWithResetPosition = 3009;
        static final int TRANSACTION_setMediaItemWithStartPosition = 3008;
        static final int TRANSACTION_setMediaItems = 3010;
        static final int TRANSACTION_setMediaItemsWithResetPosition = 3011;
        static final int TRANSACTION_setMediaItemsWithStartIndex = 3012;
        static final int TRANSACTION_setPlayWhenReady = 3013;
        static final int TRANSACTION_setPlaybackParameters = 3027;
        static final int TRANSACTION_setPlaybackSpeed = 3028;
        static final int TRANSACTION_setPlaylistMetadata = 3033;
        static final int TRANSACTION_setRating = 3050;
        static final int TRANSACTION_setRatingWithMediaId = 3049;
        static final int TRANSACTION_setRepeatMode = 3017;
        static final int TRANSACTION_setShuffleModeEnabled = 3018;
        static final int TRANSACTION_setTrackSelectionParameters = 3048;
        static final int TRANSACTION_setVideoSurface = 3044;
        static final int TRANSACTION_setVolume = 3002;
        static final int TRANSACTION_stop = 3034;
        static final int TRANSACTION_subscribe = 4006;
        static final int TRANSACTION_unsubscribe = 4007;

        /* loaded from: classes.dex */
        public static class Proxy implements IMediaSession {
            public static IMediaSession sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // androidx.media3.session.IMediaSession
            public void addMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_addMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMediaItem(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void addMediaItemWithIndex(IMediaController iMediaController, int i, int i2, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_addMediaItemWithIndex, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMediaItemWithIndex(iMediaController, i, i2, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void addMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
                IBinder iBinder2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder2 = iMediaController.asBinder();
                    } else {
                        iBinder2 = null;
                    }
                    obtain.writeStrongBinder(iBinder2);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(Stub.TRANSACTION_addMediaItems, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMediaItems(iMediaController, i, iBinder);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void addMediaItemsWithIndex(IMediaController iMediaController, int i, int i2, IBinder iBinder) {
                IBinder iBinder2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder2 = iMediaController.asBinder();
                    } else {
                        iBinder2 = null;
                    }
                    obtain.writeStrongBinder(iBinder2);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(Stub.TRANSACTION_addMediaItemsWithIndex, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMediaItemsWithIndex(iMediaController, i, i2, iBinder);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // androidx.media3.session.IMediaSession
            public void clearMediaItems(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_clearMediaItems, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().clearMediaItems(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void connect(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_connect, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().connect(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void decreaseDeviceVolume(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_decreaseDeviceVolume, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().decreaseDeviceVolume(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void flushCommandQueue(IMediaController iMediaController) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(Stub.TRANSACTION_flushCommandQueue, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().flushCommandQueue(iMediaController);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void getChildren(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4003, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getChildren(iMediaController, i, str, i2, i3, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // androidx.media3.session.IMediaSession
            public void getItem(IMediaController iMediaController, int i, String str) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(4002, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getItem(iMediaController, i, str);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void getLibraryRoot(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4001, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getLibraryRoot(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void getSearchResult(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4005, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().getSearchResult(iMediaController, i, str, i2, i3, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void increaseDeviceVolume(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(3004, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().increaseDeviceVolume(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void moveMediaItem(IMediaController iMediaController, int i, int i2, int i3) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (!this.mRemote.transact(Stub.TRANSACTION_moveMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().moveMediaItem(iMediaController, i, i2, i3);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void moveMediaItems(IMediaController iMediaController, int i, int i2, int i3, int i4) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeInt(i4);
                    if (!this.mRemote.transact(Stub.TRANSACTION_moveMediaItems, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().moveMediaItems(iMediaController, i, i2, i3, i4);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void onControllerResult(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_onControllerResult, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onControllerResult(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void onCustomCommand(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (bundle2 != null) {
                        obtain.writeInt(1);
                        bundle2.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_onCustomCommand, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onCustomCommand(iMediaController, i, bundle, bundle2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void pause(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_pause, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().pause(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void play(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_play, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().play(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void prepare(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_prepare, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().prepare(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void release(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_release, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().release(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void removeMediaItem(IMediaController iMediaController, int i, int i2) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_removeMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeMediaItem(iMediaController, i, i2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void removeMediaItems(IMediaController iMediaController, int i, int i2, int i3) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    if (!this.mRemote.transact(Stub.TRANSACTION_removeMediaItems, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().removeMediaItems(iMediaController, i, i2, i3);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void search(IMediaController iMediaController, int i, String str, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(4004, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().search(iMediaController, i, str, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekBack(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekBack, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekBack(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekForward(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekForward, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekForward(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekTo(IMediaController iMediaController, int i, long j) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeLong(j);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekTo, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekTo(iMediaController, i, j);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToDefaultPosition(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToDefaultPosition, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToDefaultPosition(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToDefaultPositionWithMediaItemIndex, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToDefaultPositionWithMediaItemIndex(iMediaController, i, i2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToNext(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToNext, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToNext(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToNextMediaItem(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToNextMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToNextMediaItem(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToPrevious(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToPrevious, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToPrevious(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToPreviousMediaItem(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToPreviousMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToPreviousMediaItem(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeLong(j);
                    if (!this.mRemote.transact(Stub.TRANSACTION_seekToWithMediaItemIndex, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().seekToWithMediaItemIndex(iMediaController, i, i2, j);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setDeviceMuted(IMediaController iMediaController, int i, boolean z) {
                IBinder iBinder;
                int i2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setDeviceMuted, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setDeviceMuted(iMediaController, i, z);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setDeviceVolume(IMediaController iMediaController, int i, int i2) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(3003, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setDeviceVolume(iMediaController, i, i2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItem, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItem(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItemWithResetPosition(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    int i2 = 0;
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (z) {
                        i2 = 1;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItemWithResetPosition, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItemWithResetPosition(iMediaController, i, bundle, z);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItemWithStartPosition(IMediaController iMediaController, int i, Bundle bundle, long j) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeLong(j);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItemWithStartPosition, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItemWithStartPosition(iMediaController, i, bundle, j);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
                IBinder iBinder2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder2 = iMediaController.asBinder();
                    } else {
                        iBinder2 = null;
                    }
                    obtain.writeStrongBinder(iBinder2);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItems, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItems(iMediaController, i, iBinder);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItemsWithResetPosition(IMediaController iMediaController, int i, IBinder iBinder, boolean z) {
                IBinder iBinder2;
                int i2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder2 = iMediaController.asBinder();
                    } else {
                        iBinder2 = null;
                    }
                    obtain.writeStrongBinder(iBinder2);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItemsWithResetPosition, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItemsWithResetPosition(iMediaController, i, iBinder, z);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setMediaItemsWithStartIndex(IMediaController iMediaController, int i, IBinder iBinder, int i2, long j) {
                IBinder iBinder2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder2 = iMediaController.asBinder();
                    } else {
                        iBinder2 = null;
                    }
                    obtain.writeStrongBinder(iBinder2);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i2);
                    obtain.writeLong(j);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setMediaItemsWithStartIndex, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaItemsWithStartIndex(iMediaController, i, iBinder, i2, j);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setPlayWhenReady(IMediaController iMediaController, int i, boolean z) {
                IBinder iBinder;
                int i2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setPlayWhenReady, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPlayWhenReady(iMediaController, i, z);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setPlaybackParameters(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setPlaybackParameters, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPlaybackParameters(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setPlaybackSpeed(IMediaController iMediaController, int i, float f) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setPlaybackSpeed, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPlaybackSpeed(iMediaController, i, f);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setPlaylistMetadata(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setPlaylistMetadata, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPlaylistMetadata(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setRating(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setRating, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRating(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setRatingWithMediaId(IMediaController iMediaController, int i, String str, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setRatingWithMediaId, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRatingWithMediaId(iMediaController, i, str, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setRepeatMode(IMediaController iMediaController, int i, int i2) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setRepeatMode, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRepeatMode(iMediaController, i, i2);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setShuffleModeEnabled(IMediaController iMediaController, int i, boolean z) {
                IBinder iBinder;
                int i2;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (z) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    if (!this.mRemote.transact(Stub.TRANSACTION_setShuffleModeEnabled, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setShuffleModeEnabled(iMediaController, i, z);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setTrackSelectionParameters(IMediaController iMediaController, int i, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setTrackSelectionParameters, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setTrackSelectionParameters(iMediaController, i, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setVideoSurface(IMediaController iMediaController, int i, Surface surface) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (surface != null) {
                        obtain.writeInt(1);
                        surface.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_setVideoSurface, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setVideoSurface(iMediaController, i, surface);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void setVolume(IMediaController iMediaController, int i, float f) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeFloat(f);
                    if (!this.mRemote.transact(3002, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setVolume(iMediaController, i, f);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void stop(IMediaController iMediaController, int i) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    if (!this.mRemote.transact(Stub.TRANSACTION_stop, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().stop(iMediaController, i);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void subscribe(IMediaController iMediaController, int i, String str, Bundle bundle) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (!this.mRemote.transact(Stub.TRANSACTION_subscribe, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().subscribe(iMediaController, i, str, bundle);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            @Override // androidx.media3.session.IMediaSession
            public void unsubscribe(IMediaController iMediaController, int i, String str) {
                IBinder iBinder;
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (iMediaController != null) {
                        iBinder = iMediaController.asBinder();
                    } else {
                        iBinder = null;
                    }
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(Stub.TRANSACTION_unsubscribe, obtain, null, 1) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().unsubscribe(iMediaController, i, str);
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IMediaSession asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IMediaSession)) {
                return new Proxy(iBinder);
            }
            return (IMediaSession) queryLocalInterface;
        }

        public static IMediaSession getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IMediaSession iMediaSession) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            } else if (iMediaSession == null) {
                return false;
            } else {
                Proxy.sDefaultImpl = iMediaSession;
                return true;
            }
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            Bundle bundle;
            if (i != 1598968902) {
                boolean z = false;
                Bundle bundle2 = null;
                Bundle bundle3 = null;
                Bundle bundle4 = null;
                Bundle bundle5 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                Bundle bundle8 = null;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                Surface surface = null;
                Bundle bundle11 = null;
                Bundle bundle12 = null;
                Bundle bundle13 = null;
                Bundle bundle14 = null;
                Bundle bundle15 = null;
                Bundle bundle16 = null;
                Bundle bundle17 = null;
                Bundle bundle18 = null;
                Bundle bundle19 = null;
                switch (i) {
                    case 3002:
                        setVolume(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readFloat());
                        return true;
                    case 3003:
                        setDeviceVolume(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt());
                        return true;
                    case 3004:
                        increaseDeviceVolume(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_decreaseDeviceVolume /* 3005 */:
                        decreaseDeviceVolume(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_setDeviceMuted /* 3006 */:
                        IMediaController a2 = lda.a(parcel, DESCRIPTOR);
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setDeviceMuted(a2, readInt, z);
                        return true;
                    case TRANSACTION_setMediaItem /* 3007 */:
                        IMediaController a3 = lda.a(parcel, DESCRIPTOR);
                        int readInt2 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setMediaItem(a3, readInt2, bundle2);
                        return true;
                    case TRANSACTION_setMediaItemWithStartPosition /* 3008 */:
                        IMediaController a4 = lda.a(parcel, DESCRIPTOR);
                        int readInt3 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle19 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setMediaItemWithStartPosition(a4, readInt3, bundle19, parcel.readLong());
                        return true;
                    case TRANSACTION_setMediaItemWithResetPosition /* 3009 */:
                        IMediaController a5 = lda.a(parcel, DESCRIPTOR);
                        int readInt4 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle18 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setMediaItemWithResetPosition(a5, readInt4, bundle18, z);
                        return true;
                    case TRANSACTION_setMediaItems /* 3010 */:
                        setMediaItems(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readStrongBinder());
                        return true;
                    case TRANSACTION_setMediaItemsWithResetPosition /* 3011 */:
                        IMediaController a6 = lda.a(parcel, DESCRIPTOR);
                        int readInt5 = parcel.readInt();
                        IBinder readStrongBinder = parcel.readStrongBinder();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setMediaItemsWithResetPosition(a6, readInt5, readStrongBinder, z);
                        return true;
                    case TRANSACTION_setMediaItemsWithStartIndex /* 3012 */:
                        setMediaItemsWithStartIndex(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                        return true;
                    case TRANSACTION_setPlayWhenReady /* 3013 */:
                        IMediaController a7 = lda.a(parcel, DESCRIPTOR);
                        int readInt6 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setPlayWhenReady(a7, readInt6, z);
                        return true;
                    case TRANSACTION_onControllerResult /* 3014 */:
                        IMediaController a8 = lda.a(parcel, DESCRIPTOR);
                        int readInt7 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle17 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        onControllerResult(a8, readInt7, bundle17);
                        return true;
                    case TRANSACTION_connect /* 3015 */:
                        IMediaController a9 = lda.a(parcel, DESCRIPTOR);
                        int readInt8 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle16 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        connect(a9, readInt8, bundle16);
                        return true;
                    case TRANSACTION_onCustomCommand /* 3016 */:
                        IMediaController a10 = lda.a(parcel, DESCRIPTOR);
                        int readInt9 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        } else {
                            bundle = null;
                        }
                        if (parcel.readInt() != 0) {
                            bundle15 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        onCustomCommand(a10, readInt9, bundle, bundle15);
                        return true;
                    case TRANSACTION_setRepeatMode /* 3017 */:
                        setRepeatMode(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_setShuffleModeEnabled /* 3018 */:
                        IMediaController a11 = lda.a(parcel, DESCRIPTOR);
                        int readInt10 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        setShuffleModeEnabled(a11, readInt10, z);
                        return true;
                    case TRANSACTION_removeMediaItem /* 3019 */:
                        removeMediaItem(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_removeMediaItems /* 3020 */:
                        removeMediaItems(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_clearMediaItems /* 3021 */:
                        clearMediaItems(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_moveMediaItem /* 3022 */:
                        moveMediaItem(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_moveMediaItems /* 3023 */:
                        moveMediaItems(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_play /* 3024 */:
                        play(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_pause /* 3025 */:
                        pause(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_prepare /* 3026 */:
                        prepare(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_setPlaybackParameters /* 3027 */:
                        IMediaController a12 = lda.a(parcel, DESCRIPTOR);
                        int readInt11 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle14 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setPlaybackParameters(a12, readInt11, bundle14);
                        return true;
                    case TRANSACTION_setPlaybackSpeed /* 3028 */:
                        setPlaybackSpeed(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readFloat());
                        return true;
                    case TRANSACTION_addMediaItem /* 3029 */:
                        IMediaController a13 = lda.a(parcel, DESCRIPTOR);
                        int readInt12 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle13 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        addMediaItem(a13, readInt12, bundle13);
                        return true;
                    case TRANSACTION_addMediaItemWithIndex /* 3030 */:
                        IMediaController a14 = lda.a(parcel, DESCRIPTOR);
                        int readInt13 = parcel.readInt();
                        int readInt14 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle12 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        addMediaItemWithIndex(a14, readInt13, readInt14, bundle12);
                        return true;
                    case TRANSACTION_addMediaItems /* 3031 */:
                        addMediaItems(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readStrongBinder());
                        return true;
                    case TRANSACTION_addMediaItemsWithIndex /* 3032 */:
                        addMediaItemsWithIndex(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                        return true;
                    case TRANSACTION_setPlaylistMetadata /* 3033 */:
                        IMediaController a15 = lda.a(parcel, DESCRIPTOR);
                        int readInt15 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle11 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setPlaylistMetadata(a15, readInt15, bundle11);
                        return true;
                    case TRANSACTION_stop /* 3034 */:
                        stop(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_release /* 3035 */:
                        release(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekToDefaultPosition /* 3036 */:
                        seekToDefaultPosition(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekToDefaultPositionWithMediaItemIndex /* 3037 */:
                        seekToDefaultPositionWithMediaItemIndex(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt());
                        return true;
                    case TRANSACTION_seekTo /* 3038 */:
                        seekTo(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readLong());
                        return true;
                    case TRANSACTION_seekToWithMediaItemIndex /* 3039 */:
                        seekToWithMediaItemIndex(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readInt(), parcel.readLong());
                        return true;
                    case TRANSACTION_seekBack /* 3040 */:
                        seekBack(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekForward /* 3041 */:
                        seekForward(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekToPreviousMediaItem /* 3042 */:
                        seekToPreviousMediaItem(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekToNextMediaItem /* 3043 */:
                        seekToNextMediaItem(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_setVideoSurface /* 3044 */:
                        IMediaController a16 = lda.a(parcel, DESCRIPTOR);
                        int readInt16 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            surface = (Surface) Surface.CREATOR.createFromParcel(parcel);
                        }
                        setVideoSurface(a16, readInt16, surface);
                        return true;
                    case TRANSACTION_flushCommandQueue /* 3045 */:
                        parcel.enforceInterface(DESCRIPTOR);
                        flushCommandQueue(IMediaController.Stub.asInterface(parcel.readStrongBinder()));
                        return true;
                    case TRANSACTION_seekToPrevious /* 3046 */:
                        seekToPrevious(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_seekToNext /* 3047 */:
                        seekToNext(lda.a(parcel, DESCRIPTOR), parcel.readInt());
                        return true;
                    case TRANSACTION_setTrackSelectionParameters /* 3048 */:
                        IMediaController a17 = lda.a(parcel, DESCRIPTOR);
                        int readInt17 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle10 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setTrackSelectionParameters(a17, readInt17, bundle10);
                        return true;
                    case TRANSACTION_setRatingWithMediaId /* 3049 */:
                        IMediaController a18 = lda.a(parcel, DESCRIPTOR);
                        int readInt18 = parcel.readInt();
                        String readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            bundle9 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setRatingWithMediaId(a18, readInt18, readString, bundle9);
                        return true;
                    case TRANSACTION_setRating /* 3050 */:
                        IMediaController a19 = lda.a(parcel, DESCRIPTOR);
                        int readInt19 = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            bundle8 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        setRating(a19, readInt19, bundle8);
                        return true;
                    default:
                        switch (i) {
                            case 4001:
                                IMediaController a20 = lda.a(parcel, DESCRIPTOR);
                                int readInt20 = parcel.readInt();
                                if (parcel.readInt() != 0) {
                                    bundle7 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                getLibraryRoot(a20, readInt20, bundle7);
                                return true;
                            case 4002:
                                getItem(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readString());
                                return true;
                            case 4003:
                                IMediaController a21 = lda.a(parcel, DESCRIPTOR);
                                int readInt21 = parcel.readInt();
                                String readString2 = parcel.readString();
                                int readInt22 = parcel.readInt();
                                int readInt23 = parcel.readInt();
                                if (parcel.readInt() != 0) {
                                    bundle6 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                getChildren(a21, readInt21, readString2, readInt22, readInt23, bundle6);
                                return true;
                            case 4004:
                                IMediaController a22 = lda.a(parcel, DESCRIPTOR);
                                int readInt24 = parcel.readInt();
                                String readString3 = parcel.readString();
                                if (parcel.readInt() != 0) {
                                    bundle5 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                search(a22, readInt24, readString3, bundle5);
                                return true;
                            case 4005:
                                IMediaController a23 = lda.a(parcel, DESCRIPTOR);
                                int readInt25 = parcel.readInt();
                                String readString4 = parcel.readString();
                                int readInt26 = parcel.readInt();
                                int readInt27 = parcel.readInt();
                                if (parcel.readInt() != 0) {
                                    bundle4 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                getSearchResult(a23, readInt25, readString4, readInt26, readInt27, bundle4);
                                return true;
                            case TRANSACTION_subscribe /* 4006 */:
                                IMediaController a24 = lda.a(parcel, DESCRIPTOR);
                                int readInt28 = parcel.readInt();
                                String readString5 = parcel.readString();
                                if (parcel.readInt() != 0) {
                                    bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                                }
                                subscribe(a24, readInt28, readString5, bundle3);
                                return true;
                            case TRANSACTION_unsubscribe /* 4007 */:
                                unsubscribe(lda.a(parcel, DESCRIPTOR), parcel.readInt(), parcel.readString());
                                return true;
                            default:
                                return super.onTransact(i, parcel, parcel2, i2);
                        }
                }
            } else {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class Default implements IMediaSession {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // androidx.media3.session.IMediaSession
        public void flushCommandQueue(IMediaController iMediaController) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void clearMediaItems(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void decreaseDeviceVolume(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void increaseDeviceVolume(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void pause(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void play(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void prepare(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void release(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekBack(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekForward(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToDefaultPosition(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToNext(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToNextMediaItem(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToPrevious(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToPreviousMediaItem(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void stop(IMediaController iMediaController, int i) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void addMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void addMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void connect(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void getItem(IMediaController iMediaController, int i, String str) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void getLibraryRoot(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void onControllerResult(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void removeMediaItem(IMediaController iMediaController, int i, int i2) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekTo(IMediaController iMediaController, int i, long j) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setDeviceMuted(IMediaController iMediaController, int i, boolean z) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setDeviceVolume(IMediaController iMediaController, int i, int i2) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setPlayWhenReady(IMediaController iMediaController, int i, boolean z) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setPlaybackParameters(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setPlaybackSpeed(IMediaController iMediaController, int i, float f) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setPlaylistMetadata(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setRating(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setRepeatMode(IMediaController iMediaController, int i, int i2) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setShuffleModeEnabled(IMediaController iMediaController, int i, boolean z) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setTrackSelectionParameters(IMediaController iMediaController, int i, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setVideoSurface(IMediaController iMediaController, int i, Surface surface) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setVolume(IMediaController iMediaController, int i, float f) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void unsubscribe(IMediaController iMediaController, int i, String str) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void addMediaItemWithIndex(IMediaController iMediaController, int i, int i2, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void addMediaItemsWithIndex(IMediaController iMediaController, int i, int i2, IBinder iBinder) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void moveMediaItem(IMediaController iMediaController, int i, int i2, int i3) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void onCustomCommand(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void removeMediaItems(IMediaController iMediaController, int i, int i2, int i3) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void search(IMediaController iMediaController, int i, String str, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItemWithResetPosition(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItemWithStartPosition(IMediaController iMediaController, int i, Bundle bundle, long j) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItemsWithResetPosition(IMediaController iMediaController, int i, IBinder iBinder, boolean z) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setRatingWithMediaId(IMediaController iMediaController, int i, String str, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void subscribe(IMediaController iMediaController, int i, String str, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void moveMediaItems(IMediaController iMediaController, int i, int i2, int i3, int i4) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void setMediaItemsWithStartIndex(IMediaController iMediaController, int i, IBinder iBinder, int i2, long j) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void getChildren(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
        }

        @Override // androidx.media3.session.IMediaSession
        public void getSearchResult(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
        }
    }
}
