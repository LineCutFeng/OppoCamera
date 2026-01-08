package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.filllight.client.CloudFillLightClient;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.detect.HasPersonState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiLightingSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nAiLightingSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiLightingSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ailighting/AiLightingSupportCheckStrategy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,211:1\n29#2:212\n81#3:213\n*S KotlinDebug\n*F\n+ 1 AiLightingSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ailighting/AiLightingSupportCheckStrategy\n*L\n117#1:212\n117#1:213\n*E\n"})
/* loaded from: classes10.dex */
public final class y70 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final ng5 f12436a;
    public final Size b;
    public final xpa c;
    public zfi d;
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AiLightingSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<bi> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            return new bi(AIUnitPlugin.AI_LIGHTING.getDownloadPlugin(), "ai_lighting_download_state", "update_ai_lighting_show_timestamp");
        }
    }

    /* compiled from: AiLightingSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ Function1<NotificationAction, Unit> $postNotificationAction;
        final /* synthetic */ y70 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.foundation.ui.notification.NotificationAction, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1, y70 y70, Function1<? super NotificationAction, Unit> function12) {
            super(1);
            this.$function = function1;
            this.this$0 = y70;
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
            if (bundle.getBoolean("model_download_success")) {
                this.$function.invoke(Boolean.FALSE);
                return;
            }
            ng5 ng5 = this.this$0.f12436a;
            ng5.b bVar = ng5 instanceof ng5.b ? (ng5.b) ng5 : null;
            if ((bVar != null ? bVar.f7587a : null) == HasPersonState.NO_PERSON) {
                this.$postNotificationAction.invoke(new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_text_ai_lighting_photo_not_person_try_again), null, null, 6));
                this.$function.invoke(Boolean.FALSE);
                return;
            }
            this.$function.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: AiLightingSupportCheckStrategy.kt */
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

    public y70(ng5 ng5, Size size, xpa xpa) {
        Intrinsics.checkNotNullParameter(ng5, "detectingResult");
        Intrinsics.checkNotNullParameter(size, "imageSize");
        this.f12436a = ng5;
        this.b = size;
        this.c = xpa;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = null;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            yla.U6(context, "ai_lighting_detect_state");
        }
        int i = R$string.picture3d_editor_text_ai_portrait_glow_offline_title;
        int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_portrait_glow_statement;
        Application application = (Application) context;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new nid(function12), new ah(context, function12), new yh("ai_lighting_detect_state", i, function12), new wb(context, "is_authorize_access_ai_lighting", i2, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), i2, function12), new lhd(Integer.valueOf(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_portrait_glow), function12, null, 4), new xmc(application, this.b, 512, Integer.MAX_VALUE, Integer.valueOf(R$string.picture3d_editor_text_ai_lighting_photo_is_not_supported_reason_too_small), function12), new nmc(application, this.b, 3, R$string.picture3d_editor_text_ai_lighting_photo_is_not_supported_reason_illegal_size, function12), new di(context, true), new ph(context, CloudFillLightClient.DETECTOR_NAME_KEY), new xg("ai_lighting_detect_state", i, function12), new uh(context, (bi) this.e.getValue(), new kh(R$string.picture3d_editor_text_ai_portrait_glow_install_title, R$string.picture3d_editor_text_ai_portrait_glow_update_desce, R$string.picture3d_editor_text_ai_portrait_glow_install_desce, R$string.picture3d_editor_text_ai_portrait_glow_download_fail, R$string.picture3d_editor_text_ai_portrait_glow_install_fail, R$string.picture3d_editor_text_ai_portrait_glow_updating, R$string.picture3d_editor_text_ai_portrait_glow_downloading, R$string.picture3d_editor_text_ai_portrait_glow_update_finish, R$string.picture3d_editor_text_ai_portrait_glow_download_finish), function12, null, null, 48)}), new b(function1, this, function12), new c(function1));
        this.d = zfi;
        ogc.a(zfi);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.d;
        if (zfi != null) {
            zfi.d();
        }
        this.d = null;
    }
}
