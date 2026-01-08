package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.fq4;
import com.oplus.aiunit.vision.jbh;
import com.oplus.aiunit.vision.vpi;
import com.oplus.cast.service.sdk.IRemotePlayListener;
import com.oplus.cast.service.sdk.PlayContentInfo;
import com.oplus.cast.service.sdk.RemoteDeviceContentInfo;

/* loaded from: classes7.dex */
public class OCRemotePlayListener extends IRemotePlayListener.Stub {
    private static final String TAG = "OCRemotePlayListener";
    private vpi mRemotePlayListener = null;

    public vpi getRemotePlayListener() {
        vpi vpi;
        synchronized (this) {
            vpi = this.mRemotePlayListener;
        }
        return vpi;
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onCurrentPlayInfo(PlayContentInfo playContentInfo) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.h(fq4.d(playContentInfo));
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onCurrentPlayer(String str, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.i(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onCustomResult(String str, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.b(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onError(String str, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onError(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onGetDeviceInfo(RemoteDeviceContentInfo remoteDeviceContentInfo, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
                return;
            }
            fq4.b(remoteDeviceContentInfo);
            vpi.e();
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onGetTriggerType(int i, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.j(i);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onGetUri(String str, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.p(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaNext(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.f();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaPrevious(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.k();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaRotate(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.l();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaScale(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.n();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaSyncCache(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.a();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaTransform(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.q();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onMediaTranslate(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.t();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onPause(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onPause(j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onPlay(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onPlay(j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onPositionUpdate(long j, long j2, long j3) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onPositionUpdate(j, j2, j3);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onQueryResult(PlayContentInfo playContentInfo, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
                return;
            }
            fq4.d(playContentInfo);
            vpi.o();
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteAppMessage(String str) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onRemoteAppMessage(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteConnectStatus(int i, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onRemoteConnectStatus(i, j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteCustomMsg(String str, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.g(str);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteMediaNextCtrl(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.s();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteMediaPreviousCtrl(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.c();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemoteMediaSeekCtrl(int i, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onRemoteMediaSeekCtrl(i, j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemotePlayState(int i, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
                return;
            }
            jbh jbh = new jbh();
            jbh.f5826a = i;
            vpi.u(jbh);
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onRemotePreparedResult(int i) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onRemotePreparedResult(i);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onSeek(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onSeek(j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onSetUri(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onSetUri(j);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onStop(long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.onStop();
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onVolumeChanged(int i, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.r(i);
            }
        }
    }

    @Override // com.oplus.cast.service.sdk.IRemotePlayListener
    public void onVolumeMuted(boolean z, long j) {
        synchronized (this) {
            vpi vpi = this.mRemotePlayListener;
            if (vpi == null) {
                Log.e(TAG, "mRemotePlayListener is NULL");
            } else {
                vpi.m(z);
            }
        }
    }

    public void setRemotePlayListener(vpi vpi) {
        synchronized (this) {
            this.mRemotePlayListener = vpi;
        }
    }

    public void OCRemotePlayListener() {
    }
}
