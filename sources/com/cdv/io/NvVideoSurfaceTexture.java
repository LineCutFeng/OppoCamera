package com.cdv.io;

import android.graphics.SurfaceTexture;

/* loaded from: classes5.dex */
public class NvVideoSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener {
    private long m_owner;
    private Object m_syncObject = new Object();

    public NvVideoSurfaceTexture(long j) {
        this.m_owner = j;
    }

    private static native void notifyFrameAvailable(long j);

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.m_syncObject) {
            long j = this.m_owner;
            if (j != 0) {
                notifyFrameAvailable(j);
            }
        }
    }

    public void setListenerOwner(long j) {
        synchronized (this.m_syncObject) {
            this.m_owner = j;
        }
    }
}
