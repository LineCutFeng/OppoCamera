package com.oplus.gallery.photoeditor.editingvvm.ailogo;

import android.content.Context;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cf;
import com.oplus.aiunit.vision.df;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.irk;
import com.oplus.aiunit.vision.jsn;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ps;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qs;
import com.oplus.aiunit.vision.s96;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.v90;
import com.oplus.aiunit.vision.we;
import com.oplus.aiunit.vision.xpa;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.ze;
import com.oplus.aiunit.vision.zfi;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.framework.abilities.editing.asset.MetadataType;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.a;
import com.oplus.gallery.photoeditor.editingvvm.operating.CompareTarget;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AILogoVM.kt */
@SourceDebugExtension({"SMAP\nAILogoVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AILogoVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoVM\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,485:1\n29#2:486\n81#3:487\n1#4:488\n1747#5,3:489\n*S KotlinDebug\n*F\n+ 1 AILogoVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/ailogo/AILogoVM\n*L\n240#1:486\n240#1:487\n311#1:489,3\n*E\n"})
/* loaded from: classes10.dex */
public final class c extends s96 {
    public static final List<Integer> r;
    public static final List<Integer> s;
    public final Lazy g;
    public we o;
    public CompletableDeferred<Unit> p;
    public k8i<ze> q;
    public final Lazy f = LazyKt.lazy(e.INSTANCE);
    public final d h = new d(this);
    public final g i = new g(this);
    public final a j = new a(this);
    public final b k = new b(this);
    public final h l = new h(this);
    public final f m = new f(this);
    public final C0918c n = new C0918c(this);

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends irk<we, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14758a;

