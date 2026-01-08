package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.graphics.lowlatency.LowLatencyCanvasView$mSurfaceHolderCallbacks$1;
import com.oplus.aiunit.core.protocol.AIObserver;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.supertext.ostatic.SuperTextStatic;
import com.oua.util.MemoryMonitor;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IORunnable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b21 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2191a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b21(Object obj, int i) {
        this.f2191a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2191a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1((Context) obj);
                return;
            case 1:
                LowLatencyCanvasView$mSurfaceHolderCallbacks$1.a((CountDownLatch) obj);
                return;
            case 2:
                AIProtocol.d((AIObserver) obj);
                return;
            case 3:
                lmg.a((Function1) obj);
                return;
            case 4:
                d9m d9m = (d9m) obj;
                Intrinsics.checkNotNullParameter(d9m, "this$0");
                d9m.c();
                return;
            case 5:
                de deVar = (de) obj;
                Intrinsics.checkNotNullParameter(deVar, "this$0");
                AvEffect.h.f14106a.getClass();
                s96.g(deVar, new w67(AvEffect.h.b), OperatingType.ONLY_RECORD, false, null, 12);
                return;
            case 6:
                ((TrackLayout) obj).k.setVisibility(0);
                return;
            case 7:
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                aVar.onError(1003);
                return;
            case 8:
                MemoryMonitor.f((MemoryMonitor) obj);
                return;
            default:
                IORunnable.a((IORunnable) obj);
                return;
        }
    }
}
