package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class wd implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f11655a;
    public zfi b;

    /* compiled from: AIGraffitiSupportCheckStrategy.kt */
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

    /* compiled from: AIGraffitiSupportCheckStrategy.kt */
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

    public wd(Size size) {
        this.f11655a = size;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        Bundle bundle = new Bundle();
        int i = R$string.authorizing_agree_ai_graffiti_statement;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new wb(context, "is_authorize_access_ai_graffiti", i, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_ai_graffiti"}), i, function12), new rcl((Application) context, function12), new nid(function12), new lhd(Integer.valueOf(com.oplus.gallery.photoeditor.R$string.authorizing_request_network_ai_graffiti), function12, null, 4), new n1d(com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_aihd_dialog_mobile_network_title, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_cancel, function12), new ph(context, DetectName.VISION_IMAGE_DEBLUR), new y90(this.f11655a, function12), new uh(context, new bi(AIUnitPlugin.AI_GRAFFITI.getDownloadPlugin(), "ai_graffiti_download_state", "update_ai_graffiti_show_timestamp"), new kh(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_install_title, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_update_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_install_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_toast_download_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_toast_install_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_updating, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_downloading, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_update_finish, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_graffiti_download_finish), function12, null, null, 48)}), new a(function1), new b(function1));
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
}
