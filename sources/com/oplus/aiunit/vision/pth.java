package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public abstract class pth {

    /* renamed from: a  reason: collision with root package name */
    public final qpm f8686a;

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends pth {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(arm arm) {
            super(arm);
            Intrinsics.checkNotNullParameter(arm, "listener");
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends pth {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(arm arm) {
            super(arm);
            Intrinsics.checkNotNullParameter(arm, "listener");
        }
    }

    public pth(arm arm) {
        this.f8686a = arm;
    }
}
