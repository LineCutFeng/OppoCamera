package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EliminatePenModelLoader.kt */
@SourceDebugExtension({"SMAP\nEliminatePenModelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminatePenModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/normal/EliminatePenModelLoader\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,129:1\n29#2:130\n29#2:132\n81#3:131\n81#3:133\n*S KotlinDebug\n*F\n+ 1 EliminatePenModelLoader.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/eliminate/normal/EliminatePenModelLoader\n*L\n49#1:130\n78#1:132\n49#1:131\n78#1:133\n*E\n"})
/* loaded from: classes10.dex */
public final class x17 extends qu1 {
    public final w17 f;
    public final y17 g;
    public final int d = R$string.picture3d_authorizing_request_network_eliminate_pen;
    public final int e = R$string.picture3d_eliminate_pen_mobile_dialog_title;
    public final int h = 2;

    /* compiled from: EliminatePenModelLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.eliminate.normal.EliminatePenModelLoader$clearOldVersion$1", f = "EliminatePenModelLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $currentPath;
        int label;
        final /* synthetic */ x17 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(x17 x17, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = x17;
            this.$currentPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$currentPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String f = this.this$0.f.f().f();
                String f2 = this.this$0.f.j().f();
                if (Intrinsics.areEqual(this.$currentPath, f)) {
                    pv7.p(f2);
                } else {
                    pv7.p(f);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x17(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "context");
        w17 w17 = new w17();
        this.f = w17;
        this.g = new y17(application, w17);
    }

    @Override // com.oplus.aiunit.vision.sja
    public final Pair<Boolean, Boolean> a(boolean z) {
        Object obj;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        try {
            Result.Companion companion = Result.Companion;
            kg8.e("EliminatePenModelLoader", "loadDynamically: getModelVersion success return", null);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.K("EliminatePenModelLoader", "loadDynamically: has not loaded yet. error= " + c.getMessage(), null);
            }
            String l = l();
            boolean q = q(l);
            nl.f("loadDynamically: isSourceExist = ", q, "EliminatePenModelLoader", null);
            if (!q) {
                Boolean bool = Boolean.FALSE;
                return new Pair<>(bool, bool);
            }
            try {
                String str = l + tt7.c + "libcv_inpainting.so";
                kg8.e("EliminatePenModelLoader", "loadDynamically:soFileWithAbsPath= " + str + ", isSoFileSrcExist=" + new tt7(str).e(), null);
                System.load(str);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.K("EliminatePenModelLoader", "loadDynamically: error=" + r1.getMessage() + "  isPreviousDownloaded = " + z, null);
                if (z) {
                    s(l);
                    s(this.f.i().f());
                    Context applicationContext = this.f9166a.getApplicationContext();
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = null;
                    }
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(yla.class);
                    } else {
                        autoCloseable = null;
                    }
                    yla yla = (yla) autoCloseable;
                    if (yla != null) {
                        try {
                            yla.D7(0);
                            Unit unit = Unit.INSTANCE;
                            AutoCloseableKt.closeFinally(yla, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AutoCloseableKt.closeFinally(yla, th3);
                                throw th4;
                            }
                        }
                    }
                    this.b = false;
                    kg8.K("EliminatePenModelLoader", "loadDynamically: need retry load so", null);
                    return new Pair<>(Boolean.FALSE, Boolean.TRUE);
                }
                Boolean bool2 = Boolean.FALSE;
                return new Pair<>(bool2, bool2);
            }
            s(l);
            kg8.e("EliminatePenModelLoader", "loadDynamically: success", null);
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int d() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.sja
    public final int i() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.qu1
    public final String l() {
        String f = this.f.f().f();
        String i = bq4.i("eliminate_pen_component_current_component_dir_v2", null);
        if (i != null) {
            return i;
        }
        Intrinsics.checkNotNull(f);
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
        String i = bq4.i("eliminate_pen_component_refuse_count_v2", null);
        if (i == null) {
            return "";
        }
        return i;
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
        if (new tt7(vdo.a(wdo.a(str), tt7.c, "libcv_inpainting.so")).e()) {
            return true;
        }
        kg8.K("EliminatePenModelLoader", "isSourceExist: file is not exists", null);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.oplus.aiunit.vision.qu1
    public final void r(String str) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(str, GalleryOpenProvider.COLUMN_COUNT);
        Context applicationContext = this.f9166a.getApplicationContext();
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
                yla.f4(str);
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

    public final void s(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("EliminatePenModelLoader", "clearOldVersion: currentPath is null or empty, return", null);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(this, str, null), 2, null);
        }
    }
}
