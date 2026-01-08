package com.oplus.tblplayer.remote;

import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.aiunit.vision.nl;
import com.oplus.tblplayer.IMediaPlayer;
import com.oplus.tblplayer.IRemoteObservable;
import com.oplus.tblplayer.misc.TimedText;
import com.oplus.tblplayer.monitor.Report;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class RemoteObservable implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnBufferingUpdateListener, IMediaPlayer.OnSeekCompleteListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnTimedTextListener, IMediaPlayer.OnPlaybackResultListener, IMediaPlayer.OnPlayerEventListener {
    static final int FLAG_BASE = 1;
    static final int FLAG_BUFFERING_UPDATE_LISTENER = 4;
    static final int FLAG_COMPLETION_LISTENER = 2;
    static final int FLAG_ERROR_LISTENER = 32;
    static final int FLAG_INFO_LISTENER = 64;
    static final int FLAG_PLAYBACK_RESULT_LISTENER = 256;
    static final int FLAG_PLAYER_EVENT_LISTENER = 512;
    static final int FLAG_PREPARED_LISTENER = 1;
    static final int FLAG_SEEK_COMPLETION_LISTENER = 8;
    static final int FLAG_TIMED_TEXT_LISTENER = 128;
    static final int FLAG_VIDEO_SIZE_CHANGED_LISTENER = 16;
    private static final String TAG = "RemoteObservable";
    private int mNotifyFlag = 0;
    private IRemoteObservable mRemoteObservable;

    public RemoteObservable(IBinder iBinder) {
        this.mRemoteObservable = IRemoteObservable.Stub.asInterface(iBinder);
    }

    private boolean shouldNotify(int i) {
        if ((this.mNotifyFlag & i) != 0) {
            return true;
        }
        return false;
    }

    public IBinder asBinder() {
        return this.mRemoteObservable.asBinder();
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferedUpdate(IMediaPlayer iMediaPlayer, int i) {
        if (shouldNotify(4)) {
            try {
                this.mRemoteObservable.notifyBufferedUpdate(i);
            } catch (RemoteException e) {
                LogUtil.e(TAG, "onBufferedUpdate: ", e);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {
        if (shouldNotify(4)) {
            try {
                this.mRemoteObservable.notifyBufferingUpdate(i);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onBufferingUpdate: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnCompletionListener
    public void onCompletion(IMediaPlayer iMediaPlayer) {
        if (shouldNotify(2)) {
            try {
                this.mRemoteObservable.notifyCompletion();
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onCompletion: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public void onDownstreamSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, float f) {
        if (shouldNotify(512)) {
            try {
                this.mRemoteObservable.notifyDownstreamSizeChanged(i, i2, i3, f);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onDownstreamSizeChanged: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnErrorListener
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2, String str) {
        if (!shouldNotify(32)) {
            return false;
        }
        try {
            return this.mRemoteObservable.notifyError(i, i2, str);
        } catch (RemoteException e) {
            nl.e(e, new StringBuilder("onError: "), TAG);
            return false;
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnInfoListener
    public boolean onInfo(IMediaPlayer iMediaPlayer, int i, Object... objArr) {
        if (shouldNotify(64)) {
            try {
                ArrayList arrayList = new ArrayList(2);
                if (objArr != null && objArr.length > 0) {
                    for (Object obj : objArr) {
                        if (obj != null) {
                            arrayList.add(String.valueOf(obj));
                        }
                    }
                }
                return this.mRemoteObservable.notifyInfo(i, arrayList);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onInfo: "), TAG);
            }
        }
        return false;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public void onIsPlayingChanged(IMediaPlayer iMediaPlayer, boolean z) {
        if (shouldNotify(512)) {
            try {
                this.mRemoteObservable.notifyIsPlayingChanged(z);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onIsPlayingChanged: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlaybackResultListener
    public boolean onPlaybackResult(IMediaPlayer iMediaPlayer, Report report) {
        if (!shouldNotify(256)) {
            return false;
        }
        try {
            this.mRemoteObservable.notifyPlaybackResult(report);
            return false;
        } catch (RemoteException e) {
            nl.e(e, new StringBuilder("onPlaybackResult: "), TAG);
            return false;
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPlayerEventListener
    public void onPlayerStateChanged(IMediaPlayer iMediaPlayer, int i) {
        if (shouldNotify(512)) {
            try {
                this.mRemoteObservable.notifyPlayerStateChanged(i);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onPlayerStateChanged: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnPreparedListener
    public void onPrepared(IMediaPlayer iMediaPlayer) {
        if (shouldNotify(1)) {
            try {
                this.mRemoteObservable.notifyPrepared();
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onPrepared: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(IMediaPlayer iMediaPlayer) {
        if (shouldNotify(8)) {
            try {
                this.mRemoteObservable.notifySeekComplete();
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onSeekComplete: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnTimedTextListener
    public void onTimedText(IMediaPlayer iMediaPlayer, TimedText timedText) {
        if (shouldNotify(128)) {
            try {
                this.mRemoteObservable.notifyTimedText(timedText);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onTimedText: "), TAG);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, float f) {
        if (shouldNotify(16)) {
            try {
                this.mRemoteObservable.notifyVideoSizeChanged(i, i2, i3, f);
            } catch (RemoteException e) {
                nl.e(e, new StringBuilder("onVideoSizeChanged: "), TAG);
            }
        }
    }

    public void setNotifyFlag(int i, int i2) {
        this.mNotifyFlag = (i & i2) | (this.mNotifyFlag & (~i));
    }
}
