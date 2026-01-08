package com.oplus.gallery.basebiz.transition;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.omg;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class k extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ boolean $shouldCleanPageTransition;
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
            return "[doExitPositionTransition] has been finished return";
        }
    }

    /* compiled from: PhotoPageTransitionManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $onFinishedCallback;
        final /* synthetic */ boolean $shouldCleanPageTransition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z) {
            super(0);
            this.$onFinishedCallback = str;
            this.$shouldCleanPageTransition = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doExitPositionTransition] " + this.$onFinishedCallback + " shouldCleanPageTransition: " + this.$shouldCleanPageTransition;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(PhotoPageTransitionManager photoPageTransitionManager, boolean z) {
        super(1);
        this.this$0 = photoPageTransitionManager;
        this.$shouldCleanPageTransition = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "onFinishedCallback");
        PhotoPageTransitionManager.a aVar = this.this$0.f;
        PhotoPageTransitionManager.a aVar2 = PhotoPageTransitionManager.a.EXIT_FINISHED;
        if (aVar == aVar2) {
            kg8.i("PhotoPageTransitionManager", a.INSTANCE, 2);
            return;
        }
        kg8.i("PhotoPageTransitionManager", new b(str, this.$shouldCleanPageTransition), 2);
        PhotoPageTransitionManager photoPageTransitionManager = this.this$0;
        photoPageTransitionManager.f = aVar2;
        qi8.b("PhotoPageTransitionManager.exitPhotoPage", new omg(this.$shouldCleanPageTransition, photoPageTransitionManager));
    }
}
