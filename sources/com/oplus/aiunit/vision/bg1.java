package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.core.data.SceneName;
import com.oplus.aiunit.download.api.CustomTerms;
import com.oplus.aiunit.download.api.DownloadRequest;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.download.CancelStage;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AutoMosaicModelDownloadInterceptor.kt */
/* loaded from: classes10.dex */
public final class bg1 extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(b.INSTANCE);
    public final Lazy g = LazyKt.lazy(new a(this));

    /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0107a> {
        final /* synthetic */ bg1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bg1 bg1) {
            super(0);
            this.this$0 = bg1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0107a invoke() {
            return new C0107a(this.this$0);
        }

        /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAutoMosaicModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoMosaicModelDownloadInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/mosaic/interceptor/AutoMosaicModelDownloadInterceptor$alertDialog$2$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,99:1\n29#2:100\n81#3:101\n*S KotlinDebug\n*F\n+ 1 AutoMosaicModelDownloadInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/mosaic/interceptor/AutoMosaicModelDownloadInterceptor$alertDialog$2$1\n*L\n45#1:100\n45#1:101\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.bg1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0107a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ bg1 f2348a;

            /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.bg1$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0108a extends Lambda implements Function1<CancelStage, Unit> {
                final /* synthetic */ bg1 this$0;

                /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.bg1$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0109a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ bg1 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0109a(bg1 bg1) {
                        super(0);
                        this.this$0 = bg1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        bg1 bg1 = this.this$0;
                        z2a z2a = bg1.b;
                        if (z2a != null) {
                            y2a y2a = bg1.c;
                            z2a.a(y2a != null ? y2a.type() : -1);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0108a(bg1 bg1) {
                    super(1);
                    this.this$0 = bg1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CancelStage cancelStage) {
                    invoke(cancelStage);
                    return Unit.INSTANCE;
                }

                public final void invoke(CancelStage cancelStage) {
                    Intrinsics.checkNotNullParameter(cancelStage, "cancelStage");
                    if (cancelStage == CancelStage.UPDATING) {
                        fw4.b(y41.f12395a, new C0109a(this.this$0));
                    }
                }
            }

            /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.bg1$a$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ bg1 this$0;

                /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.bg1$a$a$b$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0110a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ bg1 this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0110a(bg1 bg1) {
                        super(0);
                        this.this$0 = bg1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        bg1 bg1 = this.this$0;
                        a3a.a<D> aVar = bg1.f10877a;
                        if (aVar != 0) {
                            aVar.a(bg1.b, bg1.d);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(bg1 bg1) {
                    super(1);
                    this.this$0 = bg1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    if (i == 1) {
                        fw4.b(y41.f12395a, new C0110a(this.this$0));
                    }
                }
            }

            public C0107a(bg1 bg1) {
                this.f2348a = bg1;
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                String str;
                String str2;
                String str3;
                GalleryApplication galleryApplication;
                AutoCloseable autoCloseable;
                bg1 bg1 = this.f2348a;
                boolean d = bg1.d();
                Context context = bg1.e;
                th = 0;
                if (d) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = th;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.c5(System.currentTimeMillis());
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                dg1 dg1 = dg1.g;
                boolean d2 = bg1.d();
                C0108a aVar = new C0108a(bg1);
                b bVar = new b(bg1);
                Intrinsics.checkNotNullParameter(context, "context");
                kg8.e("AutoMosaicModelUpdater", "[start] start download,isUpdate:" + d2, th);
                dg1.f3394a = context.getApplicationContext();
                dg1.b = d2;
                dg1.c = aVar;
                dg1.d = bVar;
                DownloadRequest downloadRequest = new DownloadRequest();
                downloadRequest.setSceneName(SceneName.AI_PRIVACY_MOSAIC);
                downloadRequest.setDetectName("");
                Intrinsics.checkNotNullParameter(context, "context");
                CustomTerms customTerms = new CustomTerms();
                String string = context.getString(R$string.picture3d_editor_text_auto_mosaic_install_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                customTerms.setTitle(string);
                if (d2) {
                    str = context.getString(R$string.picture3d_editor_text_auto_mosaic_update_desc);
                    Intrinsics.checkNotNull(str);
                } else {
                    str = context.getString(R$string.picture3d_editor_text_auto_mosaic_install_desc);
                    Intrinsics.checkNotNull(str);
                }
                customTerms.setDescription(str);
                String string2 = context.getString(R$string.picture3d_editor_text_auto_mosaic_toast_download_fail);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                customTerms.setDownloadRetry(string2);
                String string3 = context.getString(R$string.picture3d_editor_text_auto_mosaic_toast_install_fail);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                customTerms.setInstallRetry(string3);
                if (d2) {
                    str2 = context.getString(R$string.picture3d_editor_text_auto_mosaic_updating);
                    Intrinsics.checkNotNull(str2);
                } else {
                    str2 = context.getString(R$string.picture3d_editor_text_auto_mosaic_downloading);
                    Intrinsics.checkNotNull(str2);
                }
                customTerms.setDownloading(str2);
                if (d2) {
                    str3 = context.getString(R$string.picture3d_editor_text_auto_mosaic_update_finish);
                    Intrinsics.checkNotNull(str3);
                } else {
                    str3 = context.getString(R$string.picture3d_editor_text_auto_mosaic_download_finish);
                    Intrinsics.checkNotNull(str3);
                }
                customTerms.setComplete(str3);
                downloadRequest.setTerms(customTerms);
                downloadRequest.setEnableProgressUI(true);
                downloadRequest.setEnableProgressCallback(true);
                downloadRequest.setDownloadListener(dg1);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new bs1(context, downloadRequest, th), 3, null);
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return 110;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
            }
        }
    }

    /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_need_update_auto_mosaic_model", false, 6));
        }
    }

    /* compiled from: AutoMosaicModelDownloadInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isNeedDownloadAutoMosaicModel;
        final /* synthetic */ boolean $isOverOneDay;
        final /* synthetic */ bg1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, bg1 bg1, boolean z2) {
            super(0);
            this.$isNeedDownloadAutoMosaicModel = z;
            this.this$0 = bg1;
            this.$isOverOneDay = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldIntercept] isNeedDownloadAutoMosaicModel:" + this.$isNeedDownloadAutoMosaicModel + ", isNeedUpdateAutoMosaicModel:" + this.this$0.d() + ", show update dialog isOverOneDay:" + this.$isOverOneDay;
        }
    }

    public bg1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z;
        boolean e = bq4.e("is_need_download_auto_mosaic_model", false, 6);
        if (System.currentTimeMillis() - bq4.g("update_auto_mosaic_model_show_timestamp", 0) > TextUtil.ONE_DAY) {
            z = true;
        } else {
            z = false;
        }
        kg8.i("AutoMosaicModelDownloadInterceptor", new c(e, this, z), 2);
        if (e || (d() && z)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (a.C0107a) this.g.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }
}
