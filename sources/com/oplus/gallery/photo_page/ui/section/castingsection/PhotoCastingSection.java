package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.kbf;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.rbf;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.ubf;
import com.oplus.aiunit.vision.vbf;
import com.oplus.aiunit.vision.x5a;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCastingSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoCastingSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingSection.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,364:1\n127#2:365\n*S KotlinDebug\n*F\n+ 1 PhotoCastingSection.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingSection\n*L\n57#1:365\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoCastingSection extends AbstractPhotoSection {
    public kbf d;
    public final Lazy e;
    public float f;
    public final c h;
    public a g = a.IDLE;
    public final f i = new f(this);
    public final GestureDetector j = new GestureDetector(B(), new rbf(this));
    public final e k = new e(this);
    public final List<b.e> l = CollectionsKt.listOf(new b.e(kbf.class, new Object() { // from class: com.oplus.aiunit.vision.sbf
        @Override // com.oplus.gallery.photo_page.ui.b.c
        public final void a(Context context, int i, b.f fVar) {
            Intrinsics.checkNotNullParameter(context, "p0");
            Intrinsics.checkNotNullParameter(fVar, "p2");
            PhotoCastingSection photoCastingSection = PhotoCastingSection.this;
            photoCastingSection.getClass();
            nbf nbf = 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: CONSTRUCTOR  (r0v2 'nbf' com.oplus.aiunit.vision.nbf) = 
                  (r1v1 'photoCastingSection' com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection)
                  (r3v0 'i' int)
                  (r4v0 'fVar' com.oplus.gallery.photo_page.ui.b$f)
                 call: com.oplus.aiunit.vision.nbf.<init>(com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection, int, com.oplus.gallery.photo_page.ui.b$f):void type: CONSTRUCTOR in method: com.oplus.aiunit.vision.sbf.a(android.content.Context, int, com.oplus.gallery.photo_page.ui.b$f):void, file: classes9.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.nbf, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                	... 15 more
                */
            /*
                this = this;
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.String r0 = "p2"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection r1 = com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection.this
                r1.getClass()
                com.oplus.aiunit.vision.nbf r0 = new com.oplus.aiunit.vision.nbf
                r0.<init>(r1, r3, r4)
                java.lang.String r1 = "PhotoCastingSection.createOverlay"
                com.oplus.aiunit.vision.qi8.d(r1)
                androidx.asynclayoutinflater.view.AsyncLayoutInflater r1 = new androidx.asynclayoutinflater.view.AsyncLayoutInflater
                r1.<init>(r2)
                int r2 = com.oplus.gallery.photo_page.R$layout.photo_overlay_casting
                r3 = 0
                r1.inflate(r2, r3, r0)
                com.oplus.aiunit.vision.qi8.g()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sbf.a(android.content.Context, int, com.oplus.gallery.photo_page.ui.b$f):void");
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b.c) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(3, PhotoCastingSection.this, PhotoCastingSection.class, "createOverlay", "createOverlay(Landroid/content/Context;ILkotlin/jvm/functions/Function1;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }, new Object() { // from class: com.oplus.aiunit.vision.tbf
        @Override // com.oplus.gallery.photo_page.ui.b.d
        public final void a(kxg kxg) {
            kbf kbf;
            Function0<Integer> function0;
            Intrinsics.checkNotNullParameter(kxg, "p1");
            PhotoCastingSection.this.getClass();
            if (kxg instanceof kbf) {
                kbf = (kbf) kxg;
            } else {
                kbf = null;
            }
            if (kbf != null && (function0 = kbf.h) != null) {
                kbf.c.invoke(Integer.valueOf(function0.invoke().intValue()));
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b.d) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(2, PhotoCastingSection.this, PhotoCastingSection.class, "destroyOverlay", "destroyOverlay(ILcom/oplus/gallery/photopager/PhotoSlotOverlay;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }));

    /* compiled from: PhotoCastingSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a IDLE = new a("IDLE", 0);
        public static final a SLIDING_DOWN = new a("SLIDING_DOWN", 1);
        public static final a SNAPBACK = new a("SNAPBACK", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{IDLE, SLIDING_DOWN, SNAPBACK};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoCastingSection.kt */
    /* loaded from: classes9.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14348a;

        public b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14348a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14348a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14348a;
        }

        public final int hashCode() {
            return this.f14348a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14348a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoCastingSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.e = LazyKt.lazy(new d(aoj));
        this.h = new c(this, aoj);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        int i;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        b0();
        kbf kbf = this.d;
        if (kbf != null) {
            Intrinsics.checkNotNullParameter(bVar, "config");
            if (kbf.d) {
                COUIEmptyStateView cOUIEmptyStateView = (COUIEmptyStateView) kbf.g.getValue();
                Rect rect = ogj.f8043a;
                if (ogj.q(bVar.b.f14056a.intValue()) <= 400) {
                    i = 1;
                } else {
                    i = 0;
                }
                cOUIEmptyStateView.setEmptyViewSizeType(i);
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        D().P().h().f.observe(this, new b(new ubf(this)));
        D().S().C.observe(this, new b(new vbf(this)));
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.w0(this.i);
            photoPagerSection.u0((ViewPager.g) this.e.getValue());
            photoPagerSection.t0(this.h);
            photoPagerSection.v0(this.k);
        }
        b0();
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        PhotoPagerSection photoPagerSection = (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
        if (photoPagerSection != null) {
            photoPagerSection.F0(this.i);
            photoPagerSection.D0((ViewPager.g) this.e.getValue());
            photoPagerSection.C0(this.h);
            photoPagerSection.E0(this.k);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void N(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        Intrinsics.checkNotNullParameter(str, "reason");
        x5a j6 = ((PhotoViewModel) this.f13946a.B0()).P().h().j6();
        if (j6 != null) {
            j6.m1();
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.AbstractPhotoSection
    public final List<b.e> X() {
        return this.l;
    }

    public final void b0() {
        boolean z;
        String str;
        boolean z2;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        boolean o1 = ((PhotoFragment) cla.w1()).o1();
        boolean i2 = ((PhotoFragment) cla.w1()).i2();
        boolean e = bq4.e("is_primary_user", false, 6);
        if (o1 || i2 || !e) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder b2 = nx9.b("[updateCastingEnabled] supportCast=", z, " isCurrentWindowFloating=", o1, " isCurrentWindowMulti=");
        b2.append(i2);
        b2.append(",isPrimaryUser=");
        b2.append(e);
        kg8.b("PhotoCastingSection", 3, b2.toString());
        sig h = D().P().h();
        h.c = z;
        x5a j6 = h.j6();
        if (j6 != null) {
            if (!j6.w5() || !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            StringBuilder a2 = ddo.a("castingEnabledInBusiness value=", z, " _isCastingEnable=");
            MutableLiveData<Boolean> mutableLiveData = h.d;
            a2.append(mutableLiveData.getValue());
            a2.append(" isCastEnable=");
            a2.append(z2);
            kg8.b("PhotoPageCastingManager", 3, a2.toString());
            if (!Intrinsics.areEqual(Boolean.valueOf(z2), mutableLiveData.getValue())) {
                bd2.f(mutableLiveData, Boolean.valueOf(z2));
                if (z2) {
                    h.a(false);
                    return;
                }
                x5a j62 = h.j6();
                if (j62 != null) {
                    x5a.a.a(j62, false, true, 4);
                    return;
                }
                return;
            }
            return;
        }
        if (h.k() == null) {
            str = "ability is null";
        } else {
            str = "channel is null";
        }
        kg8.b("PhotoPageCastingManager", 3, "castingEnabledInBusiness, error: ".concat(str));
    }
}
