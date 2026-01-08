package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import com.baidu.platform.comapi.map.MapController;
import com.google.gson.reflect.TypeToken;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.bv1;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cv1;
import com.oplus.aiunit.vision.cyl;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.g1b;
import com.oplus.aiunit.vision.ghd;
import com.oplus.aiunit.vision.hpc;
import com.oplus.aiunit.vision.irc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nae;
import com.oplus.aiunit.vision.nd8;
import com.oplus.aiunit.vision.npa;
import com.oplus.aiunit.vision.nqk;
import com.oplus.aiunit.vision.oae;
import com.oplus.aiunit.vision.oqk;
import com.oplus.aiunit.vision.pv7;
import com.oplus.aiunit.vision.pvm;
import com.oplus.aiunit.vision.r3a;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.x41;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition;
import com.oplus.gallery.videoeditorpage.resource.data.GetTransitionByTagRequest;
import com.oplus.gallery.videoeditorpage.resource.data.TransitionResponseBean;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: TransitionResourceManager.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J.\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bJ>\u0010\u0013\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00110\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tH\u0016J>\u0010\u0016\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00110\u000eH\u0016J \u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0014J \u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0014J \u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bH\u0014J\u0014\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0002H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0002H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0002H\u0002J$\u0010$\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002J\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u000eH\u0002J(\u0010+\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010)H\u0002J\u0012\u0010-\u001a\u0004\u0018\u00010 2\u0006\u0010,\u001a\u00020 H\u0002R\u001a\u0010.\u001a\u00020 8\u0016XD¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00102\u001a\u00020 8\u0016XD¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R \u00105\u001a\b\u0012\u0004\u0012\u00020\u0002048\u0016X\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010<¨\u0006B"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/TransitionResourceManager;", "Lcom/oplus/aiunit/vision/bv1;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/TransitionItem;", "Lcom/oplus/aiunit/vision/ch6;", "editorEngine", "", "init", "", "requestNetwork", "Lcom/oplus/aiunit/vision/nae;", "dataListener", "Lcom/oplus/aiunit/vision/oae;", "fileListener", "loadDefault", "", "newItems", "removeItems", "Lkotlin/Pair;", "updatedItems", "onBuiltinListChanged", "listener", "onLoadNetworkList", "onNetworkListChanged", MapController.ITEM_LAYER_TAG, "onLoadIcon", "onLoadTextTranslate", "onLoadFile", "Lcom/google/gson/reflect/TypeToken;", "getTypeTokenOfListItem", "migrateBuiltinIcon", "migrateBuiltinTextTranslate", "migrateBuiltinResource", "", "nameId", "filePath", "", "processIni", "Lcom/oplus/gallery/videoeditorpage/resource/data/TransitionResponseBean;", "list", "convert", "items", "Lkotlin/Function0;", Constants.METHOD_CALLBACK, "installResource", "assetPath", "copyTransitionAssetsToInternalStorage", "builtinConfigPath", "Ljava/lang/String;", "getBuiltinConfigPath", "()Ljava/lang/String;", "businessKey", "getBusinessKey", "Lcom/oplus/aiunit/vision/cv1;", "resourceStorage", "Lcom/oplus/aiunit/vision/cv1;", "getResourceStorage", "()Lcom/oplus/aiunit/vision/cv1;", "Lcom/oplus/aiunit/vision/cyl;", "textTranslateStorage", "Lcom/oplus/aiunit/vision/cyl;", "Lcom/oplus/aiunit/vision/ch6;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTransitionResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/TransitionResourceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,411:1\n1855#2,2:412\n1855#2,2:414\n1855#2,2:416\n1855#2,2:418\n1855#2,2:420\n1855#2,2:424\n1855#2,2:426\n766#2:438\n857#2,2:439\n1549#2:442\n1620#2,3:443\n766#2:446\n857#2,2:447\n29#3:422\n81#4:423\n46#5,3:428\n46#5,3:431\n125#6:434\n152#6,3:435\n1#7:441\n*S KotlinDebug\n*F\n+ 1 TransitionResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/manager/TransitionResourceManager\n*L\n103#1:412,2\n104#1:414,2\n105#1:416,2\n107#1:418,2\n113#1:420,2\n194#1:424,2\n200#1:426,2\n337#1:438\n337#1:439,2\n338#1:442\n338#1:443,3\n355#1:446\n355#1:447,2\n170#1:422\n170#1:423\n214#1:428,3\n242#1:431,3\n273#1:434\n273#1:435,3\n*E\n"})
/* loaded from: classes11.dex */
public final class TransitionResourceManager extends bv1<TransitionItem> {
    public static final Companion Companion = new Companion(null);
    private static final String RESOURCE_DIRECTORY = "transition";
    private static final String TAG = "TransitionResourceManager";
    private ch6 editorEngine;
    private final String builtinConfigPath = "transition/transition.cfg";
    private final String businessKey = RESOURCE_DIRECTORY;
    private final cv1<TransitionItem> resourceStorage = new pvm();
    private final cyl textTranslateStorage = new cyl();

