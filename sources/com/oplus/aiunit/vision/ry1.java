package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;

/* compiled from: Worker.kt */
/* loaded from: classes10.dex */
public abstract class ry1<Processor extends IProcessor> implements kqa {

    /* renamed from: a  reason: collision with root package name */
    public volatile IProcessor.ProcessorState f9688a = IProcessor.ProcessorState.IDLE;

    public abstract Processor c();

    public final void d() {
        IProcessor.ProcessorState processorState;
        IProcessor.ProcessorState processorState2 = this.f9688a;
        IProcessor.ProcessorState processorState3 = IProcessor.ProcessorState.INITED;
        if (processorState2 != processorState3 && this.f9688a != (processorState = IProcessor.ProcessorState.INITING) && this.f9688a != IProcessor.ProcessorState.RELEASEING) {
            this.f9688a = processorState;
            if (!c().init()) {
                processorState3 = IProcessor.ProcessorState.IDLE;
            }
            this.f9688a = processorState3;
        }
    }

    @Override // com.oplus.aiunit.vision.kqa
    public final void release() {
        this.f9688a = IProcessor.ProcessorState.RELEASEING;
        c().close();
        this.f9688a = IProcessor.ProcessorState.RELEASED;
    }
}
