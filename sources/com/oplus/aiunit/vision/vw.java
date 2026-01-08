package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nAiCaptionPluginSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCaptionPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AiCaptionPluginSupportCheckStrategy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n29#2:173\n81#3:174\n1#4:175\n*S KotlinDebug\n*F\n+ 1 AiCaptionPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AiCaptionPluginSupportCheckStrategy\n*L\n152#1:173\n152#1:174\n*E\n"})
/* loaded from: classes9.dex */
public final class vw implements pna {

    /* renamed from: a  reason: collision with root package name */
    public zfi f11442a;
    public boolean b;
    public kh c;

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends tp4 {
        @Override // com.oplus.aiunit.vision.tp4
        public final boolean b(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "param");
            return bq4.d("feature_is_support_caption", false, false);
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ vw $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vw vwVar) {
            super(1);
            this.$this_runCatching = vwVar;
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
            this.$this_runCatching.getClass();
            vw.c(false);
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    @SourceDebugExtension({"SMAP\nAiCaptionPluginSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiCaptionPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AiCaptionPluginSupportCheckStrategy$checkSupportability$1$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,172:1\n29#2:173\n81#3:174\n*S KotlinDebug\n*F\n+ 1 AiCaptionPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AiCaptionPluginSupportCheckStrategy$checkSupportability$1$2\n*L\n83#1:173\n83#1:174\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ vw $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vw vwVar) {
            super(1);
            this.$this_runCatching = vwVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            boolean z = bundle.getBoolean("model_download_cancel", false);
            if (z) {
                kg8.c("CaptionTrackHelper", 3, new a53(true));
                ynm.c(kom.b, "2006027002", "2006027", null, false, new b53(true), 12);
            }
            int i = bundle.getInt("model_download_error_code", Integer.MIN_VALUE);
            if (i != Integer.MIN_VALUE) {
                String valueOf = String.valueOf(i);
                Intrinsics.checkNotNullParameter(valueOf, "errorCode");
                kg8.c("CaptionTrackHelper", 3, new c53(valueOf));
                ynm.c(kom.b, "2006027003", "2006027", null, false, new d53(valueOf), 12);
            }
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Context applicationContext = context.getApplicationContext();
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            m7a m7a = (m7a) (galleryApplication != null ? galleryApplication.a(m7a.class) : th);
            if (m7a != null) {
                try {
                    m7a.w2("caption_model_user_cancel_download", z);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(m7a, th);
                    }
                }
            }
            this.$this_runCatching.getClass();
            vw.c(false);
            zfi zfi = this.$this_runCatching.f11442a;
            if (zfi != null) {
                zfi.d();
            }
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function1<Bundle, Unit> {
        public static final d INSTANCE = new d();

        /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $modelDownloadStart;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$modelDownloadStart = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "modelDownloadStart, value: " + this.$modelDownloadStart;
            }
        }

        public d() {
            super(1);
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
            boolean z = bundle.getBoolean("model_download_start", false);
            kg8.c("AiCaptionPluginSupportCheckStrategy", 3, new a(z));
            if (z) {
                kg8.c("CaptionTrackHelper", 3, new a53(false));
                ynm.c(kom.b, "2006027002", "2006027", null, false, new b53(false), 12);
            }
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ vw this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vw vwVar) {
            super(0);
            this.this$0 = vwVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.b);
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ vw this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(vw vwVar) {
            super(0);
            this.this$0 = vwVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            vw.c(true);
            kg8.c("CaptionTrackHelper", 3, y43.INSTANCE);
            ynm.c(kom.b, "2006027001", "2006027", null, false, z43.INSTANCE, 12);
        }
    }

    /* compiled from: AiCaptionPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$value = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAiCaptionAbilityDownloading, value: " + this.$value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    public static void c(boolean z) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        kg8.c("AiCaptionPluginSupportCheckStrategy", 3, new g(z));
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(l5a.class);
        } else {
            autoCloseable = th;
        }
        l5a l5a = (l5a) autoCloseable;
        if (l5a != null) {
            try {
                l5a.g(z);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(l5a, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        try {
            Result.Companion companion = Result.Companion;
            Bundle bundle = new Bundle();
            zfi zfi = new zfi(b(context, function12), new b(this), new c(this), d.INSTANCE);
            this.f11442a = zfi;
            zfi.e(bundle);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            c(false);
        }
    }

    public final List<tp4> b(Context context, Function1<? super NotificationAction, Unit> function1) {
        return CollectionsKt.listOf((Object[]) new tp4[]{new a(), new ci(), new uh(context, new bi(AIUnitPlugin.AI_CAPTION.getDownloadPlugin(), "ai_caption_plugin_download_state", "update_ai_caption_plugin_show_timestamp"), this.c, function1, new e(this), new f(this))});
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.f11442a;
        if (zfi != null) {
            zfi.d();
        }
        this.f11442a = null;
    }
}
