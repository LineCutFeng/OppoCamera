package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoCorrectionSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nAutoCorrectionSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCorrectionSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/autocorrection/AutoCorrectionSupportCheckStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: classes10.dex */
public final class lf1 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f6737a;
    public zfi b;
    public final Size c;
    public final Lazy d;

    /* compiled from: AutoCorrectionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ lf1 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Boolean, Unit> function1, lf1 lf1) {
            super(1);
            this.$function = function1;
            this.this$0 = lf1;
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
            this.this$0.b();
        }
    }

    /* compiled from: AutoCorrectionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ lf1 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1, lf1 lf1) {
            super(1);
            this.$function = function1;
            this.this$0 = lf1;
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
            this.this$0.b();
        }
    }

    /* compiled from: AutoCorrectionSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<bi> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            return new bi(AIUnitPlugin.AUTO_CORRECTION.getDownloadPlugin(), "auto_correction_download_state", "update_auto_correction_show_timestamp");
        }
    }

    public lf1(qlc qlc) {
        Size size;
        qlc B;
        this.f6737a = qlc;
        if (qlc == null || (B = vlc.B(qlc)) == null) {
            size = new Size(0, 0);
        } else {
            size = new Size(B.R(), B.y());
        }
        this.c = size;
        this.d = LazyKt.lazy(c.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        int i = R$string.authorizing_calibrate_auto_statement;
        Application application = (Application) context;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new ah(context, function12), new yh("auto_correction_detect_state", com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_offline_title, new mf1(function12, this)), new wb(context, "is_authorize_access_auto_correction", i, function12), new exh(context, CollectionsKt.listOf("authorize_request_server_update_and_download"), i, function12), new nid(function12), new lhd(Integer.valueOf(R$string.authorizing_request_network_calibrate_auto), function12, null, 4), new xmc(application, this.c, 512, Integer.MAX_VALUE, Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_photo_too_small_is_not_supported), function12), new nmc(application, this.c, 10, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_photo_ratio_is_not_supported, function12), new di(context, true), new ph(context, DetectName.VISION_IMAGE_AUTO_CORRECTION), new uh(context, (bi) this.d.getValue(), new kh(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_install_title, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_update_desce, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_install_desce, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_toast_download_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_toast_install_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_updating, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_downloading, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_update_finish, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_calibrate_auto_download_finish), function12, null, null, 48), new yg(application, new nf1(function12, this))}), new a(function1, this), new b(function1, this));
        this.b = zfi;
        ogc.a(zfi);
    }

    public final void b() {
        zfi zfi = this.b;
        if (zfi != null) {
            zfi.d();
        }
        this.b = null;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        b();
    }
}
