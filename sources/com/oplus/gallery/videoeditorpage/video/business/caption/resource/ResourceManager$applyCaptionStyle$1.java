package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.webkit.ProxyConfig;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.hpc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pv7;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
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
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00a4: INVOKE  
      (r0v3 'captionStyleResourceManager' com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager)
      (r10v9 'styleItem' com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl : 0x00a1: CONSTRUCTOR  (r1v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl A[REMOVE]) = 
      (r2v5 'lifecycleCoroutineScope' androidx.lifecycle.LifecycleCoroutineScope)
      (r10v9 'styleItem' com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem)
      (r3v4 'i' int)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5 : 0x009e: CONSTRUCTOR  (r4v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5 A[REMOVE]) = 
      (r5v0 'styleViewData2' com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData A[DONT_INLINE, SKIP_ARG])
      (r6v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[DONT_INLINE, SKIP_ARG])
      (r9v3 'function2' kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[DONT_INLINE, SKIP_ARG])
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.5.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData, com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, kotlin.jvm.functions.Function2):void type: CONSTRUCTOR)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.StyleDownloadListenerImpl.<init>(androidx.lifecycle.LifecycleCoroutineScope, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, int, kotlin.jvm.functions.Function3):void type: CONSTRUCTOR)
     type: VIRTUAL call: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager.loadStyleAndFont(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, com.oplus.aiunit.vision.oae):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.invokeSuspend(java.lang.Object):java.lang.Object, file: classes11.dex
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.dex.regions.Region.generate(Region.java:35)
    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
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
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x005b: ONE_ARG  (r0v9 'unused' kotlinx.coroutines.Job) = 
      (wrap: kotlinx.coroutines.Job : 0x0000: INVOKE  
      (r0v5 'lifecycleCoroutineScope' androidx.lifecycle.LifecycleCoroutineScope)
      (r1v4 'io2' kotlinx.coroutines.CoroutineDispatcher)
      (null kotlinx.coroutines.CoroutineStart)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 : 0x0056: CONSTRUCTOR  (r13v2 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[REMOVE]) = 
      (r4v1 'styleViewData' com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData A[DONT_INLINE, SKIP_ARG])
      (r11v0 'captionStyleItem' com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem A[DONT_INLINE, SKIP_ARG])
      (r6v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[DONT_INLINE, SKIP_ARG])
      (r7v0 'function2' kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[DONT_INLINE, SKIP_ARG])
      (r12v0 'i2' int A[DONT_INLINE, SKIP_ARG])
      (null kotlin.coroutines.Continuation)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
      (2 int)
      (null java.lang.Object)
     type: STATIC call: kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job)
     in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.5.invoke(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, int, boolean):void, file: classes11.dex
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
    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
    Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0011: RETURN  
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 : 0x000e: CONSTRUCTOR  (r8v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[REMOVE]) = 
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData : 0x0002: IGET  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData A[REMOVE]) = 
      (r7v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.$captionStyle com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData)
      (wrap: com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem : 0x0004: IGET  (r2v0 com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem A[REMOVE]) = 
      (r7v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.$item com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem)
      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager : 0x0006: IGET  (r3v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[REMOVE]) = 
      (r7v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.this$0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
      (wrap: kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> : 0x0008: IGET  (r4v0 kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[REMOVE]) = 
      (r7v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.$installedCallback kotlin.jvm.functions.Function2)
      (wrap: int : 0x000a: IGET  (r5v0 int A[REMOVE]) = 
      (r7v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3 A[IMMUTABLE_TYPE, THIS])
     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.$pos int)
      (r9v0 'continuation' kotlin.coroutines.Continuation<?>)
     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
     in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.create(java.lang.Object, kotlin.coroutines.Continuation<?>):kotlin.coroutines.Continuation<kotlin.Unit>, file: classes11.dex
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
    Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3
    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:720)
    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:676)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
    	... 10 more
    */
/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ResourceManager$applyCaptionStyle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StyleViewData $captionStyle;
    final /* synthetic */ Function2<String, DownloadItem, Unit> $installedCallback;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ResourceManager this$0;

    /* compiled from: ResourceManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$3", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/resource/ResourceManager$applyCaptionStyle$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,539:1\n1#2:540\n*E\n"})
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$3  reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(resourceManager, styleViewData, function2, str, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            hpc hpc;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                resourceManager.installCaptionStyleAssert(styleViewData, function2);
                String str = str;
                if (!(str == null || (hpc = resourceManager.getAssetManager()) == null)) {
                    hpc.b(str);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceManager$applyCaptionStyle$1(StyleViewData styleViewData, ResourceManager resourceManager, int i, Function2<? super String, ? super DownloadItem, Unit> function2, Continuation<? super ResourceManager$applyCaptionStyle$1> continuation) {
        super(2, continuation);
        this.$captionStyle = styleViewData;
        this.this$0 = resourceManager;
        this.$position = i;
        this.$installedCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResourceManager$applyCaptionStyle$1(this.$captionStyle, this.this$0, this.$position, this.$installedCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String str;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("ResourceManager", 3, AnonymousClass1.INSTANCE);
            FontViewData fontViewData = this.$captionStyle.getFontViewData();
            if (fontViewData != null) {
                str = fontViewData.getLocalPath();
            } else {
                str = null;
            }
            if (str != null) {
                Intrinsics.checkNotNullParameter(str, "filePath");
                z = pv7.w(str);
            } else {
                z = true;
            }
            String localPath = this.$captionStyle.getLocalPath();
            Intrinsics.checkNotNullParameter(localPath, "filePath");
            final boolean w = pv7.w(localPath);
            final StyleViewData styleViewData = this.$captionStyle;
            kg8.c("ResourceManager", 3, new Function0<String>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.2
                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "applyCaptionStyle [IO]: style file exists localPath: '" + styleViewData.getLocalPath() + "' -> " + w;
                }
            });
            if (!z || !w) {
                final CaptionStyleItem styleItem = this.$captionStyle.toStyleItem();
                if (!(StringsKt__StringsJVMKt.startsWith$default(styleItem.getResourceUrl(), ProxyConfig.MATCH_HTTPS, false, 2, null))) {
                    return Unit.INSTANCE;
                }
                kg8.c("ResourceManager", 3, new Function0<String>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.4
                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "applyCaptionStyle [IO]: starting download for style item: " + styleItem.getLocalPath();
                    }
                });
                CaptionStyleResourceManager captionStyleResourceManager = this.this$0.styleResourceManager;
                LifecycleCoroutineScope lifecycleCoroutineScope = this.this$0.captionScope;
                int i = this.$position;
                final StyleViewData styleViewData2 = this.$captionStyle;
                final ResourceManager resourceManager = this.this$0;
                final Function2<String, DownloadItem, Unit> function2 = this.$installedCallback;
                captionStyleResourceManager.loadStyleAndFont(styleItem, new StyleDownloadListenerImpl(lifecycleCoroutineScope, styleItem, i, new Function3<CaptionStyleItem, Integer, Boolean, Unit>() { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1.5

                    /* compiled from: ResourceManager.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$2", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$2  reason: invalid class name */
                    /* loaded from: classes11.dex */
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
                            return new AnonymousClass2(resourceManager2, i2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                resourceManager2.notifyDownloadProgressCallback.invoke(PageType.PAGE_TYPE_STYLE, Boxing.boxInt(i2));
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /*  JADX ERROR: Inner class code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:305)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006f: ONE_ARG  (r0v9 'unused' kotlinx.coroutines.Job) = 
                          (wrap: kotlinx.coroutines.Job : 0x0000: INVOKE  
                          (r0v6 'lifecycleCoroutineScope' androidx.lifecycle.LifecycleCoroutineScope)
                          (r1v0 'main' kotlinx.coroutines.MainCoroutineDispatcher)
                          (null kotlinx.coroutines.CoroutineStart)
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 : 0x006a: CONSTRUCTOR  (r10v9 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[REMOVE]) = 
                          (r4v0 'resourceManager2' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[DONT_INLINE, SKIP_ARG])
                          (r5v0 'styleViewData' com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData A[DONT_INLINE, SKIP_ARG])
                          (r6v0 'function2' kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[DONT_INLINE, SKIP_ARG])
                          (r7v0 'i' int A[DONT_INLINE, SKIP_ARG])
                          (null kotlin.coroutines.Continuation)
                         call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
                          (2 int)
                          (null java.lang.Object)
                         type: STATIC call: kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.CoroutineScope, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart, kotlin.jvm.functions.Function2, int, java.lang.Object):kotlinx.coroutines.Job)
                         in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.invokeSuspend(java.lang.Object):java.lang.Object, file: classes11.dex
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
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 : 0x000c: CONSTRUCTOR  (r7v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[REMOVE]) = 
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager : 0x0002: IGET  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager A[REMOVE]) = 
                          (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[IMMUTABLE_TYPE, THIS])
                         com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.this$0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData : 0x0004: IGET  (r2v0 com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData A[REMOVE]) = 
                          (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[IMMUTABLE_TYPE, THIS])
                         com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.$captionStyle com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData)
                          (wrap: kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> : 0x0006: IGET  (r3v0 kotlin.jvm.functions.Function2<java.lang.String, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem, kotlin.Unit> A[REMOVE]) = 
                          (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[IMMUTABLE_TYPE, THIS])
                         com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.$installedCallback kotlin.jvm.functions.Function2)
                          (wrap: int : 0x0008: IGET  (r4v0 int A[REMOVE]) = 
                          (r6v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2 A[IMMUTABLE_TYPE, THIS])
                         com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.$pos int)
                          (r8v0 'continuation' kotlin.coroutines.Continuation<?>)
                         call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData, kotlin.jvm.functions.Function2, int, kotlin.coroutines.Continuation):void type: CONSTRUCTOR)
                         in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2.create(java.lang.Object, kotlin.coroutines.Continuation<?>):kotlin.coroutines.Continuation<kotlin.Unit>, file: classes11.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.applyCaptionStyle.1.5.3.2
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
                    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3  reason: invalid class name */
                    /* loaded from: classes11.dex */
                    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;

                        /* compiled from: ResourceManager.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                        @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2", f = "ResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$applyCaptionStyle$1$5$3$2  reason: invalid class name */
                        /* loaded from: classes11.dex */
                        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            int label;

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj2, Continuation<?> continuation) {
                                return new AnonymousClass2(resourceManager2, styleViewData, function2, i, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    resourceManager2.installCaptionStyleAssert(styleViewData, function2);
                                    resourceManager2.notifyDownloadProgressCallback.invoke(PageType.PAGE_TYPE_STYLE, Boxing.boxInt(i));
                                    return Unit.INSTANCE;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass3(styleViewData, captionStyleItem, resourceManager, function2, i2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label == 0) {
                                ResultKt.throwOnFailure(obj);
                                styleViewData.setLocalPath(captionStyleItem.getLocalPath());
                                styleViewData.setDownloadState(captionStyleItem.getDownloadState());
                                resourceManager.styleResourceManager.save(captionStyleItem);
                                FontViewData fontViewData = styleViewData.getFontViewData();
                                if (fontViewData != null) {
                                    CaptionStyleItem captionStyleItem = captionStyleItem;
                                    ResourceManager resourceManager = resourceManager;
                                    CaptionFontItem fontItem = captionStyleItem.getFontItem();
                                    if (fontItem != null) {
                                        fontViewData.setLocalPath(fontItem.getLocalPath());
                                        fontViewData.setDownloadState(fontItem.getDownloadState());
                                        resourceManager.fontResourceManager.save(fontItem);
                                    }
                                }
                                LifecycleCoroutineScope lifecycleCoroutineScope = resourceManager.captionScope;
                                MainCoroutineDispatcher main = Dispatchers.getMain();
                                final ResourceManager resourceManager2 = resourceManager;
                                final StyleViewData styleViewData = styleViewData;
                                final Function2<String, DownloadItem, Unit> function2 = function2;
                                final int i = i2;
                                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass2(null), 2, null);
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(CaptionStyleItem captionStyleItem, Integer num, Boolean bool) {
                        invoke(captionStyleItem, num.intValue(), bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final CaptionStyleItem captionStyleItem, final int i2, boolean z2) {
                        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
                        CaptionFontItem fontItem = captionStyleItem.getFontItem();
                        int progress = fontItem != null ? fontItem.getProgress() : 0;
                        styleViewData2.setProgress(captionStyleItem.getProgress());
                        FontViewData fontViewData2 = styleViewData2.getFontViewData();
                        if (fontViewData2 != null) {
                            fontViewData2.setProgress(progress);
                        }
                        LifecycleCoroutineScope lifecycleCoroutineScope2 = resourceManager.captionScope;
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        final ResourceManager resourceManager2 = resourceManager;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope2, main, null, new AnonymousClass2(null), 2, null);
                        if (z2) {
                            LifecycleCoroutineScope lifecycleCoroutineScope = resourceManager.captionScope;
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            final StyleViewData styleViewData = styleViewData2;
                            final ResourceManager resourceManager = resourceManager;
                            final Function2<String, DownloadItem, Unit> function2 = function2;
                            Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, io2, null, new AnonymousClass3(null), 2, null);
                        }
                    }
                }));
            } else {
                LifecycleCoroutineScope lifecycleCoroutineScope = this.this$0.captionScope;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                final ResourceManager resourceManager = this.this$0;
                final StyleViewData styleViewData = this.$captionStyle;
                final Function2<String, DownloadItem, Unit> function2 = this.$installedCallback;
                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, main, null, new AnonymousClass3(null), 2, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResourceManager$applyCaptionStyle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
