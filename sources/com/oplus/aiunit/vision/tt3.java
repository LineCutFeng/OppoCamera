package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tt3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10500a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tt3(Object obj, int i) {
        this.f10500a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10500a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$actionFunction");
                function0.invoke();
                return;
            case 1:
                xth xth = (xth) obj;
                Intrinsics.checkNotNullParameter(xth, "this$0");
                xth.s(true);
                return;
            case 2:
                g60 g60 = (g60) obj;
                Intrinsics.checkNotNullParameter(g60, "this$0");
                g60.c(gkb.b);
                return;
            case 3:
                MemoriesActivity memoriesActivity = (MemoriesActivity) obj;
                mtb mtb = memoriesActivity.i0;
                if (mtb != null && mtb.f()) {
                    memoriesActivity.i0.b();
                }
                ((TextView) memoriesActivity.findViewById(R$id.top_bar_title)).setText(muc.p.h);
                memoriesActivity.r0(true);
                xin.a();
                return;
            case 4:
                ((VideoFrameProcessor.Listener) obj).onEnded();
                return;
            default:
                Toolkit.setToolkitOrientation$lambda$19((Toolkit) obj);
                return;
        }
    }
}
