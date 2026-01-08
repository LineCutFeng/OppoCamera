package com.heytap.addon.os;

import android.os.IOplusExInputCallBack;
import android.os.IOppoExInputCallBack;
import android.view.InputEvent;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public abstract class IOplusExInputCallBack {
    private static IOplusExInputCallBack.Stub mIOplusExInputCallBack;
    private static IOppoExInputCallBack.Stub mIOppoExInputCallBack;

    /* loaded from: classes6.dex */
    public static abstract class Stub extends IOplusExInputCallBack {
        public Stub() {
            if (VersionUtils.greaterOrEqualsToR()) {
                IOplusExInputCallBack.Stub unused = IOplusExInputCallBack.mIOplusExInputCallBack = new IOplusExInputCallBack.Stub() { // from class: com.heytap.addon.os.IOplusExInputCallBack.Stub.1
                    public void onInputEvent(InputEvent inputEvent) {
                        Stub.this.onInputEvent(inputEvent);
                    }
                };
            } else {
                IOppoExInputCallBack.Stub unused2 = IOplusExInputCallBack.mIOppoExInputCallBack = new IOppoExInputCallBack.Stub() { // from class: com.heytap.addon.os.IOplusExInputCallBack.Stub.2
                    public void onInputEvent(InputEvent inputEvent) {
                        Stub.this.onInputEvent(inputEvent);
                    }
                };
            }
        }
    }

    public IOplusExInputCallBack.Stub getIOplusExInputCallBack() {
        return mIOplusExInputCallBack;
    }

    public IOppoExInputCallBack.Stub getIOppoExInputCallBack() {
        return mIOppoExInputCallBack;
    }

    public abstract void onInputEvent(InputEvent inputEvent);
}
