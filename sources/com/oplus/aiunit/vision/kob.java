package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import com.oplus.gallery.foundation.util.ext.LiveDataExtKt$observeOnce$observer$1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class kob implements dy2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LiveData f6404a;
    public final /* synthetic */ LiveDataExtKt$observeOnce$observer$1 b;

    public /* synthetic */ kob(LiveData liveData, LiveDataExtKt$observeOnce$observer$1 liveDataExtKt$observeOnce$observer$1) {
        this.f6404a = liveData;
        this.b = liveDataExtKt$observeOnce$observer$1;
    }

    @Override // com.oplus.aiunit.vision.dy2
    public final void cancel() {
        LiveData liveData = this.f6404a;
        Intrinsics.checkNotNullParameter(liveData, "$this_observeOnce");
        LiveDataExtKt$observeOnce$observer$1 liveDataExtKt$observeOnce$observer$1 = this.b;
        Intrinsics.checkNotNullParameter(liveDataExtKt$observeOnce$observer$1, "$observer");
        liveData.removeObserver(liveDataExtKt$observeOnce$observer$1);
    }
}
