package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.g;
import com.oplus.gallery.photoeditor.editingvvm.component.j;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CommonModelSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class mm4 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final sja f7231a;
    public zfi b;

    /* compiled from: CommonModelSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends hca<Bundle, Unit>>> {
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.component.a $downloadObserver;
        final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;
        final /* synthetic */ mm4 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mm4 mm4, com.oplus.gallery.photoeditor.editingvvm.component.a aVar, Function1<? super NotificationAction, Unit> function1) {
            super(0);
            this.this$0 = mm4;
            this.$downloadObserver = aVar;
            this.$postNotificationAction = function1;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.hca<android.os.Bundle, kotlin.Unit>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends hca<Bundle, Unit>> invoke() {
            sja sja = this.this$0.f7231a;
            com.oplus.gallery.photoeditor.editingvvm.component.a aVar = this.$downloadObserver;
            Function1<NotificationAction, Unit> function1 = this.$postNotificationAction;
            return CollectionsKt.listOf((Object[]) new hca[]{new h1d(sja.d(), R$string.picture3d_ai_filter_mobile_dialog_positive, R$string.picture3d_ai_filter_mobile_dialog_negative, function1), new g(sja, aVar, function1), new j(sja, aVar, function1)});
        }
    }

    /* compiled from: CommonModelSupportCheckStrategy.kt */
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

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.TRUE);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }
    }

    public mm4(qu1 qu1) {
        Intrinsics.checkNotNullParameter(qu1, "remoteModelLoader");
        this.f7231a = qu1;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        com.oplus.gallery.photoeditor.editingvvm.component.a aVar = new com.oplus.gallery.photoeditor.editingvvm.component.a();
        sja sja = this.f7231a;
        b(CollectionsKt.listOf((Object[]) new hca[]{new ka3(sja), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement, function12), new lhd(Integer.valueOf(sja.c()), function12, null, 4), new nid(function12), new n3d(sja, function12), new h1d(sja.d(), R$string.picture3d_ai_filter_mobile_dialog_positive, R$string.picture3d_ai_filter_mobile_dialog_negative, function12), new g(sja, aVar, function12), new j(sja, aVar, function12)}), function1, new a(this, aVar, function12));
    }

    public final void b(List<? extends hca<Bundle, Unit>> list, Function1<? super Boolean, Unit> function1, Function0<? extends List<? extends hca<Bundle, Unit>>> function0) {
        Bundle bundle = new Bundle();
        zfi zfi = new zfi(list, new b(function1), new c(bundle, this, function0, function1), xfi.INSTANCE);
        this.b = zfi;
        zfi.e(bundle);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.b;
        if (zfi != null) {
            zfi.d();
        }
        this.b = null;
    }

    /* compiled from: CommonModelSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ Function0<List<hca<Bundle, Unit>>> $mobileDownloadInterceptorsGetter;
        final /* synthetic */ mm4 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function0<? extends java.util.List<? extends com.oplus.aiunit.vision.hca<android.os.Bundle, kotlin.Unit>>> */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Bundle bundle, mm4 mm4, Function0<? extends List<? extends hca<Bundle, Unit>>> function0, Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$bundle = bundle;
            this.this$0 = mm4;
            this.$mobileDownloadInterceptorsGetter = function0;
            this.$function = function1;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            if (this.$bundle.getBoolean("switch_to_mobile", false)) {
                this.this$0.b(this.$mobileDownloadInterceptorsGetter.invoke(), this.$function, this.$mobileDownloadInterceptorsGetter);
            } else {
                this.$function.invoke(Boolean.FALSE);
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }
    }
}
