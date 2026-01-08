package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.util.Size;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.aiunit.vision.ahf;
import com.oplus.aiunit.vision.aif;
import com.oplus.aiunit.vision.ajf;
import com.oplus.aiunit.vision.amg;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bgf;
import com.oplus.aiunit.vision.bhf;
import com.oplus.aiunit.vision.bif;
import com.oplus.aiunit.vision.bjf;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.brf;
import com.oplus.aiunit.vision.c7a;
import com.oplus.aiunit.vision.cgf;
import com.oplus.aiunit.vision.cif;
import com.oplus.aiunit.vision.cjf;
import com.oplus.aiunit.vision.cjg;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.dgf;
import com.oplus.aiunit.vision.dhf;
import com.oplus.aiunit.vision.dif;
import com.oplus.aiunit.vision.djf;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.ef5;
import com.oplus.aiunit.vision.egf;
import com.oplus.aiunit.vision.ehf;
import com.oplus.aiunit.vision.eif;
import com.oplus.aiunit.vision.ejf;
import com.oplus.aiunit.vision.ejg;
import com.oplus.aiunit.vision.ff5;
import com.oplus.aiunit.vision.fgf;
import com.oplus.aiunit.vision.fhf;
import com.oplus.aiunit.vision.fif;
import com.oplus.aiunit.vision.fjf;
import com.oplus.aiunit.vision.fvm;
import com.oplus.aiunit.vision.fz2;
import com.oplus.aiunit.vision.gf5;
import com.oplus.aiunit.vision.ggf;
import com.oplus.aiunit.vision.ghf;
import com.oplus.aiunit.vision.gif;
import com.oplus.aiunit.vision.gjf;
import com.oplus.aiunit.vision.hf5;
import com.oplus.aiunit.vision.hgf;
import com.oplus.aiunit.vision.hhf;
import com.oplus.aiunit.vision.hif;
import com.oplus.aiunit.vision.hjf;
import com.oplus.aiunit.vision.hlg;
import com.oplus.aiunit.vision.ihf;
import com.oplus.aiunit.vision.iif;
import com.oplus.aiunit.vision.ijf;
import com.oplus.aiunit.vision.jhf;
import com.oplus.aiunit.vision.jif;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.jjf;
import com.oplus.aiunit.vision.jlg;
import com.oplus.aiunit.vision.jtg;
import com.oplus.aiunit.vision.k6f;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kgf;
import com.oplus.aiunit.vision.khf;
import com.oplus.aiunit.vision.kjf;
import com.oplus.aiunit.vision.klg;
import com.oplus.aiunit.vision.lgf;
import com.oplus.aiunit.vision.lif;
import com.oplus.aiunit.vision.ljf;
import com.oplus.aiunit.vision.llg;
import com.oplus.aiunit.vision.m1h;
import com.oplus.aiunit.vision.mif;
import com.oplus.aiunit.vision.mjf;
import com.oplus.aiunit.vision.nif;
import com.oplus.aiunit.vision.nig;
import com.oplus.aiunit.vision.nj1;
import com.oplus.aiunit.vision.njf;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.oif;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.phf;
import com.oplus.aiunit.vision.pif;
import com.oplus.aiunit.vision.ppa;
import com.oplus.aiunit.vision.q5a;
import com.oplus.aiunit.vision.qff;
import com.oplus.aiunit.vision.qhf;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qif;
import com.oplus.aiunit.vision.qmf;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rhf;
import com.oplus.aiunit.vision.rif;
import com.oplus.aiunit.vision.s73;
import com.oplus.aiunit.vision.sca;
import com.oplus.aiunit.vision.shf;
import com.oplus.aiunit.vision.sif;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.tf5;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgf;
import com.oplus.aiunit.vision.thf;
import com.oplus.aiunit.vision.tif;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.ugf;
import com.oplus.aiunit.vision.uhf;
import com.oplus.aiunit.vision.uif;
import com.oplus.aiunit.vision.vgf;
import com.oplus.aiunit.vision.vhf;
import com.oplus.aiunit.vision.vkg;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.wgf;
import com.oplus.aiunit.vision.whf;
import com.oplus.aiunit.vision.wkg;
import com.oplus.aiunit.vision.x4b;
import com.oplus.aiunit.vision.x5a;
import com.oplus.aiunit.vision.xgf;
import com.oplus.aiunit.vision.xhf;
import com.oplus.aiunit.vision.xif;
import com.oplus.aiunit.vision.xkg;
import com.oplus.aiunit.vision.y3o;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ygf;
import com.oplus.aiunit.vision.yhf;
import com.oplus.aiunit.vision.yif;
import com.oplus.aiunit.vision.z3o;
import com.oplus.aiunit.vision.zf5;
import com.oplus.aiunit.vision.zff;
import com.oplus.aiunit.vision.zgf;
import com.oplus.aiunit.vision.zhf;
import com.oplus.aiunit.vision.zif;
import com.oplus.aiunit.vision.zlg;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.ui.widget.BoundsType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.multiprocess.ITransBitmap;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoExitExecutor;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.anim.PhotoRenderAlphaSpringAnimation;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.collaborator.contract.PanelContractEffectState;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.b;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSectionMode;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoContainerSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 7 View.kt\nandroidx/core/view/ViewKt\n+ 8 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 9 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,3052:1\n127#2:3053\n127#2:3054\n127#2:3073\n1#3:3055\n50#4:3056\n29#4:3057\n29#4:3059\n81#5:3058\n81#5:3060\n17#6:3061\n262#7,2:3062\n193#7,3:3064\n193#7,3:3067\n260#7:3074\n260#7:3075\n260#7:3076\n84#7:3077\n260#7:3078\n84#7:3079\n40#7:3080\n56#7:3081\n46#8,3:3070\n48#9:3082\n372#10,7:3083\n372#10,7:3090\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n*L\n268#1:3053\n271#1:3054\n1760#1:3073\n398#1:3056\n398#1:3057\n622#1:3059\n398#1:3058\n622#1:3060\n1247#1:3061\n1505#1:3062,2\n1526#1:3064,3\n1558#1:3067,3\n1768#1:3074\n1790#1:3075\n2014#1:3076\n2027#1:3077\n2081#1:3078\n2119#1:3079\n2191#1:3080\n2191#1:3081\n1754#1:3070,3\n2465#1:3082\n2942#1:3083,7\n2976#1:3090,7\n*E\n"})
/* loaded from: classes9.dex */
public class PhotoContainerSection extends AbstractPhotoSection {
    public boolean D;
    public boolean E;
    public boolean R;
    public boolean T;
    public final Lazy Y;
    public String d;
    public View e;
    public PhotoPager f;
    public PhotoClipBoundTransitionView g;
    public View h;
    public View i;
    public boolean j;
    public boolean k;
    public View l;
    public View m;
    public boolean n;
    public boolean o;
    public Bitmap p;
    public c7a q;
    public Job s;
    public boolean t;
    public COUISpringAnimation u;
    public zff v;
    public final Lazy z;
    public final LinkedHashMap r = new LinkedHashMap();
    public final Lazy w = LazyKt.lazy(vgf.INSTANCE);
    public final rhf x = new rhf(this);
    public final Rect y = new Rect();
    public final Lazy A = LazyKt.lazy(new tgf(this));
    public final Lazy B = LazyKt.lazy(khf.INSTANCE);
    public final Lazy C = LazyKt.lazy(jhf.INSTANCE);
    public final Lazy F = LazyKt.lazy(new ggf(this));
    public final Lazy G = LazyKt.lazy(new egf(this));
    public final Lazy H = LazyKt.lazy(ugf.INSTANCE);
    public final Lazy O = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0013: RETURN  
                  (wrap: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1 : 0x0010: CONSTRUCTOR  (r1v0 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x000a: IGET  (r0v3 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x0006: INVOKE  (r0v2 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0002: INVOKE  (r0v1 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection : 0x0000: IGET  (r0v0 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection A[REMOVE]) = 
                  (r2v0 'this' com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2.this$0 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection)
                 type: STATIC call: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.c0(com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection):com.oplus.gallery.photo_page.viewmodel.PhotoViewModel)
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                  (wrap: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection : 0x000c: IGET  (r2v1 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection A[REMOVE]) = 
                  (r2v0 'this' com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2.this$0 com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection)
                 call: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow, com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes9.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                	... 15 more
                */
            /*
                this = this;
                com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r0 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.this
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.c0(r0)
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r0 = r0.f
                com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r2 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.this
                com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1 r1 = new com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2$invoke$$inlined$filter$1
                r1.<init>(r0, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$diffedFocusTargetIdFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy P = LazyKt.lazy(wgf.INSTANCE);
    public final Lazy Q = LazyKt.lazy(new c(this));
    public final Object S = new Object();
    public final thf U = new thf(this);
    public final Lazy V = LazyKt.lazy(new whf(this));
    public final Lazy W = LazyKt.lazy(dgf.INSTANCE);
    public final bgf X = new bgf(this);
    public final uhf Z = new uhf(this);
    public final shf a0 = new shf(this);

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f14417a;

        static {
            int[] iArr = new int[PhotoPagerSectionMode.values().length];
            try {
                iArr[PhotoPagerSectionMode.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPagerSectionMode.MULTIPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14417a = iArr;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearTransitionView] current status is not ready, No need to disappear";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$needVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[changeTransitionViewVisibility] needVisible:" + this.$needVisible;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        public static final b0 INSTANCE = new b0();

        public b0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearTransitionView] current page state is not IDLE, No need to disappear";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doDisappearTransitionView] do disappear TransitionView start";
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n*L\n1#1,432:1\n2120#2,31:433\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f14418a;
        public final /* synthetic */ PhotoContainerSection b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        public c0(PhotoPager photoPager, PhotoContainerSection photoContainerSection, boolean z, boolean z2) {
            this.f14418a = photoPager;
            this.b = photoContainerSection;
            this.c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            long j;
            qi8.d("setPageBackgroundDrawable_BLACK");
            PhotoContainerSection photoContainerSection = this.b;
            PhotoInputArgumentsViewModel.c value = PhotoContainerSection.c0(photoContainerSection).J().n.getValue();
            PhotoPager photoPager = null;
            if (value != null) {
                str = value.C;
            } else {
                str = null;
            }
            boolean areEqual = Intrinsics.areEqual(str, "camera");
            kg8.c("PhotoContainerSection", 3, new h0(areEqual));
            boolean z = this.c;
            if (!z || !areEqual) {
                photoContainerSection.E0(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK), null);
            }
            qi8.g();
            if (z) {
                j = 0;
            } else {
                boolean z2 = this.d;
                if (!z2 && bq4.e("feature_is_support_dealy_100_hide_seamless_transition", false, 4)) {
                    j = 100;
                } else if (!z2 || !bq4.e("feature_is_support_dealy_1500_hide_seamless_transition", false, 4)) {
                    j = 50;
                } else {
                    j = 1500;
                }
            }
            PhotoPager photoPager2 = photoContainerSection.f;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
            } else {
                photoPager = photoPager2;
            }
            photoPager.postOnAnimationDelayed(new i0(photoContainerSection), j);
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyScreenBrightness] isSupportBrightenUniformity=true, no need control brightness in photo page";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        public static final d0 INSTANCE = new d0();

        public d0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryToHideSeamlessTransition] hasSeamlessTransition is false";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PhotoContainerSection photoContainerSection) {
            super(0);
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifyScreenBrightness] isBrightnessEnhanceSupported: ");
            PhotoInputArgumentsViewModel.c value = PhotoContainerSection.c0(this.this$0).J().n.getValue();
            sb.append(value != null ? Boolean.valueOf(value.t) : null);
            return sb.toString();
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        public static final e0 INSTANCE = new e0();

        public e0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryToHideSeamlessTransition] isSeamlessTransitionAlreadyHided";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyScreenBrightness] is isMultiWindowOrFloatingWindow";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFirstFrameRendered;
        final /* synthetic */ boolean $isFrameRenderError;
        final /* synthetic */ boolean $isPhotoPagerVisible;
        final /* synthetic */ boolean $isSeamlessTransitionFinish;
        final /* synthetic */ boolean $isSupportPreviewRotate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            super(0);
            this.$isPhotoPagerVisible = z;
            this.$isFirstFrameRendered = z2;
            this.$isFrameRenderError = z3;
            this.$isSeamlessTransitionFinish = z4;
            this.$isSupportPreviewRotate = z5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryToHideSeamlessTransition] isPhotoPagerVisible=" + this.$isPhotoPagerVisible + " isFirstFrameRendered=" + this.$isFirstFrameRendered + " isFrameRenderError=" + this.$isFrameRenderError + " isSeamlessTransitionFinish=" + this.$isSeamlessTransitionFinish + " isSupportPreviewRotate=" + this.$isSupportPreviewRotate;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] skip, isBackHandled=true";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoPageManagementViewModel.FirstFrameRenderingStatus $renderingStatus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
            super(0);
            this.$renderingStatus = firstFrameRenderingStatus;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryToHideSeamlessTransition] go, renderingStatus=" + this.$renderingStatus;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBackPressed] force hiding SeamlessTransition";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFromCameraChain;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(boolean z) {
            super(0);
            this.$isFromCameraChain = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryToHideSeamlessTransition] isFromCameraChain: " + this.$isFromCameraChain;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ PanelContractEffectState $panelContractEffectState;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(PanelContractEffectState panelContractEffectState, PhotoContainerSection photoContainerSection) {
            super(0);
            this.$panelContractEffectState = panelContractEffectState;
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            PanelContractEffectState panelContractEffectState = this.$panelContractEffectState;
            boolean z = false;
            if (panelContractEffectState == PanelContractEffectState.EXPAND_EFFECT_STARTED || panelContractEffectState == PanelContractEffectState.COLLAPSE_EFFECT_STOPPED) {
                this.this$0.n0(false);
                View view = this.this$0.i;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                    view = null;
                }
                if (view.getVisibility() != 0) {
                    this.this$0.o0(false);
                }
            } else if (panelContractEffectState == PanelContractEffectState.COLLAPSE_EFFECT_STARTED && (PhotoContainerSection.c0(this.this$0).S().z.getValue() instanceof e.c)) {
                PhotoMenuSection s0 = this.this$0.s0();
                if (s0 != null && s0.o0().getFirst().booleanValue()) {
                    z = true;
                }
                if (z) {
                    this.this$0.P0();
                    this.this$0.N0();
                    return;
                }
                this.this$0.O0(true);
                PhotoContainerSection.M0(this.this$0);
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class i0 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ PhotoContainerSection f14419a;

        public i0(PhotoContainerSection photoContainerSection) {
            this.f14419a = photoContainerSection;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PhotoContainerSection photoContainerSection = this.f14419a;
            PhotoContainerSection.c0(photoContainerSection).S().H();
            photoContainerSection.D = true;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onInterceptBackPressed] camera seamless has not finish, skip onBackPressed";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPause";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class l<T> implements FlowCollector {

        /* renamed from: a */
        public final /* synthetic */ PhotoContainerSection f14420a;

        public l(PhotoContainerSection photoContainerSection) {
            this.f14420a = photoContainerSection;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x003e, code lost:
            if (r6 != false) goto L_0x0064;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0061, code lost:
            if (r6 != false) goto L_0x0064;
         */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                com.oplus.aiunit.vision.jj5 r6 = (com.oplus.aiunit.vision.jj5) r6
                com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r5 = r5.f14420a
                java.lang.Object r6 = r5.D()
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r6
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r6 = r6.S()
                androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.pagemanagement.e> r6 = r6.z
                java.lang.Object r6 = r6.getValue()
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.e r6 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.e) r6
                boolean r7 = r6 instanceof com.oplus.gallery.photo_page.viewmodel.pagemanagement.e.b
                java.lang.String r0 = "OPERATION_TYPE_ENTER"
                java.lang.String r1 = "OPERATION_TYPE_EXIT"
                java.lang.String r2 = "OPERATION_TYPE_SLIDE_DOWN"
                r3 = 0
                r4 = 1
                if (r7 == 0) goto L_0x0041
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.e$b r6 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.e.b) r6
                java.lang.String r7 = r6.e
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
                if (r7 != 0) goto L_0x003d
                java.lang.String r6 = r6.e
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r7 != 0) goto L_0x003d
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r6 == 0) goto L_0x003b
                goto L_0x003d
            L_0x003b:
                r6 = r3
                goto L_0x003e
            L_0x003d:
                r6 = r4
            L_0x003e:
                if (r6 != 0) goto L_0x0064
                goto L_0x0063
            L_0x0041:
                boolean r7 = r6 instanceof com.oplus.gallery.photo_page.viewmodel.pagemanagement.e.c
                if (r7 == 0) goto L_0x0063
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.e$c r6 = (com.oplus.gallery.photo_page.viewmodel.pagemanagement.e.c) r6
                java.lang.String r7 = r6.c
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
                if (r7 != 0) goto L_0x0060
                java.lang.String r6 = r6.c
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r7 != 0) goto L_0x0060
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r6 == 0) goto L_0x005e
                goto L_0x0060
            L_0x005e:
                r6 = r3
                goto L_0x0061
            L_0x0060:
                r6 = r4
            L_0x0061:
                if (r6 != 0) goto L_0x0064
            L_0x0063:
                r3 = r4
            L_0x0064:
                if (r3 == 0) goto L_0x0077
                java.lang.Object r6 = r5.D()
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r6 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r6
                com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r6 = r6.S()
                com.oplus.aiunit.vision.klg r5 = r5.i0()
                r6.E(r5)
            L_0x0077:
                kotlin.Lazy r5 = com.oplus.aiunit.vision.nj1.f7615a
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.l.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class m<T> implements FlowCollector {

        /* renamed from: a */
        public final /* synthetic */ PhotoContainerSection f14421a;

        public m(PhotoContainerSection photoContainerSection) {
            this.f14421a = photoContainerSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            int i;
            klg klg = (klg) obj;
            PhotoContainerSection photoContainerSection = this.f14421a;
            Integer value = PhotoContainerSection.c0(photoContainerSection).I().o.getValue();
            if ((value != null && value.intValue() == 0) || photoContainerSection.x0()) {
                klg value2 = photoContainerSection.D().S().f.b.getValue();
                View view = photoContainerSection.e;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                    view = null;
                }
                Drawable background = view.getBackground();
                boolean I0 = photoContainerSection.I0();
                if (I0) {
                    i = value2.b;
                } else {
                    i = klg.j.b;
                }
                int color = photoContainerSection.D().getContext().getColor(i);
                if (background instanceof PhotoBackgroundDrawable) {
                    PhotoBackgroundDrawable photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
                    if (color == photoBackgroundDrawable.getForegroundColor()) {
                        kg8.c("PhotoContainerSection", 3, xhf.INSTANCE);
                        photoContainerSection.G0();
                        return Unit.INSTANCE;
                    }
                    photoBackgroundDrawable.setForegroundColor(color);
                    photoBackgroundDrawable.setColor(0);
                } else {
                    View view2 = photoContainerSection.e;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                        view2 = null;
                    }
                    PhotoBackgroundDrawable photoBackgroundDrawable2 = new PhotoBackgroundDrawable(color, 0.0f, 2, null);
                    photoBackgroundDrawable2.setForegroundAlpha(1.0f);
                    view2.setBackground(photoBackgroundDrawable2);
                }
                kg8.c("PhotoContainerSection", 3, new yhf(value2, I0));
                photoContainerSection.G0();
                return Unit.INSTANCE;
            }
            kg8.c("PhotoContainerSection", 3, new f(klg));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(PhotoContainerSection photoContainerSection) {
            super(1);
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            COUISpringAnimation cOUISpringAnimation = this.this$0.u;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recoverDefaultScreenBrightnessIfNeeded] isSupportBrightenUniformity=true, no need control brightness in photo page";
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isFinishing;
        final /* synthetic */ boolean $isKeyHome;
        final /* synthetic */ boolean $isTransferToInternalPage;
        final /* synthetic */ boolean $shouldKeepBrightnessWhenDestroy;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z, boolean z2, boolean z3, boolean z4) {
            super(0);
            this.$isFinishing = z;
            this.$isTransferToInternalPage = z2;
            this.$shouldKeepBrightnessWhenDestroy = z3;
            this.$isKeyHome = z4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "recoverDefaultScreenBrightnessIfNeeded:finishing = " + this.$isFinishing + ",InternalPage=" + this.$isTransferToInternalPage + ",keep=" + this.$shouldKeepBrightnessWhenDestroy + ",isKeyHome=" + this.$isKeyHome;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<Boolean> {
        final /* synthetic */ boolean $shouldIgnore;

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;
            final /* synthetic */ boolean $shouldIgnore;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2) {
                super(0);
                this.$it = z;
                this.$shouldIgnore = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[recoverScreenBrightenUniformityIfNeed] shouldDoNothing=" + this.$it + " shouldIgnore=" + this.$shouldIgnore;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z) {
            super(0);
            this.$shouldIgnore = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(this.$shouldIgnore);
            kg8.c("PhotoContainerSection", 3, new a(valueOf.booleanValue(), this.$shouldIgnore));
            return valueOf;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<Boolean> {
        final /* synthetic */ boolean $isFromCameraChain;
        final /* synthetic */ boolean $shouldIgnore;

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $it;
            final /* synthetic */ boolean $shouldIgnore;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2) {
                super(0);
                this.$it = z;
                this.$shouldIgnore = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[recoverScreenBrightenUniformityIfNeed] shouldKeep=" + this.$it + "  shouldIgnore=" + this.$shouldIgnore;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z, boolean z2) {
            super(0);
            this.$isFromCameraChain = z;
            this.$shouldIgnore = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean valueOf = Boolean.valueOf(this.$isFromCameraChain && this.$shouldIgnore);
            kg8.c("PhotoContainerSection", 3, new a(valueOf.booleanValue(), this.$shouldIgnore));
            return valueOf;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PhotoContainerSection this$0;

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isFinishing;
            final /* synthetic */ boolean $isTransferToInternalPage;
            final /* synthetic */ boolean $it;
            final /* synthetic */ boolean $shouldKeepBrightnessWhenDestroy;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3, boolean z4) {
                super(0);
                this.$it = z;
                this.$isTransferToInternalPage = z2;
                this.$isFinishing = z3;
                this.$shouldKeepBrightnessWhenDestroy = z4;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[recoverScreenBrightenUniformityIfNeed] shouldReset=" + this.$it + " isTransferToInternalPage=" + this.$isTransferToInternalPage + " isFinishing=" + this.$isFinishing + " shouldKeepBrightnessWhenDestroy=" + this.$shouldKeepBrightnessWhenDestroy;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(PhotoContainerSection photoContainerSection) {
            super(0);
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            FragmentActivity activity = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity();
            boolean z = true;
            boolean z2 = activity != null && activity.isFinishing();
            PhotoPageManagementViewModel.JumpablePage value = PhotoContainerSection.c0(this.this$0).S().h.getValue();
            boolean z3 = value != null && value.isInternalPage();
            PhotoInputArgumentsViewModel.c value2 = PhotoContainerSection.c0(this.this$0).J().n.getValue();
            boolean z4 = value2 != null && value2.i;
            if (z2 && !z3 && z4) {
                z = false;
            }
            Boolean valueOf = Boolean.valueOf(z);
            kg8.c("PhotoContainerSection", 3, new a(valueOf.booleanValue(), z3, z2, z4));
            return valueOf;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class t implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f14422a;

        public t(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14422a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14422a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14422a;
        }

        public final int hashCode() {
            return this.f14422a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14422a.invoke(obj);
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$setWindowTransparent$1", f = "PhotoContainerSection.kt", i = {}, l = {2323}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $delayTime;
        final /* synthetic */ boolean $isWindowTransparent;
        int label;
        final /* synthetic */ PhotoContainerSection this$0;

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PhotoContainerSection.setTranslucent";
            }
        }

        /* compiled from: PhotoContainerSection.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ boolean $isWindowTransparent;
            final /* synthetic */ PhotoContainerSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(PhotoContainerSection photoContainerSection, boolean z) {
                super(0);
                this.this$0 = photoContainerSection;
                this.$isWindowTransparent = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                FragmentActivity activity = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity();
                if (activity != null) {
                    activity.setTranslucent(this.$isWindowTransparent);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(Long l, PhotoContainerSection photoContainerSection, boolean z, Continuation<? super u> continuation) {
            super(2, continuation);
            this.$delayTime = l;
            this.this$0 = photoContainerSection;
            this.$isWindowTransparent = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.$delayTime, this.this$0, this.$isWindowTransparent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Long l = this.$delayTime;
                if (l != null) {
                    long longValue = l.longValue();
                    this.label = 1;
                    if (DelayKt.delay(longValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qi8.c(a.INSTANCE, new b(this.this$0, this.$isWindowTransparent));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isImmersive;
        final /* synthetic */ boolean $isNotHalfImmersive;
        final /* synthetic */ boolean $isSupportLightTheme;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$isSupportLightTheme = z;
            this.$isNotHalfImmersive = z2;
            this.$isImmersive = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldShowLightBg] isLightMode=" + this.$isSupportLightTheme + ", isNotHalfImmersive=" + this.$isNotHalfImmersive + ",isImmersive=" + this.$isImmersive;
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function0<Unit> $onEnd;
        final /* synthetic */ View $this_show;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(View view, Function0<Unit> function0, PhotoContainerSection photoContainerSection) {
            super(1);
            this.$this_show = view;
            this.$onEnd = function0;
            this.this$0 = photoContainerSection;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$this_show.setVisibility(0);
            Function0<Unit> function0 = this.$onEnd;
            if (function0 != null) {
                function0.invoke();
            }
            this.this$0.r.remove(this.$this_show);
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function2<COUISpringAnimation, Float, Unit> {
        final /* synthetic */ Function0<Unit> $onUpdate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(Function0<Unit> function0) {
            super(2);
            this.$onUpdate = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(COUISpringAnimation cOUISpringAnimation, Float f) {
            invoke(cOUISpringAnimation, f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(COUISpringAnimation cOUISpringAnimation, float f) {
            Function0<Unit> function0 = this.$onUpdate;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $needDelayShow;
        final /* synthetic */ PhotoContainerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(PhotoContainerSection photoContainerSection, boolean z) {
            super(0);
            this.this$0 = photoContainerSection;
            this.$needDelayShow = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (PhotoContainerSection.a0(this.this$0)) {
                this.this$0.getClass();
            }
        }
    }

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryDisappearTransitionView] target is not focused, No need to disappear";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoContainerSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.z = LazyKt.lazy(new djf(aoj, this));
        this.Y = LazyKt.lazy(new cgf(aoj));
    }

    public static void D0(PhotoContainerSection photoContainerSection, PhotoPageTransitionManager.TransitionType transitionType, Rect rect, String str, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, int i2) {
        if ((i2 & 2) != 0) {
            rect = null;
        }
        if ((i2 & 8) != 0) {
            str = "";
        }
        photoContainerSection.getClass();
        Intrinsics.checkNotNullParameter(transitionType, "transitionType");
        Intrinsics.checkNotNullParameter(str, "trackActionData");
        Intrinsics.checkNotNullParameter(exitTransitionFromType, "exitTransitionFromType");
        kg8.i("PhotoContainerSection", new vhf(transitionType, exitTransitionFromType, rect, null), 2);
        ppa.a(photoContainerSection.D().a0(), 0, null, "ACTION_FINISH", str, null, null, 51);
        ((PhotoPageTransitionManager) photoContainerSection.z.getValue()).f(transitionType, exitTransitionFromType, rect, null);
    }

    public static /* synthetic */ void L0(PhotoContainerSection photoContainerSection, View view, e.d dVar, boolean z2, Function0 function0, Function0 function02, Function0 function03, int i2) {
        Function0 function04;
        Function0 function05;
        Function0 function06;
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            function04 = null;
        } else {
            function04 = function0;
        }
        if ((i2 & 8) != 0) {
            function05 = null;
        } else {
            function05 = function02;
        }
        if ((i2 & 16) != 0) {
            function06 = null;
        } else {
            function06 = function03;
        }
        photoContainerSection.K0(view, dVar, z2, function04, function05, function06);
    }

    public static void M0(PhotoContainerSection photoContainerSection) {
        photoContainerSection.getClass();
        qi8.b("PhotoContainerSection.showBottomBlurView", new aif(photoContainerSection, true));
    }

    public static final boolean a0(PhotoContainerSection photoContainerSection) {
        boolean z2;
        boolean z3;
        boolean z4;
        PhotoMenuSection s0 = photoContainerSection.s0();
        if (s0 == null || s0.o0().getFirst().booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            if (photoContainerSection.D().I().t.getValue() == null || photoContainerSection.D().I().t.getValue() == PanelContractEffectState.COLLAPSE_EFFECT_STARTED) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                PhotoItemViewData f2 = e7j.f(photoContainerSection.D().H());
                if (f2 == null || !f2.n()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    PhotoInputArgumentsViewModel J = photoContainerSection.D().J();
                    J.getClass();
                    if (!Intrinsics.areEqual("com.coloros.gallery.action.INNER_ALBUM", new Intent(J.o).getAction())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void b0(PhotoContainerSection photoContainerSection) {
        synchronized (photoContainerSection.S) {
            if (photoContainerSection.R) {
                kg8.c("PhotoContainerSection", 3, hgf.INSTANCE);
                photoContainerSection.R = false;
                PhotoPager photoPager = photoContainerSection.f;
                PhotoPager photoPager2 = null;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPager.i();
                PhotoPagerSection t0 = photoContainerSection.t0();
                if (t0 != null) {
                    t0.D0(photoContainerSection.U);
                }
                PhotoPager photoPager3 = photoContainerSection.f;
                if (photoPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager2 = photoPager3;
                }
                photoPager2.removeCallbacks((Runnable) photoContainerSection.V.getValue());
            }
        }
    }

    public static final /* synthetic */ PhotoViewModel c0(PhotoContainerSection photoContainerSection) {
        return photoContainerSection.D();
    }

    public static final void d0(PhotoContainerSection photoContainerSection) {
        boolean z2;
        if (photoContainerSection.D().S().s.getValue() == null) {
            kg8.i("PhotoContainerSection", xgf.INSTANCE, 2);
            return;
        }
        fvm value = photoContainerSection.D().S().S.getValue();
        if (value == null) {
            kg8.i("PhotoContainerSection", fhf.INSTANCE, 2);
            return;
        }
        Drawable drawable = value.c;
        if (drawable == null) {
            kg8.i("PhotoContainerSection", ehf.INSTANCE, 2);
            return;
        }
        if (drawable instanceof ColorDrawable) {
            kg8.i("PhotoContainerSection", ygf.INSTANCE, 2);
        }
        PhotoInputArgumentsViewModel.c value2 = photoContainerSection.D().J().n.getValue();
        boolean z3 = true;
        if (value2 == null || !value2.K) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            InvokeFrom value3 = photoContainerSection.D().J().e.getValue();
            if (value3 == null || value3.d) {
                z3 = false;
            }
            if (z3) {
                kg8.i("PhotoContainerSection", zgf.INSTANCE, 2);
                return;
            }
        }
        View view = photoContainerSection.e;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view = null;
        }
        int width = view.getWidth();
        View view3 = photoContainerSection.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view3 = null;
        }
        Size size = new Size(width, view3.getHeight());
        View view4 = photoContainerSection.e;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view4 = null;
        }
        if (view4.getWidth() > 0) {
            View view5 = photoContainerSection.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                view5 = null;
            }
            if (view5.getHeight() > 0) {
                kg8.i("PhotoContainerSection", new ahf(value), 2);
                ((PhotoPageTransitionManager) photoContainerSection.z.getValue()).e(new bhf(photoContainerSection, value, size), drawable);
                return;
            }
        }
        View view6 = photoContainerSection.e;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
        } else {
            view2 = view6;
        }
        view2.addOnLayoutChangeListener(new dhf(photoContainerSection));
    }

    public static final void e0(PhotoContainerSection photoContainerSection) {
        Activity activity;
        View decorView;
        View decorView2;
        cla<PageArch, PageViewModel> cla = photoContainerSection.f13946a;
        boolean z2 = true;
        if (((PhotoFragment) cla.w1()).D3()) {
            photoContainerSection.Y().R1();
            PhotoFragment Y = photoContainerSection.Y();
            y3o y3o = (y3o) photoContainerSection.B.getValue();
            SystemBarController.Impl impl = Y.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "animateNaviBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                Context context = window.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                if (activity == null || !activity.isInMultiWindowMode()) {
                    z2 = false;
                }
                if (z2) {
                    UILog.b(systemBarController.c, "animateNaviBar. isInMultiWindowMode, skip");
                } else {
                    WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                    Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
                    if (y3o != null) {
                        kg8.e("SystemBarController", "[animateNaviBar] showNaviBar == " + y3o.f11959a, null);
                        kg8.e("SystemBarController", "[showOrHideNaviBar] visible=" + impl.b(), null);
                        SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable = new SystemBarController.Impl.WindowInsetsAnimationRunnable(impl, insetsController, y3o);
                        Window window2 = systemBarController.f14020a;
                        if (!(window2 == null || (decorView2 = window2.getDecorView()) == null)) {
                            decorView2.removeCallbacks(impl.f14021a);
                        }
                        impl.f14021a = windowInsetsAnimationRunnable;
                        Window window3 = systemBarController.f14020a;
                        if (!(window3 == null || (decorView = window3.getDecorView()) == null)) {
                            decorView.postDelayed(impl.f14021a, 200);
                        }
                    }
                }
            }
        } else {
            photoContainerSection.Y().t();
            if (!((PhotoFragment) cla.w1()).isLandscape() || !((PhotoFragment) cla.w1()).W()) {
                z2 = false;
            }
            photoContainerSection.j0(z2);
        }
        photoContainerSection.Y().P1(2);
    }

    public static final void f0(PhotoContainerSection photoContainerSection) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!photoContainerSection.E) {
            PhotoInputArgumentsViewModel.c value = photoContainerSection.D().J().n.getValue();
            boolean z6 = false;
            if (value != null) {
                z2 = value.l;
            } else {
                z2 = false;
            }
            if (!z2) {
                kg8.i("PhotoContainerSection", fjf.INSTANCE, 2);
                photoContainerSection.E = true;
                return;
            }
            PhotoPageManagementViewModel.FirstFrameRenderingStatus value2 = photoContainerSection.D().S().O.getValue();
            PhotoPager photoPager = null;
            if (value2 == null) {
                kg8.K("PhotoContainerSection", "[tryToHideIntegrationUITransition] renderingStatus is null", null);
                return;
            }
            PhotoPager photoPager2 = photoContainerSection.f;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager2 = null;
            }
            if (photoPager2.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 || Intrinsics.areEqual(photoContainerSection.D().S().u.getValue(), Boolean.TRUE)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (value2.isContentReady() || value2.isThumbnailReady()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && z4) {
                z6 = true;
            }
            kg8.i("PhotoContainerSection", new gjf(z6, z4, z5, value2), 2);
            if (z6) {
                PhotoPager photoPager3 = photoContainerSection.f;
                if (photoPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager3;
                }
                OneShotPreDrawListener.add(photoPager, new ejf(photoPager, photoContainerSection));
                photoContainerSection.E = true;
            }
        }
    }

    public static final void g0(PhotoContainerSection photoContainerSection, View view) {
        boolean z2;
        PhotoMenuSection s0 = photoContainerSection.s0();
        if (s0 == null || s0.o0().getFirst().booleanValue()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            int i2 = photoContainerSection.D().S().f.b.getValue().c.k;
        }
    }

    public static final void h0(PhotoContainerSection photoContainerSection) {
        photoContainerSection.getClass();
        qi8.b("PhotoContainerSection.updateBottomBlurViewLayout", new hjf(photoContainerSection));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: com.oplus.aiunit.vision.k6f */
    /* JADX WARN: Multi-variable type inference failed */
    public static void u0(PhotoContainerSection photoContainerSection, View view, e.d dVar, boolean z2, Function0 function0, Function0 function02, Function2 function2, int i2) {
        int i3;
        Function0 function03;
        Function0 function04;
        Object obj;
        boolean z3 = false;
        if ((i2 & 2) != 0) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        if ((i2 & 4) == 0) {
            z3 = z2;
        }
        Function2 function22 = null;
        if ((i2 & 8) != 0) {
            function03 = null;
        } else {
            function03 = function0;
        }
        if ((i2 & 16) != 0) {
            function04 = null;
        } else {
            function04 = function02;
        }
        if ((i2 & 32) == 0) {
            function22 = function2;
        }
        LinkedHashMap linkedHashMap = photoContainerSection.r;
        k6f k6f = (k6f) linkedHashMap.get(view);
        if (k6f != null) {
            k6f.a();
        }
        Object obj2 = linkedHashMap.get(view);
        if (obj2 == null) {
            if (z3) {
                obj = new PhotoRenderAlphaSpringAnimation(view);
            } else {
                obj = new qmf(view);
            }
            obj2 = obj;
            linkedHashMap.put(view, obj2);
        }
        ((k6f) obj2).b(dVar.f14638a, dVar.b, function03, new kgf(view, i3, function04, photoContainerSection), new lgf(function22));
    }

    public final void A0(e.c cVar) {
        boolean z2;
        G0();
        if (!brf.j(D().I())) {
            View view = this.i;
            ViewGroup viewGroup = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                view = null;
            }
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            }
            boolean z3 = false;
            if (viewGroup != null) {
                if (viewGroup.getChildCount() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = true;
                }
            }
            if (z3) {
                PhotoMenuSection s0 = s0();
                if (s0 != null) {
                    bif bif = new bif(this, cVar);
                    Intrinsics.checkNotNullParameter(bif, "func");
                    m1h j0 = s0.j0();
                    j0.getClass();
                    Intrinsics.checkNotNullParameter(bif, TrackHelper.KEY_ACTION_NAME);
                    j0.u.add(bif);
                }
            } else {
                qi8.b("PhotoContainerSection.showDecoration.top", new cif(this, cVar));
            }
        }
        qi8.b("PhotoContainerSection.showDecoration.bottom", new dif(this, cVar));
        S0();
    }

    public final void B0(boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        boolean z6 = true;
        if (value == null || !value.u) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            kg8.i("PhotoContainerSection", o.INSTANCE, 2);
            return;
        }
        PhotoPageManagementViewModel.JumpablePage value2 = D().S().h.getValue();
        if (value2 == null || !value2.isInternalPage()) {
            z4 = false;
        } else {
            z4 = true;
        }
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity == null || !activity.isFinishing()) {
            z5 = false;
        } else {
            z5 = true;
        }
        PhotoInputArgumentsViewModel.c value3 = D().J().n.getValue();
        if (value3 == null || !value3.i) {
            z6 = false;
        }
        kg8.i("PhotoContainerSection", new p(z5, z4, z6, z2), 2);
        if (!z5 || z4 || !z6 || z2) {
            D().S().C(IScreen.ClearBrightnessMode.RESET);
            this.n = false;
            return;
        }
        D().S().C(IScreen.ClearBrightnessMode.CLEAR);
    }

    public final void C0() {
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        IScreen.IBrightenUniformityOperator.DetachOperate detachOperate;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        boolean areEqual = Intrinsics.areEqual(str, "camera");
        PhotoPageManagementViewModel.JumpablePage value2 = D().S().h.getValue();
        boolean z7 = true;
        if (value2 == null || !value2.isEditorPage()) {
            z2 = false;
        } else {
            z2 = true;
        }
        PhotoPageManagementViewModel.JumpablePage value3 = D().S().h.getValue();
        if (value3 == null || !value3.isMoveToPage()) {
            z3 = false;
        } else {
            z3 = true;
        }
        PhotoPageManagementViewModel.JumpablePage value4 = D().S().h.getValue();
        if (value4 == null || !value4.isSynthesisGifPage()) {
            z4 = false;
        } else {
            z4 = true;
        }
        PhotoPageManagementViewModel.JumpablePage value5 = D().S().h.getValue();
        if (value5 == null || !value5.isCShotPage()) {
            z5 = false;
        } else {
            z5 = true;
        }
        PhotoPageManagementViewModel.JumpablePage value6 = D().S().h.getValue();
        if (value6 == null || !value6.isInternalSharePage()) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!z2 && !z3 && !z4 && !z5 && !z6) {
            z7 = false;
        }
        r rVar = new r(areEqual, z7);
        q qVar = new q(z7);
        s sVar = new s(this);
        IScreen.IBrightenUniformityOperator q0 = q0();
        if (q0 != null) {
            if (rVar.invoke().booleanValue()) {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.KEEP;
            } else if (qVar.invoke().booleanValue()) {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.DO_NOTHING;
            } else if (sVar.invoke().booleanValue()) {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.RESET;
            } else {
                detachOperate = IScreen.IBrightenUniformityOperator.DetachOperate.CLEAR;
            }
            q0.c(detachOperate);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        int i2;
        boolean z2;
        Display display;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        PhotoPageManagementViewModel S = D().S();
        Context B = B();
        if (B == null || (display = B.getDisplay()) == null) {
            i2 = 0;
        } else {
            i2 = display.getRotation();
        }
        MutableLiveData<Integer> mutableLiveData = S.n;
        Integer value = mutableLiveData.getValue();
        if (value == null || i2 != value.intValue()) {
            bd2.f(mutableLiveData, Integer.valueOf(i2));
        }
        D().S().D(bVar.f14055a.f14056a.intValue(), bVar.b.f14056a.intValue());
        PhotoInputArgumentsViewModel.c value2 = D().J().n.getValue();
        boolean z3 = true;
        if (value2 == null || !value2.u) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.i("PhotoContainerSection", ijf.INSTANCE, 2);
        } else {
            PhotoInputArgumentsViewModel.c value3 = D().J().n.getValue();
            if (value3 == null || value3.t) {
                z3 = false;
            }
            if (z3) {
                kg8.i("PhotoContainerSection", jjf.INSTANCE, 2);
            } else {
                cla<PageArch, PageViewModel> cla = this.f13946a;
                boolean o1 = ((PhotoFragment) cla.w1()).o1();
                boolean i22 = ((PhotoFragment) cla.w1()).i2();
                kg8.i("PhotoContainerSection", new kjf(o1, i22, this), 2);
                if (o1 || i22) {
                    if (this.n) {
                        kg8.i("PhotoContainerSection", ljf.INSTANCE, 2);
                        D().S().C(IScreen.ClearBrightnessMode.RESET);
                        this.n = false;
                    }
                } else if (!this.n) {
                    kg8.i("PhotoContainerSection", mjf.INSTANCE, 2);
                    y0();
                }
            }
        }
        G0();
        z0(D().I().t.getValue());
        D().S().E(i0());
    }

    public final void E0(Drawable drawable, Boolean bool) {
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view = null;
        }
        view.setBackground(drawable);
        if (bool != null) {
            bool.booleanValue();
            FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
            if (activity != null) {
                activity.setTranslucent(bool.booleanValue());
            }
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public boolean F(boolean z2) {
        if (z2) {
            kg8.u("PhotoContainerSection", null, g.INSTANCE, 2);
            return false;
        }
        if (this.T) {
            Y().Q1();
        }
        cla<PageArch, PageViewModel> cla = this.f13946a;
        if (Intrinsics.areEqual(((PhotoViewModel) cla.B0()).S().G, "TRANSITION_ENTERING")) {
            kg8.b("PhotoContainerSection", 3, "[onBackPressed] isPreTransitionEntering..");
            ((PhotoViewModel) cla.B0()).S().J("TRANSITION_DO_EXIT_WHEN_ENTER");
            PhotoExitExecutor.b((PhotoExitExecutor) ((PhotoFragment) cla.w1()).j0.getValue());
            return true;
        }
        Boolean value = D().S().E.getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        if (!value.booleanValue()) {
            kg8.u("PhotoContainerSection", null, h.INSTANCE, 2);
            R0(PhotoPageManagementViewModel.FirstFrameRenderingStatus.ERROR);
        }
        ((PhotoViewModel) cla.B0()).S().F();
        D0(this, PhotoPageTransitionManager.TransitionType.AUTO_TRANSITION, r0(), "back_pressed", PhotoPageTransitionManager.ExitTransitionFromType.TYPE_BACK_KEY, 4);
        return true;
    }

    public final void F0(boolean z2, Long l2) {
        Job job = this.s;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.s = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.h(Dispatchers.INSTANCE), null, new u(l2, this, z2, null), 2, null);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void G(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.e value = ((PhotoViewModel) this.f13946a.B0()).S().z.getValue();
        boolean z2 = false;
        if (value != null && value.f14636a) {
            z2 = true;
        }
        if ((!z2 || Intrinsics.areEqual(D().I().l.getValue(), Boolean.TRUE)) && Intrinsics.areEqual(D().I().l.getValue(), Boolean.TRUE)) {
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                view = null;
            }
            if (view.getVisibility() != 0) {
                o0(true);
            }
            n0(true);
        }
    }

    public final void G0() {
        qi8.b("PhotoContainerSection-fun.setupSystemBar", new zhf(this));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        String str;
        boolean z2;
        D().S().y.observe(this, new t(new pif(this)));
        D().S().x.observe(this, new t(new tif(this)));
        u38.a((Flow) this.G.getValue(), this, new uif(this));
        u38.a((Flow) this.O.getValue(), this, new xif(this));
        D().S().s.observe(this, new t(new yif(this)));
        D().S().S.observe(this, new t(new zif(this)));
        D().S().t.observe(this, new t(new ajf(this)));
        D().S().B.observe(this, new t(new bjf(this)));
        D().S().z.observe(this, new t(new cjf(this)));
        D().J().n.observe(this, new t(new eif(this)));
        D().S().O.observe(this, new t(new fif(this)));
        D().S().u.observe(this, new t(new gif(this)));
        D().S().Q.observe(this, new t(new hif(this)));
        D().S().C.observe(this, new t(new iif(this)));
        D().U().h.observe(this, new t(new jif(this)));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new lif(this, null), 3, null);
        D().L().T.observe(this, new t(new mif(this)));
        D().L().S.observe(this, new t(new nif(this)));
        D().S().b0.observe(this, new t(new oif(this)));
        u38.a(D().S().c0, this, new qif(this));
        D().S().a0.observe(this, new t(new rif(this)));
        D().M().h.observe(this, new t(new sif(this)));
        ((a) this.W.getValue()).b.observe(this, new t(new e(this)));
        D().I().t.observe(this, new t(new phf(this)));
        D().I().p.observe(this, new t(new qhf(this)));
        cla<PageArch, PageViewModel> cla = this.f13946a;
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        if (activity != null) {
            AppUiResponder.b k2 = ((PhotoFragment) cla.w1()).k();
            D().S().D(k2.f14055a.f14056a.intValue(), k2.b.f14056a.intValue());
            sig h2 = D().P().h();
            x5a j6 = h2.j6();
            if (j6 != null) {
                MutableLiveData<Boolean> mutableLiveData = h2.d;
                if (!j6.w5() || !h2.c) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                bd2.f(mutableLiveData, Boolean.valueOf(z2));
            } else {
                if (h2.k() == null) {
                    str = "ability is null";
                } else {
                    str = "channel is null";
                }
                kg8.b("PhotoPageCastingManager", 3, "createCastingChannel, error: ".concat(str));
            }
            h2.g.postValue(h2.c());
            PhotoPageManagementViewModel S = D().S();
            S.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            jlg jlg = (jlg) S.i0.getValue();
            jlg.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            hlg hlg = new hlg(jlg);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(hlg, "onSplitUsabilityChanged");
            jlg.b = new com.oplus.gallery.foundation.ui.split.a(activity, hlg);
            PhotoReactiveFoldViewModel W = D().W();
            W.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!((Boolean) W.f.getValue()).booleanValue()) {
                kg8.i("PhotoReactiveFoldViewModel", jtg.INSTANCE, 2);
            } else {
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(W, tfj.i(Dispatchers.INSTANCE), null, new com.oplus.gallery.photo_page.viewmodel.reactivefold.c(W, activity, null), 2, null);
            }
        }
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (!(value == null || value.m == null)) {
            x4b.f11966a.set(false);
        }
        this.T = Y().d.f14017a.b.b();
    }

    public final boolean H0(String str, boolean z2) {
        if (((Boolean) this.Y.getValue()).booleanValue() && z2 && Intrinsics.areEqual(str, "OPERATION_TYPE_ENTER")) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public void I() {
        c7a c7a;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        Window h2 = ((PhotoFragment) cla.w1()).h2();
        if (!(h2 == null || (c7a = this.q) == null)) {
            c7a.g3(h2, false);
        }
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        if (activity != null) {
            nig P = D().P();
            P.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            sig h3 = P.h();
            x5a j6 = h3.j6();
            if (j6 != null) {
                j6.close();
            }
            q5a k2 = h3.k();
            if (k2 != null) {
                k2.close();
            }
            s73 c2 = h3.c();
            AVController.PlaybackState playbackState = AVController.PlaybackState.IDLE;
            c2.getClass();
            s73.e(playbackState);
            PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
            if (value != null && Intrinsics.areEqual(value.C, "camera") && !value.l) {
                activity.getContentResolver().unregisterContentObserver((ContentObserver) this.Q.getValue());
            }
        }
        c7a c7a2 = this.q;
        if (c7a2 != null) {
            c7a2.close();
        }
        this.q = null;
        this.r.clear();
        PhotoInputArgumentsViewModel.c value2 = D().J().n.getValue();
        if (value2 != null && value2.m != null) {
            x4b.f11966a.set(false);
        }
    }

    public final boolean I0() {
        boolean z2;
        boolean z3;
        Pair<Boolean, Boolean> pair;
        boolean z4;
        boolean z5;
        llg llg = D().S().f;
        boolean isNightMode = COUIDarkModeUtil.isNightMode(llg.f6827a.getContext());
        if (llg.c) {
            z2 = false;
        } else {
            z2 = bq4.e("feature_is_support_photo_page_light_theme", false, 6);
        }
        if (!z2 || isNightMode) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            return false;
        }
        PhotoMenuSection s0 = s0();
        if (s0 != null) {
            pair = s0.o0();
        } else {
            Boolean bool = Boolean.FALSE;
            pair = new Pair<>(bool, bool);
        }
        if (pair.getFirst().booleanValue() || pair.getSecond().booleanValue()) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4 || ((z5 = D().S().z.getValue() instanceof e.b))) {
            return false;
        }
        kg8.c("PhotoContainerSection", 3, new v(z3, z4, z5));
        return true;
    }

    public final boolean J0(View view, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean i2 = zln.i(view);
        k6f k6f = (k6f) this.r.get(view);
        if (k6f != null) {
            z3 = k6f.f();
        } else {
            z3 = false;
        }
        if (k6f != null) {
            z4 = k6f.e();
        } else {
            z4 = false;
        }
        if (z3 || z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z2 != i2 || z5) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean K() {
        boolean z2;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value == null || !value.j) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || Intrinsics.areEqual(D().S().Q.getValue(), Boolean.TRUE)) {
            return false;
        }
        kg8.P("PhotoContainerSection", null, j.INSTANCE, 2);
        return true;
    }

    public final void K0(View view, e.d dVar, boolean z2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        LinkedHashMap linkedHashMap = this.r;
        k6f k6f = (k6f) linkedHashMap.get(view);
        if (k6f != null) {
            k6f.a();
        }
        view.setVisibility(0);
        Object obj = linkedHashMap.get(view);
        if (obj == null) {
            if (z2) {
                obj = new PhotoRenderAlphaSpringAnimation(view);
            } else {
                obj = new qmf(view);
            }
            linkedHashMap.put(view, obj);
        }
        k6f.h((k6f) obj, dVar.f14638a, dVar.b, function0, new w(view, function02, this), new x(function03), 0.0f, 32);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        String str;
        boolean z2;
        kg8.i("PhotoContainerSection", k.INSTANCE, 2);
        FragmentActivity activity = ((PhotoFragment) this.f13946a.w1()).getActivity();
        if (activity != null) {
            D().P().getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
        }
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.z.getValue();
        if (photoPageTransitionManager.f != PhotoPageTransitionManager.a.EXIT_RUNNING) {
            kg8.i("PhotoPageTransitionManager", zlg.INSTANCE, 2);
        } else {
            kg8.i("PhotoPageTransitionManager", amg.INSTANCE, 2);
            photoPageTransitionManager.f(PhotoPageTransitionManager.TransitionType.AUTO_TRANSITION, PhotoPageTransitionManager.ExitTransitionFromType.TYPE_BACK_KEY, null, null);
        }
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "camera") || !((Boolean) this.H.getValue()).booleanValue()) {
            C0();
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new njf(this, null), 2, null);
        }
        if (!this.t && D().S().p0) {
            PhotoInputArgumentsViewModel.c value2 = D().J().n.getValue();
            if (value2 == null || !value2.o) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                F0(false, null);
                this.t = true;
            }
        }
    }

    public final void N0() {
        if (!this.k) {
            Integer value = D().L().S.getValue();
            if (value != null) {
                value.intValue();
            }
            this.k = true;
        }
        View view = this.m;
        if (view != null) {
            L0(this, view, e.c.d.b.f14637a, false, null, null, null, 30);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void O(int i2, int i3, Intent intent) {
        Object obj;
        String str;
        Boolean bool;
        long j2;
        Rect rect;
        Bitmap bitmap;
        ITransBitmap asInterface;
        PhotoClipBoundTransitionView photoClipBoundTransitionView = null;
        try {
            Result.Companion companion = Result.Companion;
            IBinder a2 = p7b.a(intent, "transition_thumbnail");
            if (a2 == null || (asInterface = ITransBitmap.Stub.asInterface(a2)) == null) {
                bitmap = null;
            } else {
                bitmap = asInterface.getBitmap();
            }
            obj = Result.m99constructorimpl(bitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.P("PhotoContainerSection", null, hhf.INSTANCE, 2);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        this.p = (Bitmap) obj;
        if (intent != null) {
            str = intent.getStringExtra("media-item-path");
        } else {
            str = null;
        }
        this.d = str;
        if (intent != null) {
            bool = Boolean.valueOf(intent.getBooleanExtra("is_cancel_from_edit", true));
        } else {
            bool = null;
        }
        kg8.z("PhotoContainerSection", null, new ihf(this, bool));
        if (this.p == null || this.d == null || Intrinsics.areEqual(bool, Boolean.TRUE)) {
            PhotoPageManagementViewModel.n(D().S(), false, null, 6);
            Bitmap bitmap2 = this.p;
            if (bitmap2 != null) {
                w42.g(bitmap2);
                this.p = null;
                return;
            }
            return;
        }
        synchronized (this.S) {
            j2 = 1000;
            if (!this.R && t0() != null) {
                kg8.c("PhotoContainerSection", 3, fgf.INSTANCE);
                this.R = true;
                PhotoPager photoPager = this.f;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPager.h();
                PhotoPagerSection t0 = t0();
                if (t0 != null) {
                    t0.D0(this.U);
                }
                PhotoPagerSection t02 = t0();
                if (t02 != null) {
                    thf thf = this.U;
                    thf.f10357a = false;
                    t02.u0(thf);
                }
                PhotoPager photoPager2 = this.f;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager2 = null;
                }
                photoPager2.removeCallbacks((Runnable) this.V.getValue());
                PhotoPager photoPager3 = this.f;
                if (photoPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager3 = null;
                }
                photoPager3.postDelayed((Runnable) this.V.getValue(), 1000);
            }
        }
        PhotoPagerSection t03 = t0();
        if (t03 != null) {
            t03.u0(this.a0);
        }
        m0(true);
        if (intent != null) {
            rect = (Rect) intent.getParcelableExtra("media-item-rect");
        } else {
            rect = null;
        }
        if (rect == null) {
            rect = new Rect();
        }
        PhotoClipBoundTransitionView photoClipBoundTransitionView2 = this.g;
        if (photoClipBoundTransitionView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            photoClipBoundTransitionView2 = null;
        }
        photoClipBoundTransitionView2.setBoundsType(BoundsType.SPECIAL);
        photoClipBoundTransitionView2.setSourceBound(new Rect(0, 0, 0, 0));
        photoClipBoundTransitionView2.setImageBitmap(this.p);
        photoClipBoundTransitionView2.setDestinationBound(rect);
        photoClipBoundTransitionView2.setBackgroundResource(D().S().f.b.getValue().b);
        if (((Boolean) this.P.getValue()).booleanValue()) {
            j2 = 1300;
        }
        PhotoClipBoundTransitionView photoClipBoundTransitionView3 = this.g;
        if (photoClipBoundTransitionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            photoClipBoundTransitionView = photoClipBoundTransitionView3;
        }
        photoClipBoundTransitionView.postDelayed((Runnable) this.F.getValue(), j2);
        PhotoPagerSection t04 = t0();
        if (t04 != null) {
            t04.c0(this.Z);
        }
    }

    public final void O0(boolean z2) {
        qi8.b("PhotoContainerSection.showTopBlurView", new y(this, z2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009a  */
    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P() {
        /*
        // Method dump skipped, instructions count: 291
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.P():void");
    }

    public final void P0() {
        if (!this.j) {
            View view = this.i;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topDecorationView");
                view = null;
            }
            view.getHeight();
            this.j = true;
        }
        View view2 = this.l;
        if (view2 != null) {
            L0(this, view2, e.c.d.b.f14637a, false, null, null, null, 30);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void Q() {
        int i2;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        if (activity != null) {
            nig P = D().P();
            P.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            vkg vkg = (vkg) P.i.getValue();
            vkg.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            if (!csd.b(26)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(vkg.f11307a, tfj.h(Dispatchers.INSTANCE), null, new xkg(vkg, activity, null), 2, null);
            }
            P.j(P.c.S().C.getValue());
            ((com.oplus.gallery.foundation.uikit.broadcast.bus.a) this.A.getValue()).a(activity);
        }
        y0();
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = qff.f8973a;
        Intrinsics.checkNotNullParameter(this, "containerSection");
        FragmentActivity activity2 = ((PhotoFragment) cla.w1()).getActivity();
        if (activity2 != null) {
            i2 = activity2.hashCode();
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            kg8.K("PhotoContainerBrightnessManager", "[recordEnableBrightness], host key is invalid. do nothing.", null);
        } else {
            ConcurrentHashMap<Integer, Integer> concurrentHashMap2 = qff.f8973a;
            if (concurrentHashMap2.contains(Integer.valueOf(i2))) {
                kg8.K("PhotoContainerBrightnessManager", "[recordEnableBrightness], sectionMap is contain hosKey.", null);
            } else {
                concurrentHashMap2.put(Integer.valueOf(i2), Integer.valueOf(hashCode()));
            }
        }
        u38.a(D().H().f, this, new l(this));
        u38.a(D().S().f.b, this, new m(this));
        D().S().U.observe(this, new t(new n(this)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Q0(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.d
            r1 = 0
            if (r0 == 0) goto L_0x0021
            java.lang.Object r2 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r2
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r2 = r2.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r2 = com.oplus.aiunit.vision.e7j.f(r2)
            if (r2 == 0) goto L_0x0018
            java.lang.String r2 = r2.c
            goto L_0x0019
        L_0x0018:
            r2 = 0
        L_0x0019:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L_0x0021
            r0 = 1
            goto L_0x0022
        L_0x0021:
            r0 = r1
        L_0x0022:
            r2 = 2
            java.lang.String r3 = "PhotoContainerSection"
            if (r0 != 0) goto L_0x002d
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$z r5 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.z.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r3, r5, r2)
            return
        L_0x002d:
            java.lang.Object r0 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            int r0 = com.oplus.aiunit.vision.e7j.g(r0)
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r4 = r5.t0()
            if (r4 == 0) goto L_0x0046
            com.oplus.gallery.photopager.d$c r0 = r4.i0(r0)
            goto L_0x0048
        L_0x0046:
            com.oplus.gallery.photopager.d$c$c r0 = com.oplus.gallery.photopager.d.c.C0974c.b
        L_0x0048:
            com.oplus.gallery.photopager.d$c$b r4 = com.oplus.gallery.photopager.d.c.b.b
            boolean r0 = r0.a(r4)
            if (r0 != 0) goto L_0x0056
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$a0 r5 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.a0.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r3, r5, r2)
            return
        L_0x0056:
            java.lang.Object r0 = r5.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r0 = r0.n
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r0 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r0
            if (r0 == 0) goto L_0x006c
            boolean r1 = r0.v
        L_0x006c:
            if (r1 != 0) goto L_0x0076
            if (r6 != 0) goto L_0x0076
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection$b0 r5 = com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.b0.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r3, r5, r2)
            return
        L_0x0076:
            r5.p0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.Q0(boolean):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        String str;
        PhotoViewModel photoViewModel;
        Lifecycle lifecycle;
        cla<PageArch, PageViewModel> cla = this.f13946a;
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        int i2 = 0;
        View view = null;
        if (activity != null) {
            nig P = D().P();
            P.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            vkg vkg = (vkg) P.i.getValue();
            vkg.getClass();
            Intrinsics.checkNotNullParameter(activity, "key");
            if (!csd.b(26)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new wkg(vkg, activity, null), 2, null);
            }
            cjg i3 = P.i();
            if (i3.a() && (lifecycle = (photoViewModel = i3.f2817a).b) != null) {
                sca invoke = i3.b.invoke();
                if (invoke != null) {
                    invoke.L2(lifecycle, i3.d);
                }
                photoViewModel.J().n.removeObserver(i3.e);
            }
            P.d = false;
            sig h2 = P.h();
            if (h2.l) {
                x5a j6 = h2.j6();
                if (j6 != null) {
                    j6.Z0(null);
                } else {
                    if (h2.k() == null) {
                        str = "ability is null";
                    } else {
                        str = "channel is null";
                    }
                    kg8.b("PhotoPageCastingManager", 3, "closeCastingChannel, error: ".concat(str));
                }
            }
            ((com.oplus.gallery.foundation.uikit.broadcast.bus.a) this.A.getValue()).b(activity);
        }
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = qff.f8973a;
        boolean z2 = true;
        if (concurrentHashMap.size() > 1) {
            z2 = false;
        }
        if (z2) {
            B0(false);
        } else if (D().S().z()) {
            kg8.e("PhotoContainerSection", "[onStop], [recoverDefaultScreenBrightnessIfNeeded] it is invoked from camera!", null);
            B0(false);
        } else {
            kg8.e("PhotoContainerSection", "[onStop], PhotoContainerSectionMode is MULTIPLE!", null);
        }
        Intrinsics.checkNotNullParameter(this, "containerSection");
        FragmentActivity activity2 = ((PhotoFragment) cla.w1()).getActivity();
        if (activity2 != null) {
            i2 = activity2.hashCode();
        }
        if (i2 == 0) {
            kg8.K("PhotoContainerBrightnessManager", "[recordDisableBrightness], host key is invalid. do nothing.", null);
        } else {
            concurrentHashMap.remove(Integer.valueOf(i2));
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.removeCallbacks(new fz2(this.X, 3));
            LinkedHashMap linkedHashMap = this.r;
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
            } else {
                view = view3;
            }
            k6f k6f = (k6f) linkedHashMap.get(view);
            if (k6f != null) {
                k6f.a();
            }
        }
    }

    public final void R0(PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus) {
        boolean z2;
        boolean z3;
        PhotoPageManagementViewModel.FirstFrameRenderingStatus firstFrameRenderingStatus2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (!this.D) {
            PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
            if (value != null) {
                z2 = value.j;
            } else {
                z2 = false;
            }
            if (!z2) {
                kg8.i("PhotoContainerSection", d0.INSTANCE, 2);
                this.D = true;
                return;
            }
            boolean e2 = bq4.e("feature_is_camera_review_rotate_supported", false, 6);
            Boolean value2 = D().S().E.getValue();
            if (value2 == null) {
                z3 = false;
            } else {
                z3 = value2.booleanValue();
            }
            this.D = z3;
            if (!z3 || !e2) {
                PhotoPager photoPager = null;
                if (firstFrameRenderingStatus == null) {
                    PhotoPageManagementViewModel.FirstFrameRenderingStatus value3 = D().S().O.getValue();
                    if (value3 == null) {
                        kg8.K("PhotoContainerSection", "[setupFirstFrameRenderingStatusIfNeeded] renderingStatus is null", null);
                        return;
                    }
                    firstFrameRenderingStatus2 = value3;
                } else {
                    firstFrameRenderingStatus2 = firstFrameRenderingStatus;
                }
                PhotoPager photoPager2 = this.f;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager2 = null;
                }
                if (photoPager2.getVisibility() == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4 || Intrinsics.areEqual(D().S().u.getValue(), Boolean.TRUE)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean isError = firstFrameRenderingStatus2.isError();
                if (firstFrameRenderingStatus2.isContentReady() || firstFrameRenderingStatus2.isThumbnailReady()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean areEqual = Intrinsics.areEqual(D().S().Q.getValue(), Boolean.TRUE);
                kg8.i("PhotoContainerSection", new f0(z5, z6, isError, areEqual, e2), 2);
                if ((!z6 || !z5 || !areEqual) && !isError) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z7) {
                    kg8.i("PhotoContainerSection", new g0(firstFrameRenderingStatus2), 2);
                    PhotoPager photoPager3 = this.f;
                    if (photoPager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    } else {
                        photoPager = photoPager3;
                    }
                    OneShotPreDrawListener.add(photoPager, new c0(photoPager, this, isError, e2));
                    return;
                }
                return;
            }
            kg8.c("PhotoContainerSection", 3, e0.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public void S(View view) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        Context applicationContext = D().getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(c7a.class);
        }
        this.q = (c7a) autoCloseable;
        this.e = view;
        View findViewById = view.findViewById(R$id.transition_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.g = (PhotoClipBoundTransitionView) findViewById;
        View findViewById2 = view.findViewById(R$id.photo_view);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.f = (PhotoPager) findViewById2;
        View findViewById3 = view.findViewById(R$id.bottom_decoration);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.h = findViewById3;
        View findViewById4 = view.findViewById(R$id.tool_bar_container);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.i = findViewById4;
        this.m = view.findViewById(R$id.bottom_half_immersive_mask);
        this.l = view.findViewById(R$id.top_half_immersive_mask);
        Lazy lazy = nj1.f7615a;
    }

    public final void S0() {
        boolean z2;
        boolean z3;
        boolean z4;
        if (this.m != null || this.l != null) {
            cla<PageArch, PageViewModel> cla = this.f13946a;
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.e value = ((PhotoViewModel) cla.B0()).S().z.getValue();
            if (value != null) {
                View view = this.m;
                boolean z5 = true;
                e.a aVar = value.b;
                boolean z6 = value.f14636a;
                if (view != null) {
                    PhotoMenuSection photoMenuSection = (PhotoMenuSection) ((PhotoFragment) cla.w1()).getSections().a(PhotoMenuSection.class);
                    if (photoMenuSection != null) {
                        PhotoMenuSection s0 = s0();
                        if (s0 == null || !s0.o0().getSecond().booleanValue()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z6 || !z3 || !photoMenuSection.f0()) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (!z4) {
                            if (z6) {
                                Intrinsics.areEqual(D().I().l.getValue(), Boolean.TRUE);
                            }
                            u0(this, view, aVar.f14637a, false, null, null, null, 62);
                        } else if (D().I().t.getValue() != PanelContractEffectState.EXPAND_EFFECT_STOPPED) {
                            N0();
                        }
                    } else {
                        return;
                    }
                }
                View view2 = this.l;
                if (view2 != null) {
                    PhotoMenuSection s02 = s0();
                    if (s02 == null || !s02.o0().getFirst().booleanValue()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z6 || !z2) {
                        z5 = false;
                    }
                    if (z5) {
                        P0();
                        return;
                    }
                    if (z6) {
                        Intrinsics.areEqual(D().I().l.getValue(), Boolean.TRUE);
                    }
                    u0(this, view2, aVar.f14637a, false, null, null, null, 62);
                }
            }
        }
    }

    public final klg i0() {
        Pair<Boolean, Boolean> pair;
        boolean z2;
        boolean z3;
        boolean z4;
        PhotoMenuSection s0 = s0();
        if (s0 != null) {
            pair = s0.o0();
        } else {
            Boolean bool = Boolean.FALSE;
            pair = new Pair<>(bool, bool);
        }
        boolean z5 = false;
        if (pair.getFirst().booleanValue() || pair.getSecond().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        PanelContractEffectState value = D().I().t.getValue();
        if (value == PanelContractEffectState.EXPAND_EFFECT_STARTED || value == PanelContractEffectState.COLLAPSE_EFFECT_STOPPED) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z6 = D().S().z.getValue() instanceof e.b;
        llg llg = D().S().f;
        if (llg.c) {
            z4 = false;
        } else {
            z4 = bq4.e("feature_is_support_photo_page_light_theme", false, 6);
        }
        boolean isNightMode = COUIDarkModeUtil.isNightMode(llg.f6827a.getContext());
        if (z3 && !((Boolean) llg.d.getValue()).booleanValue() && !isNightMode) {
            z5 = true;
        }
        if (!z4 && z5) {
            return klg.k;
        }
        if ((z2 || z6) && z5) {
            return klg.k;
        }
        if (z2 || z6) {
            return klg.j;
        }
        return llg.a();
    }

    public final void j0(boolean z2) {
        Activity activity;
        View decorView;
        View decorView2;
        Activity activity2;
        View decorView3;
        View decorView4;
        boolean z3 = true;
        if (z2) {
            PhotoFragment Y = Y();
            y3o y3o = (y3o) this.B.getValue();
            SystemBarController.Impl impl = Y.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "animateNaviBar");
            Window window = systemBarController.f14020a;
            if (window != null) {
                Context context = window.getContext();
                if (context instanceof Activity) {
                    activity2 = (Activity) context;
                } else {
                    activity2 = null;
                }
                if (activity2 == null || !activity2.isInMultiWindowMode()) {
                    z3 = false;
                }
                if (z3) {
                    UILog.b(systemBarController.c, "animateNaviBar. isInMultiWindowMode, skip");
                    return;
                }
                WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
                Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(...)");
                if (y3o != null) {
                    kg8.e("SystemBarController", "[animateNaviBar] showNaviBar == " + y3o.f11959a, null);
                    kg8.e("SystemBarController", "[showOrHideNaviBar] visible=" + impl.b(), null);
                    SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable = new SystemBarController.Impl.WindowInsetsAnimationRunnable(impl, insetsController, y3o);
                    Window window2 = systemBarController.f14020a;
                    if (!(window2 == null || (decorView4 = window2.getDecorView()) == null)) {
                        decorView4.removeCallbacks(impl.f14021a);
                    }
                    impl.f14021a = windowInsetsAnimationRunnable;
                    Window window3 = systemBarController.f14020a;
                    if (window3 != null && (decorView3 = window3.getDecorView()) != null) {
                        decorView3.postDelayed(impl.f14021a, 200);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        PhotoFragment Y2 = Y();
        z3o z3o = (z3o) this.C.getValue();
        SystemBarController.Impl impl2 = Y2.d.f14017a.b;
        SystemBarController systemBarController2 = SystemBarController.this;
        qol.a(impl2, systemBarController2.f14020a, "animateNaviBar");
        Window window4 = systemBarController2.f14020a;
        if (window4 != null) {
            Context context2 = window4.getContext();
            if (context2 instanceof Activity) {
                activity = (Activity) context2;
            } else {
                activity = null;
            }
            if (activity == null || !activity.isInMultiWindowMode()) {
                z3 = false;
            }
            if (z3) {
                UILog.b(systemBarController2.c, "animateNaviBar. isInMultiWindowMode, skip");
                return;
            }
            WindowInsetsControllerCompat insetsController2 = WindowCompat.getInsetsController(window4, window4.getDecorView());
            Intrinsics.checkNotNullExpressionValue(insetsController2, "getInsetsController(...)");
            if (z3o != null) {
                kg8.e("SystemBarController", "[animateNaviBar] showNaviBar == " + z3o.f11959a, null);
                kg8.e("SystemBarController", "[showOrHideNaviBar] visible=" + impl2.b(), null);
                SystemBarController.Impl.WindowInsetsAnimationRunnable windowInsetsAnimationRunnable2 = new SystemBarController.Impl.WindowInsetsAnimationRunnable(impl2, insetsController2, z3o);
                Window window5 = systemBarController2.f14020a;
                if (!(window5 == null || (decorView2 = window5.getDecorView()) == null)) {
                    decorView2.removeCallbacks(impl2.f14021a);
                }
                impl2.f14021a = windowInsetsAnimationRunnable2;
                Window window6 = systemBarController2.f14020a;
                if (window6 != null && (decorView = window6.getDecorView()) != null) {
                    decorView.postDelayed(impl2.f14021a, 200);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00bc, code lost:
        if (r0.isRunning() == true) goto L_0x00c0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k0(com.oplus.gallery.photo_page.viewmodel.pagemanagement.e r11) {
        /*
        // Method dump skipped, instructions count: 345
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.k0(com.oplus.gallery.photo_page.viewmodel.pagemanagement.e):void");
    }

    public final void l0(boolean z2) {
        if (z2) {
            Y().R1();
        } else {
            Y().t();
        }
        Y().P1(2);
    }

    public final void m0(boolean z2) {
        int i2;
        kg8.z("PhotoContainerSection", null, new b(z2));
        PhotoClipBoundTransitionView photoClipBoundTransitionView = this.g;
        if (photoClipBoundTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            photoClipBoundTransitionView = null;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        photoClipBoundTransitionView.setVisibility(i2);
        if (!z2) {
            PhotoClipBoundTransitionView photoClipBoundTransitionView2 = this.g;
            if (photoClipBoundTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                photoClipBoundTransitionView2 = null;
            }
            photoClipBoundTransitionView2.setImageBitmap(null);
            PhotoClipBoundTransitionView photoClipBoundTransitionView3 = this.g;
            if (photoClipBoundTransitionView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                photoClipBoundTransitionView3 = null;
            }
            photoClipBoundTransitionView3.setBackgroundColor(0);
            this.d = null;
        }
    }

    public final void n0(boolean z2) {
        View view = this.m;
        if (view != null) {
            u0(this, view, e.b.f.b.f14637a, false, null, null, null, 62);
        }
    }

    public final void o0(boolean z2) {
        View view = this.l;
        if (view != null) {
            u0(this, view, e.b.f.b.f14637a, false, null, null, null, 62);
        }
    }

    public final void p0() {
        kg8.i("PhotoContainerSection", c.INSTANCE, 2);
        PhotoClipBoundTransitionView photoClipBoundTransitionView = this.g;
        if (photoClipBoundTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            photoClipBoundTransitionView = null;
        }
        photoClipBoundTransitionView.removeCallbacks((Runnable) this.F.getValue());
        PhotoPagerSection t0 = t0();
        if (t0 != null) {
            t0.y0(this.Z);
        }
        PhotoPagerSection t02 = t0();
        if (t02 != null) {
            t02.D0(this.a0);
        }
        PhotoPageManagementViewModel.n(D().S(), false, null, 6);
        m0(false);
        Bitmap bitmap = this.p;
        if (bitmap != null) {
            w42.g(bitmap);
            this.p = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Throwable, com.oplus.gallery.framework.abilities.hardware.IScreen$IBrightenUniformityOperator] */
    public final IScreen.IBrightenUniformityOperator q0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IScreen.IBrightenUniformityOperator iBrightenUniformityOperator;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        Context B = B();
        th = 0;
        if (B == null) {
            return th;
        }
        Context applicationContext = B.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = th;
        }
        try {
            pba pba = (pba) autoCloseable;
            if (pba == null || (v5 = pba.v5()) == null) {
                iBrightenUniformityOperator = th;
            } else {
                iBrightenUniformityOperator = v5.i();
            }
            return iBrightenUniformityOperator;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(autoCloseable, th);
            }
        }
    }

    public final Rect r0() {
        PhotoPager photoPager = this.f;
        Rect rect = this.y;
        if (photoPager == null) {
            rect.set(this.x.invoke());
        } else {
            rect.set(photoPager.getCurrentSlotVisibleRect());
        }
        if (rect.isEmpty()) {
            View view = this.e;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                view = null;
            }
            view.getGlobalVisibleRect(rect);
            kg8.i("PhotoContainerSection", new ghf(rect), 2);
        }
        return rect;
    }

    public final PhotoMenuSection s0() {
        return (PhotoMenuSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoMenuSection.class);
    }

    public final PhotoPagerSection t0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        if (r4.isInMultiWindowMode() == true) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v0() {
        /*
            r8 = this;
            com.oplus.gallery.photo_page.ui.PhotoFragment r0 = r8.Y()
            r0.t()
            boolean r0 = r8.o
            if (r0 != 0) goto L_0x00ae
            com.oplus.gallery.photo_page.ui.PhotoFragment r0 = r8.Y()
            kotlin.Lazy r1 = r8.C
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.z3o r1 = (com.oplus.aiunit.vision.z3o) r1
            com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController r0 = r0.d
            com.oplus.gallery.foundation.ui.systembar.SystemBarController r0 = r0.f14017a
            com.oplus.gallery.foundation.ui.systembar.SystemBarController$Impl r0 = r0.b
            com.oplus.gallery.foundation.ui.systembar.SystemBarController r2 = com.oplus.gallery.foundation.ui.systembar.SystemBarController.this
            android.view.Window r3 = r2.f14020a
            java.lang.String r4 = "animateNaviBar"
            com.oplus.aiunit.vision.qol.a(r0, r3, r4)
            android.view.Window r3 = r2.f14020a
            if (r3 != 0) goto L_0x002c
            goto L_0x00ae
        L_0x002c:
            android.content.Context r4 = r3.getContext()
            boolean r5 = r4 instanceof android.app.Activity
            r6 = 0
            if (r5 == 0) goto L_0x0038
            android.app.Activity r4 = (android.app.Activity) r4
            goto L_0x0039
        L_0x0038:
            r4 = r6
        L_0x0039:
            if (r4 == 0) goto L_0x0043
            boolean r4 = r4.isInMultiWindowMode()
            r5 = 1
            if (r4 != r5) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r5 = 0
        L_0x0044:
            if (r5 == 0) goto L_0x004e
            java.lang.String r0 = r2.c
            java.lang.String r1 = "animateNaviBar. isInMultiWindowMode, skip"
            com.oplus.gallery.foundation.ui.UILog.b(r0, r1)
            goto L_0x00ae
        L_0x004e:
            android.view.View r4 = r3.getDecorView()
            androidx.core.view.WindowInsetsControllerCompat r3 = androidx.core.view.WindowCompat.getInsetsController(r3, r4)
            java.lang.String r4 = "getInsetsController(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            if (r1 == 0) goto L_0x00ae
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "[animateNaviBar] showNaviBar == "
            r4.<init>(r5)
            boolean r5 = r1.f11959a
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "SystemBarController"
            com.oplus.aiunit.vision.kg8.e(r5, r4, r6)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "[showOrHideNaviBar] visible="
            r4.<init>(r7)
            boolean r7 = r0.b()
            r4.append(r7)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.e(r5, r4, r6)
            com.oplus.gallery.foundation.ui.systembar.SystemBarController$Impl$WindowInsetsAnimationRunnable r4 = new com.oplus.gallery.foundation.ui.systembar.SystemBarController$Impl$WindowInsetsAnimationRunnable
            r4.<init>(r0, r3, r1)
            android.view.Window r1 = r2.f14020a
            if (r1 == 0) goto L_0x009b
            android.view.View r1 = r1.getDecorView()
            if (r1 == 0) goto L_0x009b
            com.oplus.gallery.foundation.ui.systembar.SystemBarController$Impl$WindowInsetsAnimationRunnable r3 = r0.f14021a
            r1.removeCallbacks(r3)
        L_0x009b:
            r0.f14021a = r4
            android.view.Window r1 = r2.f14020a
            if (r1 == 0) goto L_0x00ae
            android.view.View r1 = r1.getDecorView()
            if (r1 == 0) goto L_0x00ae
            com.oplus.gallery.foundation.ui.systembar.SystemBarController$Impl$WindowInsetsAnimationRunnable r0 = r0.f14021a
            r2 = 200(0xc8, double:9.9E-322)
            r1.postDelayed(r0, r2)
        L_0x00ae:
            com.oplus.gallery.photo_page.ui.PhotoFragment r8 = r8.Y()
            r0 = 2
            r8.P1(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection.v0():void");
    }

    public final boolean w0() {
        com.oplus.gallery.photo_page.viewmodel.pagemanagement.e value = D().S().z.getValue();
        if (!(value instanceof e.b) || !Intrinsics.areEqual(((e.b) value).e, "OPERATION_TYPE_EXIT")) {
            return false;
        }
        return true;
    }

    public final boolean x0() {
        Context requireContext = ((PhotoFragment) this.f13946a.w1()).requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return ogj.k(requireContext);
    }

    public final void y0() {
        boolean z2;
        boolean z3;
        Window window;
        PhotoInputArgumentsViewModel.BrightnessMode brightnessMode;
        PhotoInputArgumentsViewModel.BrightnessMode brightnessMode2;
        IScreen.BrightnessMode brightnessMode3;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        PhotoInputArgumentsViewModel.c value = D().J().n.getValue();
        boolean z4 = false;
        if (value == null || !value.u) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            kg8.i("PhotoContainerSection", d.INSTANCE, 2);
            return;
        }
        kg8.i("PhotoContainerSection", new e(this), 2);
        PhotoInputArgumentsViewModel.c value2 = D().J().n.getValue();
        if (value2 == null || !value2.t) {
            z3 = false;
        } else {
            z3 = true;
        }
        cla<PageArch, PageViewModel> cla = this.f13946a;
        if (z3) {
            if (((PhotoFragment) cla.w1()).o1() || ((PhotoFragment) cla.w1()).i2()) {
                z4 = true;
            }
            if (z4) {
                kg8.i("PhotoContainerSection", f.INSTANCE, 2);
                return;
            }
        }
        FragmentActivity activity = ((PhotoFragment) cla.w1()).getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            PhotoPageManagementViewModel S = D().S();
            S.getClass();
            Intrinsics.checkNotNullParameter(window, "window");
            PhotoViewModel photoViewModel = S.c;
            PhotoInputArgumentsViewModel.c value3 = photoViewModel.J().n.getValue();
            Unit unit = null;
            if (value3 != null) {
                brightnessMode = value3.h;
            } else {
                brightnessMode = null;
            }
            if (brightnessMode != null) {
                PhotoInputArgumentsViewModel.BrightnessMode brightnessMode4 = PhotoInputArgumentsViewModel.BrightnessMode.HIGH;
                PhotoInputArgumentsViewModel.c value4 = photoViewModel.J().n.getValue();
                if (value4 != null) {
                    brightnessMode2 = value4.h;
                } else {
                    brightnessMode2 = null;
                }
                if (brightnessMode4 == brightnessMode2) {
                    brightnessMode3 = IScreen.BrightnessMode.CAMERA;
                } else {
                    brightnessMode3 = IScreen.BrightnessMode.NORMAL;
                }
                pba pba = (pba) S.e.getValue();
                if (!(pba == null || (v5 = pba.v5()) == null)) {
                    v5.f(window, brightnessMode3, S.z());
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.H("PhotoPageManagementViewModel", 3, ejg.INSTANCE);
                }
            }
            this.n = true;
        }
    }

    public final void z0(PanelContractEffectState panelContractEffectState) {
        boolean z2;
        boolean z3;
        boolean z4;
        PanelContractEffectState panelContractEffectState2;
        PanelContractEffectState panelContractEffectState3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        MutableLiveData<List<b>> mutableLiveData;
        Lazy lazy;
        boolean z13;
        boolean z14;
        if (panelContractEffectState != null) {
            Boolean value = D().S().A.getValue();
            if (value == null) {
                value = Boolean.FALSE;
            }
            boolean booleanValue = value.booleanValue();
            cla<PageArch, PageViewModel> cla = this.f13946a;
            PanelStructure b2 = zf5.b(((PhotoFragment) cla.w1()).k());
            if (b2 == PanelStructure.VERTICAL_SLIDE_UP_SINGLE || b2 == PanelStructure.VERTICAL_SLIDE_UP_DOUBLE) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!((Boolean) ((PhotoFragment) cla.w1()).f0.getValue()).booleanValue() || !x0()) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (((Boolean) ((PhotoFragment) cla.w1()).g0.getValue()).booleanValue()) {
                if (((PhotoFragment) cla.w1()).k().g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14 && x0()) {
                    z4 = true;
                    tf5 tf5 = new tf5(booleanValue, z2, z3, z4, ((PhotoFragment) cla.w1()).W(), panelContractEffectState);
                    qi8.b("PhotoContainerSection-onDetailsModeChange-blur", new i(panelContractEffectState, this));
                    a aVar = (a) this.W.getValue();
                    aVar.getClass();
                    Intrinsics.checkNotNullParameter(tf5, "info");
                    panelContractEffectState2 = PanelContractEffectState.EXPAND_EFFECT_STARTED;
                    panelContractEffectState3 = tf5.f;
                    if (panelContractEffectState3 != panelContractEffectState2 || panelContractEffectState3 == PanelContractEffectState.COLLAPSE_EFFECT_STOPPED) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = tf5.c;
                    boolean z15 = tf5.d;
                    if (!z6 || z15) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    boolean z16 = !z7;
                    z8 = tf5.b;
                    if (z8 || !z7) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    if (!z6 || z15) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((z8 || !z7) && !z10) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z7 || z8 || tf5.e) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    mutableLiveData = aVar.b;
                    lazy = aVar.f14423a;
                    z13 = tf5.f10321a;
                    if (!z13 && z5) {
                        bd2.f(mutableLiveData, CollectionsKt.listOf((Object[]) new b[]{new b.d(z10), new b.e(z16), new b.C0845b(z9), new b.a((List) lazy.getValue(), z9, false), new b.c(true)}));
                        kg8.c("DetailViewModeControl", 3, new ff5(z10, z16, z9));
                        return;
                    } else if (!z13 && !z5) {
                        bd2.f(mutableLiveData, CollectionsKt.listOf((Object[]) new b[]{new b.d(false), new b.e(false), new b.C0845b(false), new b.a((List) lazy.getValue(), z9, false), new b.c(false)}));
                        kg8.c("DetailViewModeControl", 3, new ef5(z9));
                        return;
                    } else if (!z13 || !z5) {
                        bd2.f(mutableLiveData, CollectionsKt.listOf((Object[]) new b[]{new b.d(z11), new b.e(true), new b.C0845b(true), new b.a((List) lazy.getValue(), z9, true), new b.c(z12)}));
                        kg8.c("DetailViewModeControl", 3, new gf5(z11, z9));
                    } else {
                        bd2.f(mutableLiveData, CollectionsKt.listOf((Object[]) new b[]{new b.d(z10), new b.e(z16), new b.C0845b(z9), new b.a((List) lazy.getValue(), z9, false), new b.c(true)}));
                        kg8.c("DetailViewModeControl", 3, new hf5(z10, z16, z9));
                        return;
                    }
                }
            }
            z4 = false;
            tf5 tf5 = new tf5(booleanValue, z2, z3, z4, ((PhotoFragment) cla.w1()).W(), panelContractEffectState);
            qi8.b("PhotoContainerSection-onDetailsModeChange-blur", new i(panelContractEffectState, this));
            a aVar = (a) this.W.getValue();
            aVar.getClass();
            Intrinsics.checkNotNullParameter(tf5, "info");
            panelContractEffectState2 = PanelContractEffectState.EXPAND_EFFECT_STARTED;
            panelContractEffectState3 = tf5.f;
            if (panelContractEffectState3 != panelContractEffectState2) {
            }
            z5 = true;
            z6 = tf5.c;
            boolean z15 = tf5.d;
            if (!z6) {
            }
            z7 = false;
            boolean z16 = !z7;
            z8 = tf5.b;
            if (z8) {
            }
            z9 = false;
            if (!z6) {
            }
            z10 = true;
            if (z8) {
            }
            z11 = false;
            if (z7) {
            }
            z12 = true;
            mutableLiveData = aVar.b;
            lazy = aVar.f14423a;
            z13 = tf5.f10321a;
            if (!z13) {
            }
            if (!z13) {
            }
            if (!z13) {
            }
            bd2.f(mutableLiveData, CollectionsKt.listOf((Object[]) new b[]{new b.d(z11), new b.e(true), new b.C0845b(true), new b.a((List) lazy.getValue(), z9, true), new b.c(z12)}));
            kg8.c("DetailViewModeControl", 3, new gf5(z11, z9));
        }
    }
}
