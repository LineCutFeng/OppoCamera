package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnSuccessPendingResult;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.oplus.tbl.exoplayer2.video.VideoStuckResult;
import com.platform.usercenter.account.ams.AcIDAccountManager;
import com.platform.usercenter.common.util.Submitter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class nbe implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7524a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nbe(int i, Object obj, Object obj2) {
        this.f7524a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7524a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                OnSuccessPendingResult.a((Task) obj2, (OnSuccessPendingResult) obj);
                return;
            case 1:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$onVideoStucked$10((VideoStuckResult) obj);
                return;
            default:
                AcIDAccountManager.b((Context) obj2, (Submitter) obj);
                return;
        }
    }
}
