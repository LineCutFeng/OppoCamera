package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CollageCacheViewModel.kt */
/* loaded from: classes8.dex */
public final class s74 {

    /* renamed from: a  reason: collision with root package name */
    public final Application f9782a;
    public final Lazy b = LazyKt.lazy(new r74(this));

    public s74(CollageViewModel collageViewModel, Application application) {
        Intrinsics.checkNotNullParameter(application, "app");
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f9782a = application;
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), Dispatchers.getIO(), null, new q74(this, null), 2, null);
    }

    public final p74 a() {
        return (p74) this.b.getValue();
    }
}
