package com.oplus.gallery.framework.abilities.data.sortablemodel;

import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.nmk;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SortableAlbumSetModel.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001^B)\u0012\u0006\u00106\u001a\u00020\r\u0012\u0006\u0010Z\u001a\u00020:\u0012\u0006\u0010.\u001a\u00020\u000b\u0012\b\b\u0002\u0010;\u001a\u00020:¢\u0006\u0004\b[\u0010\\J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0002J\u001c\u0010\u001b\u001a\u00020\t2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0014J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0011H\u0014J\u0016\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u00170\u0010H$J\b\u0010\"\u001a\u00020\tH$J\u0014\u0010%\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0010J\u001e\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u00170\u00102\u0006\u0010'\u001a\u00020&H\u0004J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020#0\u0010H\u0016J\u0016\u0010+\u001a\u00020\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u0010H\u0016J\u0014\u0010-\u001a\u00020\u000b*\u00020#2\u0006\u0010,\u001a\u00020#H\u0004J\u0010\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u000bH\u0016J\b\u00100\u001a\u00020\tH\u0016J\b\u00101\u001a\u00020\u000bH\u0002J\u0012\u00103\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\u000bH\u0002J\b\u00104\u001a\u00020\tH\u0002J\b\u00105\u001a\u00020\tH\u0002R\u001a\u00106\u001a\u00020\r8\u0004X\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020:8\u0016XD¢\u0006\f\n\u0004\b=\u0010<\u001a\u0004\b>\u0010?R*\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00110@j\b\u0012\u0004\u0012\u00020\u0011`A8\u0004X\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER*\u0010$\u001a\u0012\u0012\u0004\u0012\u00020#0@j\b\u0012\u0004\u0012\u00020#`A8\u0004X\u0004¢\u0006\f\n\u0004\b$\u0010C\u001a\u0004\bF\u0010ER$\u0010\u0018\u001a\u0004\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010L\u001a\u00020\u000b8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bL\u0010N\"\u0004\bO\u0010PR\"\u0010Q\u001a\u00020\u00048\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006_"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel;", "Lcom/oplus/aiunit/vision/vi0;", "Lcom/oplus/aiunit/vision/o9e;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "", "reload", "Lcom/oplus/aiunit/vision/ju5;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "", "notifyUserOrderUpdated", "", "onUpdateUserOrder", "", "start", GalleryOpenProvider.COLUMN_COUNT, "", "Lcom/oplus/aiunit/vision/wmc;", "getItems", "getCount", "listener", "registerContentChangedListener", "unregisterContentChangedListener", "Lcom/oplus/gallery/framework/abilities/data/model/a;", RequestData.TYPE_MODEL, "Landroid/net/Uri;", "uri", "onContentChanged", "isLoading", "loadFromCache", "mediaSet", "onPrepareMediaSet", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "composeChildModel", "loadAndSortAlbumSets", "Lcom/oplus/aiunit/vision/fue;", "paths", "canMoveInSidePane", "Landroid/os/Bundle;", "bundle", "getCommonVirtualAlbums", "getAllPath", "pathList", "moveInSidePane", "path", "equal", "isPositiveOrder", "setPositiveOrder", "clearDirty", "supportVideoAlbum", "needUpdateModel", "reloadData", "waitUntilLoadingFinish", "initComplexSetModel", RequestParamConstant.RSP_KEY_MODE, "I", "getMode", "()I", "", "modelName", "Ljava/lang/String;", "logTag", "getLogTag", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "albumSets", "Ljava/util/ArrayList;", "getAlbumSets", "()Ljava/util/ArrayList;", "getPaths", "Lcom/oplus/aiunit/vision/vi0;", "getModel", "()Lcom/oplus/aiunit/vision/vi0;", "setModel", "(Lcom/oplus/aiunit/vision/vi0;)V", "isDirty", "Z", "()Z", "setDirty", "(Z)V", "dataVersion", "J", "getDataVersion", "()J", "setDataVersion", "(J)V", "Ljava/lang/Object;", "loadingLock", "Ljava/lang/Object;", "modelType", "<init>", "(ILjava/lang/String;ZLjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSortableAlbumSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SortableAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n1855#2,2:283\n1855#2,2:291\n17#3,6:285\n1#4:293\n*S KotlinDebug\n*F\n+ 1 SortableAlbumSetModel.kt\ncom/oplus/gallery/framework/abilities/data/sortablemodel/SortableAlbumSetModel\n*L\n150#1:283,2\n183#1:291,2\n157#1:285,6\n*E\n"})
/* loaded from: classes9.dex */
public abstract class SortableAlbumSetModel extends vi0 implements o9e, AlbumMovable {
    public static final a Companion = new a();
    private static final int PRELOAD_ALBUM_COUNT = 8;
    private static final String TAG = "SortableAlbumSetModel";
    private static final long WAIT_TIMEOUT = 30;
    private final ArrayList<wmc> albumSets;
    private long dataVersion;
    private volatile boolean isDirty;
    private final Object loadingLock;
    private final String logTag;
    private final int mode;
    private vi0 model;
    private final String modelName;
    private final ArrayList<fue> paths;

    /* compiled from: SortableAlbumSetModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: SortableAlbumSetModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel$onContentChanged$1", f = "SortableAlbumSetModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ SortableAlbumSetModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SortableAlbumSetModel sortableAlbumSetModel, Uri uri, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = sortableAlbumSetModel;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.notifyContentChanged(this.$uri);
                Object obj2 = this.this$0.loadingLock;
                SortableAlbumSetModel sortableAlbumSetModel = this.this$0;
                synchronized (obj2) {
                    sortableAlbumSetModel.loadingLock.notifyAll();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ SortableAlbumSetModel(int i, String str, boolean z, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, z, (i2 & 8) != 0 ? "" : str2);
    }

    private final void initComplexSetModel() {
        vi0 vi0;
        List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel = composeChildModel();
        vi0 vi02 = this.model;
        if (vi02 != null) {
            vi02.unregisterContentChangedListener(this);
        }
        String str = this.modelName;
        boolean isSubMediaSetPositiveOrder = isSubMediaSetPositiveOrder();
        int size = composeChildModel.size();
        com.oplus.gallery.framework.abilities.data.model.a[] aVarArr = new com.oplus.gallery.framework.abilities.data.model.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = composeChildModel.get(i);
        }
        this.model = new mn4(str, "", false, isSubMediaSetPositiveOrder, aVarArr);
        if (!(isEmptyListeners() || (vi0 = this.model) == null)) {
            vi0.registerContentChangedListener(this);
        }
    }

    private final synchronized void reloadData(boolean z) {
        int i;
        List<wmc> items;
        if (this.isDirty) {
            if (!this.albumSets.isEmpty() || !loadFromCache()) {
                this.isDirty = false;
                if (this.model == null || z) {
                    initComplexSetModel();
                    vi0 vi0 = this.model;
                    if (vi0 != null) {
                        vi0.reload();
                    }
                    if (isLoading()) {
                        vi0 vi02 = this.model;
                        if (vi02 != null) {
                            i = vi02.getCount();
                        } else {
                            i = 0;
                        }
                        vi0 vi03 = this.model;
                        if (!(vi03 == null || (items = vi03.getItems(0, Math.max(i, 8))) == null)) {
                            for (wmc wmc : items) {
                                onPrepareMediaSet(wmc);
                            }
                        }
                    }
                }
                waitUntilLoadingFinish();
                long currentTimeMillis = System.currentTimeMillis();
                loadAndSortAlbumSets();
                kg8.e(getLogTag(), "reloadData. loadAndSortAlbumSets() consume " + (System.currentTimeMillis() - currentTimeMillis) + " ms.", null);
                return;
            }
            kg8.e(getLogTag(), "load data from cache", null);
        }
    }

    public static /* synthetic */ void reloadData$default(SortableAlbumSetModel sortableAlbumSetModel, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = true;
            }
            sortableAlbumSetModel.reloadData(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reloadData");
    }

    private final boolean supportVideoAlbum() {
        if ((this.mode & 2) != 0) {
            return true;
        }
        return false;
    }

    private final void waitUntilLoadingFinish() {
        kg8.e(getLogTag(), "waitUntilLoadingFinish. start wait", null);
        while (isLoading()) {
            synchronized (this.loadingLock) {
                Result.Companion companion = Result.Companion;
                this.loadingLock.wait(WAIT_TIMEOUT);
                Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                if (r1 != null) {
                    try {
                        kg8.o(getLogTag(), "reloadData. wait error.", r1);
                    }
                }
            }
        }
        kg8.e(getLogTag(), "waitUntilLoadingFinish. end wait", null);
    }

    public final boolean canMoveInSidePane(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "paths");
        for (fue fue : list) {
            nmk nmk = nmk.f7656a;
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            if (!nmk.b(fue2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public void clearDirty() {
        super.clearDirty();
        vi0 vi0 = this.model;
        if (vi0 != null) {
            vi0.clearDirty();
        }
    }

    public abstract List<com.oplus.gallery.framework.abilities.data.model.a<? extends MediaObject>> composeChildModel();

    public final boolean equal(fue fue, fue fue2) {
        Intrinsics.checkNotNullParameter(fue, "<this>");
        Intrinsics.checkNotNullParameter(fue2, "path");
        return Intrinsics.areEqual(fue.toString(), fue2.toString());
    }

    public final ArrayList<wmc> getAlbumSets() {
        return this.albumSets;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public List<fue> getAllPath() {
        ArrayList arrayList = new ArrayList();
        vi0 vi0 = this.model;
        if (vi0 != null) {
            arrayList.addAll(vi0.getAllPath());
        }
        return new ArrayList(arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.framework.abilities.data.model.a<? extends com.oplus.gallery.business_lib.model.data.base.MediaObject>> getCommonVirtualAlbums(android.os.Bundle r6) {
        /*
            r5 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.mode
            r1 = r0 & 3
            r2 = 2
            r3 = 3
            if (r1 != r3) goto L_0x000e
            goto L_0x002b
        L_0x000e:
            r1 = r0 & 4
            r4 = 4
            if (r1 != r4) goto L_0x0016
            r0 = 256(0x100, float:3.59E-43)
            goto L_0x002c
        L_0x0016:
            r1 = r0 & 1
            r4 = 1
            if (r1 != r4) goto L_0x001d
            r0 = r4
            goto L_0x002c
        L_0x001d:
            r1 = r0 & 2
            if (r1 != r2) goto L_0x0023
            r0 = r2
            goto L_0x002c
        L_0x0023:
            r1 = 512(0x200, float:7.17E-43)
            r0 = r0 & r1
            if (r0 != r1) goto L_0x002b
            r0 = 1024(0x400, float:1.435E-42)
            goto L_0x002c
        L_0x002b:
            r0 = r3
        L_0x002c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r4 = "/Local/AllPicture"
            com.oplus.gallery.framework.abilities.data.model.a r4 = com.oplus.aiunit.vision.y45.c(r6, r4)
            r1.add(r4)
            java.lang.String r4 = "/Local/FavoritesAlbum"
            com.oplus.gallery.framework.abilities.data.model.a r4 = com.oplus.aiunit.vision.y45.c(r6, r4)
            r1.add(r4)
            r0 = r0 & r3
            if (r0 == r2) goto L_0x004f
            java.lang.String r0 = "/Local/EnhanceTextAlbum"
            com.oplus.gallery.framework.abilities.data.model.a r0 = com.oplus.aiunit.vision.y45.c(r6, r0)
            r1.add(r0)
        L_0x004f:
            boolean r5 = r5.supportVideoAlbum()
            if (r5 == 0) goto L_0x005e
            java.lang.String r5 = "/Local/VideoAlbum"
            com.oplus.gallery.framework.abilities.data.model.a r5 = com.oplus.aiunit.vision.y45.c(r6, r5)
            r1.add(r5)
        L_0x005e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel.getCommonVirtualAlbums(android.os.Bundle):java.util.List");
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        return this.albumSets.size();
    }

    public final long getDataVersion() {
        return this.dataVersion;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public synchronized List<wmc> getItems(int i, int i2) {
        int i3;
        ArrayList<wmc> arrayList = this.albumSets;
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= arrayList.size()) {
            List<wmc> subList = arrayList.subList(i, i3);
            Intrinsics.checkNotNullExpressionValue(subList, "subList(...)");
            return subList;
        }
        String logTag = getLogTag();
        kg8.K(logTag, "getItems. exception, start:" + i + "count:" + i2, null);
        return CollectionsKt.emptyList();
    }

    public String getLogTag() {
        return this.logTag;
    }

    public final int getMode() {
        return this.mode;
    }

    public final vi0 getModel() {
        return this.model;
    }

    public final ArrayList<fue> getPaths() {
        return this.paths;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public boolean isLoading() {
        vi0 vi0 = this.model;
        if (vi0 == null || !vi0.isLoading()) {
            return false;
        }
        return true;
    }

    public abstract void loadAndSortAlbumSets();

    public boolean loadFromCache() {
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInShortcutAlbumSet(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInSidePane(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveOutShortcutAlbumSet(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
    }

    public final void notifyUserOrderUpdated(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        if (onUpdateUserOrder(ju5, ju52) && !this.isDirty) {
            this.isDirty = true;
            reloadData(false);
        }
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        this.isDirty = true;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, io2.plus(new CoroutineName(getLogTag() + ".onContentChanged")), null, new b(this, uri, null), 2, null);
    }

    public void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.q();
        wmc.s();
    }

    public boolean onUpdateUserOrder(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Unit unit;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        vi0 vi0 = this.model;
        if (vi0 != null) {
            vi0.registerContentChangedListener(this);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            initComplexSetModel();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public long reload() {
        long j;
        if (!this.isDirty) {
            return this.dataVersion;
        }
        reloadData$default(this, false, 1, null);
        vi0 vi0 = this.model;
        if (vi0 != null) {
            j = vi0.reload();
        } else {
            j = this.dataVersion;
        }
        this.dataVersion = j;
        return j;
    }

    public final void setDataVersion(long j) {
        this.dataVersion = j;
    }

    public final void setDirty(boolean z) {
        this.isDirty = z;
    }

    public final void setModel(vi0 vi0) {
        this.model = vi0;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public void setPositiveOrder(boolean z) {
        super.setPositiveOrder(z);
        vi0 vi0 = this.model;
        if (vi0 != null) {
            vi0.setPositiveOrder(z);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        vi0 vi0;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners() && (vi0 = this.model) != null) {
            vi0.unregisterContentChangedListener(this);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SortableAlbumSetModel(int i, String str, boolean z, String str2) {
        super(str, z);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(str2, "modelName");
        this.mode = i;
        this.modelName = str2;
        this.logTag = TAG;
        this.albumSets = new ArrayList<>();
        this.paths = new ArrayList<>();
        this.isDirty = true;
        this.dataVersion = -1;
        this.loadingLock = new Object();
    }
}
