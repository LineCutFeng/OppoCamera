package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class m22 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final Size f7016a;
    public final ng5 b;
    public zfi c;

    /* compiled from: BestTakeSupportCheckStrategy.kt */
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

    /* compiled from: BestTakeSupportCheckStrategy.kt */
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

    public m22(Size size, ng5 ng5) {
        Intrinsics.checkNotNullParameter(size, "imageSize");
        Intrinsics.checkNotNullParameter(ng5, "detectingResult");
        this.f7016a = size;
        this.b = ng5;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        o22 o22 = new o22(function12, this);
        p22 p22 = new p22(function12, this);
        n22 n22 = new n22(function12);
        int i = R$string.authorizing_ai_group_photo_statement;
        Application application = (Application) context;
        zfi zfi = new zfi(CollectionsKt.listOf((Object[]) new tp4[]{new ah(context, function12), new yh("ai_best_take_detect_state", com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_offline_title, function12), new wb(context, "is_authorize_access_ai_best_take", i, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), i, function12), new ro7(application, function12), new nid(function12), new lhd(Integer.valueOf(com.oplus.gallery.photoeditor.R$string.photoeditorpage_best_take_need_connect_network), function12, null, 4), o22, p22, n22, new xmc(application, this.f7016a, function12)}), new a(function1), new b(function1));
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
