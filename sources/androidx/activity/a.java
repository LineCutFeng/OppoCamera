package androidx.activity;

import androidx.activity.ComponentActivity;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.ReportFullyDrawnExecutorApi16Impl f16a;

    public /* synthetic */ a(ComponentActivity.ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl) {
        this.f16a = reportFullyDrawnExecutorApi16Impl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16a.lambda$execute$0();
    }
}
