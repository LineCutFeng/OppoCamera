package com.oplus.gallery.basebiz.transition;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doExitPositionTransition] onStart ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(PhotoPageTransitionManager photoPageTransitionManager) {
        super(0);
        this.this$0 = photoPageTransitionManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Drawable d = this.this$0.b.d();
        if (d != null) {
            this.this$0.b.f3862a.invalidateDrawable(d);
        }
        this.this$0.d();
        this.this$0.e.l();
        this.this$0.f = PhotoPageTransitionManager.a.EXIT_RUNNING;
        kg8.i("PhotoPageTransitionManager", a.INSTANCE, 2);
    }
}
