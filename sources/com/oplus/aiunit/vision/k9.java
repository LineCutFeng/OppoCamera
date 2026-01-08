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

/* compiled from: AIDeGlareCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class k9 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f6227a;
    public zfi b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AIDeGlareCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<bi> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            return new bi(AIUnitPlugin.AI_DEGLARE.getDownloadPlugin(), "ai_deglare_download_state", "update_ai_deglare_show_timestamp");
        }
    }

    /* compiled from: AIDeGlareCheckStrategy.kt */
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

    /* compiled from: AIDeGlareCheckStrategy.kt */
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

    public k9(Size size) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.f6227a = size;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new ah(context, function12), new yh("ai_edit_picture_de_glare_state", R$string.picture3d_editor_text_ai_edit_picture_offline_title_deglare, function12), new ic((Application) context, com.oplus.gallery.framework.abilities.authorizing.R$string.base_aideglare_dialog_message_with_agreement_and_privacy, function12), new exh(context, CollectionsKt.listOf("authorize_ai_deglare"), com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_deglare_statement, function12), new nid(function12), new lhd(Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_deglare), function12, null, 4), new u00(this.f6227a, function12), new di(context, true), new ph(context, DetectName.VISION_IMAGE_DEBLUR), new uh(context, (bi) this.c.getValue(), new kh(R$string.picture3d_editor_text_deglare_install_title, R$string.picture3d_editor_text_deglare_update_desc, R$string.picture3d_editor_text_deglare_install_desc, R$string.picture3d_editor_text_deglare_toast_download_fail, R$string.picture3d_editor_text_deglare_toast_install_fail, R$string.picture3d_editor_text_deglare_updating, R$string.picture3d_editor_text_deglare_downloading, R$string.picture3d_editor_text_deglare_update_finish, R$string.picture3d_editor_text_deglare_download_finish), function12, null, null, 48)}), new b(function1), new c(function1));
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
