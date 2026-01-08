package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.core.data.DetectName;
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

/* compiled from: AiCompositionSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class oz implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f8277a;
    public final xpa b;
    public zfi c;
    public final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AiCompositionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<bi> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            return new bi(AIUnitPlugin.AI_COMPOSITION.getDownloadPlugin(), "ai_composition_download_state", "update_ai_composition_show_timestamp");
        }
    }

    /* compiled from: AiCompositionSupportCheckStrategy.kt */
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
            this.$function.invoke(Boolean.valueOf(!bundle.getBoolean("model_download_success")));
        }
    }

    /* compiled from: AiCompositionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super Boolean, Unit> function1) {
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

    public oz(Size size, xpa xpa) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.f8277a = size;
        this.b = xpa;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        qlc qlc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        tp4[] tp4Arr = new tp4[12];
        xpa xpa = this.b;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        Intrinsics.checkNotNull(qlc);
        tp4Arr[0] = new ox(qlc, function12);
        tp4Arr[1] = new ah(context, function12);
        tp4Arr[2] = new yh("ai_composition_detect_state", R$string.picture3d_editor_text_ai_composition_offline_title, function12);
        int i = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_composition_statement;
        tp4Arr[3] = new wb(context, "is_authorize_access_ai_composition", i, function12);
        tp4Arr[4] = new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_request_server_update_and_download", "authorize_cloud_editor"}), i, function12);
        tp4Arr[5] = new nid(function12);
        tp4Arr[6] = new lhd(Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_composition), function12, null, 4);
        Application application = (Application) context;
        tp4Arr[7] = new xmc(application, this.f8277a, 512, Integer.MAX_VALUE, Integer.valueOf(R$string.picture3d_editor_text_ai_composition_photo_too_small_is_not_supported), function12);
        tp4Arr[8] = new nmc(application, this.f8277a, 10, R$string.picture3d_editor_text_ai_composition_photo_ratio_is_not_supported, function12);
        tp4Arr[9] = new di(context, true);
        tp4Arr[10] = new ph(context, DetectName.VISION_IMAGE_AI_COMPOSITION);
        tp4Arr[11] = new uh(context, (bi) this.d.getValue(), new kh(R$string.picture3d_editor_text_ai_composition_install_title, R$string.picture3d_editor_text_ai_composition_update_desce, R$string.picture3d_editor_text_ai_composition_install_desce, R$string.picture3d_editor_text_ai_composition_toast_download_fail, R$string.picture3d_editor_text_ai_composition_toast_install_fail, R$string.picture3d_editor_text_ai_composition_updating, R$string.picture3d_editor_text_ai_composition_downloading, R$string.picture3d_editor_text_ai_composition_update_finish, R$string.picture3d_editor_text_ai_composition_download_finish), function12, null, null, 48);
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) tp4Arr), new b(function1), new c(function1));
        this.c = zfi;
        ogc.a(zfi);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.c;
        if (zfi != null) {
            zfi.d();
        }
        this.c = null;
    }
}
