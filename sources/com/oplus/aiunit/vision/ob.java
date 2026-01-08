package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class ob implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f7964a;
    public final Function0<Unit> b;
    public zfi c;

    /* compiled from: AIEliminateSupportCheckStrategy.kt */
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

    /* compiled from: AIEliminateSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ Function1<Boolean, Unit> $function;
        final /* synthetic */ ob this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bundle bundle, ob obVar, Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$bundle = bundle;
            this.this$0 = obVar;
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
            if (this.$bundle.getBoolean("use_common_eliminate", false)) {
                this.this$0.b.invoke();
            } else {
                this.$function.invoke(Boolean.FALSE);
            }
        }
    }

    public ob(Size size, gpe gpe) {
        Intrinsics.checkNotNullParameter(size, "mediaSize");
        Intrinsics.checkNotNullParameter(gpe, "onNormalEliminateCheckSupportability");
        this.f7964a = size;
        this.b = gpe;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        Application application = (Application) context;
        List listOf = CollectionsKt.listOf((Object[]) new hca[]{new ah(context, function12), new db(application, function12), new qb(application, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), R$string.authorizing_eliminate_statement, function12), new xmc(application, this.f7964a, function12), new lhd(Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_no_network_tips_content), function12, null, 4), new hb(application, function12), new ra(application), new di(context, true), new pb(application, function12), new uh(context, new eb(), new kh(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_install_title, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_update_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_install_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_toast_download_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_toast_install_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_updating, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_downloading, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_update_finish, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_eliminate_download_finish), function12, null, null, 48)});
        Bundle bundle = new Bundle();
        zfi zfi = new zfi(listOf, new a(function1), new b(bundle, this, function1));
        this.c = zfi;
        zfi.e(bundle);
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
