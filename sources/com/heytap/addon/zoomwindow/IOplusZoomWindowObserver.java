package com.heytap.addon.zoomwindow;

import com.color.zoomwindow.ColorZoomWindowInfo;
import com.color.zoomwindow.IColorZoomWindowObserver;
import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomWindowInfo;

/* loaded from: classes6.dex */
public abstract class IOplusZoomWindowObserver {
    Object mObserver;

    /* loaded from: classes6.dex */
    public static class IOplusZoomWindowObserverQImpl extends IColorZoomWindowObserver.Default {
        IOplusZoomWindowObserver mIOplusZoomWindowObserver;

        public IOplusZoomWindowObserverQImpl(IOplusZoomWindowObserver iOplusZoomWindowObserver) {
            this.mIOplusZoomWindowObserver = iOplusZoomWindowObserver;
            iOplusZoomWindowObserver.setZoomWindowObserver(this);
        }

        public void onInputMethodChanged(boolean z) {
            this.mIOplusZoomWindowObserver.onInputMethodChanged(z);
        }

        public void onZoomWindowDied(String str) {
            this.mIOplusZoomWindowObserver.onZoomWindowDied(str);
        }

        public void onZoomWindowHide(ColorZoomWindowInfo colorZoomWindowInfo) {
            this.mIOplusZoomWindowObserver.onZoomWindowHide(new OplusZoomWindowInfo(colorZoomWindowInfo));
        }

        public void onZoomWindowShow(ColorZoomWindowInfo colorZoomWindowInfo) {
            this.mIOplusZoomWindowObserver.onZoomWindowShow(new OplusZoomWindowInfo(colorZoomWindowInfo));
        }
    }

    /* loaded from: classes6.dex */
    public static class IOplusZoomWindowObserverRImpl extends IOplusZoomWindowObserver.Default {
        IOplusZoomWindowObserver mIOplusZoomWindowObserver;

        public IOplusZoomWindowObserverRImpl(IOplusZoomWindowObserver iOplusZoomWindowObserver) {
            this.mIOplusZoomWindowObserver = iOplusZoomWindowObserver;
            iOplusZoomWindowObserver.setZoomWindowObserver(this);
        }

        public void onInputMethodChanged(boolean z) {
            this.mIOplusZoomWindowObserver.onInputMethodChanged(z);
        }

        public void onZoomWindowDied(String str) {
            this.mIOplusZoomWindowObserver.onZoomWindowDied(str);
        }

        public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
            this.mIOplusZoomWindowObserver.onZoomWindowHide(new OplusZoomWindowInfo(oplusZoomWindowInfo));
        }

        public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
            this.mIOplusZoomWindowObserver.onZoomWindowShow(new OplusZoomWindowInfo(oplusZoomWindowInfo));
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class Stub extends IOplusZoomWindowObserver {

        /* loaded from: classes6.dex */
        public static class IColorZoomWindowObserverStubImplQ extends IColorZoomWindowObserver.Stub {
            IOplusZoomWindowObserver mIOplusZoomWindowObserver;

            public IColorZoomWindowObserverStubImplQ(IOplusZoomWindowObserver iOplusZoomWindowObserver) {
                this.mIOplusZoomWindowObserver = iOplusZoomWindowObserver;
                iOplusZoomWindowObserver.setZoomWindowObserver(this);
            }

            public void onInputMethodChanged(boolean z) {
                this.mIOplusZoomWindowObserver.onInputMethodChanged(z);
            }

            public void onZoomWindowDied(String str) {
                this.mIOplusZoomWindowObserver.onZoomWindowDied(str);
            }

            public void onZoomWindowHide(ColorZoomWindowInfo colorZoomWindowInfo) {
                this.mIOplusZoomWindowObserver.onZoomWindowHide(new OplusZoomWindowInfo(colorZoomWindowInfo));
            }

            public void onZoomWindowShow(ColorZoomWindowInfo colorZoomWindowInfo) {
                this.mIOplusZoomWindowObserver.onZoomWindowShow(new OplusZoomWindowInfo(colorZoomWindowInfo));
            }
        }

        /* loaded from: classes6.dex */
        public static class IOplusZoomWindowObserverStubImplR extends IOplusZoomWindowObserver.Stub {
            IOplusZoomWindowObserver mIOplusZoomWindowObserver;

            public IOplusZoomWindowObserverStubImplR(IOplusZoomWindowObserver iOplusZoomWindowObserver) {
                this.mIOplusZoomWindowObserver = iOplusZoomWindowObserver;
                iOplusZoomWindowObserver.setZoomWindowObserver(this);
            }

            public void onInputMethodChanged(boolean z) {
                this.mIOplusZoomWindowObserver.onInputMethodChanged(z);
            }

            public void onZoomWindowDied(String str) {
                this.mIOplusZoomWindowObserver.onZoomWindowDied(str);
            }

            public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
                this.mIOplusZoomWindowObserver.onZoomWindowHide(new OplusZoomWindowInfo(oplusZoomWindowInfo));
            }

            public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
                this.mIOplusZoomWindowObserver.onZoomWindowShow(new OplusZoomWindowInfo(oplusZoomWindowInfo));
            }
        }

        @Override // com.heytap.addon.zoomwindow.IOplusZoomWindowObserver
        public boolean isStub() {
            return true;
        }
    }

    public <T> T getZoomWindowObserver() {
        try {
            return (T) this.mObserver;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isStub() {
        return false;
    }

    public abstract void onInputMethodChanged(boolean z);

    public abstract void onZoomWindowDied(String str);

    public abstract void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo);

    public abstract void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo);

    public void setZoomWindowObserver(Object obj) {
        this.mObserver = obj;
    }
}
