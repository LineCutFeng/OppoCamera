package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hvi;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RequestDispatcher.kt */
@SourceDebugExtension({"SMAP\nRequestDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestDispatcher.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/request/RequestDispatcher$startNextRunnable$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
/* loaded from: classes10.dex */
public final class yui implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ xui f12726a;

    /* compiled from: RequestDispatcher.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startNextRunnable], unable to start next, pipeline is working. return";
        }
    }

    public yui(xui xui) {
        this.f12726a = xui;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Object obj;
        xui xui = this.f12726a;
        SingleThreadBlockingPipeline.PipelineState pipelineState = xui.c.e;
        SingleThreadBlockingPipeline.PipelineState pipelineState2 = SingleThreadBlockingPipeline.PipelineState.WORKING;
        boolean z2 = true;
        if (pipelineState == pipelineState2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.i("RequestDispatcher", a.INSTANCE, 2);
            return;
        }
        hvi.b bVar = (hvi.b) xui.f12281a.b.getValue();
        synchronized (bVar.c) {
            if (bVar.b.size() > 0) {
                obj = bVar.b.remove(0);
            } else {
                obj = null;
            }
        }
        lui lui = (lui) obj;
        if (lui != null) {
            SingleThreadBlockingPipeline singleThreadBlockingPipeline = this.f12726a.c;
            synchronized (singleThreadBlockingPipeline) {
                Intrinsics.checkNotNullParameter(lui, SearchProtocol.ARG_REQUEST);
                if (singleThreadBlockingPipeline.e != pipelineState2) {
                    z2 = false;
                }
                if (z2) {
                    kg8.c("ProcessorPipeline", 3, new psk(lui));
                    return;
                }
                singleThreadBlockingPipeline.a();
                singleThreadBlockingPipeline.b(lui);
                return;
            }
        }
        return;
    }
}
