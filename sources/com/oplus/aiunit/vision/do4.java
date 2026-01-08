package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.hm4;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ComponentVM.kt */
@SourceDebugExtension({"SMAP\nComponentVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ComponentVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,382:1\n29#2:383\n29#2:385\n81#3:384\n81#3:386\n215#4,2:387\n*S KotlinDebug\n*F\n+ 1 ComponentVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/ComponentVM\n*L\n244#1:383\n272#1:385\n244#1:384\n272#1:386\n313#1:387,2\n*E\n"})
/* loaded from: classes10.dex */
public final class do4 extends s96 {
    public final b f;
    public final d g;
    public final k8i<List<q2d>> k;
    public w1a m;
    public final c h = new c(this);
    public final Lazy i = LazyKt.lazy(a.INSTANCE);
    public final Lazy j = LazyKt.lazy(new f(this));
    public final LinkedHashMap l = new LinkedHashMap();

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<bi> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final bi invoke() {
            if (bq4.e("feature_is_support_rm_ai_deblur", false, 6)) {
                return new bi(AIUnitPlugin.RM_AI_DEBLUR_LOCAL.getDownloadPlugin(), "rm_ai_de_blur_download_state", "update_rm_ai_deblur_show_timestamp");
            }
            return new bi(AIUnitPlugin.AI_DEBLUR.getDownloadPlugin(), "ai_de_blur_download_state", "update_ai_deblur_show_timestamp");
        }
    }

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<un4, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ do4 f3359a;

        public b(do4 do4) {
            this.f3359a = do4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(un4 un4) {
            pna pna;
            hm4.a aVar;
            un4 un42 = un4;
            Intrinsics.checkNotNullParameter(un42, BusinessConstants.PARAM_ARG);
            do4 do4 = this.f3359a;
            do4.getClass();
            int i = R$id.strategy_ai_filter;
            Application application = do4.d;
            int i2 = un42.f10893a;
            if (i2 == i) {
                pna = new mm4(new v30(application));
            } else if (i2 == R$id.strategy_eliminate_pen) {
                pna = new mm4(new x17(application));
            } else if (i2 == R$id.strategy_ai_best_take) {
                pna = new k22();
            } else if (i2 != R$id.strategy_beauty || bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                pna = null;
            } else {
                vz1 vz1 = new vz1(application);
                xpa xpa = do4.c;
                if (xpa != null) {
                    aVar = (hm4.a) han.b(xpa, "MenuVM/MenuListDownloadListener");
                } else {
                    aVar = null;
                }
                pna = new yz1(vz1, aVar, null, new eo4(do4));
            }
            Function1<Boolean, Unit> function1 = un42.b;
            if (pna != null) {
                LinkedHashMap linkedHashMap = do4.l;
                pna pna2 = (pna) linkedHashMap.remove(Integer.valueOf(i2));
                if (pna2 != null) {
                    pna2.destroy();
                }
                linkedHashMap.put(Integer.valueOf(i2), pna);
                pna.a(application, function1, new fo4(do4));
            } else {
                function1.invoke(Boolean.TRUE);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ do4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(do4 do4) {
            super(1);
            this.this$0 = do4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                do4.o(this.this$0);
            } else {
                kg8.o("ComponentVM", "[downloadStateListener] all download state is invalid", null);
            }
        }
    }

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<String, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ do4 f3360a;

        public d(do4 do4) {
            this.f3360a = do4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(String str) {
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, BusinessConstants.PARAM_ARG);
            tpi.b(this.f3360a.f9810a.getApplication(), null, false, str2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ComponentVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.component.ComponentVM$onResume$1", f = "ComponentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ do4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(do4 do4, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = do4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                do4.o(this.this$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<List<? extends q2d>> {
        final /* synthetic */ do4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(do4 do4) {
            super(0);
            this.this$0 = do4;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.q2d>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends q2d> invoke() {
            return CollectionsKt.listOf((Object[]) new q2d[]{new q2d(R$id.strategy_ai_eliminate, new eb()), new q2d(R$id.strategy_ai_deblur, (bi) this.this$0.i.getValue()), new q2d(R$id.strategy_ai_dereflection, new bi(AIUnitPlugin.AI_DEREFLECTION.getDownloadPlugin(), "ai_dereflection_download_state", "update_ai_dereflection_show_timestamp")), new q2d(R$id.strategy_image_quality_enhance, new ofj(AIUnitPlugin.IMAGE_QUALITY_ENHANCE.getDownloadPlugin(), "is_need_download_image_quality_enhance", "is_need_update_image_quality_enhance", "update_image_quality_enhance_show_timestamp")), new q2d(R$id.strategy_ai_graffiti, new bi(AIUnitPlugin.AI_GRAFFITI.getDownloadPlugin(), "ai_graffiti_download_state", "update_ai_graffiti_show_timestamp")), new q2d(R$id.strategy_ai_composition, new bi(AIUnitPlugin.AI_COMPOSITION.getDownloadPlugin(), "ai_composition_download_state", "update_ai_composition_show_timestamp")), new q2d(R$id.strategy_ai_best_take, new bi(AIUnitPlugin.AI_BEST_TAKE.getDownloadPlugin(), "ai_best_take_download_state", "update_ai_best_take_model_show_timestamp")), new q2d(R$id.strategy_ai_lighting, new bi(AIUnitPlugin.AI_LIGHTING.getDownloadPlugin(), "ai_lighting_download_state", "update_ai_lighting_show_timestamp")), new q2d(R$id.strategy_ai_deglare, new bi(AIUnitPlugin.AI_DEGLARE.getDownloadPlugin(), "ai_deglare_download_state", "update_ai_deglare_show_timestamp")), new q2d(R$id.strategy_auto_correction, new bi(AIUnitPlugin.AUTO_CORRECTION.getDownloadPlugin(), "auto_correction_download_state", "update_auto_correction_show_timestamp"))});
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public do4(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        b bVar = new b(this);
        this.f = bVar;
        d dVar = new d(this);
        this.g = dVar;
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("ComponentVM/CheckSupportability", bVar);
            xpa.o("ComponentVM/FetchRemoteModelInfo", dVar);
            this.k = xpa.j(null, "ComponentVM/progressItem");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void o(do4 do4) {
        GalleryApplication galleryApplication;
        Object obj;
        do4.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Application application = do4.d;
        Context applicationContext = application.getApplicationContext();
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
                yla.U6(application, "is_need_download_ai_eliminate", "is_need_download_passerby_eliminate", "ai_repair_de_blur_detect_state", "ai_repair_de_reflection_detect_state", "is_need_download_image_quality_enhance", "is_need_download_auto_mosaic_model", "is_need_update_passers_eliminate", "is_need_update_ai_eliminate", "is_need_update_auto_mosaic_model", "is_agree_ai_unit_privacy", "ai_dereflection_download_state", "ai_graffiti_download_state", "ai_de_blur_download_state", "rm_ai_de_blur_download_state", "ai_composition_detect_state", "ai_composition_download_state", "auto_correction_detect_state", "auto_correction_download_state", "ai_best_take_detect_state", "ai_best_take_download_state", "ai_lighting_detect_state", "ai_lighting_download_state", "slow_motion_detect_state", "slow_motion_download_state", "ai_deglare_download_state");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        StringBuilder sb = new StringBuilder("[writeAIUnitConfig] cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" ms");
        kg8.b("ComponentVM", 5, sb.toString());
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        GalleryApplication galleryApplication;
        super.onCreate();
        k8i<List<q2d>> k8i = this.k;
        if (k8i != null) {
            k8i.a((List) this.j.getValue());
        }
        Application application = this.d;
        Context applicationContext = application.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(w1a.class);
        }
        w1a w1a = (w1a) autoCloseable;
        this.m = w1a;
        if (w1a != null) {
            w1a.O1(application, this.h);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("ComponentVM/CheckSupportability", this.f);
            xpa.b("ComponentVM/FetchRemoteModelInfo", this.g);
            han.p(xpa, "ComponentVM/progressItem", this.k);
        }
        for (Map.Entry entry : this.l.entrySet()) {
            ((pna) entry.getValue()).destroy();
        }
        w1a w1a = this.m;
        if (w1a != null) {
            w1a.j7(this.h);
        }
        w1a w1a2 = this.m;
        if (w1a2 != null) {
            w1a2.close();
        }
        this.m = null;
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        if (bq4.e("is_aiunit_config_available", false, 6)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new e(this, null), 2, null);
        } else {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new go4(this, null), 2, null);
        }
        w1a w1a = this.m;
        if (w1a != null) {
            w1a.B7(this.d);
        }
    }
}
