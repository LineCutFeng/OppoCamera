package com.oplus.ocs.camera.ipuapi.process;

import androidx.annotation.CallSuper;
import com.oplus.aiunit.vision.eja;
import com.oplus.aiunit.vision.kt1;
import com.oplus.aiunit.vision.lt1;
import com.oplus.aiunit.vision.m1b;
import com.oplus.aiunit.vision.yan;
import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessKey;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;

/* compiled from: BaseProcessUnit.java */
/* loaded from: classes11.dex */
public abstract class a<T extends m1b, U extends kt1, R extends lt1> implements eja<T, U, R> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15985a = false;

    @Override // com.oplus.aiunit.vision.eja
    @CallSuper
    public R a(U u, ProcessConfig processConfig) {
        if (this.f15985a) {
            IProcessUnitSDK c = c();
            if (c == null) {
                return null;
            }
            c.setProcessParameter(BaseProcessKey.FORMAT, Integer.valueOf(processConfig.a().ordinal()));
            c.setProcessParameter(BaseProcessKey.RENDER_MODE, Integer.valueOf(processConfig.b().ordinal()));
            c.setProcessParameter(BaseProcessKey.SCALE_SIZE, Float.valueOf(processConfig.c()));
            return null;
        }
        throw new RuntimeException("processImage, must call init before processImage.");
    }

    public abstract IProcessUnitSDK c();

    public final void d(m1b m1b) {
        if (m1b != null) {
            IProcessUnitSDK c = c();
            if (c != null) {
                c.beforeInit();
            }
            this.f15985a = true;
            return;
        }
        throw new RuntimeException("init, initParam can't be null.");
    }

    public boolean e() {
        return yan.b("com.oplus.camera.capture.hdr.support");
    }

    @CallSuper
    public final void f() {
        this.f15985a = false;
        IProcessUnitSDK c = c();
        if (c != null) {
            c.uninit();
            c.destroy();
        }
    }
}
