package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.hpc;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/*  JADX ERROR: Class process error: JadxRuntimeException
    jadx.core.utils.exceptions.JadxRuntimeException: Code generation error after restart
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:52)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
    	at jadx.core.ProcessClass.process(ProcessClass.java:63)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:87)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:300)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:265)
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002e: INVOKE  
      (r8v3 'captionFontResourceManager' com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager)
      (r0v2 'resourceId' java.lang.String)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl : 0x002b: CONSTRUCTOR  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl A[REMOVE]) = 
      (r2v1 'lifecycleCoroutineScope' androidx.lifecycle.LifecycleCoroutineScope)
      (r3v0 'i' int)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1 : 0x0028: CONSTRUCTOR  (r4v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1 A[REMOVE]) = 
      (r5v0 'fontViewData' com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData A[DONT_INLINE, SKIP_ARG])
      (r6v0 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[DONT_INLINE, SKIP_ARG])
      (r7v2 'function2' kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[DONT_INLINE, SKIP_ARG])
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1.1.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData, com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, kotlin.jvm.functions.Function2):void type: CONSTRUCTOR)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.FontDownloadListenerImpl.<init>(androidx.lifecycle.LifecycleCoroutineScope, int, kotlin.jvm.functions.Function3):void type: CONSTRUCTOR)
     type: VIRTUAL call: com.oplus.aiunit.vision.bv1.loadFile(java.lang.String, com.oplus.aiunit.vision.oae):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes11.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005e: ONE_ARG  (r0v8 'unused' kotlinx.coroutines.Job) = 
      (wrap: kotlinx.coroutines.Job : 0x0000: INVOKE  
      (r0v6 'lifecycleCoroutineScope' androidx.lifecycle.LifecycleCoroutineScope)
      (r1v2 'main' kotlinx.coroutines.MainCoroutineDispatcher)
      (null kotlinx.coroutines.CoroutineStart)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 : 0x0059: CONSTRUCTOR  (r10v2 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[REMOVE]) = 
      (r4v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[DONT_INLINE, SKIP_ARG])
      (r5v2 'fontViewData' com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData A[DONT_INLINE, SKIP_ARG])
      (r6v1 'function2' kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[DONT_INLINE, SKIP_ARG])
      (r11v0 'i2' int A[DONT_INLINE, SKIP_ARG])
      (null kotlin.coroutines.Continuation)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
      (2 int)
      (null java.lang.Object)
     type: STATIC call: kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job)
     in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1.1.invoke(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem, int, boolean):void, file: classes11.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000f: RETURN  
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 : 0x000c: CONSTRUCTOR  (r7v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[REMOVE]) = 
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager : 0x0002: IGET  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[REMOVE]) = 
      (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.this$0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData : 0x0004: IGET  (r2v0 com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData A[REMOVE]) = 
      (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.$captionFont com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData)
      (wrap: kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> : 0x0006: IGET  (r3v0 kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[REMOVE]) = 
      (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.$installedCallback kotlin.jvm.functions.Function2)
      (wrap: int : 0x0008: IGET  (r4v0 int A[REMOVE]) = 
      (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.$pos int)
      (r8v0 'continuation' kotlin.coroutines.Continuation<?>)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
     in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2.create(java.lang.Object, kotlin.coroutines.Continuation<?>):kotlin.coroutines.Continuation<kotlin.Unit>, file: classes11.dex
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
    	... 5 more
    Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionFont.1.1.2
    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:720)
    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:676)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
    	... 15 more
    */
/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$applyCaptionFont$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FontViewData $captionFont;
    final /* synthetic */ Function2<String, DownloadItem, Unit> $installedCallback;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ResourceManager this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$applyCaptionFont$1(ResourceManager resourceManager, FontViewData fontViewData, int i, Function2<? super String, ? super DownloadItem, Unit> function2, Continuation<? super ResourceManager$applyCaptionFont$1> continuation) {
        super(2, continuation);
        this.this$0 = resourceManager;
        this.$captionFont = fontViewData;
        this.$position = i;
        this.$installedCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$applyCaptionFont$1(this.this$0, this.$captionFont, this.$position, this.$installedCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CaptionFontResourceManager captionFontResourceManager = this.this$0.fontResourceManager;
            String resourceId = this.$captionFont.getResourceId();
            LifecycleCoroutineScope lifecycleCoroutineScope = this.this$0.captionScope;
            int i = this.$position;
            final FontViewData fontViewData = this.$captionFont;
            final ResourceManager resourceManager = this.this$0;
            final Function2<String, DownloadItem, Unit> function2 = this.$installedCallback;
            captionFontResourceManager.loadFile(resourceId, new FontDownloadListenerImpl(lifecycleCoroutineScope, i, new Function3<CaptionFontItem, Integer, Boolean, Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1.1

                /* compiled from: ResourceManager.kt */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$1  reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
                        return new AnonymousClass1(resourceManager2, i2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            resourceManager2.notifyDownloadProgressCallback.invoke(PageType.PAGE_TYPE_FONT, Boxing.boxInt(i2));
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* compiled from: ResourceManager.kt */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionFont$1$1$2  reason: invalid class name */
                /* loaded from: classes11.dex */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(resourceManager, fontViewData, function2, i2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        String str;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            hpc hpc = resourceManager.getAssetManager();
                            if (hpc != null) {
                                str = hpc.b(fontViewData.getLocalPath());
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "";
                            }
                            function2.invoke(str, fontViewData);
                            resourceManager.notifyDownloadProgressCallback.invoke(PageType.PAGE_TYPE_FONT, Boxing.boxInt(i2));
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(CaptionFontItem captionFontItem, Integer num, Boolean bool) {
                    invoke(captionFontItem, num.intValue(), bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(CaptionFontItem captionFontItem, final int i2, boolean z) {
                    Intrinsics.checkNotNullParameter(captionFontItem, MapController.ITEM_LAYER_TAG);
                    fontViewData.setProgress(captionFontItem.getProgress());
                    LifecycleCoroutineScope lifecycleCoroutineScope2 = resourceManager.captionScope;
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    final ResourceManager resourceManager2 = resourceManager;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, main, null, new AnonymousClass1(null), 2, null);
                    if (z) {
                        fontViewData.setDownloadState(captionFontItem.getDownloadState());
                        fontViewData.setLocalPath(captionFontItem.getLocalPath());
                        resourceManager.fontResourceManager.save(captionFontItem);
                        LifecycleCoroutineScope lifecycleCoroutineScope = resourceManager.captionScope;
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        final ResourceManager resourceManager = resourceManager;
                        final FontViewData fontViewData = fontViewData;
                        final Function2<String, DownloadItem, Unit> function2 = function2;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass2(null), 2, null);
                    }
                }
            }));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$applyCaptionFont$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
