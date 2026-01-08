package com.heytap.addon.oshare;

import android.os.Binder;
import android.os.IInterface;
import com.color.oshare.IColorOshareInitListener;
import com.oplus.oshare.IOplusOshareInitListener;

/* loaded from: classes6.dex */
public interface IOplusOshareInitListener extends IInterface {

    /* loaded from: classes6.dex */
    public static abstract class Stub extends Binder implements IOplusOshareInitListener {

        /* loaded from: classes6.dex */
        public static class StubQ extends IColorOshareInitListener.Stub {
            private IOplusOshareInitListener mIOplusOshareInitListener;

            public StubQ(IOplusOshareInitListener iOplusOshareInitListener) {
                this.mIOplusOshareInitListener = iOplusOshareInitListener;
            }

            public void onShareInit() {
                this.mIOplusOshareInitListener.onShareInit();
            }

            public void onShareUninit() {
                this.mIOplusOshareInitListener.onShareUninit();
            }
        }

        /* loaded from: classes6.dex */
        public static class StubR extends IOplusOshareInitListener.Stub {
            private IOplusOshareInitListener mIOplusOshareInitListener;

            public StubR(IOplusOshareInitListener iOplusOshareInitListener) {
                this.mIOplusOshareInitListener = iOplusOshareInitListener;
            }

            public void onShareInit() {
                this.mIOplusOshareInitListener.onShareInit();
            }

            public void onShareUninit() {
                this.mIOplusOshareInitListener.onShareUninit();
            }
        }
    }

    void onShareInit();

    void onShareUninit();
}
