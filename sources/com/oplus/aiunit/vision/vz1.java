package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.format.DateUtils;
import com.oplus.aiunit.vision.tpi;
import com.oplus.aiunit.vision.uam;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BeautyModelLoader.kt */
@SourceDebugExtension({"SMAP\nBeautyModelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeautyModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautyModelLoader\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,105:1\n13309#2,2:106\n29#3:108\n81#4:109\n*S KotlinDebug\n*F\n+ 1 BeautyModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/beauty/BeautyModelLoader\n*L\n55#1:106,2\n84#1:108\n84#1:109\n*E\n"})
/* loaded from: classes10.dex */
public final class vz1 extends qu1 {
    public final int d = R$string.base_plugin_request_network;
    public final int e = -1;
    public final uz1 f;
    public final wz1 g;

    /* compiled from: BeautyModelLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a implements tpi.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vz1 f11488a;

        /* compiled from: BeautyModelLoader.kt */
        /* renamed from: com.oplus.aiunit.vision.vz1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0524a extends Lambda implements Function0<String> {
            final /* synthetic */ int $code;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0524a(int i) {
                super(0);
                this.$code = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "init, fetch remote model failed, error code = " + this.$code;
            }
        }

        public a(vz1 vz1) {
            this.f11488a = vz1;
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void a(HashMap<String, qpi> hashMap) {
            Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
            vz1 vz1 = this.f11488a;
            uz1 uz1 = vz1.f;
            uz1.e = hashMap.get(uz1.f12360a);
            kg8.G(3, "BeautyModelLoader", "RemoteModelInfoManager.fetch onSuccess. " + vz1.f.e);
        }

        @Override // com.oplus.aiunit.vision.tpi.b
        public final void onFailure(int i) {
            kg8.H("BeautyModelLoader", 3, new C0524a(i));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vz1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        uz1 uz1 = new uz1();
        this.f = uz1;
        this.g = new wz1(context, uz1);
        tpi.b(context, new a(this), true, "BeautyModelLoader");
    }

    @Override // com.oplus.aiunit.vision.sja
    public final Pair<Boolean, Boolean> a(boolean z) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            String l = l();
            String[] strArr = uz1.k;
            for (int i = 0; i < 2; i++) {
                String str = strArr[i];
                System.load(l + tt7.c + str);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
        kg8.l("BeautyModelLoader", 3, "loadDynamically: error = " + r4.getMessage(), null);
        Boolean bool = Boolean.FALSE;
        return new Pair<>(bool, bool);
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int d() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.qu1, com.oplus.aiunit.vision.sja
    public final void f() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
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
            autoCloseable = galleryApplication.a(yla.class);
        } else {
            autoCloseable = th;
        }
        yla yla = (yla) autoCloseable;
        if (yla != null) {
            try {
                yla.t5(System.currentTimeMillis());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(yla, th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int i() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.qu1, com.oplus.aiunit.vision.sja
    public final boolean j() {
        long g = bq4.g("beauty_upgrade_dialog_show_time", 0);
        uam.k kVar = uam.f10726a;
        return DateUtils.isToday(g);
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final String l() {
        String f = this.f.f().f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        return f;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final y1d m() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final hm4 n() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final String o() {
        return "";
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final boolean q(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        String[] strArr = uz1.k;
        for (int i = 0; i < 2; i++) {
            if (!new tt7(vdo.a(wdo.a(str), tt7.c, strArr[i])).e()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final void r(String str) {
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.COLUMN_COUNT);
    }
}
