package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class za0 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f12901a;
    public zfi b;
    public final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: AihdSupportCheckStrategy.kt */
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

    /* compiled from: AihdSupportCheckStrategy.kt */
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

    /* compiled from: AihdSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_face_hd", false, 6));
        }
    }

    public za0(Size size) {
        this.f12901a = size;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        Bundle bundle = new Bundle();
        tp4[] tp4Arr = new tp4[7];
        Application application = (Application) context;
        tp4Arr[0] = new x90(application, function12);
        Lazy lazy = this.c;
        tp4Arr[1] = new fb0(application, function12, ((Boolean) lazy.getValue()).booleanValue());
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"});
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i = R$string.authorizing_agree_ai_face_hd_statement;
        } else {
            i = R$string.authorizing_agree_aihd_statement;
        }
        tp4Arr[2] = new exh(context, listOf, i, function12);
        tp4Arr[3] = new nid(function12);
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i2 = com.oplus.gallery.photoeditor.R$string.authorizing_request_network_ai_face_hd;
        } else {
            i2 = com.oplus.gallery.photoeditor.R$string.authorizing_request_network_aihd;
        }
        tp4Arr[4] = new lhd(Integer.valueOf(i2), function12, null, 4);
        tp4Arr[5] = new n1d(com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_aihd_dialog_mobile_network_title, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_mobile_network_continue, com.oplus.gallery.photoeditor.R$string.picture3d_photo_editor_repair_dialog_cancel, function12);
        tp4Arr[6] = new y90(this.f12901a, function12);
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) tp4Arr), new a(function1), new b(function1));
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
