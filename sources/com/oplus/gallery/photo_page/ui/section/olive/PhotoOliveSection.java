package com.oplus.gallery.photo_page.ui.section.olive;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.au1;
import com.oplus.aiunit.vision.bgg;
import com.oplus.aiunit.vision.cgg;
import com.oplus.aiunit.vision.dgg;
import com.oplus.aiunit.vision.egg;
import com.oplus.aiunit.vision.fgg;
import com.oplus.aiunit.vision.ggg;
import com.oplus.aiunit.vision.ghg;
import com.oplus.aiunit.vision.hhg;
import com.oplus.aiunit.vision.igg;
import com.oplus.aiunit.vision.jj5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lgg;
import com.oplus.aiunit.vision.mgg;
import com.oplus.aiunit.vision.ngg;
import com.oplus.aiunit.vision.ogg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pgg;
import com.oplus.aiunit.vision.qhg;
import com.oplus.aiunit.vision.rgg;
import com.oplus.aiunit.vision.sgg;
import com.oplus.aiunit.vision.tgg;
import com.oplus.aiunit.vision.u38;
import com.oplus.aiunit.vision.ugg;
import com.oplus.aiunit.vision.vgg;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.wgg;
import com.oplus.aiunit.vision.xgg;
import com.oplus.aiunit.vision.yfg;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zaf;
import com.oplus.aiunit.vision.zfg;
import com.oplus.aiunit.vision.zgg;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoOliveSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,826:1\n127#2:827\n1#3:828\n*S KotlinDebug\n*F\n+ 1 PhotoOliveSection.kt\ncom/oplus/gallery/photo_page/ui/section/olive/PhotoOliveSection\n*L\n90#1:827\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoOliveSection extends AbstractPhotoSection {
    public View d;
    public boolean f;
    public COUISnackBar g;
    public COUISnackBar h;
    public final au1 i;
    public Job t;
    public boolean y;
    public OliveSlowMotionRecommendDialog z;
    public final Lazy e = LazyKt.lazy(new mgg(this));
    public final zaf j = new zaf(this, 1);
    public final Lazy k = LazyKt.lazy(new ggg(this));
    public final Lazy l = LazyKt.lazy(fgg.INSTANCE);
    public boolean m = true;
    public final pgg n = new pgg(this);
    public final zgg o = new zgg(this);
    public final igg p = new igg(this);
    public final Lazy q = LazyKt.lazy(new lgg(this));
    public final Lazy r = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: RETURN  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1 : 0x000e: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x000a: IGET  (r1v4 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x0006: INVOKE  (r1v3 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0002: ONE_ARG  (r1v2 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0004: INVOKE  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2.this$0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection)
                 type: VIRTUAL call: com.oplus.gallery.foundation.arch.sectionpage.AbsSection.D():java.lang.Object)
                )
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes9.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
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
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.this
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r1)
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r1 = r1.f
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusJpegOliveFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy s = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: RETURN  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1 : 0x000e: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x000a: IGET  (r1v4 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x0006: INVOKE  (r1v3 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0002: ONE_ARG  (r1v2 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0004: INVOKE  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2.this$0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection)
                 type: VIRTUAL call: com.oplus.gallery.foundation.arch.sectionpage.AbsSection.D():java.lang.Object)
                )
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes9.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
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
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.this
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r1)
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r1 = r1.f
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusIdOliveFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy u = LazyKt.lazy(new zfg(this));
    public final Lazy v = LazyKt.lazy(new Function0<Flow<? extends jj5>>() { // from class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2
        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: RETURN  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1 : 0x000e: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> : 0x000a: IGET  (r1v4 kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.j : 0x0006: INVOKE  (r1v3 com.oplus.gallery.photo_page.viewmodel.dataloading.j A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0002: ONE_ARG  (r1v2 com.oplus.gallery.photo_page.viewmodel.PhotoViewModel A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel : 0x0004: INVOKE  
                  (wrap: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2.this$0 com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection)
                 type: VIRTUAL call: com.oplus.gallery.foundation.arch.sectionpage.AbsSection.D():java.lang.Object)
                )
                 type: VIRTUAL call: com.oplus.gallery.photo_page.viewmodel.PhotoViewModel.H():com.oplus.gallery.photo_page.viewmodel.dataloading.j)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.j.f kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes9.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1, state: NOT_LOADED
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
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.this
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r1 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r1)
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r1 = r1.H()
                kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r1 = r1.f
                com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$diffedFocusSlotFilterFlow$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy w = LazyKt.lazy(new bgg(this));
    public final Lazy x = LazyKt.lazy(new yfg(this));

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14412a;

        static {
            int[] iArr = new int[OliveScrollPlayableState.values().length];
            try {
                iArr[OliveScrollPlayableState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OliveScrollPlayableState.CANNOT_PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OliveScrollPlayableState.CAN_PLAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OliveScrollPlayableState.PLAYED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14412a = iArr;
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection$onResume$1", f = "PhotoOliveSection.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PhotoOliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoOliveSection photoOliveSection, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = photoOliveSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (u38.b((Flow) this.this$0.s.getValue(), (FlowCollector) this.this$0.u.getValue(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onViewCreated> why is pagerSection null, no config? CHECK CODE!";
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14413a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14413a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14413a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14413a;
        }

        public final int hashCode() {
            return this.f14413a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14413a.invoke(obj);
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showOliveCloseTips] view is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoOliveSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
        this.i = new au1(1, this, aoj);
    }

    public static final boolean b0(PhotoOliveSection photoOliveSection, boolean z) {
        BaseActivity baseActivity;
        photoOliveSection.getClass();
        egg egg = new egg(photoOliveSection);
        if (!z && egg.invoke().booleanValue()) {
            kg8.P("PhotoOliveSection", null, cgg.INSTANCE, 2);
        } else if (!photoOliveSection.D().M().m()) {
            photoOliveSection.f0(true);
        } else {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            PhotoOliveViewModel M = photoOliveSection.D().M();
            Context P = photoOliveSection.f13946a.P();
            if (P instanceof BaseActivity) {
                baseActivity = (BaseActivity) P;
            } else {
                baseActivity = null;
            }
            dgg dgg = new dgg(booleanRef, photoOliveSection, z);
            M.getClass();
            Intrinsics.checkNotNullParameter(dgg, "resultCallback");
            if (!M.h()) {
                kg8.e("PhotoOliveViewModel", "[checkCanHandleLongPressed] checkIsSupportOlive = false, unable to support olive. return", null);
                dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.NOT_SUPPORT);
            } else {
                PhotoViewModel photoViewModel = M.c;
                Boolean value = photoViewModel.P().h().e.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    kg8.e("PhotoOliveViewModel", "<checkCanHandleLongPressed> it is casting, skip handle long press. return", null);
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.CASTING);
                } else if (Intrinsics.areEqual(((MutableLiveData) photoViewModel.Z().d.getValue()).getValue(), bool)) {
                    kg8.e("PhotoOliveViewModel", "<checkCanHandleLongPressed> touch down on super text, skip handle long press. return", null);
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.SUPER_TEXT_CONFLICT);
                } else if (Intrinsics.areEqual(((MutableLiveData) photoViewModel.Z().e.getValue()).getValue(), bool)) {
                    kg8.e("PhotoOliveViewModel", "<checkCanHandleLongPressed> super text selected, skip handle long press. return", null);
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.SUPER_TEXT_CONFLICT);
                } else if (Intrinsics.areEqual(photoViewModel.K().t.getValue(), bool)) {
                    kg8.e("PhotoOliveViewModel", "<checkCanHandleLongPressed> lns isDragging, skip handle long press. return", null);
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.LNS_CONFLICT);
                } else if (!vlc.t(M.i())) {
                    kg8.e("PhotoOliveViewModel", "<checkCanHandleLongPressed> isOriginalFile is false, should not support olive, skip long press. return", null);
                    photoViewModel.D().j(baseActivity, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_OLIVE, ghg.INSTANCE, hhg.INSTANCE);
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.SLIMMING_FILE);
                } else {
                    dgg.invoke((dgg) PhotoOliveViewModel.OLiveLongPressConditions.READY);
                }
            }
            return booleanRef.element;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006d, code lost:
        if (r7 != false) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
        if (r7 != false) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c0(com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r12, com.oplus.gallery.business.renderer.olive.OLiveState r13, java.lang.String r14) {
        /*
            r12.getClass()
            com.oplus.gallery.business.renderer.olive.OLiveState r0 = com.oplus.gallery.business.renderer.olive.OLiveState.VIDEO
            r1 = 1
            r2 = 0
            if (r13 == r0) goto L_0x000b
            r6 = r1
            goto L_0x000c
        L_0x000b:
            r6 = r2
        L_0x000c:
            java.lang.Object r0 = r12.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r0 = r0.S()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.v
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L_0x0021
            goto L_0x0027
        L_0x0021:
            int r0 = r0.intValue()
            if (r0 == 0) goto L_0x0029
        L_0x0027:
            r8 = r1
            goto L_0x002a
        L_0x0029:
            r8 = r2
        L_0x002a:
            java.lang.Object r0 = r12.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel r0 = r0.M()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState> r0 = r0.p
            java.lang.Object r0 = r0.getValue()
            r9 = r0
            com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState r9 = (com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState) r9
            java.lang.Object r0 = r12.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel r0 = r0.M()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r9 != 0) goto L_0x0057
            r0 = -1
            goto L_0x005f
        L_0x0057:
            int[] r0 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a.f14412a
            int r3 = r9.ordinal()
            r0 = r0[r3]
        L_0x005f:
            r11 = 3
            if (r0 == r1) goto L_0x0070
            r3 = 2
            if (r0 == r3) goto L_0x0075
            if (r0 == r11) goto L_0x0072
            r3 = 4
            if (r0 == r3) goto L_0x006b
            goto L_0x0075
        L_0x006b:
            if (r8 == 0) goto L_0x0074
            if (r7 == 0) goto L_0x0074
            goto L_0x0072
        L_0x0070:
            if (r7 == 0) goto L_0x0074
        L_0x0072:
            r1 = r2
            goto L_0x0075
        L_0x0074:
            r1 = r6
        L_0x0075:
            com.oplus.aiunit.vision.ygg r0 = new com.oplus.aiunit.vision.ygg
            r3 = r0
            r4 = r12
            r5 = r13
            r10 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r13 = "PhotoOliveSection"
            com.oplus.aiunit.vision.kg8.c(r13, r11, r0)
            java.lang.Object r13 = r12.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r13 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r13
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r13 = r13.S()
            java.lang.String r0 = "PhotoOliveSection."
            java.lang.String r14 = r0.concat(r14)
            r13.getClass()
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.oplus.aiunit.vision.mkg r0 = new com.oplus.aiunit.vision.mkg
            r0.<init>(r14, r1)
            java.lang.String r14 = "PhotoPageManagementViewModel"
            com.oplus.aiunit.vision.kg8.c(r14, r11, r0)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r13 = r13.X
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            com.oplus.aiunit.vision.bd2.g(r13, r14)
            java.lang.Object r12 = r12.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r12 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r12
            com.oplus.gallery.photo_page.viewmodel.funcRecommend.c r12 = r12.T()
            java.lang.String r13 = "olive"
            r12.q(r13, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.c0(com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection, com.oplus.gallery.business.renderer.olive.OLiveState, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0023, code lost:
        if (com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel.a.a(r0) == true) goto L_0x0027;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d0(com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r2, int r3, boolean r4) {
        /*
            java.lang.Object r0 = r2.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.lj5> r0 = r0.g
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.lj5 r0 = (com.oplus.aiunit.vision.lj5) r0
            if (r0 == 0) goto L_0x0026
            com.oplus.aiunit.vision.v2h r0 = r0.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r0.a(r3)
            if (r0 == 0) goto L_0x0026
            java.util.List<java.lang.String> r1 = com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel.A
            boolean r0 = com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel.a.a(r0)
            r1 = 1
            if (r0 != r1) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r1 = 0
        L_0x0027:
            if (r1 == 0) goto L_0x0037
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r2 = r2.e0()
            if (r2 == 0) goto L_0x0037
            com.oplus.aiunit.vision.ahg r0 = new com.oplus.aiunit.vision.ahg
            r0.<init>(r4)
            r2.j0(r3, r0)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.d0(com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection, int, boolean):void");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        AlertDialog alertDialog;
        yla yla = (yla) this.e.getValue();
        if (yla != null) {
            yla.close();
        }
        OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = this.z;
        if (oliveSlowMotionRecommendDialog != null && (alertDialog = oliveSlowMotionRecommendDialog.f) != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void M() {
        D().M().n.removeObserver((Observer) this.q.getValue());
        Job job = this.t;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.t = null;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void P() {
        if (D().M().o) {
            D().M().n.observeForever((Observer) this.q.getValue());
            this.t = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(D()), Dispatchers.getMain().getImmediate(), null, new b(this, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void R() {
        this.y = true;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = view;
        u38.a((Flow) this.v.getValue(), this, (FlowCollector) this.w.getValue());
        D().M().e.observe(this, new d(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.qgg
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                PhotoOliveSection photoOliveSection = (PhotoOliveSection) this.receiver;
                photoOliveSection.getClass();
                kg8.i("PhotoOliveSection", new hgg(z), 2);
                zgg zgg = photoOliveSection.o;
                pgg pgg = photoOliveSection.n;
                if (z) {
                    PhotoPagerSection e0 = photoOliveSection.e0();
                    if (e0 != null) {
                        Intrinsics.checkNotNullParameter(pgg, "listener");
                        ArrayList arrayList = e0.o;
                        if (!arrayList.contains(pgg)) {
                            arrayList.add(pgg);
                        }
                    }
                    PhotoPagerSection e02 = photoOliveSection.e0();
                    if (e02 != null) {
                        e02.x0(zgg);
                        return;
                    }
                    return;
                }
                PhotoPagerSection e03 = photoOliveSection.e0();
                if (e03 != null) {
                    Intrinsics.checkNotNullParameter(pgg, "listener");
                    e03.o.remove(pgg);
                }
                PhotoPagerSection e04 = photoOliveSection.e0();
                if (e04 != null) {
                    e04.G0(zgg);
                }
            }
        }));
        D().K().p.observe(this, new d(new rgg(this)));
        D().M().h.observe(this, new d(new sgg(this)));
        D().M().i.observe(this, new d(new tgg(this)));
        D().M().k.observe(this, new d(new ugg(this)));
        D().T().x.observe(this, new d(new vgg(this)));
        D().M().m.observe(this, new d(new wgg(this)));
        if (((Boolean) this.l.getValue()).booleanValue()) {
            D().S().i.observe(this, new d(new xgg(this)));
        }
        PhotoPagerSection e0 = e0();
        PhotoPager photoPager = null;
        if (e0 != null) {
            e0.u0(this.p);
            d.a aVar = (d.a) this.x.getValue();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            if (e0.k0()) {
                PhotoPager photoPager2 = e0.d;
                if (photoPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                } else {
                    photoPager = photoPager2;
                }
                photoPager.e(aVar);
                return;
            }
            return;
        }
        kg8.u("PhotoOliveSection", null, c.INSTANCE, 2);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void T() {
        PhotoPagerSection e0 = e0();
        if (e0 != null) {
            pgg pgg = this.n;
            Intrinsics.checkNotNullParameter(pgg, "listener");
            e0.o.remove(pgg);
            e0.G0(this.o);
            e0.D0(this.p);
            d.a aVar = (d.a) this.x.getValue();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            if (e0.k0()) {
                PhotoPager photoPager = e0.d;
                if (photoPager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                    photoPager = null;
                }
                photoPager.getClass();
                Intrinsics.checkNotNullParameter(aVar, "listener");
                photoPager.j.remove(aVar);
            }
        }
        COUISnackBar cOUISnackBar = this.g;
        if (cOUISnackBar != null) {
            cOUISnackBar.dismiss();
        }
        this.g = null;
        g0("onViewDestroy", false);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void U(boolean z) {
        PhotoOliveViewModel M = D().M();
        M.getClass();
        if (!z) {
            kg8.i("PhotoOliveViewModel", qhg.INSTANCE, 2);
            M.x();
        }
    }

    public final PhotoPagerSection e0() {
        return (PhotoPagerSection) ((PhotoFragment) this.f13946a.w1()).getSections().a(PhotoPagerSection.class);
    }

    @MainThread
    public final void f0(boolean z) {
        Unit unit;
        int i;
        boolean z2;
        Resources resources;
        Resources resources2;
        if (!z) {
            COUISnackBar cOUISnackBar = this.g;
            if (cOUISnackBar != null) {
                cOUISnackBar.dismiss();
            }
            this.g = null;
        } else if (this.g == null) {
            View view = this.d;
            if (view != null) {
                Context B = B();
                if (B == null || (resources2 = B.getResources()) == null) {
                    i = ogj.a(R$dimen.photopage_olive_tips_snackbar_margin_bottom_default);
                } else {
                    i = resources2.getDimensionPixelSize(com.support.snackbar.R$dimen.coui_snack_bar_margin_bottom);
                }
                Boolean value = D().L().F.getValue();
                if (value == null) {
                    z2 = true;
                } else {
                    Intrinsics.checkNotNull(value);
                    z2 = value.booleanValue();
                }
                if (z2) {
                    kg8.e("PhotoOliveSection", "show bottom menu", null);
                    Context B2 = B();
                    if (B2 == null || (resources = B2.getResources()) == null) {
                        i = ogj.a(R$dimen.photopage_olive_tips_snackbar_margin_bottom_default);
                    } else {
                        i = resources.getDimensionPixelSize(R$dimen.photopage_olive_tips_snackbar_margin_bottom);
                    }
                }
                COUISnackBar make = COUISnackBar.make(view, (String) this.k.getValue(), 4000, i);
                make.setOnAction(R$string.photopage_button_olive_tag_open, this.i);
                make.show();
                make.setOnStatusChangeListener(new e(this));
                this.g = make;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.u("PhotoOliveSection", null, f.INSTANCE, 2);
            }
        }
    }

    public final void g0(String str, boolean z) {
        View view;
        kg8.c("PhotoOliveSection", 3, new ngg(z, str));
        if (!z) {
            COUISnackBar cOUISnackBar = this.h;
            if (cOUISnackBar != null) {
                cOUISnackBar.dismiss();
            }
            this.h = null;
        } else if (this.h == null && (view = this.d) != null) {
            String string = view.getResources().getString(R$string.photopage_olive_hdr_high_resolution_tips_transform_to_compatible_formats);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = view.getResources().getString(com.oplus.gallery.basebiz.R$string.common_go_to_operate);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            COUISnackBar make = COUISnackBar.make(view, string, 4000);
            make.setOnAction(string2, this.j);
            make.show();
            make.setOnStatusChangeListener(new ogg(this));
            this.h = make;
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class e implements COUISnackBar.OnStatusChangeListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoOliveSection f14414a;

        public e(PhotoOliveSection photoOliveSection) {
            this.f14414a = photoOliveSection;
        }

        @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
        public final void onDismissed(COUISnackBar cOUISnackBar) {
            this.f14414a.g = null;
        }

        @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
        public final void onShown(COUISnackBar cOUISnackBar) {
        }
    }
}
