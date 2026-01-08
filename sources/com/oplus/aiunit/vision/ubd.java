package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ubd implements zma {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wbd f10741a;

    public /* synthetic */ ubd(wbd wbd) {
        this.f10741a = wbd;
    }

    @Override // com.oplus.aiunit.vision.zma
    public final void a(int i) {
        this.f10741a.getClass();
        if (i == -1) {
            yzb.a("MultiModalEngineProxy", "[initEngine] state: ERROR, 异常状态");
        } else if (i == 0) {
            yzb.a("MultiModalEngineProxy", "[initEngine] state: STOP, 停止状态");
        } else if (i == 1) {
            yzb.a("MultiModalEngineProxy", "[initEngine] state: START, 开始状态");
        } else if (i == 2) {
            yzb.a("MultiModalEngineProxy", "[initEngine] state: PAUSE, 释放状态");
        }
    }
}
