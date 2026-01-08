package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.ResourceLiveData;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bjg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2395a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bjg(Object obj, int i) {
        this.f2395a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        sca invoke;
        int i = this.f2395a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                cjg cjg = (cjg) obj2;
                PhotoInputArgumentsViewModel.c cVar = (PhotoInputArgumentsViewModel.c) obj;
                Intrinsics.checkNotNullParameter(cjg, "this$0");
                Intrinsics.checkNotNullParameter(cVar, BREngineConfig.FEATURES);
                Lifecycle lifecycle = cjg.f2817a.b;
                if (lifecycle != null && (invoke = cjg.b.invoke()) != null) {
                    invoke.V5(lifecycle, cVar.g);
                    return;
                }
                return;
            case 1:
                EditorActivity editorActivity = (EditorActivity) obj2;
                Boolean bool = (Boolean) obj;
                cb6 cb6 = editorActivity.e0;
                if (cb6 != null) {
                    cb6.a(editorActivity, bool.booleanValue());
                    return;
                }
                return;
            default:
                ((ResourceLiveData) obj2).lambda$onActive$0((Resource) obj);
                return;
        }
    }
}
