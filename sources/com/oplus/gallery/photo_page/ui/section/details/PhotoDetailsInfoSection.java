package com.oplus.gallery.photo_page.ui.section.details;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.apf;
import com.oplus.aiunit.vision.b9;
import com.oplus.aiunit.vision.bpf;
import com.oplus.aiunit.vision.ckb;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.cpf;
import com.oplus.aiunit.vision.czg;
import com.oplus.aiunit.vision.dpf;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.epf;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.fpf;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gof;
import com.oplus.aiunit.vision.gpf;
import com.oplus.aiunit.vision.hpf;
import com.oplus.aiunit.vision.i6f;
import com.oplus.aiunit.vision.iof;
import com.oplus.aiunit.vision.ipf;
import com.oplus.aiunit.vision.jof;
import com.oplus.aiunit.vision.jpf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kof;
import com.oplus.aiunit.vision.kpf;
import com.oplus.aiunit.vision.lof;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ogl;
import com.oplus.aiunit.vision.oof;
import com.oplus.aiunit.vision.pof;
import com.oplus.aiunit.vision.qch;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qof;
import com.oplus.aiunit.vision.rof;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.uof;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.vof;
import com.oplus.aiunit.vision.wof;
import com.oplus.aiunit.vision.xof;
import com.oplus.aiunit.vision.yof;
import com.oplus.aiunit.vision.zda;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zof;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.details.PhotoInfo;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagContainer;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagView;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoDetailsInfoSection.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsInfoSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "Lcom/oplus/aiunit/vision/ckb;", NotificationCompat.CATEGORY_EVENT, "", "onChange", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsInfoSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsInfoSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsInfoSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 5 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 6 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,869:1\n127#2:870\n1#3:871\n53#4:872\n55#4:876\n53#4:877\n55#4:881\n50#5:873\n55#5:875\n50#5:878\n55#5:880\n107#6:874\n107#6:879\n1747#7,3:882\n378#7,7:885\n46#8,3:892\n46#8,3:895\n45#8,4:898\n45#8,4:902\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsInfoSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsInfoSection\n*L\n94#1:870\n308#1:872\n308#1:876\n312#1:877\n312#1:881\n308#1:873\n308#1:875\n312#1:878\n312#1:880\n308#1:874\n312#1:879\n386#1:882,3\n587#1:885,7\n589#1:892,3\n590#1:895,3\n591#1:898,4\n594#1:902,4\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsInfoSection extends AbstractPhotoSection {
    public qch d;
    public PhotoTagContainer f;
    public boolean g;
    public List<PhotoTagView.b> h;
    public String o;
    public String p;
    public final Lazy s;
    public final Lazy e = LazyKt.lazy(lof.INSTANCE);
    public boolean i = true;
    public final Lazy j = LazyKt.lazy(kof.INSTANCE);
    public final Lazy k = LazyKt.lazy(pof.INSTANCE);
    public final Lazy l = LazyKt.lazy(oof.INSTANCE);
    public final Lazy m = LazyKt.lazy(rof.INSTANCE);
    public final Lazy n = LazyKt.lazy(qof.INSTANCE);
    public final b9 q = new b9(this, 3);
    public final iof r = new iof(this);

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoDetailsInfoSection this$0;

        /* compiled from: PhotoDetailsInfoSection.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0838a extends Lambda implements Function0<String> {
            public static final C0838a INSTANCE = new C0838a();

            public C0838a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PhotoTagView AI_SCENERY click";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoDetailsInfoSection photoDetailsInfoSection) {
            super(0);
            this.this$0 = photoDetailsInfoSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("PhotoInfoSection", 3, C0838a.INSTANCE);
            PhotoMenuControlViewModel.v(PhotoDetailsInfoSection.a0(this.this$0).L(), R$id.action_ai_scenery, false, null, 4);
        }
    }

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoTagView.b.C0900b $tagContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoTagView.b.C0900b bVar) {
            super(0);
            this.$tagContent = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "generateFormatName, " + this.$tagContent;
        }
    }

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$it = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getOLiveTagText" + this.$it;
        }
    }

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoDetailsInfoSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoDetailsInfoSection photoDetailsInfoSection) {
            super(0);
            this.this$0 = photoDetailsInfoSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hidePhotoTagContent] not to remove, slotToRemoveTag: " + this.this$0.p + ", focusId: " + this.this$0.d0();
        }
    }

    /* compiled from: PhotoDetailsInfoSection.kt */
    /* loaded from: classes9.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14357a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14357a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14357a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14357a;
        }

        public final int hashCode() {
            return this.f14357a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14357a.invoke(obj);
        }
    }

    /* compiled from: PhotoDetailsInfoSection.kt */
    @SourceDebugExtension({"SMAP\nPhotoDetailsInfoSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsInfoSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsInfoSection$updatePhotoTag$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,869:1\n46#2,3:870\n1#3:873\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsInfoSection.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsInfoSection$updatePhotoTag$1\n*L\n418#1:870,3\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $reason;
        final /* synthetic */ PhotoDetailsInfoSection this$0;

        /* compiled from: PhotoDetailsInfoSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $formatType;
            final /* synthetic */ PhotoInfo $photoInfo;
            final /* synthetic */ String $reason;
            final /* synthetic */ int $specialTag;
            final /* synthetic */ PhotoDetailsInfoSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, PhotoDetailsInfoSection photoDetailsInfoSection, int i, PhotoInfo photoInfo, int i2) {
                super(0);
                this.$reason = str;
                this.this$0 = photoDetailsInfoSection;
                this.$formatType = i;
                this.$photoInfo = photoInfo;
                this.$specialTag = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updatePhotoTag] " + this.$reason + ", focusSlot=" + e7j.g(PhotoDetailsInfoSection.a0(this.this$0).H()) + ", formatType =" + this.$formatType + ", photoInfo.id =" + this.$photoInfo.b + ", specialTags=" + this.$specialTag;
            }
        }

        /* compiled from: PhotoDetailsInfoSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $reason;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(0);
                this.$reason = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("[updatePhotoTag] reason= "), this.$reason, ", no tag");
            }
        }

        /* compiled from: PhotoDetailsInfoSection.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ String $reason;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(0);
                this.$reason = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updatePhotoTag] <reason> photoInfo is null, skip .reason is " + this.$reason;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoDetailsInfoSection photoDetailsInfoSection, String str) {
            super(0);
            this.this$0 = photoDetailsInfoSection;
            this.$reason = str;
        }

        /* JADX WARNING: Removed duplicated region for block: B:158:0x039f  */
        /* JADX WARNING: Removed duplicated region for block: B:160:0x03a3  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00a2  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00a5  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00c8  */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x01bd  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 955
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection.f.invoke():void");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoDetailsInfoSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.s = LazyKt.lazy(new jof(aoj));
    }

    public static final /* synthetic */ PhotoViewModel a0(PhotoDetailsInfoSection photoDetailsInfoSection) {
        return photoDetailsInfoSection.D();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r0 != false) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b5, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.D().M().n(), java.lang.Boolean.FALSE) != false) goto L_0x00b9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void b0(com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection r6, com.oplus.gallery.business.renderer.olive.OLiveState r7, java.lang.Boolean r8) {
        /*
            kotlin.Lazy r0 = r6.e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 3
            java.lang.String r2 = "PhotoInfoSection"
            if (r0 != 0) goto L_0x0018
            com.oplus.aiunit.vision.mof r6 = com.oplus.aiunit.vision.mof.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r6)
            goto L_0x00d2
        L_0x0018:
            if (r7 != 0) goto L_0x0021
            com.oplus.aiunit.vision.nof r6 = com.oplus.aiunit.vision.nof.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r2, r1, r6)
            goto L_0x00d2
        L_0x0021:
            java.util.List<com.oplus.gallery.photo_page.widget.infotag.PhotoTagView$b> r0 = r6.h
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x006d
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r4 = r0 instanceof java.util.Collection
            if (r4 == 0) goto L_0x0038
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0038
            goto L_0x0067
        L_0x0038:
            java.util.Iterator r0 = r0.iterator()
        L_0x003c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0067
            java.lang.Object r4 = r0.next()
            com.oplus.gallery.photo_page.widget.infotag.PhotoTagView$b r4 = (com.oplus.gallery.photo_page.widget.infotag.PhotoTagView.b) r4
            com.oplus.aiunit.vision.gof r4 = r4.d()
            boolean r5 = r4 instanceof com.oplus.aiunit.vision.gof.a
            if (r5 == 0) goto L_0x0053
            com.oplus.aiunit.vision.gof$a r4 = (com.oplus.aiunit.vision.gof.a) r4
            goto L_0x0054
        L_0x0053:
            r4 = r3
        L_0x0054:
            if (r4 == 0) goto L_0x00b8
            r5 = 6
            int r4 = r4.f4681a
            if (r4 == r5) goto L_0x0062
            r5 = 9
            if (r4 != r5) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r4 = r2
            goto L_0x0063
        L_0x0062:
            r4 = r1
        L_0x0063:
            if (r4 == 0) goto L_0x003c
            r0 = r1
            goto L_0x0068
        L_0x0067:
            r0 = r2
        L_0x0068:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x006e
        L_0x006d:
            r0 = r3
        L_0x006e:
            java.util.List<com.oplus.gallery.photo_page.widget.infotag.PhotoTagView$b> r4 = r6.h
            if (r4 == 0) goto L_0x007a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L_0x00b8
        L_0x007a:
            com.oplus.gallery.business.renderer.olive.OLiveState r0 = com.oplus.gallery.business.renderer.olive.OLiveState.VIDEO
            if (r7 == r0) goto L_0x0099
            java.lang.Object r0 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel r0 = r0.M()
            com.oplus.gallery.business.renderer.olive.b r0 = r0.w
            if (r0 == 0) goto L_0x0096
            java.lang.Boolean r0 = r0.c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r0 = r0 ^ r1
            goto L_0x0097
        L_0x0096:
            r0 = r2
        L_0x0097:
            if (r0 == 0) goto L_0x00b8
        L_0x0099:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 == 0) goto L_0x00b8
            java.lang.Object r8 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r8 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r8
            com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel r8 = r8.M()
            java.lang.Boolean r8 = r8.n()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 == 0) goto L_0x00b8
            goto L_0x00b9
        L_0x00b8:
            r1 = r2
        L_0x00b9:
            if (r1 == 0) goto L_0x00bf
            r6.g0(r2, r2)
            goto L_0x00d2
        L_0x00bf:
            com.oplus.gallery.photo_page.widget.infotag.PhotoTagContainer r8 = r6.f
            if (r8 == 0) goto L_0x00c7
            android.view.View r3 = r8.getCurrentContent()
        L_0x00c7:
            if (r3 != 0) goto L_0x00d2
            com.oplus.gallery.business.renderer.olive.OLiveState r8 = com.oplus.gallery.business.renderer.olive.OLiveState.COVER
            if (r7 != r8) goto L_0x00d2
            java.lang.String r7 = "olive state change"
            r6.j0(r7)
        L_0x00d2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection.b0(com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection, com.oplus.gallery.business.renderer.olive.OLiveState, java.lang.Boolean):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        MutableLiveData<Boolean> mutableLiveData;
        fh2.b.b(0, this);
        D().U().h.observe(this, new e(new yof(this)));
        i6f i6f = null;
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new zof(this, null), 3, null);
        D().S().z.observe(this, new e(new apf(this)));
        if (((Boolean) this.j.getValue()).booleanValue()) {
            kg8.c("PhotoInfoSection", 3, bpf.INSTANCE);
            PhotoViewModel D = D();
            if (((Boolean) D.d.getValue()).booleanValue()) {
                i6f = (i6f) D.X().a(i6f.class);
            }
            if (!(i6f == null || (mutableLiveData = i6f.e) == null)) {
                mutableLiveData.observe(this, new e(new cpf(this)));
            }
        }
        D().S().C.observe(this, new e(new dpf(this)));
        D().M().h.observe(this, new e(new epf(this)));
        D().M().g.observe(this, new e(new fpf(this)));
        D().M().j.observe(this, new e(new gpf(this)));
        u38.a(new Flow<czg>(D().S().f.b) { // from class: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14353a;

            {
                this.f14353a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super czg> flowCollector, Continuation continuation) {
                Object collect = this.f14353a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0043
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            com.oplus.aiunit.vision.klg r5 = (com.oplus.aiunit.vision.klg) r5
                            com.oplus.aiunit.vision.czg r5 = r5.d
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0043
                            return r1
                        L_0x0043:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, this, new uof(this));
        u38.a(new Flow<twc>(D().L().q()) { // from class: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f14355a;

            {
                this.f14355a = r1;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super twc> flowCollector, Continuation continuation) {
                Object collect = this.f14355a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2.2
                    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: kotlinx.coroutines.flow.FlowCollector */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r6
                            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2$2$1
                            r0.<init>(r4, r6)
                        L_0x0018:
                            java.lang.Object r6 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0031
                            if (r2 != r3) goto L_0x0029
                            kotlin.ResultKt.throwOnFailure(r6)
                            goto L_0x0045
                        L_0x0029:
                            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                            r4.<init>(r5)
                            throw r4
                        L_0x0031:
                            kotlin.ResultKt.throwOnFailure(r6)
                            kotlin.Pair r5 = (kotlin.Pair) r5
                            java.lang.Object r5 = r5.getFirst()
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r4 = r2
                            java.lang.Object r4 = r4.emit(r5, r0)
                            if (r4 != r1) goto L_0x0045
                            return r1
                        L_0x0045:
                            kotlin.Unit r4 = kotlin.Unit.INSTANCE
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection$subscribeLiveDataFromViewModel$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, this, new vof(this));
        D().I().t.observe(this, new e(new wof(this)));
        D().S().f0.observe(this, new e(new xof(this)));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        g0(false, false);
        fh2.b.c(this);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PhotoTagContainer photoTagContainer = (PhotoTagContainer) view.findViewById(R$id.photo_tag_container);
        photoTagContainer.addOnLayoutChangeListener(this.r);
        this.f = photoTagContainer;
        qi8.b("PhotoInfoSection-pageTheme.updatePhotoTagTheme", new kpf(this));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        PhotoTagContainer photoTagContainer = this.f;
        if (photoTagContainer != null) {
            photoTagContainer.removeOnLayoutChangeListener(this.r);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void V(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        i0();
    }

    public final PhotoTagView.b c0(int i) {
        Bundle bundle;
        boolean z;
        Integer num;
        String str;
        int i2;
        dzg dzg;
        dzg dzg2;
        PhotoTagView.b.a aVar;
        PhotoInfo value = D().I().f.getValue();
        if (value != null) {
            bundle = value.c;
        } else {
            bundle = null;
        }
        boolean z2 = false;
        if (bundle == null || !bundle.getBoolean("is_shared_file", false)) {
            z = false;
        } else {
            z = true;
        }
        if (z && bundle.getBoolean("is_video", false)) {
            return null;
        }
        if (i != 5 || !D().C().q()) {
            if (i == 4 && (D().C().q() || ((Boolean) D().C().t.getValue()).booleanValue())) {
                z2 = true;
            }
            if (z2) {
                aVar = new PhotoTagView.b.a(new gof.a(i), new dzg(R$drawable.photopage_detail_ic_proxdr, R$drawable.photopage_detail_ic_proxdr_light), null, 124);
            } else {
                boolean booleanValue = ((Boolean) this.j.getValue()).booleanValue();
                cla<PageArch, PageViewModel> cla = this.f13946a;
                if (!booleanValue || 7 != i) {
                    Lazy lazy = this.k;
                    Lazy lazy2 = this.l;
                    Lazy lazy3 = this.e;
                    if (6 == i && ((Boolean) lazy3.getValue()).booleanValue()) {
                        gof.a aVar2 = new gof.a(i);
                        String e0 = e0();
                        if (this.i) {
                            dzg2 = (dzg) lazy.getValue();
                        } else {
                            dzg2 = (dzg) lazy2.getValue();
                        }
                        return new PhotoTagView.b.C0900b(aVar2, e0, dzg2, null, e0(), null, 104);
                    } else if (9 != i || !((Boolean) lazy3.getValue()).booleanValue()) {
                        if (i == 1) {
                            num = Integer.valueOf(R$string.photopage_detail_format_raw);
                        } else if (i == 3) {
                            if (ResourceUtils.c()) {
                                i2 = R$string.photopage_detail_format_10bit_zh;
                            } else {
                                i2 = R$string.photopage_detail_format_10bit;
                            }
                            num = Integer.valueOf(i2);
                        } else if (i != 8) {
                            num = null;
                        } else {
                            num = Integer.valueOf(com.oplus.gallery.basebiz.R$string.main_title_mediatype_log_video);
                        }
                        if (num == null) {
                            return null;
                        }
                        Resources resources = ((PhotoFragment) cla.w1()).getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        String string = resources.getString(num.intValue());
                        if (string == null) {
                            return null;
                        }
                        if (i == 1) {
                            String lowerCase = string.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            str = lowerCase;
                        } else {
                            str = string;
                        }
                        PhotoTagView.b.C0900b bVar = new PhotoTagView.b.C0900b(new gof.a(i), string, null, null, str, null, 108);
                        kg8.c("PhotoInfoSection", 3, new b(bVar));
                        return bVar;
                    } else {
                        gof.a aVar3 = new gof.a(i);
                        String f0 = f0();
                        if (this.i) {
                            dzg = (dzg) lazy.getValue();
                        } else {
                            dzg = (dzg) lazy2.getValue();
                        }
                        return new PhotoTagView.b.C0900b(aVar3, f0, dzg, null, f0(), null, 104);
                    }
                } else {
                    gof.a aVar4 = new gof.a(i);
                    Resources resources2 = ((PhotoFragment) cla.w1()).getResources();
                    int i3 = R$string.photopage_detail_scenery;
                    String string2 = resources2.getString(i3);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    dzg dzg3 = (dzg) this.m.getValue();
                    dzg dzg4 = (dzg) this.n.getValue();
                    String string3 = ((PhotoFragment) cla.w1()).getResources().getString(i3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    return new PhotoTagView.b.C0900b(aVar4, string2, dzg3, dzg4, string3, new a(this), 32);
                }
            }
        } else {
            aVar = new PhotoTagView.b.a(new gof.a(i), new dzg(R$drawable.photopage_detail_ic_proxdr_dolby_vision, R$drawable.photopage_detail_ic_proxdr_dolby_vision_light), null, 124);
        }
        return aVar;
    }

    public final String d0() {
        qlc u;
        qlc B;
        fue fue;
        PhotoItemViewData f2 = e7j.f(D().H());
        if (f2 == null || (u = j.u(f2)) == null || (B = vlc.B(u)) == null || (fue = B.b) == null) {
            return null;
        }
        return fue.toString();
    }

    public final String e0() {
        int i;
        String str = this.o;
        if (str != null) {
            return str;
        }
        if (ResourceUtils.c()) {
            i = R$string.photopage_detail_format_olive_zh_simple;
        } else if (ResourceUtils.d()) {
            i = R$string.photopage_detail_format_olive_zh_traditional;
        } else {
            i = R$string.photopage_detail_format_olive;
        }
        String string = ((PhotoFragment) this.f13946a.w1()).getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        kg8.c("PhotoInfoSection", 3, new c(string));
        this.o = string;
        return string;
    }

    public final String f0() {
        String string = ((PhotoFragment) this.f13946a.w1()).getResources().getString(com.oplus.gallery.basebiz.R$string.base_4k);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string + ' ' + e0();
    }

    public final void g0(boolean z, boolean z2) {
        if (!z2 || Intrinsics.areEqual(this.p, d0())) {
            PhotoTagContainer photoTagContainer = this.f;
            if (photoTagContainer != null) {
                photoTagContainer.a(null, z);
            }
        } else {
            kg8.c("PhotoInfoSection", 3, new d(this));
        }
        this.p = null;
    }

    public final boolean h0() {
        PhotoPageManagementViewModel.PageTransitionState value = D().S().C.getValue();
        if (value != null && value.compareTo(PhotoPageManagementViewModel.PageTransitionState.EXITING) >= 0) {
            return true;
        }
        return false;
    }

    public final void i0() {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        PhotoTagContainer photoTagContainer = this.f;
        if (photoTagContainer != null) {
            int dimensionPixelSize = photoTagContainer.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_detail_tag_margin_start_small_screen);
            boolean g = zln.g(photoTagContainer);
            int i2 = 0;
            cla<PageArch, PageViewModel> cla = this.f13946a;
            if ((!g || ((zda) cla.w1()).k1(true) == 0) && (zln.g(photoTagContainer) || ((zda) cla.w1()).O0(true) == 0)) {
                z = false;
            } else {
                z = true;
            }
            if (((PhotoFragment) cla.w1()).isLandscape() && !((PhotoFragment) cla.w1()).o1() && !z) {
                dimensionPixelSize = photoTagContainer.getContext().getResources().getDimensionPixelSize(R$dimen.photopage_detail_tag_margin_start);
                Context context = photoTagContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                i2 = ogj.j(context) ? ((PhotoViewModel) cla.B0()).getContext().getResources().getDimensionPixelSize(R$dimen.photopage_top_menu_horizontal_padding_in_landscape_large_mode) : ((PhotoViewModel) cla.B0()).getContext().getResources().getDimensionPixelSize(R$dimen.photopage_top_menu_horizontal_padding_in_landscape_mode);
            }
            PhotoTagContainer photoTagContainer2 = this.f;
            if (photoTagContainer2 != null) {
                ViewGroup.LayoutParams layoutParams = photoTagContainer2.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams == null) {
                    kg8.i("PhotoInfoSection", jpf.INSTANCE, 2);
                    return;
                }
                if (zln.g(photoTagContainer2)) {
                    i = ((zda) cla.w1()).k1(true);
                } else {
                    i = ((zda) cla.w1()).O0(true);
                }
                int i3 = i + dimensionPixelSize + i2;
                if (i3 == marginLayoutParams.getMarginStart()) {
                    kg8.i("PhotoInfoSection", hpf.INSTANCE, 2);
                    return;
                }
                marginLayoutParams.setMarginStart(i3);
                photoTagContainer2.setLayoutParams(marginLayoutParams);
                kg8.i("PhotoInfoSection", new ipf(i3), 2);
            }
        }
    }

    public final void j0(String str) {
        qi8.b("PhotoInfoSection-fun-updatePhotoTag", new f(this, str));
    }

    @ogl(supportSticky = false, threadType = 1)
    public final void onChange(ckb ckb) {
        boolean z;
        Intrinsics.checkNotNullParameter(ckb, NotificationCompat.CATEGORY_EVENT);
        String str = this.o;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.o = null;
            j0("language changed");
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void U(boolean z) {
    }
}