        public a(c cVar) {
            this.f14758a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(we weVar) {
            we weVar2 = weVar;
            Intrinsics.checkNotNullParameter(weVar2, BusinessConstants.PARAM_ARG);
            this.f14758a.o = weVar2;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends irk<a, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14759a;

        public b(c cVar) {
            this.f14759a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(a aVar) {
            a aVar2 = aVar;
            Intrinsics.checkNotNullParameter(aVar2, BusinessConstants.PARAM_ARG);
            c cVar = this.f14759a;
            cVar.getClass();
            if (Intrinsics.areEqual(aVar2, a.C0917a.f14754a)) {
                cVar.t(false);
                if (cVar.q()) {
                    cVar.r(cf.INSTANCE);
                }
                CompletableDeferred<Unit> completableDeferred = cVar.p;
                if (completableDeferred != null) {
                    completableDeferred.complete(Unit.INSTANCE);
                }
                cVar.p = null;
            } else if (Intrinsics.areEqual(aVar2, a.c.f14756a)) {
                cVar.t(true);
                if (cVar.q()) {
                    cVar.r(df.INSTANCE);
                }
                CompletableDeferred<Unit> completableDeferred2 = cVar.p;
                if (completableDeferred2 != null) {
                    completableDeferred2.complete(Unit.INSTANCE);
                }
                cVar.p = null;
            } else if (Intrinsics.areEqual(aVar2, a.b.f14755a)) {
                cVar.u();
                CompletableDeferred<Unit> completableDeferred3 = cVar.p;
                if (completableDeferred3 != null) {
                    completableDeferred3.complete(Unit.INSTANCE);
                }
                cVar.p = null;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AILogoVM.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.ailogo.c$c  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0918c extends Lambda implements Function1<CompareTarget, Unit> {
        final /* synthetic */ c this$0;

        /* compiled from: AILogoVM.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.ailogo.c$c$a */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<ze, ze> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            public final ze invoke(ze zeVar) {
                Intrinsics.checkNotNullParameter(zeVar, "$this$publishLogoState");
                return ze.a(zeVar, false, false, 14);
            }
        }

        /* compiled from: AILogoVM.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.ailogo.c$c$b */
        /* loaded from: classes10.dex */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14760a;

            static {
                int[] iArr = new int[CompareTarget.values().length];
                try {
                    iArr[CompareTarget.PreEffect.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CompareTarget.RecoverEffect.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14760a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0918c(c cVar) {
            super(1);
            this.this$0 = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CompareTarget compareTarget) {
            invoke(compareTarget);
            return Unit.INSTANCE;
        }

        public final void invoke(CompareTarget compareTarget) {
            Intrinsics.checkNotNullParameter(compareTarget, "it");
            int i = b.f14760a[compareTarget.ordinal()];
            if (i == 1) {
                c cVar = this.this$0;
                a aVar = a.INSTANCE;
                List<Integer> list = c.r;
                cVar.r(aVar);
            } else if (i == 2) {
                c cVar2 = this.this$0;
                List<Integer> list2 = c.r;
                cVar2.u();
            }
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_show_ai_logo", false, 4));
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(c cVar) {
            super(1);
            this.this$0 = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            c cVar = this.this$0;
            List<Integer> list = c.r;
            cVar.u();
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(c cVar) {
            super(1);
            this.this$0 = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            c cVar = this.this$0;
            List<Integer> list = c.r;
            cVar.u();
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ EditingVM $editingVM;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(EditingVM editingVM) {
            super(0);
            this.$editingVM = editingVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Object t = this.$editingVM.b.t(MetadataType.EXIF, ExifInterface.TAG_USER_COMMENT);
            if (t instanceof String) {
                return (String) t;
            }
            return null;
        }
    }

    static {
        int i2 = R$id.strategy_ai_assistant;
        r = CollectionsKt.listOf(Integer.valueOf(i2));
        s = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i2), Integer.valueOf(R$id.strategy_specific_ai_eliminate), Integer.valueOf(R$id.strategy_specific_ai_best_take), Integer.valueOf(R$id.strategy_specific_ai_lighting), Integer.valueOf(R$id.strategy_specific_ai_deblur), Integer.valueOf(R$id.strategy_specific_ai_dereflection), Integer.valueOf(R$id.strategy_specific_image_quality_enhance), Integer.valueOf(R$id.strategy_specific_passerby_eliminate), Integer.valueOf(R$id.strategy_rm_specific_image_quality_enhance)});
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.g = LazyKt.lazy(new i(editingVM));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (r0.f12961a == true) goto L_0x004a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o(com.oplus.gallery.photoeditor.editingvvm.ailogo.c r9, com.oplus.aiunit.vision.hca.a r10) {
        /*
            r9.getClass()
            java.util.List<java.lang.Integer> r0 = com.oplus.gallery.photoeditor.editingvvm.ailogo.c.s
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = 0
            com.oplus.aiunit.vision.xpa r2 = r9.c
            if (r2 == 0) goto L_0x0015
            java.lang.String r3 = "PageManagementVM/StrategyID"
            java.lang.Object r2 = com.oplus.aiunit.vision.han.b(r2, r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            goto L_0x0016
        L_0x0015:
            r2 = r1
        L_0x0016:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            r2 = 3
            java.lang.String r3 = "AILogoVM"
            if (r0 != 0) goto L_0x002d
            java.lang.String r9 = "[saveLogo] unnecessary save because isSupportSavePage is false"
            com.oplus.aiunit.vision.kg8.b(r3, r2, r9)
            java.lang.Object r9 = r10.getParam()
            r10.proceed(r9)
            goto L_0x0095
        L_0x002d:
            boolean r0 = r9.q()
            if (r0 == 0) goto L_0x0059
            com.oplus.aiunit.vision.xpa r0 = r9.c
            if (r0 == 0) goto L_0x0040
            java.lang.String r4 = "AILogoVM/AILogoState"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r4)
            com.oplus.aiunit.vision.ze r0 = (com.oplus.aiunit.vision.ze) r0
            goto L_0x0041
        L_0x0040:
            r0 = r1
        L_0x0041:
            if (r0 == 0) goto L_0x0049
            boolean r0 = r0.f12961a
            r4 = 1
            if (r0 != r4) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r4 = 0
        L_0x004a:
            if (r4 != 0) goto L_0x0059
            java.lang.String r9 = "[saveLogo] unnecessary save because logo is invisible"
            com.oplus.aiunit.vision.kg8.b(r3, r2, r9)
            java.lang.Object r9 = r10.getParam()
            r10.proceed(r9)
            goto L_0x0095
        L_0x0059:
            boolean r0 = r9.p()
            if (r0 != 0) goto L_0x006c
            java.lang.String r9 = "[saveLogo] unnecessary save because isAiLogoEnable is false"
            com.oplus.aiunit.vision.kg8.b(r3, r2, r9)
            java.lang.Object r9 = r10.getParam()
            r10.proceed(r9)
            goto L_0x0095
        L_0x006c:
            com.oplus.aiunit.vision.we r0 = r9.o
            if (r0 == 0) goto L_0x008e
            android.graphics.Bitmap r0 = r0.a()
            if (r0 != 0) goto L_0x0077
            goto L_0x008e
        L_0x0077:
            kotlinx.coroutines.Dispatchers r2 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r2 = com.oplus.aiunit.vision.tfj.i(r2)
            kotlinx.coroutines.MainCoroutineDispatcher r4 = r2.getImmediate()
            r5 = 0
            com.oplus.aiunit.vision.ef r6 = new com.oplus.aiunit.vision.ef
            r6.<init>(r9, r10, r0, r1)
            r7 = 2
            r8 = 0
            r3 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            goto L_0x0095
        L_0x008e:
            java.lang.Object r9 = r10.getParam()
            r10.proceed(r9)
        L_0x0095:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.ailogo.c.o(com.oplus.gallery.photoeditor.editingvvm.ailogo.c, com.oplus.aiunit.vision.hca$a):void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        if (((Boolean) this.f.getValue()).booleanValue()) {
            xpa xpa = this.c;
            if (xpa != null) {
                xpa.o("AILogoVM/AILogoBitmap", this.j);
                xpa.o("{AILogoVM/AILogoIntent", this.k);
                this.q = xpa.j(null, "AILogoVM/AILogoState");
                han.l(xpa, "PageManagementVM/StrategyID", this.l);
                han.l(xpa, "OperatingVM/ModifyState", this.m);
                han.l(xpa, "OperatingVM/CompareTarget", this.n);
                han.e(xpa, "OperatingVM/SetInterceptor", new qs.a(R$id.editor_id_text_action_done, this.h));
                han.e(xpa, "OperatingVM/SetInterceptor", new qs.a(R$id.editor_id_text_action_save, this.i));
            }
            u();
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("AILogoVM/AILogoBitmap", this.j);
            han.p(xpa, "AILogoVM/AILogoState", this.q);
            xpa.b("{AILogoVM/AILogoIntent", this.k);
            this.q = xpa.j(null, "AILogoVM/AILogoState");
            xpa.h("PageManagementVM/StrategyID", this.l);
            xpa.h("OperatingVM/ModifyState", this.m);
            xpa.h("OperatingVM/CompareTarget", this.n);
            han.e(xpa, "OperatingVM/SetInterceptor", new qs.b(R$id.editor_id_text_action_done, this.h));
            han.e(xpa, "OperatingVM/SetInterceptor", new qs.b(R$id.editor_id_text_action_save, this.i));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.xpa r0 = r9.c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x003c
            java.lang.String r3 = "all_operating_records"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "OperatingVM/FindALLOperatingRecords"
            java.lang.Object r3 = com.oplus.aiunit.vision.han.d(r0, r4, r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L_0x003c
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L_0x0026
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0026
            goto L_0x003c
        L_0x0026:
            java.util.Iterator r3 = r3.iterator()
        L_0x002a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x003c
            java.lang.Object r4 = r3.next()
            com.oplus.aiunit.vision.yde r4 = (com.oplus.aiunit.vision.yde) r4
            boolean r4 = r4 instanceof com.oplus.aiunit.vision.xe
            if (r4 == 0) goto L_0x002a
            r3 = r1
            goto L_0x003d
        L_0x003c:
            r3 = r2
        L_0x003d:
            r4 = 4
            if (r0 == 0) goto L_0x006f
            java.lang.Object[] r5 = new java.lang.Object[r1]
            com.oplus.aiunit.vision.x18 r6 = new com.oplus.aiunit.vision.x18
            com.oplus.aiunit.vision.e9a r7 = r9.h()
            if (r7 == 0) goto L_0x004f
            int r7 = r7.u()
            goto L_0x0050
        L_0x004f:
            r7 = r1
        L_0x0050:
            com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType r8 = com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType.FIND_LAST
            r6.<init>(r7, r8, r4)
            r5[r2] = r6
            java.lang.String r6 = "OperatingVM/FindSpecificRecords"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.d(r0, r6, r5)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L_0x006f
            java.lang.Object r5 = kotlin.collections.CollectionsKt.lastOrNull(r5)
            com.oplus.aiunit.vision.yde r5 = (com.oplus.aiunit.vision.yde) r5
            if (r5 == 0) goto L_0x006f
            boolean r5 = r5.j()
            r5 = r5 ^ r1
            goto L_0x0070
        L_0x006f:
            r5 = r2
        L_0x0070:
            kotlin.Lazy r9 = r9.g
            java.lang.Object r9 = r9.getValue()
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L_0x008b
            java.lang.String r6 = "userComment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            com.oplus.aiunit.vision.phc r9 = com.oplus.aiunit.vision.w90.f(r9)
            if (r9 == 0) goto L_0x008b
            boolean r9 = r9.b()
            goto L_0x008c
        L_0x008b:
            r9 = r2
        L_0x008c:
            java.lang.String r6 = "is_ai_logo_enable"
            boolean r4 = com.oplus.aiunit.vision.bq4.e(r6, r1, r4)
            if (r4 == 0) goto L_0x00ad
            if (r0 == 0) goto L_0x00a3
            java.lang.String r4 = "OperatingVM/ModifyState"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r4)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            goto L_0x00a4
        L_0x00a3:
            r0 = r2
        L_0x00a4:
            if (r0 == 0) goto L_0x00ad
            if (r3 != 0) goto L_0x00ad
            if (r9 != 0) goto L_0x00ad
            if (r5 == 0) goto L_0x00ad
            goto L_0x00ae
        L_0x00ad:
            r1 = r2
        L_0x00ae:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.ailogo.c.p():boolean");
    }

    public final boolean q() {
        Integer num;
        List<Integer> list = r;
        xpa xpa = this.c;
        if (xpa != null) {
            num = (Integer) han.b(xpa, "PageManagementVM/StrategyID");
        } else {
            num = null;
        }
        return CollectionsKt.contains(list, num);
    }

    public final void r(Function1<? super ze, ze> function1) {
        ze zeVar;
        k8i<ze> k8i;
        xpa xpa = this.c;
        if (xpa != null) {
            zeVar = (ze) han.b(xpa, "AILogoVM/AILogoState");
        } else {
            zeVar = null;
        }
        if (zeVar != null && (k8i = this.q) != null) {
            k8i.a(function1.invoke(zeVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void t(boolean z) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = this.d.getApplicationContext();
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
                yla.P(z);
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

    public final void u() {
        boolean z;
        int i2;
        boolean z2;
        qlc qlc;
        jsn jsn;
        v90 v90;
        RectF rectF;
        boolean z3 = true;
        if (!q() || !p()) {
            z = false;
        } else {
            z = true;
        }
        xpa xpa = this.c;
        if (xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null) {
            i2 = 83;
        } else {
            int y = qlc.y() / 2;
            z86 z86 = (z86) han.b(xpa, "OperatingVM/ImagePack");
            if (!(z86 == null || (jsn = z86.b) == null || (v90 = jsn.k) == null)) {
                if (!WatermarkMasterStyle.Companion.isOnlyOverlayStyle(v90.b)) {
                    v90 = null;
                }
                if (!(v90 == null || (rectF = v90.e) == null || ((int) rectF.centerY()) <= y)) {
                    i2 = 8388659;
                }
            }
            i2 = 8388691;
        }
        if (!bq4.e("first_using_ai_logo_introduction", true, 4) || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z || z2) {
            z3 = false;
        }
        ze zeVar = new ze(z3, i2, z2, 8);
        kg8.b("AILogoVM", 3, "[updateLogoState] state:" + zeVar);
        k8i<ze> k8i = this.q;
        if (k8i != null) {
            k8i.a(zeVar);
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class d implements ps {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14761a;

        public d(c cVar) {
            this.f14761a = cVar;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final Unit a(zfi zfi) {
            Intrinsics.checkNotNullParameter(zfi, "it");
            c.o(this.f14761a, zfi);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final void destroy() {
        }
    }

    /* compiled from: AILogoVM.kt */
    /* loaded from: classes10.dex */
    public static final class g implements ps {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f14762a;

        public g(c cVar) {
            this.f14762a = cVar;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final Unit a(zfi zfi) {
            Intrinsics.checkNotNullParameter(zfi, "it");
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.f14762a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new d(this.f14762a, zfi, null), 2, null);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.hca
        public final void destroy() {
        }
    }
}
