package com.oplus.gallery.videoeditorpage.video.business.caption.resource;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.hpc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.q13;
import com.oplus.aiunit.vision.r3a;
import com.oplus.aiunit.vision.tfj;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager;
import com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewDataKt;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ResourceManager.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 O2\u00020\u0001:\u0001OBO\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00103\u001a\u000202\u00126\u00107\u001a2\u0012\u0013\u0012\u001105¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(6\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\bM\u0010NJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J2\u0010\n\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0002JL\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102:\u0010\u001a\u001a6\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00040\u0012j\u0002`\u0019H\u0002J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J3\u0010'\u001a\u00020\u00042+\u0010&\u001a'\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170#¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00040\"j\u0002`%J3\u0010(\u001a\u00020\u00042+\u0010&\u001a'\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170#¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00040\"j\u0002`%JR\u0010*\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u001f2:\u0010\u001a\u001a6\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00040\u0012j\u0002`\u0019JR\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\u001f2:\u0010\u001a\u001a6\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00040\u0012j\u0002`\u0019J\u0006\u0010.\u001a\u00020\u0004R\u0014\u00100\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104RD\u00107\u001a2\u0012\u0013\u0012\u001105¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(6\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0017098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;RT\u0010<\u001aB\u0012\u0004\u0012\u00020\u0013\u00128\u00126\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00040\u0012j\u0002`\u0019098\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010;R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020>0=8\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER?\u0010F\u001a+\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170#¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"j\u0004\u0018\u0001`%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR?\u0010H\u001a+\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00170#¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"j\u0004\u0018\u0001`%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\u0016\u0010L\u001a\u0004\u0018\u00010I8BX\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006P"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/ResourceManager;", "", "", "requestNetwork", "", "handleNetworkStyleData", "Lkotlin/Function0;", "onAllowOpenNetwork", "onDisallowOpenNetwork", "onDisallowShowDialog", "showNetPermissionDialog", "handleNetworkFontData", "Lcom/oplus/gallery/videoeditorpage/resource/util/ErrorCode;", "errCode", "retryFunc", "handleNetworkError", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/StyleViewData;", "captionStyle", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "assetPackageId", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/DownloadItem;", MapController.ITEM_LAYER_TAG, "Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/AssertPackageInstalledCallback;", "installedCallback", "installCaptionStyleAssert", "assetPackageFilePath", "onFinishAssetPackageInstallation", "filePath", "", "getAssetType", "getCaptionType", "Lkotlin/Function1;", "", "resourceItems", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/LocalResourceLoadedCallback;", "itemsLoadedCallback", "fetchStylesData", "fetchFontsData", "position", "applyCaptionStyle", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "captionFont", "applyCaptionFont", Action.LIFE_CIRCLE_VALUE_DESTROY, "Landroid/content/Context;", "context", "Landroid/content/Context;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "captionScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/PageType;", "pageType", "notifyDownloadProgressCallback", "Lkotlin/jvm/functions/Function2;", "", "installedDownloadItems", "Ljava/util/Map;", "resourceInstalledCallback", "", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/CaptionResourceType;", "resourceTypeIndex", "Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager;", "styleResourceManager", "Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager;", "Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager;", "fontResourceManager", "Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionFontResourceManager;", "fontItemsLoadedCallback", "Lkotlin/jvm/functions/Function1;", "styleItemsLoadedCallback", "Lcom/oplus/aiunit/vision/hpc;", "getAssetManager", "()Lcom/oplus/aiunit/vision/hpc;", "assetManager", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleCoroutineScope;Lkotlin/jvm/functions/Function2;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ResourceManager {
    private static final String CAPTION_ANIMATION_SUFFIX = ".captionanimation";
    private static final String CAPTION_CONTEXT_SUFFIX = ".captioncontext";
    private static final String CAPTION_IN_ANIMATION_SUFFIX = ".captioninanimation";
    private static final String CAPTION_NORMAL_SUFFIX = ".captionstyle";
    private static final String CAPTION_OUT_ANIMATION_SUFFIX = ".captionoutanimation";
    private static final String CAPTION_RENDERER_SUFFIX = ".captionrenderer";
    public static final Companion Companion = new Companion(null);
    private static final String HTTPS_PREFIX = "https";
    private static final String TAG = "ResourceManager";
    private final LifecycleCoroutineScope captionScope;
    private final Context context;
    private Function1<? super List<? extends DownloadItem>, Unit> fontItemsLoadedCallback;
    private final CaptionFontResourceManager fontResourceManager;
    private final Function2<PageType, Integer, Unit> notifyDownloadProgressCallback;
    private Function1<? super List<? extends DownloadItem>, Unit> styleItemsLoadedCallback;
    private final CaptionStyleResourceManager styleResourceManager;
    private final Map<String, DownloadItem> installedDownloadItems = new LinkedHashMap();
    private final Map<String, Function2<String, DownloadItem, Unit>> resourceInstalledCallback = new LinkedHashMap();
    private final Map<String, CaptionResourceType> resourceTypeIndex = MapsKt.mapOf(TuplesKt.to(CAPTION_NORMAL_SUFFIX, CaptionResourceType.NORMAL_CAPTION), TuplesKt.to(CAPTION_RENDERER_SUFFIX, CaptionResourceType.MODULAR_RENDERER_CAPTION), TuplesKt.to(CAPTION_CONTEXT_SUFFIX, CaptionResourceType.MODULAR_CONTEXT_CAPTION), TuplesKt.to(CAPTION_ANIMATION_SUFFIX, CaptionResourceType.MODULAR_ANIMATION_CAPTION), TuplesKt.to(CAPTION_IN_ANIMATION_SUFFIX, CaptionResourceType.MODULAR_IN_ANIMATION_CAPTION), TuplesKt.to(CAPTION_OUT_ANIMATION_SUFFIX, CaptionResourceType.MODULAR_OUT_ANIMATION_CAPTION));

    /* compiled from: ResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/resource/ResourceManager$Companion;", "", "()V", "CAPTION_ANIMATION_SUFFIX", "", "CAPTION_CONTEXT_SUFFIX", "CAPTION_IN_ANIMATION_SUFFIX", "CAPTION_NORMAL_SUFFIX", "CAPTION_OUT_ANIMATION_SUFFIX", "CAPTION_RENDERER_SUFFIX", "HTTPS_PREFIX", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType, ? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public ResourceManager(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, Function2<? super PageType, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "captionScope");
        Intrinsics.checkNotNullParameter(function2, "notifyDownloadProgressCallback");
        this.context = context;
        this.captionScope = lifecycleCoroutineScope;
        this.notifyDownloadProgressCallback = function2;
        this.styleResourceManager = new CaptionStyleResourceManager(context, lifecycleCoroutineScope);
        this.fontResourceManager = new CaptionFontResourceManager(context, lifecycleCoroutineScope);
    }

    /* access modifiers changed from: private */
    public final hpc getAssetManager() {
        hpc hpc;
        NvsStreamingContext nvsStreamingContext;
        dh6 b = dh6.b();
        synchronized (b) {
            if (b.b == null && (nvsStreamingContext = b.f3268a) != null) {
                b.b = new hpc(nvsStreamingContext);
            }
            hpc = b.b;
        }
        if (hpc instanceof hpc) {
            return hpc;
        }
        return null;
    }

    private final int getAssetType(String str) {
        CaptionResourceType captionResourceType = this.resourceTypeIndex.get(q13.b(str));
        if (captionResourceType != null) {
            return captionResourceType.getResourceType();
        }
        return 2;
    }

    private final int getCaptionType(String str) {
        CaptionResourceType captionResourceType = this.resourceTypeIndex.get(q13.b(str));
        if (captionResourceType != null) {
            return captionResourceType.getCaptionType();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public final void handleNetworkError(ErrorCode errorCode, Function0<Unit> function0) {
        if (nt.c()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, tfj.i(Dispatchers.INSTANCE), null, new ResourceManager$handleNetworkError$1(errorCode, null), 2, null);
        }
    }

    /* access modifiers changed from: private */
    public final void handleNetworkFontData(boolean z) {
        this.fontResourceManager.loadList(z, new nae<CaptionFontItem>(this, z) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1
            final /* synthetic */ boolean $requestNetwork;
            final /* synthetic */ ResourceManager this$0;

            {
                this.this$0 = r1;
                this.$requestNetwork = r2;
            }

            @Override // com.oplus.aiunit.vision.nae
            public void onError(ErrorCode errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                ResourceManager resourceManager = this.this$0;
                resourceManager.handleNetworkError(errorCode, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000e: INVOKE  
                      (r0v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
                      (r3v0 'errorCode' com.oplus.gallery.videoeditorpage.resource.util.ErrorCode)
                      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1 : 0x000b: CONSTRUCTOR  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1 A[REMOVE]) = 
                      (r0v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
                      (wrap: boolean : 0x0009: IGET  (r2v1 boolean A[REMOVE]) = 
                      (r2v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1 A[IMMUTABLE_TYPE, THIS])
                     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1.$requestNetwork boolean)
                     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, boolean):void type: CONSTRUCTOR)
                     type: DIRECT call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.handleNetworkError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode):void, file: classes11.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    java.lang.String r0 = "errCode"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r0 = r2.this$0
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1 r1 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1$onError$1
                    boolean r2 = r2.$requestNetwork
                    r1.<init>(r0, r2)
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$handleNetworkError(r0, r3, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkFontData$1.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode):void");
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>] */
            @Override // com.oplus.aiunit.vision.nae
            public void onLoadFinish(List<? extends CaptionFontItem> list) {
                Intrinsics.checkNotNullParameter(list, "items");
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem>] */
            @Override // com.oplus.aiunit.vision.nae
            public void onLoadRefresh(List<? extends CaptionFontItem> list) {
                Intrinsics.checkNotNullParameter(list, "items");
                List<? extends CaptionFontItem> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (CaptionFontItem captionFontItem : list2) {
                    arrayList.add(FontViewDataKt.toFont(captionFontItem));
                }
                if (!arrayList.isEmpty()) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.captionScope, Dispatchers.getMain(), null, new ResourceManager$handleNetworkFontData$1$onLoadRefresh$1(this.this$0, arrayList, null), 2, null);
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(this.this$0.captionScope, Dispatchers.getIO(), null, new ResourceManager$handleNetworkFontData$1$onLoadRefresh$2(this.this$0, arrayList, null), 2, null);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public final void handleNetworkStyleData(boolean z) {
        this.styleResourceManager.loadList(z, new nae<CaptionStyleItem>(this, z) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1
            final /* synthetic */ boolean $requestNetwork;
            final /* synthetic */ ResourceManager this$0;

            {
                this.this$0 = r1;
                this.$requestNetwork = r2;
            }

            @Override // com.oplus.aiunit.vision.nae
            public void onError(ErrorCode errorCode) {
                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                ResourceManager resourceManager = this.this$0;
                resourceManager.handleNetworkError(errorCode, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000e: INVOKE  
                      (r0v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
                      (r3v0 'errorCode' com.oplus.gallery.videoeditorpage.resource.util.ErrorCode)
                      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1 : 0x000b: CONSTRUCTOR  (r1v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1 A[REMOVE]) = 
                      (r0v1 'resourceManager' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager)
                      (wrap: boolean : 0x0009: IGET  (r2v1 boolean A[REMOVE]) = 
                      (r2v0 'this' com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1 A[IMMUTABLE_TYPE, THIS])
                     com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1.$requestNetwork boolean)
                     call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1.<init>(com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager, boolean):void type: CONSTRUCTOR)
                     type: DIRECT call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.handleNetworkError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode):void, file: classes11.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    java.lang.String r0 = "errCode"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r0 = r2.this$0
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1 r1 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onError$1
                    boolean r2 = r2.$requestNetwork
                    r1.<init>(r0, r2)
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$handleNetworkError(r0, r3, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode):void");
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>] */
            @Override // com.oplus.aiunit.vision.nae
            public void onLoadFinish(List<? extends CaptionStyleItem> list) {
                Intrinsics.checkNotNullParameter(list, "items");
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>] */
            @Override // com.oplus.aiunit.vision.nae
            public void onLoadRefresh(List<? extends CaptionStyleItem> list) {
                boolean z2;
                Intrinsics.checkNotNullParameter(list, "items");
                kg8.c("ResourceManager", 3, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000d: INVOKE  
                      ("ResourceManager")
                      (3 int)
                      (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1 : 0x0007: CONSTRUCTOR  (r0v1 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1 A[REMOVE]) = (r11v0 'list' java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>) call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1.<init>(java.util.List):void type: CONSTRUCTOR)
                     type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1.onLoadRefresh(java.util.List<? extends com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>):void, file: classes11.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    java.lang.String r0 = "items"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1 r0 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$1
                    r0.<init>(r11)
                    java.lang.String r1 = "ResourceManager"
                    r2 = 3
                    com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                    java.lang.Iterable r11 = (java.lang.Iterable) r11
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r0 = r10.this$0
                    java.util.ArrayList r1 = new java.util.ArrayList
                    int r2 = kotlin.collections.CollectionsKt.h(r11)
                    r1.<init>(r2)
                    java.util.Iterator r11 = r11.iterator()
                L_0x0021:
                    boolean r2 = r11.hasNext()
                    r3 = 0
                    if (r2 == 0) goto L_0x005c
                    java.lang.Object r2 = r11.next()
                    com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem r2 = (com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem) r2
                    com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData r4 = com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewDataKt.toStyle(r2)
                    java.lang.String r5 = r2.getFontId()
                    int r5 = r5.length()
                    if (r5 <= 0) goto L_0x003e
                    r5 = 1
                    goto L_0x003f
                L_0x003e:
                    r5 = 0
                L_0x003f:
                    if (r5 == 0) goto L_0x0058
                    com.oplus.gallery.videoeditorpage.resource.manager.CaptionFontResourceManager r5 = com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$getFontResourceManager$p(r0)
                    java.lang.String r2 = r2.getFontId()
                    com.oplus.gallery.videoeditorpage.resource.room.bean.Item r2 = r5.getItem(r2)
                    com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem r2 = (com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem) r2
                    if (r2 == 0) goto L_0x0055
                    com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData r3 = com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewDataKt.toFont(r2)
                L_0x0055:
                    r4.setFontViewData(r3)
                L_0x0058:
                    r1.add(r4)
                    goto L_0x0021
                L_0x005c:
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r11 = r10.this$0
                    androidx.lifecycle.LifecycleCoroutineScope r4 = com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$getCaptionScope$p(r11)
                    kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
                    r6 = 0
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$2 r7 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1$onLoadRefresh$2
                    com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r10 = r10.this$0
                    r7.<init>(r10, r1, r3)
                    r8 = 2
                    r9 = 0
                    kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$handleNetworkStyleData$1.onLoadRefresh(java.util.List):void");
            }
        });
    }

    /* access modifiers changed from: private */
    public final void installCaptionStyleAssert(StyleViewData styleViewData, Function2<? super String, ? super DownloadItem, Unit> function2) {
        this.installedDownloadItems.put(styleViewData.getLocalPath(), styleViewData);
        this.resourceInstalledCallback.put(styleViewData.getLocalPath(), function2);
        int assetType = getAssetType(styleViewData.getLocalPath());
        styleViewData.setCaptionType(getCaptionType(styleViewData.getLocalPath()));
        kg8.c(TAG, 3, new Function0<String>(styleViewData, assetType) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$1
            final /* synthetic */ int $assetType;
            final /* synthetic */ StyleViewData $captionStyle;

            {
                this.$captionStyle = r1;
                this.$assetType = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "installCaptionStyleAssert: start installing style, localPath: " + this.$captionStyle.getLocalPath() + ", assetType: " + this.$assetType;
            }
        });
        hpc assetManager = getAssetManager();
        if (assetManager != null) {
            assetManager.a(styleViewData.getLocalPath(), Integer.valueOf(assetType), new r3a(this) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2
                final /* synthetic */ ResourceManager this$0;

                {
                    this.this$0 = r1;
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onFinishAssetPackageInstallation(String str, String str2, int i) {
                    kg8.c("ResourceManager", 3, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0008: INVOKE  
                          ("ResourceManager")
                          (3 int)
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1 : 0x0002: CONSTRUCTOR  (r0v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1 A[REMOVE]) = (r3v0 'str' java.lang.String), (r4v0 'str2' java.lang.String), (r5v0 'i' int) call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1.<init>(java.lang.String, java.lang.String, int):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2.onFinishAssetPackageInstallation(java.lang.String, java.lang.String, int):void, file: classes11.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1 r0 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageInstallation$1
                        r0.<init>(r3, r4, r5)
                        java.lang.String r5 = "ResourceManager"
                        r1 = 3
                        com.oplus.aiunit.vision.kg8.c(r5, r1, r0)
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r2 = r2.this$0
                        java.lang.String r5 = ""
                        if (r3 != 0) goto L_0x0012
                        r3 = r5
                    L_0x0012:
                        if (r4 != 0) goto L_0x0015
                        r4 = r5
                    L_0x0015:
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$onFinishAssetPackageInstallation(r2, r3, r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2.onFinishAssetPackageInstallation(java.lang.String, java.lang.String, int):void");
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onFinishAssetPackageUpgrading(String str, String str2, int i) {
                    kg8.c("ResourceManager", 3, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0008: INVOKE  
                          ("ResourceManager")
                          (3 int)
                          (wrap: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1 : 0x0002: CONSTRUCTOR  (r0v0 com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1 A[REMOVE]) = (r3v0 'str' java.lang.String), (r4v0 'str2' java.lang.String), (r5v0 'i' int) call: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1.<init>(java.lang.String, java.lang.String, int):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2.onFinishAssetPackageUpgrading(java.lang.String, java.lang.String, int):void, file: classes11.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1 r0 = new com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2$onFinishAssetPackageUpgrading$1
                        r0.<init>(r3, r4, r5)
                        java.lang.String r5 = "ResourceManager"
                        r1 = 3
                        com.oplus.aiunit.vision.kg8.c(r5, r1, r0)
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager r2 = r2.this$0
                        java.lang.String r5 = ""
                        if (r3 != 0) goto L_0x0012
                        r3 = r5
                    L_0x0012:
                        if (r4 != 0) goto L_0x0015
                        r4 = r5
                    L_0x0015:
                        com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager.access$onFinishAssetPackageInstallation(r2, r3, r4)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$installCaptionStyleAssert$2.onFinishAssetPackageUpgrading(java.lang.String, java.lang.String, int):void");
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onAssetProcessError(int i) {
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public final void onFinishAssetPackageInstallation(String str, String str2) {
        DownloadItem downloadItem = this.installedDownloadItems.get(str2);
        if (downloadItem != null && downloadItem.getSelected()) {
            Function2<String, DownloadItem, Unit> function2 = this.resourceInstalledCallback.get(str2);
            if (function2 != null) {
                function2.invoke(str, downloadItem);
            }
            downloadItem.setAssetPackageId(str);
            this.installedDownloadItems.remove(str2);
            this.resourceInstalledCallback.remove(str2);
        }
    }

    /* access modifiers changed from: private */
    public final void showNetPermissionDialog(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        Lazy lazy = NetworkPermissionHelper.f15696a;
        NetworkPermissionHelper.b(this.context, R$string.authorizing_request_network_title, R$string.authorizing_request_network_caption, NetworkPermissionHelper.Scene.CAPTION_LIST, function0, function02, function03);
    }

    public final void applyCaptionFont(FontViewData fontViewData, int i, Function2<? super String, ? super DownloadItem, Unit> function2) {
        String str;
        Intrinsics.checkNotNullParameter(fontViewData, "captionFont");
        Intrinsics.checkNotNullParameter(function2, "installedCallback");
        String localPath = fontViewData.getLocalPath();
        Intrinsics.checkNotNullParameter(localPath, "filePath");
        String str2 = "";
        if (pv7.w(localPath)) {
            hpc assetManager = getAssetManager();
            if (assetManager != null) {
                str = assetManager.b(fontViewData.getLocalPath());
            } else {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
            function2.invoke(str2, fontViewData);
        } else if (!(StringsKt__StringsJVMKt.startsWith$default(fontViewData.toFontItem().getResourceUrl(), "https", false, 2, null))) {
            function2.invoke(str2, fontViewData);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getIO(), null, new ResourceManager$applyCaptionFont$1(this, fontViewData, i, function2, null), 2, null);
        }
    }

    public final void applyCaptionStyle(StyleViewData styleViewData, int i, Function2<? super String, ? super DownloadItem, Unit> function2) {
        Intrinsics.checkNotNullParameter(styleViewData, "captionStyle");
        Intrinsics.checkNotNullParameter(function2, "installedCallback");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getIO(), null, new ResourceManager$applyCaptionStyle$1(styleViewData, this, i, function2, null), 2, null);
    }

    public final void destroy() {
        this.installedDownloadItems.clear();
        this.resourceInstalledCallback.clear();
        this.fontItemsLoadedCallback = null;
        this.styleItemsLoadedCallback = null;
        this.styleResourceManager.release();
        this.fontResourceManager.release();
    }

    public final void fetchFontsData(Function1<? super List<? extends DownloadItem>, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "itemsLoadedCallback");
        this.fontItemsLoadedCallback = function1;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getMain(), null, new ResourceManager$fetchFontsData$1$1(this, null), 2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r7) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchFontsData$2$1
                final /* synthetic */ Throwable $error;

                {
                    this.$error = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "fetchFontsData failed: " + this.$error;
                }
            }, 4);
        }
    }

    public final void fetchStylesData(Function1<? super List<? extends DownloadItem>, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "itemsLoadedCallback");
        this.styleItemsLoadedCallback = function1;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(BuildersKt__Builders_commonKt.launch$default(this.captionScope, Dispatchers.getMain(), null, new ResourceManager$fetchStylesData$1$1(this, null), 2, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r7) { // from class: com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager$fetchStylesData$2$1
                final /* synthetic */ Throwable $error;

                {
                    this.$error = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "fetchStylesData failed: " + this.$error;
                }
            }, 4);
        }
    }
}
