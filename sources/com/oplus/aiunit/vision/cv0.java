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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nAndesSearchPluginSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesSearchPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AndesSearchPluginSupportCheckStrategy\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n29#2:121\n29#2:124\n81#3:122\n81#3:125\n1#4:123\n*S KotlinDebug\n*F\n+ 1 AndesSearchPluginSupportCheckStrategy.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/AndesSearchPluginSupportCheckStrategy\n*L\n95#1:121\n96#1:124\n95#1:122\n96#1:125\n*E\n"})
/* loaded from: classes9.dex */
public final class cv0 implements pna {

    /* renamed from: a  reason: collision with root package name */
    public zfi f3002a;

    /* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ cv0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cv0 cv0) {
            super(1);
            this.this$0 = cv0;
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
            this.this$0.getClass();
            cv0.c(false);
        }
    }

    /* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ cv0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cv0 cv0) {
            super(1);
            this.this$0 = cv0;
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
            this.this$0.getClass();
            cv0.c(false);
        }
    }

    /* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ cv0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cv0 cv0) {
            super(0);
            this.this$0 = cv0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            cv0.c(true);
        }
    }

    /* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$value = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setAISearchAbilityDownloading, value: " + this.$value;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    public static void c(boolean z) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        GalleryApplication galleryApplication2;
        AutoCloseable autoCloseable2;
        kg8.c("AndesSearchPluginSupportCheckStrategy", 3, new e(z));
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
            autoCloseable = galleryApplication.a(uda.class);
        } else {
            autoCloseable = th;
        }
        zfa zfa = (uda) autoCloseable;
        if (zfa != null) {
            try {
                zfa.g(z);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = th;
        }
        Context applicationContext2 = context2.getApplicationContext();
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication2 = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication2 = th;
        }
        if (galleryApplication2 != null) {
            autoCloseable2 = galleryApplication2.a(zfa.class);
        } else {
            autoCloseable2 = th;
        }
        zfa = (zfa) autoCloseable2;
        if (zfa != null) {
            try {
                zfa.g(z);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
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
            zfi zfi = new zfi(b(context, function12), new a(this), new b(this));
            this.f3002a = zfi;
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
        return CollectionsKt.listOf((Object[]) new tp4[]{new bv0(), new ci(), new uh(context, new bi(AIUnitPlugin.ANDES_SEARCH.getDownloadPlugin(), "clip_and_text_embedding_plugin_search_download_state", "update_clip_and_text_embedding_plugin_show_timestamp"), null, function1, c.INSTANCE, new d(this))});
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.f3002a;
        if (zfi != null) {
            zfi.d();
        }
        this.f3002a = null;
    }
}
