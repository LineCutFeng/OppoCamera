package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewTreeObserver;
import com.coloros.gallery3d.app.MainActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainActivity.kt */
/* loaded from: classes5.dex */
public final class j3c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f5735a;
    public final /* synthetic */ long b;

    /* compiled from: MainActivity.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("interceptViewDraw, stop intercept, intercept time = ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return i3c.a(j, sb, "ms");
        }
    }

    public j3c(MainActivity mainActivity, long j) {
        this.f5735a = mainActivity;
        this.b = j;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        boolean z = xc3.f12048a;
        if (z) {
            qi8.d("canStartPreDraw " + z);
            kg8.H("MainActivity", 3, new a(this.b));
            View findViewById = this.f5735a.findViewById(16908290);
            if (!(findViewById == null || (viewTreeObserver = findViewById.getViewTreeObserver()) == null)) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            qi8.g();
        }
        return z;
    }
}
