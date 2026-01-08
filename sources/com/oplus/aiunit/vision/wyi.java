package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.coui.component.responsiveui.ResponsiveUIFeature;
import com.coui.component.responsiveui.status.WindowFeature;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class wyi implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11909a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wyi(Object obj, int i) {
        this.f11909a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f11909a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ResponsiveUIFeature responsiveUIFeature = (ResponsiveUIFeature) obj2;
                WindowFeature windowFeature = (WindowFeature) obj;
                ResponsiveUIFeature.Companion companion = ResponsiveUIFeature.Companion;
                Intrinsics.checkNotNullParameter(responsiveUIFeature, "this$0");
                Intrinsics.checkNotNullParameter(windowFeature, "windowFeature");
                MutableLiveData<WindowFeature> mutableLiveData = responsiveUIFeature.b;
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    mutableLiveData.setValue(windowFeature);
                    return;
                } else {
                    mutableLiveData.postValue(windowFeature);
                    return;
                }
            default:
                FileAlterationObserver.lambda$fireOnCreate$3((FileEntry) obj2, (FileAlterationListener) obj);
                return;
        }
    }
}
