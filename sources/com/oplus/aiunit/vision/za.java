package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIEliminateModelDownloadInterceptor.kt */
/* loaded from: classes10.dex */
public final class za extends um1<Bundle> {
    public final Context e;
    public final Lazy f = LazyKt.lazy(b.INSTANCE);
    public final Lazy g = LazyKt.lazy(new a(this));

    /* compiled from: AIEliminateModelDownloadInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0597a> {
        final /* synthetic */ za this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(za zaVar) {
            super(0);
            this.this$0 = zaVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0597a invoke() {
            return new C0597a(this.this$0);
        }

        /* compiled from: AIEliminateModelDownloadInterceptor.kt */
        @SourceDebugExtension({"SMAP\nAIEliminateModelDownloadInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIEliminateModelDownloadInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/interceptor/AIEliminateModelDownloadInterceptor$alertDialog$2$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,99:1\n29#2:100\n81#3:101\n*S KotlinDebug\n*F\n+ 1 AIEliminateModelDownloadInterceptor.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/interceptor/AIEliminateModelDownloadInterceptor$alertDialog$2$1\n*L\n46#1:100\n46#1:101\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.za$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0597a implements y2a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ za f12900a;

            /* compiled from: AIEliminateModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.za$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0598a extends Lambda implements Function0<Unit> {
                final /* synthetic */ za this$0;

                /* compiled from: AIEliminateModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.za$a$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0599a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ za this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0599a(za zaVar) {
                        super(0);
                        this.this$0 = zaVar;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        za zaVar = this.this$0;
                        z2a z2a = zaVar.b;
                        if (z2a != null) {
                            y2a y2a = zaVar.c;
                            z2a.a(y2a != null ? y2a.type() : -1);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0598a(za zaVar) {
                    super(0);
                    this.this$0 = zaVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    fw4.b(y41.f12395a, new C0599a(this.this$0));
                }
            }

            /* compiled from: AIEliminateModelDownloadInterceptor.kt */
            /* renamed from: com.oplus.aiunit.vision.za$a$a$b */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ za this$0;

                /* compiled from: AIEliminateModelDownloadInterceptor.kt */
                /* renamed from: com.oplus.aiunit.vision.za$a$a$b$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0600a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ za this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0600a(za zaVar) {
                        super(0);
                        this.this$0 = zaVar;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        za zaVar = this.this$0;
                        a3a.a<D> aVar = zaVar.f10877a;
                        if (aVar != 0) {
                            aVar.a(zaVar.b, zaVar.d);
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(za zaVar) {
                    super(1);
                    this.this$0 = zaVar;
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
                        fw4.b(y41.f12395a, new C0600a(this.this$0));
                    }
                }
            }

            public C0597a(za zaVar) {
                this.f12900a = zaVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r0v9 */
            @Override // com.oplus.aiunit.vision.y2a
            public final void show() {
                GalleryApplication galleryApplication;
                Object obj;
                za zaVar = this.f12900a;
                if (zaVar.d()) {
                    Context applicationContext = zaVar.e.getApplicationContext();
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
                            yla.k7(System.currentTimeMillis());
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                ab.g.e(zaVar.e, zaVar.d(), new C0598a(zaVar), new b(zaVar));
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final int type() {
                return 12;
            }

            @Override // com.oplus.aiunit.vision.y2a
            public final void dismiss() {
            }
        }
    }

    /* compiled from: AIEliminateModelDownloadInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_need_update_passers_eliminate", false, 6));
        }
    }

    public za(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = context;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        boolean z;
        boolean e = bq4.e("is_support_passers_eliminate", false, 6);
        boolean e2 = bq4.e("is_need_download_ai_eliminate", false, 6);
        if (System.currentTimeMillis() - bq4.g("update_passers_eliminate_show_timestamp", 0) > TextUtil.ONE_DAY) {
            z = true;
        } else {
            z = false;
        }
        k3c.a(nx9.b("[shouldIntercept] isSupportPassersEliminate:", e, ", isNeedDownloadPassersEliminate:", e2, ", show update dialog isOverOneDay:"), z, "AIEliminateModelDownloadInterceptor", null);
        if (e2 || (d() && z)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        return (a.C0597a) this.g.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }
}
