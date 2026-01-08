package com.oplus.aiunit.vision;

import android.os.Handler;
import android.view.Surface;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnCompletePendingResult;
import com.oplus.gallery.pictureeditorpage.app.text.DoodleTextView;
import com.oplus.gallery.pictureeditorpage.app.text.a;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class k9e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6236a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k9e(int i, Object obj, Object obj2) {
        this.f6236a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6236a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                OnCompletePendingResult.a((OnCompletePendingResult) obj2, (Task) obj);
                return;
            case 1:
                a aVar = (a) obj2;
                aVar.i0((DoodleTextView) obj, false);
                aVar.A = null;
                return;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) obj2).lambda$decoderReleased$5((String) obj);
                return;
            case 3:
                ((VideoRendererEventListener.EventDispatcher) obj2).lambda$renderedFirstFrame$6((Surface) obj);
                return;
            default:
                Function1 function1 = (Function1) obj2;
                Handler handler = efo.f3669a;
                Intrinsics.checkNotNullParameter(function1, "$block");
                function1.invoke(obj);
                return;
        }
    }
}
