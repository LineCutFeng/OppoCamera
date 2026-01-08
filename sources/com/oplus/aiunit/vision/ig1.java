package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.u8n;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoMosaicSupportCheckStrategy.kt */
/* loaded from: classes10.dex */
public final class ig1 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public zfi f5477a;

    /* compiled from: AutoMosaicSupportCheckStrategy.kt */
    @SourceDebugExtension({"SMAP\nAutoMosaicSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoMosaicSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/mosaic/AutoMosaicSupportCheckStrategy$AutoMosaicUserAgreementInterceptor\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,139:1\n29#2:140\n81#3:141\n*S KotlinDebug\n*F\n+ 1 AutoMosaicSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/mosaic/AutoMosaicSupportCheckStrategy$AutoMosaicUserAgreementInterceptor\n*L\n134#1:140\n134#1:141\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends u8n {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, Function1<? super NotificationAction, Unit> function1) {
            super(context, new u8n.a.C0478a(R$string.authorizing_auto_mosaic_statement, R$string.authorizing_check_details_msg_1, R$string.authorizing_check_details_msg_2), function1);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(function1, "updateUI");
        }

        @Override // com.oplus.aiunit.vision.tp4
        public final boolean b(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "param");
            if (bq4.e("is_region_cn", false, 6) || bq4.e("is_authorize_access_auto_mosaic", false, 4)) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // com.oplus.aiunit.vision.fr4
        public final void f(Activity activity) {
            GalleryApplication galleryApplication;
            Object obj;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Context applicationContext = this.b.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(yla.class);
            } else {
                obj = th;
            }
            yla yla = (yla) obj;
            if (yla != null) {
                try {
                    yla.J2();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
    }

    /* compiled from: AutoMosaicSupportCheckStrategy.kt */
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
            this.$function.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: AutoMosaicSupportCheckStrategy.kt */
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

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        List listOf = CollectionsKt.listOf((Object[]) new tp4[]{new a(context, function12), new exh(context, CollectionsKt.listOf((Object[]) new String[]{"authorize_cloud_editor", "authorize_request_server_update_and_download"}), R$string.authorizing_auto_mosaic_statement, function12), new lhd(Integer.valueOf(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_no_network_tips_content), function12, null, 4), new di(context, true), new uh(context, new ofj(AIUnitPlugin.AUTO_MOSAIC.getDownloadPlugin(), "is_need_download_auto_mosaic_model", "is_need_update_auto_mosaic_model", "update_auto_mosaic_model_show_timestamp"), new kh(com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_install_title, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_update_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_install_desc, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_toast_download_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_toast_install_fail, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_updating, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_downloading, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_update_finish, com.oplus.gallery.photoeditor.R$string.picture3d_editor_text_auto_mosaic_download_finish), function12, null, null, 48)});
        Bundle bundle = new Bundle();
        zfi zfi = new zfi(listOf, new b(function1), new c(function1));
        this.f5477a = zfi;
        zfi.e(bundle);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.f5477a;
        if (zfi != null) {
            zfi.d();
        }
        this.f5477a = null;
    }
}
