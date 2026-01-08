package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.beauty.data.InputFuncType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautySupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class k02 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final ng5 f6106a;
    public final InputFuncType b;
    public final Function0<qlc> c;
    public final Lazy d = LazyKt.lazy(d.INSTANCE);
    public final Lazy e = LazyKt.lazy(c.INSTANCE);
    public zfi f;

    /* compiled from: BeautySupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$function = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: BeautySupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$function = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.FALSE);
        }
    }

    /* compiled from: BeautySupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.f("beauty_component_version", -1) == -1);
        }
    }

    /* compiled from: BeautySupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_beauty", false, 4));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function0<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    public k02(ng5 ng5, InputFuncType inputFuncType, Function0<? extends qlc> function0) {
        Intrinsics.checkNotNullParameter(ng5, "detectingResult");
        Intrinsics.checkNotNullParameter(inputFuncType, "type");
        Intrinsics.checkNotNullParameter(function0, "mediaItemGetter");
        this.f6106a = ng5;
        this.b = inputFuncType;
        this.c = function0;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        List listOf = CollectionsKt.listOf((Object[]) new gim[]{new n02(function12, this, context), new m02(function12, this), new l02(function12, this)});
        zfi zfi = this.f;
        if (zfi != null) {
            zfi.d();
        }
        zfi zfi2 = new zfi(listOf, new a(function1), new b(function1));
        this.f = zfi2;
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(bundle, "EMPTY");
        zfi2.e(bundle);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.f;
        if (zfi != null) {
            zfi.d();
        }
        this.f = null;
    }
}
