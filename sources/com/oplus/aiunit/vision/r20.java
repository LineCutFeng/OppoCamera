package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class r20 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h2a f9250a;

    /* compiled from: AiFilterManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "applyStyle onFail";
        }
    }

    public r20(h2a h2a) {
        this.f9250a = h2a;
    }

    public final void a() {
        kg8.s("AiFilterManager", 3, null, a.INSTANCE, 4);
        this.f9250a.a();
    }

    public final void b(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "resultBmp");
        kg8.c("AiFilterManager", 3, s20.INSTANCE);
        this.f9250a.b(i, bitmap);
    }
}
