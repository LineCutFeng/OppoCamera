package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.jj5;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoDerivativeData.kt */
/* loaded from: classes7.dex */
public final class PhotoDerivativeData {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f14559a = LazyKt.lazy(new c(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(new b(this));
    public final Lazy d = LazyKt.lazy(new Function0<Flow<? extends jj5>>(this) { // from class: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2
        final /* synthetic */ PhotoDerivativeData this$0;

        {
            this.this$0 = r1;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0009: RETURN  
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1 : 0x0006: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow : 0x0002: IGET  (r1v2 kotlinx.coroutines.flow.MutableStateFlow A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2.this$0 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData.g kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes7.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1, state: NOT_LOADED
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
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData r1 = r1.this$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = r1.g
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctContent$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final Lazy e = LazyKt.lazy(new Function0<Flow<? extends jj5>>(this) { // from class: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2
        final /* synthetic */ PhotoDerivativeData this$0;

        {
            this.this$0 = r1;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            PhotoDerivativeData photoDerivativeData = this.this$0;
            return FlowKt.distinctUntilChanged(FlowKt.combineTransform(photoDerivativeData.g, photoDerivativeData.h, photoDerivativeData.i, new PhotoDerivativeData$diffedFocusViewDataWhenPresentAndIdle$2$invoke$$inlined$activeWhen$1(null)));
        }
    });
    public final Lazy f = LazyKt.lazy(new Function0<Flow<? extends jj5>>(this) { // from class: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2
        final /* synthetic */ PhotoDerivativeData this$0;

        {
            this.this$0 = r1;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0009: RETURN  
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1 : 0x0006: CONSTRUCTOR  (r0v0 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1 A[REMOVE]) = 
                  (wrap: kotlinx.coroutines.flow.MutableStateFlow : 0x0002: IGET  (r1v2 kotlinx.coroutines.flow.MutableStateFlow A[REMOVE]) = 
                  (wrap: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData : 0x0000: IGET  (r1v1 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData A[REMOVE]) = 
                  (r1v0 'this' com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2 A[IMMUTABLE_TYPE, THIS])
                 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2.this$0 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData)
                 com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData.g kotlinx.coroutines.flow.MutableStateFlow)
                 call: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1.<init>(kotlinx.coroutines.flow.MutableStateFlow):void type: CONSTRUCTOR)
                 in method: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2.invoke():kotlinx.coroutines.flow.Flow<? extends com.oplus.aiunit.vision.jj5>, file: classes7.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1, state: NOT_LOADED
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
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData r1 = r1.this$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = r1.g
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1 r0 = new com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2$invoke$$inlined$filter$1
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$diffedFocusViewDataDistinctUi$2.invoke():kotlinx.coroutines.flow.Flow");
        }
    });
    public final MutableStateFlow g;
    public final MutableStateFlow h;
    public final MutableStateFlow i;

    /* compiled from: PhotoDerivativeData.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ PhotoDerivativeData this$0;

        /* compiled from: PhotoDerivativeData.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoDerivativeData$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0870a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final C0870a INSTANCE = new C0870a();

            public C0870a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                String str = null;
                String str2 = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : photoItemViewData2.c;
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    str = photoItemViewData.c;
                }
                return Boolean.valueOf(Intrinsics.areEqual(str2, str));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoDerivativeData photoDerivativeData) {
            super(0);
            this.this$0 = photoDerivativeData;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(this.this$0.g, C0870a.INSTANCE);
        }
    }

    /* compiled from: PhotoDerivativeData.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ PhotoDerivativeData this$0;

        /* compiled from: PhotoDerivativeData.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                Integer num = null;
                Integer valueOf = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData2.i);
                if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                    num = Integer.valueOf(photoItemViewData.i);
                }
                return Boolean.valueOf(Intrinsics.areEqual(valueOf, num));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoDerivativeData photoDerivativeData) {
            super(0);
            this.this$0 = photoDerivativeData;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(this.this$0.g, a.INSTANCE);
        }
    }

    /* compiled from: PhotoDerivativeData.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<Flow<? extends jj5>> {
        final /* synthetic */ PhotoDerivativeData this$0;

        /* compiled from: PhotoDerivativeData.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function2<jj5, jj5, Boolean> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final Boolean invoke(jj5 jj5, jj5 jj52) {
                boolean z;
                PhotoItemViewData photoItemViewData;
                PhotoItemViewData photoItemViewData2;
                PhotoItemViewData photoItemViewData3;
                PhotoItemViewData photoItemViewData4;
                String str = null;
                if (Intrinsics.areEqual((jj52 == null || (photoItemViewData4 = jj52.b) == null) ? null : Integer.valueOf(photoItemViewData4.b), (jj52 == null || (photoItemViewData3 = jj52.f5920a) == null) ? null : Integer.valueOf(photoItemViewData3.b))) {
                    String str2 = (jj52 == null || (photoItemViewData2 = jj52.b) == null) ? null : photoItemViewData2.c;
                    if (!(jj52 == null || (photoItemViewData = jj52.f5920a) == null)) {
                        str = photoItemViewData.c;
                    }
                    if (Intrinsics.areEqual(str2, str)) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoDerivativeData photoDerivativeData) {
            super(0);
            this.this$0 = photoDerivativeData;
        }

        /* Return type fixed from 'kotlinx.coroutines.flow.Flow<com.oplus.aiunit.vision.jj5>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Flow<? extends jj5> invoke() {
            return FlowKt.distinctUntilChanged(this.this$0.g, a.INSTANCE);
        }
    }

    public PhotoDerivativeData(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        new WeakReference(photoViewModel);
        this.g = photoViewModel.H().f;
        this.h = photoViewModel.S().w;
        this.i = photoViewModel.S().D;
    }
}
