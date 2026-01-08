package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSlowMotionSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class j3e implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final vpa f5736a;
    public zfi b;
    public final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: OliveSlowMotionSupportCheckStrategy.kt */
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
            this.$function.invoke(Boolean.valueOf(!bundle.getBoolean("model_download_success")));
        }
    }

    /* compiled from: OliveSlowMotionSupportCheckStrategy.kt */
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

    /* compiled from: OliveSlowMotionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<bi> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            return new bi(AIUnitPlugin.OLIVE_SLOW_MOTION.getDownloadPlugin(), "slow_motion_download_state", "update_slow_motion_show_timestamp");
        }
    }

    public j3e(vpa vpa) {
        Intrinsics.checkNotNullParameter(vpa, "vBus");
        this.f5736a = vpa;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        int i = R$string.photoeditorpage_olive_slow_motion_plugin_offline;
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_olive_slow_motion_statement;
        vpa vpa = this.f5736a;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new nid(function12), new ah(context, function12), new yh("slow_motion_detect_state", i, function12), new wb(context, "is_authorize_access_slow_motion", i2, function12), new exh(context, CollectionsKt.listOf("authorize_request_server_update_and_download"), i2, function12), new lhd(Integer.valueOf(R$string.photoeditorpage_olive_slow_motion_need_connect_network), function12, null, 4), new ncl(context, 2147483648L, com.oplus.gallery.basebiz.R$string.picture_editor_no_storage_space, com.oplus.gallery.basebiz.R$string.picture_editor_download_again_after_free_up, function12), new di(context, true), new xg("slow_motion_detect_state", i, function12), new uh(context, (bi) this.c.getValue(), new kh(R$string.photoeditorpage_olive_slow_motion_plugin_install_title, R$string.photoeditorpage_olive_slow_motion_update_desce, R$string.photoeditorpage_olive_slow_motion_install_desce, R$string.photoeditorpage_olive_slow_motion_download_fail, R$string.photoeditorpage_olive_slow_motion_install_fail, R$string.photoeditorpage_olive_slow_motion_plugin_updating, R$string.photoeditorpage_olive_slow_motion_plugin_downloading, R$string.photoeditorpage_olive_slow_motion_plugin_update_success, R$string.photoeditorpage_olive_slow_motion_download_finish), function12, null, null, 48), new a3e((ContextWrapper) context, vpa, function12), new i3e(vpa, function12)}), new a(function1), new b(function1));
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
