package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;

/* compiled from: LifeCycleEventAction.kt */
/* loaded from: classes9.dex */
public final class nmb implements r5a {

    /* renamed from: a  reason: collision with root package name */
    public final Lifecycle.Event f7654a;

    /* compiled from: LifeCycleEventAction.kt */
    @VisibleForTesting(otherwise = 3)
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Lifecycle.Event f7655a = Lifecycle.Event.ON_ANY;
    }

    public nmb(a aVar) {
        this.f7654a = aVar.f7655a;
    }

    public final String toString() {
        return "LifeCycleEventAction(" + super.toString() + ", requestId=0, event=" + this.f7654a + ')';
    }
}