    /* compiled from: TransitionResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/TransitionResourceManager$Companion;", "", "()V", "RESOURCE_DIRECTORY", "", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionResourceManager(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final List<TransitionItem> convert(List<TransitionResponseBean> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : getAllItems()) {
            if (((TransitionItem) obj).isBuiltin()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            int orderNum = ((TransitionItem) it.next()).getOrderNum();
            while (it.hasNext()) {
                int orderNum2 = ((TransitionItem) it.next()).getOrderNum();
                if (orderNum < orderNum2) {
                    orderNum = orderNum2;
                }
            }
            List<TransitionResponseBean> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (TransitionResponseBean transitionResponseBean : list2) {
                TransitionItem transitionItem = new TransitionItem();
                transitionItem.setId(transitionResponseBean.getId());
                String nameId = transitionResponseBean.getNameId();
                String str = "";
                if (nameId == null) {
                    nameId = str;
                }
                transitionItem.setNameId(nameId);
                String nameUrl = transitionResponseBean.getNameUrl();
                if (nameUrl == null) {
                    nameUrl = str;
                }
                transitionItem.setNameUrl(nameUrl);
                String iconUrl = transitionResponseBean.getIconUrl();
                if (iconUrl == null) {
                    iconUrl = str;
                }
                transitionItem.setIconUrl(iconUrl);
                String resourceUrl = transitionResponseBean.getResourceUrl();
                if (resourceUrl == null) {
                    resourceUrl = str;
                }
                transitionItem.setResourceUrl(resourceUrl);
                String resourceMd5 = transitionResponseBean.getResourceMd5();
                if (resourceMd5 != null) {
                    str = resourceMd5;
                }
                transitionItem.setResourceMd5(str);
                transitionItem.setVersion(transitionResponseBean.getVersion());
                orderNum++;
                transitionItem.setOrderNum(orderNum);
                arrayList2.add(transitionItem);
            }
            return arrayList2;
        }
        throw new NoSuchElementException();
    }

    private final String copyTransitionAssetsToInternalStorage(String str) {
        return copyAssetsToInternalStorage(str, RESOURCE_DIRECTORY);
    }

    /* access modifiers changed from: private */
    public final void installResource(List<TransitionItem> list, Function0<Unit> function0) {
        irc irc;
        hpc hpc;
        NvsStreamingContext nvsStreamingContext;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TransitionItem transitionItem = (TransitionItem) next;
            String resourcePath = transitionItem.getResourcePath();
            if (resourcePath == null || !(StringsKt__StringsJVMKt.endsWith$default(resourcePath, "videotransition", false, 2, null))) {
                z = false;
            } else {
                z = true;
            }
            if (!z || transitionItem.isNeedDownloadFile()) {
                z2 = false;
            }
            if (z2) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            kg8.G(3, TAG, "installResource, needInstallItems is empty");
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ch6 ch6 = this.editorEngine;
        if (ch6 != null) {
            irc = ch6.F();
        } else {
            irc = null;
        }
        if (irc == null) {
            kg8.l(TAG, 3, "installResource, filterManager is null ", null);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        dh6 b = dh6.b();
        synchronized (b) {
            if (b.b == null && (nvsStreamingContext = b.f3268a) != null) {
                b.b = new hpc(nvsStreamingContext);
            }
            hpc = b.b;
        }
        if (hpc == null) {
            kg8.l(TAG, 3, "installResource, assetManager is null", null);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            hpc.a(((TransitionItem) it2.next()).getResourcePath(), 1, new r3a(irc, function0) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$installResource$1
                final /* synthetic */ Function0<Unit> $callback;
                final /* synthetic */ npa $filterManager;

                {
                    this.$filterManager = r1;
                    this.$callback = r2;
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onAssetProcessError(int i) {
                    Function0<Unit> function02 = this.$callback;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onFinishAssetPackageInstallation(String str, String str2, int i) {
                    irc irc2 = (irc) this.$filterManager;
                    irc2.getClass();
                    irc2.b.put(str, new MeicamVideoTransition(str, 0));
                    Function0<Unit> function02 = this.$callback;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // com.oplus.aiunit.vision.r3a
                public void onFinishAssetPackageUpgrading(String str, String str2, int i) {
                    irc irc2 = (irc) this.$filterManager;
                    irc2.getClass();
                    irc2.b.put(str, new MeicamVideoTransition(str, 0));
                    Function0<Unit> function02 = this.$callback;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void installResource$default(TransitionResourceManager transitionResourceManager, List list, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        transitionResourceManager.installResource(list, function0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0038  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getIconPath()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0015
            int r3 = r0.length()
            if (r3 <= 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r1
        L_0x0011:
            if (r3 != r2) goto L_0x0015
            r3 = r2
            goto L_0x0016
        L_0x0015:
            r3 = r1
        L_0x0016:
            if (r3 == 0) goto L_0x0038
            java.lang.String r4 = r4.copyTransitionAssetsToInternalStorage(r0)
            if (r4 == 0) goto L_0x002a
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x0026
            r0 = r2
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            if (r0 != r2) goto L_0x002a
            r1 = r2
        L_0x002a:
            if (r1 == 0) goto L_0x0041
            r5.setIconPath(r4)
            int r4 = r5.getDownloadState()
            r4 = r4 | r2
            r5.setDownloadState(r4)
            goto L_0x0041
        L_0x0038:
            r4 = 0
            java.lang.String r5 = "TransitionResourceManager"
            r0 = 3
            java.lang.String r1 = "migrateBuiltinIcon iconPath is empty"
            com.oplus.aiunit.vision.kg8.l(r5, r0, r1, r4)
        L_0x0041:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.migrateBuiltinIcon(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (kotlin.text.StringsKt__StringsJVMKt.endsWith$default(r0, "videotransition", false, 2, null) == true) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem r4) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getResourcePath()
            if (r0 == 0) goto L_0x0010
            java.lang.String r1 = "videotransition"
            boolean r1 = kotlin.text.StringsKt.i(r0, r1)
            r2 = 1
            if (r1 != r2) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r2 = 0
        L_0x0011:
            if (r2 == 0) goto L_0x001b
            java.lang.String r3 = r3.copyTransitionAssetsToInternalStorage(r0)
            if (r3 != 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r0 = r3
        L_0x001b:
            r4.setResourcePath(r0)
            r3 = 100
            r4.setProgress(r3)
            int r3 = r4.getDownloadState()
            r3 = r3 | 2
            r4.setDownloadState(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.migrateBuiltinResource(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0027, code lost:
        if (r3 == true) goto L_0x002b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void migrateBuiltinTextTranslate(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = r5.getNamePath()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            int r3 = r0.length()
            if (r3 <= 0) goto L_0x0010
            r3 = r1
            goto L_0x0011
        L_0x0010:
            r3 = r2
        L_0x0011:
            if (r3 != r1) goto L_0x0015
            r3 = r1
            goto L_0x0016
        L_0x0015:
            r3 = r2
        L_0x0016:
            if (r3 == 0) goto L_0x003e
            java.lang.String r0 = r4.copyTransitionAssetsToInternalStorage(r0)
            if (r0 == 0) goto L_0x002a
            int r3 = r0.length()
            if (r3 <= 0) goto L_0x0026
            r3 = r1
            goto L_0x0027
        L_0x0026:
            r3 = r2
        L_0x0027:
            if (r3 != r1) goto L_0x002a
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            if (r1 == 0) goto L_0x0047
            java.lang.String r1 = r5.getNameId()
            r4.processIni(r1, r0)
            int r4 = r5.getDownloadState()
            r4 = r4 | 8
            r5.setDownloadState(r4)
            goto L_0x0047
        L_0x003e:
            r4 = 0
            java.lang.String r5 = "TransitionResourceManager"
            r0 = 3
            java.lang.String r1 = "migrateBuiltinTextTranslate iconPath is empty"
            com.oplus.aiunit.vision.kg8.l(r5, r0, r1, r4)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.migrateBuiltinTextTranslate(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void");
    }

    /* access modifiers changed from: private */
    public final Map<String, String> processIni(String str, String str2) {
        HashMap a2 = g1b.a(str2);
        ArrayList arrayList = new ArrayList(a2.size());
        for (Map.Entry entry : a2.entrySet()) {
            TextTranslateItem textTranslateItem = new TextTranslateItem();
            textTranslateItem.setId(str);
            textTranslateItem.setLanguageCode((String) entry.getKey());
            textTranslateItem.setLanguageText((String) entry.getValue());
            arrayList.add(textTranslateItem);
        }
        this.textTranslateStorage.e(arrayList);
        pv7.n(str2);
        return a2;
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
    public cv1<TransitionItem> getResourceStorage() {
        return this.resourceStorage;
    }

    @Override // com.oplus.aiunit.vision.bv1
    public TypeToken<List<TransitionItem>> getTypeTokenOfListItem() {
        return new TypeToken<List<? extends TransitionItem>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$getTypeTokenOfListItem$1
        };
    }

    public final void init(ch6 ch6) {
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.editorEngine = ch6;
    }

    public final void loadDefault(boolean z, nae<? super TransitionItem> nae, oae<? super TransitionItem> oae) {
        loadList(z, new nqk<TransitionItem>(nae, this, oae) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1
            final /* synthetic */ oae<TransitionItem> $fileListener;
            final /* synthetic */ TransitionResourceManager this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = r2;
                this.$fileListener = r3;
            }

            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public void onLoadRefresh(List<TransitionItem> list) {
                boolean z2;
                Intrinsics.checkNotNullParameter(list, "items");
                TransitionResourceManager.installResource$default(this.this$0, list, null, 2, null);
                Ref.IntRef intRef = new Ref.IntRef();
                TransitionResourceManager transitionResourceManager = this.this$0;
                oae<TransitionItem> oae2 = this.$fileListener;
                for (TransitionItem transitionItem : list) {
                    transitionResourceManager.loadIcon(transitionItem.getItemUniqueId(), 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0031: INVOKE  
                          (r2v1 'transitionResourceManager' com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager)
                          (wrap: java.lang.String : 0x0028: INVOKE  (r5v0 java.lang.String A[REMOVE]) = (r4v2 'transitionItem' com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem) type: VIRTUAL call: com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem.getItemUniqueId():java.lang.String)
                          (wrap: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1 : 0x002e: CONSTRUCTOR  (r6v0 com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1 A[REMOVE]) = 
                          (r0v2 'intRef' kotlin.jvm.internal.Ref$IntRef)
                          (r8v0 'list' java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>)
                          (r2v1 'transitionResourceManager' com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager)
                          (r3v0 'oae2' com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>)
                         call: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1.<init>(kotlin.jvm.internal.Ref$IntRef, java.util.List, com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager, com.oplus.aiunit.vision.oae):void type: CONSTRUCTOR)
                         type: VIRTUAL call: com.oplus.aiunit.vision.bv1.loadIcon(java.lang.String, com.oplus.aiunit.vision.oae):void in method: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1.onLoadRefresh(java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>):void, file: classes11.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                        	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:221)
                        	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1, state: NOT_LOADED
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
                        	... 21 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "items"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager r0 = r7.this$0
                        r1 = 0
                        r2 = 2
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.installResource$default(r0, r8, r1, r2, r1)
                        kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
                        r0.<init>()
                        r1 = r8
                        java.lang.Iterable r1 = (java.lang.Iterable) r1
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager r2 = r7.this$0
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r3 = r7.$fileListener
                        java.util.Iterator r1 = r1.iterator()
                    L_0x001c:
                        boolean r4 = r1.hasNext()
                        if (r4 == 0) goto L_0x005a
                        java.lang.Object r4 = r1.next()
                        com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem r4 = (com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem) r4
                        java.lang.String r5 = r4.getItemUniqueId()
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1 r6 = new com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1$onLoadRefresh$1$1
                        r6.<init>(r0, r8, r2, r3)
                        r2.loadIcon(r5, r6)
                        java.lang.String r5 = r4.getItemUniqueId()
                        r2.loadTextTranslate(r5, r3)
                        java.lang.String r5 = r4.getNameText()
                        int r5 = r5.length()
                        if (r5 <= 0) goto L_0x0047
                        r5 = 1
                        goto L_0x0048
                    L_0x0047:
                        r5 = 0
                    L_0x0048:
                        if (r5 != 0) goto L_0x001c
                        com.oplus.aiunit.vision.cyl r5 = com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.access$getTextTranslateStorage$p(r2)
                        java.lang.String r6 = r4.getNameId()
                        java.lang.String r5 = r5.g(r6)
                        r4.setNameText(r5)
                        goto L_0x001c
                    L_0x005a:
                        super.onLoadRefresh(r8)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$loadDefault$1.onLoadRefresh(java.util.List):void");
                }
            });
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem, com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>>]} */
        @Override // com.oplus.aiunit.vision.bv1
        public void onBuiltinListChanged(List<? extends TransitionItem> list, List<? extends TransitionItem> list2, List<? extends Pair<? extends TransitionItem, ? extends TransitionItem>> list3) {
            Intrinsics.checkNotNullParameter(list, "newItems");
            Intrinsics.checkNotNullParameter(list2, "removeItems");
            Intrinsics.checkNotNullParameter(list3, "updatedItems");
            List<? extends TransitionItem> list4 = list;
            for (TransitionItem transitionItem : list4) {
                migrateBuiltinIcon(transitionItem);
            }
            for (TransitionItem transitionItem2 : list4) {
                migrateBuiltinTextTranslate(transitionItem2);
            }
            for (TransitionItem transitionItem3 : list4) {
                migrateBuiltinResource(transitionItem3);
            }
            for (TransitionItem transitionItem4 : list2) {
                pv7.n(transitionItem4.getIconPath());
                pv7.n(transitionItem4.getResourcePath());
                this.textTranslateStorage.f(transitionItem4.getNameId());
            }
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                TransitionItem transitionItem5 = (TransitionItem) pair.getFirst();
                TransitionItem transitionItem6 = (TransitionItem) pair.getSecond();
                pv7.n(transitionItem6.getIconPath());
                migrateBuiltinIcon(transitionItem5);
                this.textTranslateStorage.f(transitionItem6.getNameId());
                migrateBuiltinTextTranslate(transitionItem5);
                if (Intrinsics.areEqual(transitionItem5.getResourceMd5(), transitionItem6.getResourceMd5())) {
                    transitionItem5.setDownloadState(transitionItem5.getDownloadState() | 2);
                } else {
                    pv7.n(transitionItem6.getResourcePath());
                    migrateBuiltinResource(transitionItem5);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v7 */
        @Override // com.oplus.aiunit.vision.bv1
        public void onLoadNetworkList(nae<? super TransitionItem> nae) {
            GalleryApplication galleryApplication;
            Object obj;
            Context applicationContext = getContext().getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(IDownloadAbility.class);
            } else {
                obj = th;
            }
            IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
            if (iDownloadAbility != null) {
                try {
                    iDownloadAbility.Y(getContext(), new x41<uhe<List<? extends TransitionResponseBean>>>(nae, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadNetworkList$1$1
                        final /* synthetic */ nae<TransitionItem> $listener;
                        final /* synthetic */ TransitionResourceManager this$0;

                        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.nae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.$listener = r1;
                            this.this$0 = r2;
                        }

                        @Override // com.oplus.aiunit.vision.x41
                        public void onFailed(int i, String str) {
                            kg8.l("TransitionResourceManager", 3, dl2.a("onLoadNetworkList.onFailed code = ", i, ", msg = ", str), null);
                            nae<TransitionItem> nae2 = this.$listener;
                            if (nae2 != null) {
                                nae2.onError(this.this$0.rtnCodeToErrorCode(i));
                            }
                        }

                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                        @Override // com.oplus.aiunit.vision.x41
                        public /* bridge */ /* synthetic */ void onSuccess(uhe<List<? extends TransitionResponseBean>> uhe) {
                            onSuccess((uhe<List<TransitionResponseBean>>) uhe);
                        }

                        public void onSuccess(uhe<List<TransitionResponseBean>> uhe) {
                            List<TransitionResponseBean> b;
                            Unit unit;
                            if (!(uhe == null || (b = uhe.b()) == null)) {
                                nae<TransitionItem> nae2 = this.$listener;
                                TransitionResourceManager transitionResourceManager = this.this$0;
                                if (nae2 != null) {
                                    nae2.onLoadFinish(transitionResourceManager.convert(b));
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                if (unit != null) {
                                    return;
                                }
                            }
                            nae<TransitionItem> nae3 = this.$listener;
                            if (nae3 != null) {
                                nae3.onError(ErrorCode.PARAM_INVALID);
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                    }, new GetTransitionByTagRequest(getContext(), new ghd()));
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                    }
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: ImmutableList{[java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>, java.util.List<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>, java.util.List<kotlin.Pair<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem, com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem>>]} */
        @Override // com.oplus.aiunit.vision.bv1
        public void onNetworkListChanged(List<? extends TransitionItem> list, List<? extends TransitionItem> list2, List<? extends Pair<? extends TransitionItem, ? extends TransitionItem>> list3) {
            Intrinsics.checkNotNullParameter(list, "newItems");
            Intrinsics.checkNotNullParameter(list2, "removeItems");
            Intrinsics.checkNotNullParameter(list3, "updatedItems");
            for (TransitionItem transitionItem : list2) {
                pv7.n(transitionItem.getIconPath());
                pv7.n(transitionItem.getResourcePath());
                this.textTranslateStorage.f(transitionItem.getNameId());
            }
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                TransitionItem transitionItem2 = (TransitionItem) pair.getFirst();
                TransitionItem transitionItem3 = (TransitionItem) pair.getSecond();
                pv7.n(transitionItem3.getIconPath());
                this.textTranslateStorage.f(transitionItem3.getNameId());
                if (Intrinsics.areEqual(transitionItem2.getResourceMd5(), transitionItem3.getResourceMd5())) {
                    transitionItem2.setDownloadState((transitionItem3.getDownloadState() & 2) | transitionItem2.getDownloadState());
                } else {
                    pv7.n(transitionItem3.getResourcePath());
                }
            }
        }

        public void onLoadFile(TransitionItem transitionItem, oae<? super TransitionItem> oae) {
            Intrinsics.checkNotNullParameter(transitionItem, MapController.ITEM_LAYER_TAG);
            kg8.c(TAG, 3, new Function0<String>(transitionItem) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$1
                final /* synthetic */ TransitionItem $item;

                {
                    this.$item = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onLoadFile, " + this.$item;
                }
            });
            String resourceUrl = transitionItem.getResourceUrl();
            if (resourceUrl == null || resourceUrl.length() == 0) {
                kg8.l(TAG, 3, "onLoadFile songId:" + transitionItem.getId() + " url is null!", null);
                if (oae != null) {
                    oae.onError(ErrorCode.FILE_URL_IS_NULL, transitionItem);
                    return;
                }
                return;
            }
            String m = a.m(resourceUrl);
            Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
            tt7 tt7 = new tt7(getDownloadPath(RESOURCE_DIRECTORY), m);
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            downloadNormal(transitionItem, resourceUrl, f, new oqk<TransitionItem>(oae, tt7, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2
                final /* synthetic */ tt7 $file;
                final /* synthetic */ oae<TransitionItem> $listener;
                final /* synthetic */ TransitionResourceManager this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.$listener = r1;
                    this.$file = r2;
                    this.this$0 = r3;
                }

                public void onError(ErrorCode errorCode, TransitionItem transitionItem2) {
                    Intrinsics.checkNotNullParameter(errorCode, "errCode");
                    kg8.c("TransitionResourceManager", 3, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000d: INVOKE  
                          ("TransitionResourceManager")
                          (3 int)
                          (wrap: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1 : 0x0007: CONSTRUCTOR  (r0v1 com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1 A[REMOVE]) = (r4v0 'errorCode' com.oplus.gallery.videoeditorpage.resource.util.ErrorCode) call: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1.<init>(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode):void type: CONSTRUCTOR)
                         type: STATIC call: com.oplus.aiunit.vision.kg8.c(java.lang.String, int, kotlin.jvm.functions.Function0):void in method: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void, file: classes11.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1, state: NOT_LOADED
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
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1 r0 = new com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onError$1
                        r0.<init>(r4)
                        java.lang.String r1 = "TransitionResourceManager"
                        r2 = 3
                        com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r3 = r3.$listener
                        if (r3 == 0) goto L_0x0017
                        r3.onError(r4, r5)
                    L_0x0017:
                        if (r5 != 0) goto L_0x001a
                        goto L_0x001e
                    L_0x001a:
                        r3 = 0
                        r5.setProgress(r3)
                    L_0x001e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2.onError(com.oplus.gallery.videoeditorpage.resource.util.ErrorCode, com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void");
                }

                /* JADX WARNING: Removed duplicated region for block: B:29:0x006d  */
                /* JADX WARNING: Removed duplicated region for block: B:32:0x007b  */
                /* JADX WARNING: Removed duplicated region for block: B:35:0x0080  */
                /* JADX WARNING: Removed duplicated region for block: B:39:0x008a  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void onFinish(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem r10) {
                    /*
                        r9 = this;
                        java.lang.String r0 = "item"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        boolean r0 = r10.isNeedDownloadFile()
                        if (r0 != 0) goto L_0x0029
                        java.lang.String r0 = r10.getResourcePath()
                        r1 = 0
                        if (r0 == 0) goto L_0x001f
                        int r0 = r0.length()
                        r2 = 1
                        if (r0 <= 0) goto L_0x001b
                        r0 = r2
                        goto L_0x001c
                    L_0x001b:
                        r0 = r1
                    L_0x001c:
                        if (r0 != r2) goto L_0x001f
                        r1 = r2
                    L_0x001f:
                        if (r1 == 0) goto L_0x0029
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r9 = r9.$listener
                        if (r9 == 0) goto L_0x0028
                        r9.onFinish(r10)
                    L_0x0028:
                        return
                    L_0x0029:
                        com.oplus.aiunit.vision.tt7 r0 = r9.$file
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager r1 = r9.this$0
                        r2 = 0
                        kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x0056
                        java.lang.String r0 = r0.f()     // Catch: all -> 0x0056
                        java.lang.String r3 = "transition"
                        java.lang.String r1 = com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.access$getDownloadPath(r1, r3)     // Catch: all -> 0x0056
                        java.util.ArrayList r0 = com.oplus.aiunit.vision.pv7.A(r0, r1)     // Catch: all -> 0x0056
                        if (r0 == 0) goto L_0x0050
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: all -> 0x0056
                        java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: all -> 0x0056
                        com.oplus.aiunit.vision.tt7 r0 = (com.oplus.aiunit.vision.tt7) r0     // Catch: all -> 0x0056
                        if (r0 == 0) goto L_0x0050
                        java.lang.String r0 = r0.f()     // Catch: all -> 0x0056
                        goto L_0x0051
                    L_0x0050:
                        r0 = r2
                    L_0x0051:
                        java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0056
                        goto L_0x0061
                    L_0x0056:
                        r0 = move-exception
                        kotlin.Result$Companion r1 = kotlin.Result.Companion
                        java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                        java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
                    L_0x0061:
                        com.oplus.aiunit.vision.tt7 r1 = r9.$file
                        java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r0)
                        r4 = 4
                        r5 = 3
                        java.lang.String r6 = "TransitionResourceManager"
                        if (r3 == 0) goto L_0x0075
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$resourcePath$2$1 r3 = new com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$resourcePath$2$1
                        r3.<init>(r10, r1)
                        com.oplus.aiunit.vision.kg8.s(r6, r5, r2, r3, r4)
                    L_0x0075:
                        boolean r1 = kotlin.Result.m105isFailureimpl(r0)
                        if (r1 == 0) goto L_0x007c
                        r0 = r2
                    L_0x007c:
                        java.lang.String r0 = (java.lang.String) r0
                        if (r0 != 0) goto L_0x008a
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r9 = r9.$listener
                        if (r9 == 0) goto L_0x0089
                        com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r0 = com.oplus.gallery.videoeditorpage.resource.util.ErrorCode.DOWNLOAD_FILE_FAIL
                        r9.onError(r0, r10)
                    L_0x0089:
                        return
                    L_0x008a:
                        com.oplus.aiunit.vision.tt7 r1 = r9.$file
                        java.lang.String r1 = r1.f()
                        com.oplus.aiunit.vision.pv7.n(r1)
                        r1 = 100
                        r10.setProgress(r1)
                        r10.setResourcePath(r0)
                        int r0 = r10.getDownloadState()
                        r0 = r0 | 2
                        r10.setDownloadState(r0)
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager r0 = r9.this$0
                        com.oplus.aiunit.vision.cv1 r0 = r0.getResourceStorage()
                        long r0 = r0.d(r10)
                        r7 = 0
                        int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                        if (r0 > 0) goto L_0x00c3
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$1 r0 = com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$1.INSTANCE
                        com.oplus.aiunit.vision.kg8.s(r6, r5, r2, r0, r4)
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r9 = r9.$listener
                        if (r9 == 0) goto L_0x00c2
                        com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r0 = com.oplus.gallery.videoeditorpage.resource.util.ErrorCode.DATABASE_UPDATE_ERROR
                        r9.onError(r0, r10)
                    L_0x00c2:
                        return
                    L_0x00c3:
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager r0 = r9.this$0
                        java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r10)
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$2 r2 = new com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2$onFinish$2
                        com.oplus.aiunit.vision.oae<com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> r9 = r9.$listener
                        r2.<init>(r9, r10)
                        com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager.access$installResource(r0, r1, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadFile$2.onFinish(com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem):void");
                }

                public void onProgress(int i, TransitionItem transitionItem2) {
                    Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                    transitionItem2.setProgress(i);
                    oae<TransitionItem> oae2 = this.$listener;
                    if (oae2 != null) {
                        oae2.onProgress(i, transitionItem2);
                    }
                }
            }, false);
        }

        public void onLoadIcon(TransitionItem transitionItem, oae<? super TransitionItem> oae) {
            String str;
            Intrinsics.checkNotNullParameter(transitionItem, MapController.ITEM_LAYER_TAG);
            String iconUrl = transitionItem.getIconUrl();
            String str2 = "loadIcon songId:" + transitionItem.getId() + " thumbnailUrl is null";
            if (iconUrl == null) {
                nd8.a("getOrLog: ", str2, " is null.", TAG, null);
                str = null;
            } else {
                str = iconUrl;
            }
            if (str != null) {
                String m = a.m(str);
                Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
                tt7 tt7 = new tt7(getDownloadPath(RESOURCE_DIRECTORY), m);
                kg8.b(TAG, 3, "loadIcon, fileName = " + m);
                String f = tt7.f();
                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                bv1.downloadNormal$default(this, transitionItem, str, f, new oqk<TransitionItem>(oae, tt7, this) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadIcon$1$1
                    final /* synthetic */ tt7 $file;
                    final /* synthetic */ oae<TransitionItem> $listener;
                    final /* synthetic */ TransitionResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.$listener = r1;
                        this.$file = r2;
                        this.this$0 = r3;
                    }

                    public void onFinish(TransitionItem transitionItem2) {
                        Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                        kg8.b("TransitionResourceManager", 3, "loadIcon.onFinish");
                        if (!transitionItem2.isNeedDownloadIcon()) {
                            String iconPath = transitionItem2.getIconPath();
                            boolean z = false;
                            if (iconPath != null) {
                                if (iconPath.length() > 0) {
                                    z = true;
                                }
                            }
                            if (z) {
                                oae<TransitionItem> oae2 = this.$listener;
                                if (oae2 != null) {
                                    oae2.onFinish(transitionItem2);
                                    return;
                                }
                                return;
                            }
                        }
                        transitionItem2.setIconPath(this.$file.f());
                        transitionItem2.setDownloadState(transitionItem2.getDownloadState() | 1);
                        if (this.this$0.getResourceStorage().d(transitionItem2) < 0) {
                            kg8.l("TransitionResourceManager", 3, "loadIcon update data failed!", null);
                            oae<TransitionItem> oae3 = this.$listener;
                            if (oae3 != null) {
                                oae3.onError(ErrorCode.DATABASE_UPDATE_ERROR, transitionItem2);
                                return;
                            }
                            return;
                        }
                        oae<TransitionItem> oae4 = this.$listener;
                        if (oae4 != null) {
                            oae4.onFinish(transitionItem2);
                        }
                    }
                }, false, 16, null);
            }
        }

        public void onLoadTextTranslate(TransitionItem transitionItem, oae<? super TransitionItem> oae) {
            String str;
            Intrinsics.checkNotNullParameter(transitionItem, MapController.ITEM_LAYER_TAG);
            String nameUrl = transitionItem.getNameUrl();
            String str2 = "onLoadTextTranslate id:" + transitionItem.getId();
            if (nameUrl == null) {
                nd8.a("getOrLog: ", str2, " is null.", TAG, null);
                str = null;
            } else {
                str = nameUrl;
            }
            if (str != null) {
                String m = a.m(str);
                Intrinsics.checkNotNullExpressionValue(m, "getDisplayName(...)");
                tt7 tt7 = new tt7(getDownloadPath(RESOURCE_DIRECTORY), m);
                kg8.b(TAG, 3, "onLoadTextTranslate, fileName = " + m);
                String f = tt7.f();
                Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                bv1.downloadNormal$default(this, transitionItem, str, f, new oqk<TransitionItem>(oae, this, tt7) { // from class: com.oplus.gallery.videoeditorpage.resource.manager.TransitionResourceManager$onLoadTextTranslate$1$1
                    final /* synthetic */ tt7 $file;
                    final /* synthetic */ oae<TransitionItem> $listener;
                    final /* synthetic */ TransitionResourceManager this$0;

                    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem> */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.$listener = r1;
                        this.this$0 = r2;
                        this.$file = r3;
                    }

                    public void onFinish(TransitionItem transitionItem2) {
                        Intrinsics.checkNotNullParameter(transitionItem2, MapController.ITEM_LAYER_TAG);
                        if (!transitionItem2.isNeedDownloadTextTranslate()) {
                            oae<TransitionItem> oae2 = this.$listener;
                            if (oae2 != null) {
                                oae2.onFinish(transitionItem2);
                                return;
                            }
                            return;
                        }
                        TransitionResourceManager transitionResourceManager = this.this$0;
                        String nameId = transitionItem2.getNameId();
                        String f2 = this.$file.f();
                        Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
                        Map unused = transitionResourceManager.processIni(nameId, f2);
                        transitionItem2.setDownloadState(transitionItem2.getDownloadState() | 8);
                        transitionItem2.setNameText(this.this$0.textTranslateStorage.g(transitionItem2.getNameId()));
                        if (this.this$0.getResourceStorage().d(transitionItem2) > 0) {
                            oae<TransitionItem> oae3 = this.$listener;
                            if (oae3 != null) {
                                oae3.onFinish(transitionItem2);
                                return;
                            }
                            return;
                        }
                        kg8.l("TransitionResourceManager", 3, "onLoadTextTranslate update data failed!", null);
                        oae<TransitionItem> oae4 = this.$listener;
                        if (oae4 != null) {
                            oae4.onError(ErrorCode.DATABASE_UPDATE_ERROR, transitionItem2);
                        }
                    }
                }, false, 16, null);
            }
        }
    }
