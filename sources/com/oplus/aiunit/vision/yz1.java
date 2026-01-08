package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.hm4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.photoeditor.editingvvm.component.f;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyModelSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class yz1 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final sja f12775a;
    public final hm4.a b;
    public final Function0<Unit> c;
    public final Function1<Function1<? super Boolean, Unit>, Unit> d;
    public String e;
    public zfi f;

    /* compiled from: BeautyModelSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.component.a $downloadObserver;
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;
        final /* synthetic */ yz1 this$0;

        /* compiled from: BeautyModelSupportCheckStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.yz1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0590a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ Function1<Boolean, Unit> $function;
            final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;
            final /* synthetic */ yz1 this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0590a(yz1 yz1, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
                super(1);
                this.this$0 = yz1;
                this.$function = function1;
                this.$postNotificationAction = function12;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Unit unit;
                Function0<Unit> function0 = this.this$0.c;
                if (function0 != null) {
                    function0.invoke();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    Function1<Boolean, Unit> function1 = this.$function;
                    Function1<NotificationAction, Unit> function12 = this.$postNotificationAction;
                    if (z) {
                        function1.invoke(Boolean.TRUE);
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                    function12.invoke(new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_face_beauty_no_face_detected), null, null, 6));
                }
            }
        }

        /* compiled from: BeautyModelSupportCheckStrategy.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Boolean, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            public final void invoke(boolean z) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle, yz1 yz1, Function1<? super Boolean, Unit> function1, com.oplus.gallery.photoeditor.editingvvm.component.a aVar, Function1<? super NotificationAction, Unit> function12) {
            super(1);
            this.$bundle = bundle;
            this.this$0 = yz1;
            this.$function = function1;
            this.$downloadObserver = aVar;
            this.$postNotificationAction = function12;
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
            if (this.$bundle.getBoolean("foreground_download", false)) {
                yz1 yz1 = this.this$0;
                yz1.d.invoke(new C0590a(yz1, this.$function, this.$postNotificationAction));
            } else if (this.$bundle.getBoolean("background_download", false)) {
                this.$function.invoke(Boolean.FALSE);
                this.this$0.d.invoke(b.INSTANCE);
            } else {
                this.$function.invoke(Boolean.TRUE);
            }
            this.$downloadObserver.d = null;
        }
    }

    /* compiled from: BeautyModelSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.component.a $downloadObserver;
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1, com.oplus.gallery.photoeditor.editingvvm.component.a aVar) {
            super(1);
            this.$function = function1;
            this.$downloadObserver = aVar;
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
            this.$downloadObserver.d = null;
        }
    }

    public yz1(vz1 vz1, hm4.a aVar, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(vz1, "remoteModelLoader");
        Intrinsics.checkNotNullParameter(function1, "detectFace");
        this.f12775a = vz1;
        this.b = aVar;
        this.c = function0;
        this.d = function1;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        com.oplus.gallery.photoeditor.editingvvm.component.a aVar = new com.oplus.gallery.photoeditor.editingvvm.component.a();
        aVar.d = this.b;
        Bundle bundle = new Bundle();
        this.e = context.getResources().getString(R$string.picture3d_aiidphoto_beauty);
        sja sja = this.f12775a;
        String string = context.getString(com.oplus.gallery.basebiz.R$string.base_plugin_updates_detected, this.e);
        String str = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        String string2 = context.getString(com.oplus.gallery.basebiz.R$string.base_plugin_updates_detected_download_in_background, str);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(com.oplus.gallery.basebiz.R$string.base_plugin_install_title, this.e);
        String str2 = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        String string4 = context.getString(com.oplus.gallery.basebiz.R$string.base_plugin_download_in_background, str2);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new hca[]{new f3d(sja), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_server_update_and_download_statement, function12), new lhd(null, function12, context.getResources().getString(sja.c(), this.e), 1), new nid(function12), new ncl(context, 20971520, com.oplus.gallery.basebiz.R$string.base_no_storage_space, com.oplus.gallery.basebiz.R$string.base_install_again_after_free_up, function12), new j3d(sja, string, fq.a(string2, xdh.a(context), xdh.b(context)), function12), new r2d(sja, string3, fq.a(string4, xdh.a(context), xdh.b(context)), function12), new f(context, this.e, this.f12775a, aVar, function12), new dmd(context, function12), new ModelBackgroundDownloadInterceptor(context, this.e, sja, aVar)}), new a(bundle, this, function1, aVar, function12), new b(function1, aVar));
        this.f = zfi;
        zfi.e(bundle);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        this.f12775a.h();
        zfi zfi = this.f;
        if (zfi != null) {
            zfi.d();
        }
    }
}
