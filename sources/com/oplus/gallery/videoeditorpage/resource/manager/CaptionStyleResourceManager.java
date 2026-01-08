package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.a;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.cv1;
import com.oplus.aiunit.vision.f87;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.k43;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.nd8;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.t03;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.videoeditorpage.resource.data.CaptionStyleResponseBean;
import com.oplus.gallery.videoeditorpage.resource.data.CaptionStyleResponseBeans;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionDownloadFinishedType;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CaptionStyleResourceManager.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u001b\u0012\u0006\u0010:\u001a\u000200\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b;\u0010<J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0002J\u001e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0002J\u001e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0002J\u001e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0002J>\u0010\u0019\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00170\nH\u0016J\u0018\u0010\u001b\u001a\u00020\u00042\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001aH\u0016J>\u0010\u001c\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00170\nH\u0016J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010H\u0014J \u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010H\u0014J\u001e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0 H\u0016R\u0016\u0010#\u001a\u0004\u0018\u00010\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u00078\u0016XD¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u00078\u0016XD¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020+8\u0016X\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102RT\u00105\u001aB\u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00100\u001703j \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00100\u0017`48\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager;", "Lcom/oplus/aiunit/vision/bv1;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", MapController.ITEM_LAYER_TAG, "", "migrateBuiltinIcon", "migrateBuiltinResource", "", "assetPath", "copyStyleAssetsToInternalStorage", "", "Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionStyleResponseBean;", "u", "convert", "items", "clearFile", "Lcom/oplus/aiunit/vision/oae;", "listener", "downloadFileAsync", "downloadStyleFile", "downloadFontFile", "newItems", "removeItems", "Lkotlin/Pair;", "updatedItems", "onBuiltinListChanged", "Lcom/oplus/aiunit/vision/nae;", "onLoadNetworkList", "onNetworkListChanged", "onLoadIcon", "onLoadFile", "loadStyleAndFont", "Lcom/google/gson/reflect/TypeToken;", "getTypeTokenOfListItem", "Landroidx/lifecycle/LifecycleCoroutineScope;", "captionScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "businessKey", "Ljava/lang/String;", "getBusinessKey", "()Ljava/lang/String;", "builtinConfigPath", "getBuiltinConfigPath", "Lcom/oplus/aiunit/vision/cv1;", "resourceStorage", "Lcom/oplus/aiunit/vision/cv1;", "getResourceStorage", "()Lcom/oplus/aiunit/vision/cv1;", "Landroid/content/Context;", "activityContext", "Landroid/content/Context;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "downloadItemTasks", "Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/t03;", "fontResourceStorage", "Lcom/oplus/aiunit/vision/t03;", "context", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleCoroutineScope;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCaptionStyleResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionStyleResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,441:1\n1855#2,2:442\n1855#2,2:444\n1855#2,2:446\n1855#2,2:450\n1549#2:459\n1620#2,3:460\n1855#2,2:463\n29#3:448\n81#4:449\n46#5,3:452\n46#5,3:455\n1#6:458\n*S KotlinDebug\n*F\n+ 1 CaptionStyleResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager\n*L\n94#1:442,2\n98#1:444,2\n103#1:446,2\n194#1:450,2\n254#1:459\n254#1:460,3\n266#1:463,2\n167#1:448\n167#1:449\n208#1:452,3\n215#1:455,3\n*E\n"})
/* loaded from: classes11.dex */
public final class CaptionStyleResourceManager extends bv1<CaptionStyleItem> {
    public static final Companion Companion = new Companion(null);
    private static final String RESOURCE_DIRECTORY = "caption/style";
    private static final String TAG = "CaptionStyleResourceManager";
    private final Context activityContext;
    private final String builtinConfigPath;
    private final String businessKey;
    private final LifecycleCoroutineScope captionScope;
    private final HashMap<String, Pair<String, oae<CaptionStyleItem>>> downloadItemTasks;
    private final t03 fontResourceStorage;
    private final cv1<CaptionStyleItem> resourceStorage;

