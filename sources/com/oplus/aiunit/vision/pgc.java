package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSupportCheckStrategy.kt */
/* loaded from: classes8.dex */
public final class pgc implements pna {

    /* renamed from: a  reason: collision with root package name */
    public zfi f8496a;

    /* compiled from: WatermarkSupportCheckStrategy.kt */
    /* loaded from: classes8.dex */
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

    /* compiled from: WatermarkSupportCheckStrategy.kt */
    /* loaded from: classes8.dex */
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

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        List listOf = CollectionsKt.listOf((Object[]) new fr4[]{new don(function12), new gxh(function12), new xhd(function12, false), new ncl(context, 20971520, R$string.picture_editor_no_storage_space, R$string.picture_editor_download_again_after_free_up, function12)});
        zfi zfi = this.f8496a;
        if (zfi != null) {
            zfi.d();
        }
        zfi zfi2 = new zfi(listOf, new a(function1), new b(function1));
        this.f8496a = zfi2;
        ogc.a(zfi2);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.f8496a;
        if (zfi != null) {
            zfi.d();
        }
        this.f8496a = null;
    }
}
