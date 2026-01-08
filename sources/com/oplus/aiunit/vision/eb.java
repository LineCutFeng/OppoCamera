package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminatePluginState.kt */
@SourceDebugExtension({"SMAP\nAIEliminatePluginState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminatePluginState.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminatePluginState\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,116:1\n29#2:117\n81#3:118\n*S KotlinDebug\n*F\n+ 1 AIEliminatePluginState.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/ai/AIEliminatePluginState\n*L\n101#1:117\n101#1:118\n*E\n"})
/* loaded from: classes10.dex */
public final class eb implements x1a {

    /* renamed from: a  reason: collision with root package name */
    public final nfj f3608a;
    public final String b;
    public final String c;
    public final b d;

    /* compiled from: AIEliminatePluginState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        /* compiled from: AIEliminatePluginState.kt */
        /* renamed from: com.oplus.aiunit.vision.eb$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0163a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isNeedDownloadAiEliminate;
            final /* synthetic */ boolean $isNeedDownloadPassersEliminate;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0163a(boolean z, boolean z2) {
                super(0);
                this.$isNeedDownloadAiEliminate = z;
                this.$isNeedDownloadPassersEliminate = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[downloadable] isNeedDownloadAiEliminate:" + this.$isNeedDownloadAiEliminate + ", isNeedDownloadPassersEliminate:" + this.$isNeedDownloadPassersEliminate;
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean e = bq4.e("is_need_download_ai_eliminate", false, 6);
            boolean e2 = bq4.e("is_need_download_passerby_eliminate", false, 6);
            kg8.c("AIEliminatePluginState", 3, new C0163a(e, e2));
            if (e || e2) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AIEliminatePluginState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_aiunit_config_available", false, 6));
        }
    }

    /* compiled from: AIEliminatePluginState.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        /* compiled from: AIEliminatePluginState.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isNeedUpdateAiEliminate;
            final /* synthetic */ boolean $isNeedUpdatePassersEliminate;
            final /* synthetic */ boolean $isOverOneDay;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3) {
                super(0);
                this.$isNeedUpdateAiEliminate = z;
                this.$isNeedUpdatePassersEliminate = z2;
                this.$isOverOneDay = z3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updatable] isNeedUpdateAiEliminate:" + this.$isNeedUpdateAiEliminate + ", isNeedUpdatePassersEliminate:" + this.$isNeedUpdatePassersEliminate + ", isOverOneDay:" + this.$isOverOneDay;
            }
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            boolean e = bq4.e("is_need_update_ai_eliminate", false, 6);
            boolean e2 = bq4.e("is_need_update_passers_eliminate", false, 6);
            boolean z2 = System.currentTimeMillis() - bq4.g("update_passers_eliminate_show_timestamp", 0) > TextUtil.ONE_DAY;
            kg8.c("AIEliminatePluginState", 3, new a(e, e2, z2));
            if (e || (e2 && z2)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public eb() {
        String str;
        String str2;
        boolean e = bq4.e("is_support_passers_eliminate", false, 6);
        if (e) {
            str = SceneName.AI_INTERACT_SEGMENT;
        } else {
            str = SceneName.CLOUD_AI_REMOVE;
        }
        this.f3608a = new nfj(str);
        this.b = "update_passers_eliminate_show_timestamp";
        if (e) {
            str2 = "is_need_download_passerby_eliminate";
        } else {
            str2 = "is_need_download_ai_eliminate";
        }
        this.c = str2;
        this.d = b.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> c() {
        return c.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> d() {
        return a.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.x1a
    public final Function0<Boolean> e() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // com.oplus.aiunit.vision.x1a
    public final void f(Context context) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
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
                yla.U6(context, "is_need_update_ai_eliminate", "is_need_update_passers_eliminate", "is_need_download_ai_eliminate", "is_need_download_passerby_eliminate", "is_support_passers_eliminate");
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

    @Override // com.oplus.aiunit.vision.x1a
    public final ai g() {
        return this.f3608a;
    }
}