    /* compiled from: CaptionStyleResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/CaptionStyleResourceManager$Companion;", "", "()V", "RESOURCE_DIRECTORY", "", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ CaptionStyleResourceManager(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : lifecycleCoroutineScope);
    }

    private final void clearFile(List<CaptionStyleItem> list) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            int a2 = getResourceStorage().a(list);
            if (a2 == list.size()) {
                for (CaptionStyleItem captionStyleItem : list) {
                    pv7.l(captionStyleItem.getLocalPath());
                }
                kg8.c(TAG, 3, new Function0<String>(a2, list) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$clearFile$1$2
                    final /* synthetic */ int $deleteCount;
                    final /* synthetic */ List<CaptionStyleItem> $items;

                    {
                        this.$deleteCount = r1;
                        this.$items = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "clearFile success deleteCount: " + this.$deleteCount + " items: " + this.$items;
                    }
                });
            } else {
                kg8.s(TAG, 3, null, new Function0<String>(a2, list) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$clearFile$1$3
                    final /* synthetic */ int $deleteCount;
                    final /* synthetic */ List<CaptionStyleItem> $items;

                    {
                        this.$deleteCount = r1;
                        this.$items = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "clearFile error deleteCount: " + this.$deleteCount + " items: " + this.$items;
                    }
                }, 4);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.s(TAG, 3, null, new Function0<String>(r6) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$clearFile$2$1
                final /* synthetic */ Throwable $error;

                {
                    this.$error = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return hb5.b(this.$error, new StringBuilder("clearFile error: "));
                }
            }, 4);
        }
    }

    /* access modifiers changed from: private */
    public final List<CaptionStyleItem> convert(List<CaptionStyleResponseBean> list) {
        List<CaptionStyleResponseBean> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (CaptionStyleResponseBean captionStyleResponseBean : list2) {
            arrayList.add(captionStyleResponseBean.toStyleItem());
        }
        return arrayList;
    }

    private final String copyStyleAssetsToInternalStorage(String str) {
        return copyAssetsToInternalStorage(str, RESOURCE_DIRECTORY);
    }

    /* access modifiers changed from: private */
    public final void downloadFileAsync(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.captionScope;
        if (lifecycleCoroutineScope != null) {
            fw4.f(lifecycleCoroutineScope, Dispatchers.getIO(), new Function0<Unit>(this, captionStyleItem, oae) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$downloadFileAsync$1$1
                final /* synthetic */ CaptionStyleItem $item;
                final /* synthetic */ oae<CaptionStyleItem> $listener;
                final /* synthetic */ CaptionStyleResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                    this.$item = r2;
                    this.$listener = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.downloadStyleFile(this.$item, this.$listener);
                    this.this$0.downloadFontFile(this.$item, this.$listener);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public final void downloadFontFile(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        boolean z;
        CaptionFontItem fontItem = captionStyleItem.getFontItem();
        if (fontItem != null) {
            t03 t03 = this.fontResourceStorage;
            String fontId = captionStyleItem.getFontId();
            t03.getClass();
            Intrinsics.checkNotNullParameter(fontId, "id");
            CaptionFontItem c = t03.f10159a.c(fontId);
            if (c == null || !pv7.w(c.getLocalPath())) {
                String str = captionStyleItem.getResourceId() + fontItem.getResourceId();
                if (!this.downloadItemTasks.containsKey(str)) {
                    String resourceUrl = fontItem.getResourceUrl();
                    if (resourceUrl.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        StringBuilder a2 = wdo.a(resourceUrl);
                        a2.append(captionStyleItem.getResourceId());
                        String c2 = f87.c(a2.toString());
                        Intrinsics.checkNotNullExpressionValue(c2, "encryptMD5ToString(...)");
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        tt7 tt7 = new tt7(context.getCacheDir(), c2);
                        String f = tt7.f();
                        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                        String downloadNormal$default = bv1.downloadNormal$default(this, captionStyleItem, resourceUrl, f, new oae<CaptionStyleItem>(fontItem, oae, tt7, this, str) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$downloadFontFile$2
                            final /* synthetic */ tt7 $file;
                            final /* synthetic */ CaptionFontItem $fontItem;
                            final /* synthetic */ String $key;
                            final /* synthetic */ oae<CaptionStyleItem> $listener;
                            final /* synthetic */ CaptionStyleResourceManager this$0;

                            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.$fontItem = r1;
                                this.$listener = r2;
                                this.$file = r3;
                                this.this$0 = r4;
                                this.$key = r5;
                            }

                            public void onCancel(CaptionStyleItem captionStyleItem2) {
                                Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                                this.$listener.onCancel(captionStyleItem2);
                            }

                            public void onError(ErrorCode errorCode, CaptionStyleItem captionStyleItem2) {
                                Intrinsics.checkNotNullParameter(errorCode, "errCode");
                                this.this$0.downloadItemTasks.remove(this.$key);
                                this.$listener.onError(errorCode, captionStyleItem2);
                            }

                            public void onFinish(CaptionStyleItem captionStyleItem2) {
                                Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                                CaptionFontItem captionFontItem = this.$fontItem;
                                String f2 = this.$file.f();
                                Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                                captionFontItem.setZipLocalPath(f2);
                                captionStyleItem2.setDownloadFinishedType(CaptionDownloadFinishedType.FONT_DOWNLOAD_FINISHED);
                                this.this$0.downloadItemTasks.remove(this.$key);
                                this.$listener.onFinish(captionStyleItem2);
                            }

                            public void onProgress(int i, CaptionStyleItem captionStyleItem2) {
                                Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                                this.$fontItem.setProgress(i);
                                this.$listener.onProgress(i, captionStyleItem2);
                            }
                        }, false, 16, null);
                        if (downloadNormal$default != null) {
                            this.downloadItemTasks.put(str, new Pair<>(downloadNormal$default, oae));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            c.setProgress(100);
            captionStyleItem.setFontItem(c);
            captionStyleItem.setDownloadFinishedType(CaptionDownloadFinishedType.FONT_DOWNLOAD_FINISHED);
            oae.onFinish(captionStyleItem);
        }
    }

    /* access modifiers changed from: private */
    public final void downloadStyleFile(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        boolean z;
        if (!this.downloadItemTasks.containsKey(captionStyleItem.getResourceId())) {
            String resourceUrl = captionStyleItem.getResourceUrl();
            if (resourceUrl.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String c = f87.c(resourceUrl);
                Intrinsics.checkNotNullExpressionValue(c, "encryptMD5ToString(...)");
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                tt7 tt7 = new tt7(context.getCacheDir(), c);
                String f = tt7.f();
                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                String downloadNormal$default = bv1.downloadNormal$default(this, captionStyleItem, resourceUrl, f, new oae<CaptionStyleItem>(oae, tt7, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$downloadStyleFile$1
                    final /* synthetic */ tt7 $file;
                    final /* synthetic */ oae<CaptionStyleItem> $listener;
                    final /* synthetic */ CaptionStyleResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.$listener = r1;
                        this.$file = r2;
                        this.this$0 = r3;
                    }

                    public void onCancel(CaptionStyleItem captionStyleItem2) {
                        Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                        this.$listener.onCancel(captionStyleItem2);
                    }

                    public void onError(ErrorCode errorCode, CaptionStyleItem captionStyleItem2) {
                        Intrinsics.checkNotNullParameter(errorCode, "errCode");
                        if (captionStyleItem2 != null) {
                            Pair pair = (Pair) this.this$0.downloadItemTasks.remove(captionStyleItem2.getResourceId());
                        }
                        this.$listener.onError(errorCode, captionStyleItem2);
                    }

                    public void onFinish(CaptionStyleItem captionStyleItem2) {
                        Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                        String f2 = this.$file.f();
                        if (f2 == null) {
                            f2 = "";
                        }
                        captionStyleItem2.setZipLocalPath(f2);
                        captionStyleItem2.setDownloadFinishedType(CaptionDownloadFinishedType.STYLE_DOWNLOAD_FINISHED);
                        this.this$0.downloadItemTasks.remove(captionStyleItem2.getResourceId());
                        this.$listener.onFinish(captionStyleItem2);
                    }

                    public void onProgress(int i, CaptionStyleItem captionStyleItem2) {
                        Intrinsics.checkNotNullParameter(captionStyleItem2, MapController.ITEM_LAYER_TAG);
                        captionStyleItem2.setProgress(i);
                        this.$listener.onProgress(i, captionStyleItem2);
                    }
                }, false, 16, null);
                if (downloadNormal$default != null) {
                    this.downloadItemTasks.put(captionStyleItem.getResourceId(), new Pair<>(downloadNormal$default, oae));
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0052, code lost:
        if (r0 == true) goto L_0x0056;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem r10) {
        /*
            r9 = this;
            java.lang.String r0 = r10.getZhIconUrl()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x000e
            r1 = r2
            goto L_0x000f
        L_0x000e:
            r1 = r3
        L_0x000f:
            r4 = 0
            java.lang.String r5 = "migrateBuiltinIcon iconPath is empty"
            r6 = 3
            java.lang.String r7 = "CaptionStyleResourceManager"
            if (r1 == 0) goto L_0x0031
            java.lang.String r1 = r9.copyStyleAssetsToInternalStorage(r0)
            if (r1 == 0) goto L_0x002a
            int r8 = r1.length()
            if (r8 <= 0) goto L_0x0025
            r8 = r2
            goto L_0x0026
        L_0x0025:
            r8 = r3
        L_0x0026:
            if (r8 != r2) goto L_0x002a
            r8 = r2
            goto L_0x002b
        L_0x002a:
            r8 = r3
        L_0x002b:
            if (r8 == 0) goto L_0x0034
            r10.setZhIconUrl(r1)
            goto L_0x0034
        L_0x0031:
            com.oplus.aiunit.vision.kg8.l(r7, r6, r5, r4)
        L_0x0034:
            java.lang.String r1 = r10.getEnIconUrl()
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0040
            r0 = r2
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r0 == 0) goto L_0x005c
            java.lang.String r9 = r9.copyStyleAssetsToInternalStorage(r1)
            if (r9 == 0) goto L_0x0055
            int r0 = r9.length()
            if (r0 <= 0) goto L_0x0051
            r0 = r2
            goto L_0x0052
        L_0x0051:
            r0 = r3
        L_0x0052:
            if (r0 != r2) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r2 = r3
        L_0x0056:
            if (r2 == 0) goto L_0x005f
            r10.setEnIconUrl(r9)
            goto L_0x005f
        L_0x005c:
            com.oplus.aiunit.vision.kg8.l(r7, r6, r5, r4)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager.migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r0 == true) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getLocalPath()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L_0x000e
            r1 = r2
            goto L_0x000f
        L_0x000e:
            r1 = r3
        L_0x000f:
            if (r1 == 0) goto L_0x002a
            java.lang.String r4 = r4.copyStyleAssetsToInternalStorage(r0)
            if (r4 == 0) goto L_0x0023
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x001f
            r0 = r2
            goto L_0x0020
        L_0x001f:
            r0 = r3
        L_0x0020:
            if (r0 != r2) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r3
        L_0x0024:
            if (r2 == 0) goto L_0x0033
            r5.setLocalPath(r4)
            goto L_0x0033
        L_0x002a:
            r4 = 0
            java.lang.String r5 = "CaptionStyleResourceManager"
            r0 = 3
            java.lang.String r1 = "migrateBuiltinResource localPath is empty"
            com.oplus.aiunit.vision.kg8.l(r5, r0, r1, r4)
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager.migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem):void");
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBuiltinConfigPath() {
        return this.builtinConfigPath;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public String getBusinessKey() {
        return this.businessKey;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public cv1<CaptionStyleItem> getResourceStorage() {
        return this.resourceStorage;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public TypeToken<List<CaptionStyleItem>> getTypeTokenOfListItem() {
        return new TypeToken<List<? extends CaptionStyleItem>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$getTypeTokenOfListItem$1
        };
    }

    public final void loadStyleAndFont(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        if (!vid.d()) {
            Lazy lazy = NetworkPermissionHelper.f15696a;
            NetworkPermissionHelper.b(this.activityContext, R$string.authorizing_request_network_title, R$string.authorizing_request_network_caption, NetworkPermissionHelper.Scene.CAPTION_ITEM_DOWNLOAD, new Function0<Unit>(oae, this, captionStyleItem) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$loadStyleAndFont$1
                final /* synthetic */ CaptionStyleItem $item;
                final /* synthetic */ oae<CaptionStyleItem> $listener;
                final /* synthetic */ CaptionStyleResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$listener = r1;
                    this.this$0 = r2;
                    this.$item = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    oae<CaptionStyleItem> oae2 = this.$listener;
                    if (oae2 != null) {
                        this.this$0.downloadFileAsync(this.$item, oae2);
                    }
                }
            }, null, null);
        } else if (oae != null) {
            downloadFileAsync(captionStyleItem, oae);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>>]} */
    @Override // com.oplus.aiunit.vision.bv1
    public void onBuiltinListChanged(List<? extends CaptionStyleItem> list, List<? extends CaptionStyleItem> list2, List<? extends Pair<? extends CaptionStyleItem, ? extends CaptionStyleItem>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        for (CaptionStyleItem captionStyleItem : list) {
            migrateBuiltinIcon(captionStyleItem);
            migrateBuiltinResource(captionStyleItem);
        }
        for (CaptionStyleItem captionStyleItem2 : list2) {
            pv7.n(captionStyleItem2.getZhIconUrl());
            pv7.n(captionStyleItem2.getEnIconUrl());
            pv7.n(captionStyleItem2.getLocalPath());
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            CaptionStyleItem captionStyleItem3 = (CaptionStyleItem) pair.getFirst();
            CaptionStyleItem captionStyleItem4 = (CaptionStyleItem) pair.getSecond();
            pv7.n(captionStyleItem4.getZhIconUrl());
            pv7.n(captionStyleItem4.getEnIconUrl());
            pv7.n(captionStyleItem4.getLocalPath());
            migrateBuiltinIcon(captionStyleItem3);
            migrateBuiltinResource(captionStyleItem3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    @Override // com.oplus.aiunit.vision.bv1
    public void onLoadNetworkList(nae<? super CaptionStyleItem> nae) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context;
        Context context2 = zt4.f13129a;
        th = 0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = th;
        }
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility != null) {
            try {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = th;
                }
                Context context4 = zt4.f13129a;
                if (context4 != null) {
                    context = context4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                iDownloadAbility.Y(context3, new x41<uhe<CaptionStyleResponseBeans>>(nae, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1
                    final /* synthetic */ nae<CaptionStyleItem> $listener;
                    final /* synthetic */ CaptionStyleResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.nae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.$listener = r1;
                        this.this$0 = r2;
                    }

                    @Override // com.oplus.aiunit.vision.x41
                    public void onFailed(int i, String str) {
                        kg8.s("CaptionStyleResourceManager", 3, null, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000a: INVOKE  
                              ("CaptionStyleResourceManager")
                              (3 int)
                              (null java.lang.Throwable)
                              (wrap: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1 : 0x0002: CONSTRUCTOR  (r0v0 com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1 A[REMOVE]) = (r5v0 'i' int), (r6v0 'str' java.lang.String) call: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1.<init>(int, java.lang.String):void type: CONSTRUCTOR)
                              (4 int)
                             type: STATIC call: com.oplus.aiunit.vision.kg8.s(java.lang.String, int, java.lang.Throwable, kotlin.jvm.functions.Function0, int):void in method: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1.onFailed(int, java.lang.String):void, file: classes11.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1, state: NOT_LOADED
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
                            com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1 r0 = new com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1$onFailed$1
                            r0.<init>(r5, r6)
                            r6 = 4
                            java.lang.String r1 = "CaptionStyleResourceManager"
                            r2 = 3
                            r3 = 0
                            com.oplus.aiunit.vision.kg8.s(r1, r2, r3, r0, r6)
                            com.oplus.aiunit.vision.nae<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem> r6 = r4.$listener
                            if (r6 == 0) goto L_0x001a
                            com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager r4 = r4.this$0
                            com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r4 = com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager.access$rtnCodeToErrorCode(r4, r5)
                            r6.onError(r4)
                        L_0x001a:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.CaptionStyleResourceManager$onLoadNetworkList$1$1.onFailed(int, java.lang.String):void");
                    }

                    public void onSuccess(uhe<CaptionStyleResponseBeans> uhe) {
                        CaptionStyleResponseBeans b;
                        List<CaptionStyleResponseBean> items;
                        Unit unit;
                        if (!(uhe == null || (b = uhe.b()) == null || (items = b.getItems()) == null)) {
                            CaptionStyleResourceManager captionStyleResourceManager = this.this$0;
                            nae<CaptionStyleItem> nae2 = this.$listener;
                            List<? extends CaptionStyleItem> list = captionStyleResourceManager.convert(items);
                            if (nae2 != null) {
                                nae2.onLoadFinish(list);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit != null) {
                                return;
                            }
                        }
                        nae<CaptionStyleItem> nae3 = this.$listener;
                        if (nae3 != null) {
                            nae3.onError(ErrorCode.PARAM_INVALID);
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                }, new GetCaptionStylesRequest(context, new ghd(), 0, 0, 12, null));
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th);
                }
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem, com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem>>]} */
    @Override // com.oplus.aiunit.vision.bv1
    public void onNetworkListChanged(List<? extends CaptionStyleItem> list, List<? extends CaptionStyleItem> list2, List<? extends Pair<? extends CaptionStyleItem, ? extends CaptionStyleItem>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
        clearFile(list2);
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            CaptionStyleItem captionStyleItem = (CaptionStyleItem) pair.getFirst();
            CaptionStyleItem captionStyleItem2 = (CaptionStyleItem) pair.getSecond();
            if (Intrinsics.areEqual(captionStyleItem.getResourceMd5(), captionStyleItem2.getResourceMd5())) {
                captionStyleItem.setDownloadState(captionStyleItem2.getDownloadState());
                captionStyleItem.setLocalPath(captionStyleItem2.getLocalPath());
            } else {
                pv7.n(captionStyleItem2.getLocalPath());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionStyleResourceManager(Context context, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.captionScope = lifecycleCoroutineScope;
        this.businessKey = "caption_style";
        this.builtinConfigPath = "caption/styles/styles.cfg";
        this.resourceStorage = new k43();
        this.activityContext = context;
        this.downloadItemTasks = new HashMap<>();
        this.fontResourceStorage = new t03();
    }

    public void onLoadFile(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        if (oae != null) {
            downloadFileAsync(captionStyleItem, oae);
        }
    }

    public void onLoadIcon(CaptionStyleItem captionStyleItem, oae<? super CaptionStyleItem> oae) {
        Intrinsics.checkNotNullParameter(captionStyleItem, MapController.ITEM_LAYER_TAG);
        String zhIconUrl = captionStyleItem.getZhIconUrl();
        String str = "loadIcon styleId: " + captionStyleItem.getResourceId() + " zhIconUrl is null";
        Context context = null;
        if (zhIconUrl == null) {
            nd8.a("getOrLog: ", str, " is null.", TAG, null);
            zhIconUrl = null;
        }
        if (zhIconUrl != null) {
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            a.e(context2).e().F(zhIconUrl).H();
        }
        String enIconUrl = captionStyleItem.getEnIconUrl();
        String str2 = "loadIcon styleId: " + captionStyleItem.getResourceId() + " enIconUrl is null";
        if (enIconUrl == null) {
            nd8.a("getOrLog: ", str2, " is null.", TAG, null);
            enIconUrl = null;
        }
        if (enIconUrl != null) {
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            a.e(context).e().F(enIconUrl).H();
        }
        if (oae != null) {
            oae.onFinish(captionStyleItem);
        }
    }
}
