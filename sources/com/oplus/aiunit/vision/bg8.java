package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import androidx.graphics.opengl.GLRenderer;
import androidx.graphics.opengl.GLThread;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.oplus.aiunit.eraser.client.InpaintClient;
import com.platform.usercenter.network.header.UcOpenIdHeaderHelper;
import java.util.Set;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class bg8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2353a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bg8(int i, Object obj, Object obj2) {
        this.f2353a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2353a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                GLThread.removeEGLCallback$lambda$16$lambda$15((GLThread) obj2, (GLRenderer.EGLContextCallback) obj);
                return;
            case 1:
                ((ProfileInstallerInitializer) obj2).lambda$delayAfterFirstFrame$0((Context) obj);
                return;
            case 2:
                InpaintClient.InternalPaintCallback.a((ValueAnimator) obj2, (InpaintClient.InternalPaintCallback) obj);
                return;
            case 3:
                String[] strArr = zb0.F;
                ((zb0) obj2).D((Set) obj, 2);
                return;
            default:
                UcOpenIdHeaderHelper.a((UcOpenIdHeaderHelper) obj2, (Context) obj);
                return;
        }
    }
}
