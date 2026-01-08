package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.collagepage.R$string;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutSupportCheckStrategy.kt */
/* loaded from: classes8.dex */
public final class wd4 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Bundle, Unit> f11656a;
    public zfi b;

    /* compiled from: CollagePopoutSupportCheckStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* compiled from: CollagePopoutSupportCheckStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.wd4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0533a extends Lambda implements Function0<String> {
            final /* synthetic */ Bundle $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0533a(Bundle bundle) {
                super(0);
                this.$it = bundle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkSupportability] onSuccessCallback.param:" + this.$it;
            }
        }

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
            this.$function.invoke(Boolean.valueOf(!bundle.getBoolean("model_download_success")));
            kg8.c("CollagePopoutSupportCheckStrategy", 3, new C0533a(bundle));
        }
    }

    /* compiled from: CollagePopoutSupportCheckStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* compiled from: CollagePopoutSupportCheckStrategy.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Bundle $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Bundle bundle) {
                super(0);
                this.$it = bundle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkSupportability] onFailCallback.param:" + this.$it;
            }
        }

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
            kg8.s("CollagePopoutSupportCheckStrategy", 3, null, new a(bundle), 4);
        }
    }

    public wd4(u74 u74, be4 be4) {
        Intrinsics.checkNotNullParameter(u74, "dataSource");
        Intrinsics.checkNotNullParameter(be4, "onProgressCallback");
        this.f11656a = be4;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        Application application = (Application) context;
        int i = R$string.collage_popout_stament;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new bh(application, function12), new zh(R$string.collage_not_support_asset_bounds_breaking_for_temp_unavailable, function12), new xb(application, i, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), i, function12), new nid(function12), new lhd(Integer.valueOf(R$string.collage_asset_bounds_breaking_network_permission), function12, null, 4), new di(context, true), new oh((Application) context), new uh(context, new bi(AIUnitPlugin.AI_POPOUT.getDownloadPlugin(), "ai_popout_download_state", "update_ai_popout_model_show_timestamp"), new kh(R$string.collage_break_frame_model_install_title, R$string.collage_break_frame_model_update_desc, R$string.collage_break_frame_model_install_desc, R$string.collage_break_frame_model_download_failed, R$string.collage_break_frame_model_install_failed, R$string.collage_break_frame_model_updating, R$string.collage_break_frame_model_downloading, R$string.collage_break_frame_model_update_complete, R$string.collage_break_frame_model_download_complete), function12, null, null, 48)}), new a(function1), new b(function1), this.f11656a);
        this.b = zfi;
        ogc.a(zfi);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.b;
        if (zfi != null) {
            zfi.d();
        }
        this.b = null;
    }
}
