package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.savedstate.SavedStateRegistry;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class zcj implements SavedStateRegistry.SavedStateProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SavedStateHandle f12937a;

    public /* synthetic */ zcj(SavedStateHandle savedStateHandle) {
        this.f12937a = savedStateHandle;
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle saveState() {
        return SavedStateHandle.savedStateProvider$lambda$0(this.f12937a);
    }
}
