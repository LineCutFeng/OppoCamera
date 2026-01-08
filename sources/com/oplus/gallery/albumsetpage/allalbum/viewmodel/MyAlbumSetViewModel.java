package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.b7c;
import com.oplus.aiunit.vision.c7c;
import com.oplus.aiunit.vision.ekl;
import com.oplus.aiunit.vision.fbe;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.hw5;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qjk;
import com.oplus.aiunit.vision.sfd;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.map.ui.MapLocationViewData;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.data.sortablemodel.MyAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MyAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0001B\u0013\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0006\u0010\n\u001a\u00020\bJ\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J+\u0010\u0017\u001a\u00020\b2\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J$\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001eH\u0014J\u001a\u0010&\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016J\u0018\u0010*\u001a\u00020(2\u0006\u0010'\u001a\u00020\u00152\u0006\u0010)\u001a\u00020(H\u0016J\u0006\u0010+\u001a\u00020(J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020(H\u0016J\b\u0010.\u001a\u00020\bH\u0016J\u0006\u0010/\u001a\u00020(J\u0006\u00100\u001a\u00020(J\u0016\u00104\u001a\u00020(2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201J\u0010\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020(H\u0016J\u0016\u00109\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\"07H\u0016J\u0016\u0010:\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\"07H\u0016J\u0016\u0010;\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\"07H\u0016J\b\u0010=\u001a\u00020<H\u0016J\u001c\u0010A\u001a\u00020\b2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010@\u001a\u00020<H\u0002J\u0010\u0010C\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0015H\u0002J\u0018\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190D2\u0006\u0010B\u001a\u00020\u0015H\u0002J\n\u0010F\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010H\u001a\u00020(2\u0006\u0010G\u001a\u00020\u0015H\u0002J\b\u0010I\u001a\u00020\bH\u0002J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020\"0JH\u0002J\u0010\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020\"H\u0002J\b\u0010O\u001a\u00020MH\u0002J\u0016\u0010Q\u001a\u00020(2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\"07H\u0002J\u0018\u0010R\u001a\u00020\b2\u0006\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u0015H\u0002J1\u0010U\u001a\u00020\b2\u0010\u0010T\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010S\u0018\u00010\u00122\u0006\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u0015H\u0002¢\u0006\u0004\bU\u0010VJ\b\u0010W\u001a\u00020\bH\u0002R\u001a\u0010X\u001a\u00020<8\u0016XD¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020<8\u0016XD¢\u0006\f\n\u0004\b\\\u0010Y\u001a\u0004\b]\u0010[R\u001a\u0010^\u001a\u00020<8\u0016XD¢\u0006\f\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010[R\u001b\u0010e\u001a\u00020`8VX\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00150f8\u0002X\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00150i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020(0f8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010hR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020(0i8\u0006¢\u0006\f\n\u0004\bo\u0010k\u001a\u0004\bo\u0010mR\u001c\u0010p\u001a\b\u0012\u0002\b\u0003\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0017\u0010y\u001a\u00020x8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0016\u0010}\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u0001\u001a\u000208\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\"0J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R&\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u00018\u0016X\u0004¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "Lcom/oplus/aiunit/vision/c7c$a;", "Lcom/oplus/aiunit/vision/uln;", "viewData", "Landroid/os/Bundle;", "modelBundle", "", "setViewData", "updateThumbnailRadiusAsync", "onCreate", "onDestroy", "Landroid/graphics/Bitmap;", "bitmap", "onDynamicBitmapLoaded", "onStart", "onResume", "", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "activeViewDataArray", "", "totalCount", "onLoadingFinished", "([Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;Ljava/lang/Integer;)V", "Lcom/oplus/aiunit/vision/wmc;", "mediaSet", "index", "onCreateViewData", "mediaObject", "Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "thumbStyle", "Lcom/oplus/aiunit/vision/ax1;", "createThumbnailTask", "Lcom/oplus/aiunit/vision/fue;", MapController.ITEM_LAYER_TAG, "Lcom/oplus/gallery/business_lib/model/selection/NotifyState;", "state", "onSelectionChange", "position", "", "needNotify", "selectItem", "isSelectAlbumSupportDelete", "selectAll", "isSelectAll", "unselectAll", "canMoveInSidePaneForSelectedAlbum", "isSupportRenameForSelectedAlbum", "Lcom/oplus/aiunit/vision/ju5;", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "notifyUserOrderUpdated", "needDiff", "onLoadingStart", "", "pathList", "moveInSidePane", "moveInShortcutAlbumSet", "moveOutShortcutAlbumSet", "", "getTag", "Lcom/oplus/gallery/framework/abilities/data/model/a;", RequestData.TYPE_MODEL, "entrance", "loadMtpData", "changedIndex", "processPostUIData", "Lcom/oplus/gallery/business_lib/viewmodel/base/SectionDiffer;", "getDiffer", "createMapThumbnailTask", "albumId", "isAlbumInShortCut", "loadSelectablePath", "", "queryAllSelectablePathSet", "path", "Lkotlinx/coroutines/Job;", "refreshItemViewData", "updateAllViewDataSelection", "paths", "isCanMoveInSidePane", "sortViewDataArrayBeforeRefresh", "", "cacheArray", "sortCacheArrayBeforeRefresh", "([Ljava/lang/Object;II)V", "loadShortcutAlbumIdListIfNeed", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.RUBY_CONTAINER, "getContainer", "albumsetTaskName", "getAlbumsetTaskName", "Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy$delegate", "Lkotlin/Lazy;", "getTaskConfigStrategy", "()Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy", "Landroidx/lifecycle/MutableLiveData;", "_extraFixHeadListCount", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "extraFixHeadListCount", "Landroidx/lifecycle/LiveData;", "getExtraFixHeadListCount", "()Landroidx/lifecycle/LiveData;", "_clearDraggingPositionMap", "isClearDraggingPositionMap", "mtpAlbumSetModel", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/MyAlbumSetModel;", "myAlbumSetModel", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/MyAlbumSetModel;", "Lcom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel;", "shortcutAlbumSetModel", "Lcom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel;", "Lcom/oplus/aiunit/vision/qjk;", "shortcutAlbumSetInfo", "Lcom/oplus/aiunit/vision/qjk;", "getShortcutAlbumSetInfo", "()Lcom/oplus/aiunit/vision/qjk;", "isShortcutContentDirty", "Z", "Lcom/oplus/aiunit/vision/o9e;", "contentChangedListener", "Lcom/oplus/aiunit/vision/o9e;", "", "shortcutAlbumSetModelVersion", "J", "allImmutablePathSet", "Ljava/util/Set;", "Lcom/oplus/aiunit/vision/sla;", "selectionModel", "Lcom/oplus/aiunit/vision/sla;", "getSelectionModel", "()Lcom/oplus/aiunit/vision/sla;", "Lcom/oplus/aiunit/vision/c7c;", "mapCoverLoadObserver", "Lcom/oplus/aiunit/vision/c7c;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,595:1\n1#2:596\n766#3:597\n857#3,2:598\n1855#3,2:600\n1855#3,2:604\n1855#3,2:606\n1549#3:608\n1620#3,3:609\n13309#4,2:602\n*S KotlinDebug\n*F\n+ 1 MyAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel\n*L\n231#1:597\n231#1:598,2\n378#1:600,2\n532#1:604,2\n536#1:606,2\n559#1:608\n559#1:609,3\n485#1:602,2\n*E\n"})
/* loaded from: classes8.dex */
public final class MyAlbumSetViewModel extends AlbumSetViewModel implements AlbumMovable, c7c.a {
    public static final a Companion = new a();
    private static final String MTP_TASK_NAME;
    private static final String TAG;
    private static final String TASK_NAME;
    private final MutableLiveData<Boolean> _clearDraggingPositionMap;
    private final MutableLiveData<Integer> _extraFixHeadListCount;
    private final LiveData<Integer> extraFixHeadListCount;
    private final LiveData<Boolean> isClearDraggingPositionMap;
    private boolean isShortcutContentDirty;
    private com.oplus.gallery.framework.abilities.data.model.a<?> mtpAlbumSetModel;
    private MyAlbumSetModel myAlbumSetModel;
    private ShortcutAlbumSetModel shortcutAlbumSetModel;
    private long shortcutAlbumSetModelVersion;
    private final String id = "MyAlbumSet";
    private final String container = "AlbumSetTab";
    private final String albumsetTaskName = TASK_NAME;
    private final Lazy taskConfigStrategy$delegate = LazyKt.lazy(new n(this));
    private final qjk shortcutAlbumSetInfo = new qjk(new LinkedHashSet(), new LinkedHashSet());
    private final o9e contentChangedListener = new sfd(this, 0);
    private Set<fue> allImmutablePathSet = SetsKt.emptySet();
    private final sla<fue> selectionModel = new sue();
    private c7c mapCoverLoadObserver = new c7c();

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends AbsLoadTask<Unit> {
        public final String j = MyAlbumSetViewModel.MTP_TASK_NAME;
        public final MyAlbumSetViewModel k;
        public final String l;
        public final /* synthetic */ MyAlbumSetViewModel m;
        public final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> n;

        public b(MyAlbumSetViewModel myAlbumSetViewModel, String str, com.oplus.gallery.framework.abilities.data.model.a<?> aVar) {
            this.m = myAlbumSetViewModel;
            this.n = aVar;
            this.k = myAlbumSetViewModel;
            this.l = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            return this.n.getModelType();
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.k;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.j;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            com.oplus.gallery.framework.abilities.data.model.a<?> aVar = this.n;
            aVar.reload();
            MyAlbumSetViewModel myAlbumSetViewModel = this.m;
            kg8.c(myAlbumSetViewModel.getTag(), 3, new e(aVar));
            myAlbumSetViewModel._extraFixHeadListCount.postValue(Integer.valueOf(aVar.getCount()));
            return null;
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$loadSelectablePath$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set set;
            List<fue> queryImmutablePath;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MyAlbumSetViewModel myAlbumSetViewModel = this.this$0;
                MyAlbumSetModel myAlbumSetModel = myAlbumSetViewModel.myAlbumSetModel;
                if (myAlbumSetModel == null || (queryImmutablePath = myAlbumSetModel.queryImmutablePath()) == null || (set = CollectionsKt.toSet(queryImmutablePath)) == null) {
                    set = SetsKt.emptySet();
                }
                myAlbumSetViewModel.allImmutablePathSet = set;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyUserOrderUpdated. from=" + this.$fromIndex + " ==to=" + this.$toIndex;
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, MyAlbumSetViewModel myAlbumSetViewModel) {
            super(0);
            this.$fromIndex = i;
            this.$toIndex = i2;
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyUserOrderUpdated. from=" + this.$fromIndex + " to=" + this.$toIndex + " extraFixHeadListCount=" + this.this$0.getExtraFixHeadListCount();
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$notifyUserOrderUpdated$4", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ju5 $from;
        final /* synthetic */ ju5 $to;
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* compiled from: MyAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyUserOrderUpdated] moveSet invalid!";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ju5 ju5, MyAlbumSetViewModel myAlbumSetViewModel, ju5 ju52, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$from = ju5;
            this.this$0 = myAlbumSetViewModel;
            this.$to = ju52;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$from, this.this$0, this.$to, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$from.b;
                if (str == null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    fue b = fue.b(str);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    if (j45.h(b) == null) {
                        kg8.c(this.this$0.getTag(), 3, a.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    Integer num = (Integer) this.this$0._extraFixHeadListCount.getValue();
                    if (num != null) {
                        ju5 ju5 = this.$from;
                        ju5 ju52 = this.$to;
                        ju5.f6050a -= num.intValue();
                        ju52.f6050a -= num.intValue();
                    }
                    MyAlbumSetModel myAlbumSetModel = this.this$0.myAlbumSetModel;
                    if (myAlbumSetModel != null) {
                        myAlbumSetModel.notifyUserOrderUpdated(this.$from, this.$to);
                    }
                    this.this$0.refresh(false, "notifyUserOrderUpdated");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDynamicBitmapLoaded:map no changed";
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ MapLocationViewData $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(MapLocationViewData mapLocationViewData) {
            super(0);
            this.$it = mapLocationViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDynamicBitmapLoaded:task Index=" + this.$it.getPosition();
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$refreshItemViewData$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMyAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel$refreshItemViewData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,595:1\n1#2:596\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ fue $path;
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MyAlbumSetViewModel myAlbumSetViewModel, fue fue, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = myAlbumSetViewModel;
            this.$path = fue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$path, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object[] objArr = this.this$0.getReloadInfo().b;
                fue fue = this.$path;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    obj2 = null;
                    if (i >= length) {
                        break;
                    }
                    Object obj3 = objArr[i];
                    AlbumViewData albumViewData = (AlbumViewData) obj3;
                    if (albumViewData != null) {
                        obj2 = albumViewData.getId();
                    }
                    if (Intrinsics.areEqual(obj2, fue.toString())) {
                        obj2 = obj3;
                        break;
                    }
                    i++;
                }
                AlbumViewData albumViewData2 = (AlbumViewData) obj2;
                if (albumViewData2 != null) {
                    MyAlbumSetViewModel myAlbumSetViewModel = this.this$0;
                    boolean i2 = myAlbumSetViewModel.getSelectionModel().i(this.$path);
                    Bundle supportedAbilities = albumViewData2.getSupportedAbilities();
                    if (supportedAbilities != null) {
                        supportedAbilities.putBoolean("isSelected", i2);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$selectAll$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super j> continuation) {
            super(1, continuation);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.this$0.queryAllSelectablePathSet();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((j) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectItem, item is disable to delete";
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ uln $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(uln uln) {
            super(0);
            this.$viewData = uln;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewData, viewData: " + this.$viewData;
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewData: set VM fail";
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<a> {
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* compiled from: MyAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a */
            public final /* synthetic */ MyAlbumSetViewModel f13342a;

            public a(MyAlbumSetViewModel myAlbumSetViewModel) {
                this.f13342a = myAlbumSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f13342a.getAlbumsetTaskName();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(MyAlbumSetViewModel myAlbumSetViewModel) {
            super(0);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$unselectAll$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super o> continuation) {
            super(1, continuation);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return this.this$0.queryAllSelectablePathSet();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((o) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$updateAllViewDataSelection$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* compiled from: MyAlbumSetViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$updateAllViewDataSelection$1$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MyAlbumSetViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = myAlbumSetViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    hbe onSelectionListener = this.this$0.getOnSelectionListener();
                    if (onSelectionListener != null) {
                        fbe.a.a(onSelectionListener, null, null, 3);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super p> continuation) {
            super(2, continuation);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = new p(this.this$0, continuation);
            pVar.L$0 = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bundle supportedAbilities;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AlbumViewData[] albumViewDataArr = this.this$0.getReloadInfo().b;
                for (AlbumViewData albumViewData : albumViewDataArr) {
                    if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
                        sla<fue> selectionModel = this.this$0.getSelectionModel();
                        fue b = fue.b(albumViewData.getId());
                        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                        supportedAbilities.putBoolean("isSelected", selectionModel.i(b));
                    }
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MyAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel$updateThumbnailRadiusAsync$1", f = "MyAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMyAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel$updateThumbnailRadiusAsync$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,595:1\n13309#2,2:596\n*S KotlinDebug\n*F\n+ 1 MyAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/MyAlbumSetViewModel$updateThumbnailRadiusAsync$1\n*L\n188#1:596,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MyAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(MyAlbumSetViewModel myAlbumSetViewModel, Continuation<? super q> continuation) {
            super(2, continuation);
            this.this$0 = myAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AlbumViewData[] albumViewDataArr;
            ax1 thumbnail;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ListViewModel<wmc, AlbumViewData>.a value = this.this$0.getActiveInfoLiveData().getValue();
                if (!(value == null || (albumViewDataArr = value.f13734a) == null)) {
                    MyAlbumSetViewModel myAlbumSetViewModel = this.this$0;
                    for (AlbumViewData albumViewData : albumViewDataArr) {
                        if (!(albumViewData == null || (thumbnail = albumViewData.getThumbnail()) == null)) {
                            StyleData style = myAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE);
                            Intrinsics.checkNotNullParameter(style, "thumbStyle");
                            thumbnail.b = style;
                            myAlbumSetViewModel.getThumbTaskManager().a(-1, thumbnail);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MyAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._extraFixHeadListCount = mutableLiveData;
        this.extraFixHeadListCount = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._clearDraggingPositionMap = mutableLiveData2;
        this.isClearDraggingPositionMap = mutableLiveData2;
    }

    public static final void contentChangedListener$lambda$0(MyAlbumSetViewModel myAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(myAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        myAlbumSetViewModel.isShortcutContentDirty = true;
    }

    private final ax1 createMapThumbnailTask() {
        Bitmap bitmap;
        b7c b7c = b7c.f2238a;
        b7c.getClass();
        LatLng latLng = b7c.d;
        if (latLng != null) {
            b7c.getClass();
            Intrinsics.checkNotNullParameter(latLng, "positon");
            bitmap = (Bitmap) b7c.b.get(latLng);
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            return getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), getStyle(StyleType.TYPE_THUMB_STYLE));
        }
        Bitmap a2 = b7c.a();
        if (a2 != null) {
            return AlbumSetViewModel.createDrawableThumbnailTask$default(this, new BitmapDrawable((Resources) null, a2), null, 2, null);
        }
        return null;
    }

    private final SectionDiffer<wmc> getDiffer(int i2) {
        int i3 = getReloadInfo().n;
        SectionDiffer<wmc> sectionDiffer = new SectionDiffer<>(getSpanCount(), 0, getReloadInfo().i.e(), i3, i3);
        sectionDiffer.e.onChanged(i2, 1, null);
        return sectionDiffer;
    }

    private final boolean isAlbumInShortCut(int i2) {
        return this.shortcutAlbumSetInfo.f9025a.contains(Integer.valueOf(i2));
    }

    private final boolean isCanMoveInSidePane(List<fue> list) {
        MyAlbumSetModel myAlbumSetModel = this.myAlbumSetModel;
        if (myAlbumSetModel != null) {
            return myAlbumSetModel.isCanMoveInSidePane(list);
        }
        return false;
    }

    private final void loadMtpData(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, String str) {
        b bVar = new b(this, str, aVar);
        bVar.b = getTaskConfigStrategy().d(this, null);
        submitTask(bVar);
    }

    private final void loadSelectablePath() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new c(this, null), 2, null);
    }

    private final void loadShortcutAlbumIdListIfNeed() {
        shc shc;
        ShortcutAlbumSetModel shortcutAlbumSetModel = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            long reload = shortcutAlbumSetModel.reload();
            if (reload != this.shortcutAlbumSetModelVersion) {
                this.shortcutAlbumSetModelVersion = reload;
                this.shortcutAlbumSetInfo.f9025a.clear();
                this.shortcutAlbumSetInfo.b.clear();
                ShortcutAlbumSetModel shortcutAlbumSetModel2 = this.shortcutAlbumSetModel;
                if (shortcutAlbumSetModel2 != null) {
                    List<wmc> items = shortcutAlbumSetModel2.getItems(0, shortcutAlbumSetModel2.getCount());
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                    for (wmc wmc : items) {
                        shc shc2 = null;
                        if (wmc instanceof shc) {
                            shc = (shc) wmc;
                        } else {
                            shc = null;
                        }
                        if (shc != null) {
                            this.shortcutAlbumSetInfo.f9025a.add(Integer.valueOf(shc.i0()));
                            Set<fue> set = this.shortcutAlbumSetInfo.b;
                            fue fue = shc.b;
                            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
                            set.add(fue);
                            shc2 = shc;
                        }
                        arrayList.add(shc2);
                    }
                }
            }
        }
    }

    private final void processPostUIData(int i2) {
        postActiveData(getDiffer(i2));
    }

    public final Set<fue> queryAllSelectablePathSet() {
        Set set;
        List<fue> allPath;
        MyAlbumSetModel myAlbumSetModel = this.myAlbumSetModel;
        if (myAlbumSetModel == null || (allPath = myAlbumSetModel.getAllPath()) == null || (set = CollectionsKt.toSet(allPath)) == null) {
            set = SetsKt.emptySet();
        }
        return SetsKt.minus(set, (Iterable) this.allImmutablePathSet);
    }

    private final Job refreshItemViewData(fue fue) {
        return BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new i(this, fue, null), 2, null);
    }

    public static final void setViewData$lambda$3$lambda$2(MyAlbumSetViewModel myAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(myAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        myAlbumSetViewModel.loadMtpData(aVar, "onContentChanged");
    }

    private final void sortCacheArrayBeforeRefresh(Object[] objArr, int i2, int i3) {
        boolean z;
        if (i2 < i3) {
            z = true;
        } else {
            z = false;
        }
        if (objArr != null) {
            int length = objArr.length;
            Object obj = objArr[i2 % length];
            if (z) {
                Iterator<Integer> it = RangesKt.until(i2, i3).iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    objArr[nextInt % length] = objArr[(nextInt + 1) % length];
                }
            } else {
                Iterator<Integer> it2 = RangesKt.downTo(i2, i3 + 1).iterator();
                while (it2.hasNext()) {
                    int nextInt2 = ((IntIterator) it2).nextInt();
                    objArr[nextInt2 % length] = objArr[(nextInt2 - 1) % length];
                }
            }
            objArr[i3 % length] = obj;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object[], java.lang.Object, TViewData[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void sortViewDataArrayBeforeRefresh(int r3, int r4) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.fu1 r0 = r2.getReloadInfo()
            ViewData[] r0 = r0.b
            boolean r1 = r0 instanceof java.lang.Object[]
            if (r1 == 0) goto L_0x000b
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            r2.sortCacheArrayBeforeRefresh(r0, r3, r4)
            androidx.lifecycle.MutableLiveData r3 = r2.getInternalActiveInfoLiveData()
            java.lang.Object r3 = r3.getValue()
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a r3 = (com.oplus.gallery.business_lib.viewmodel.base.ListViewModel.a) r3
            if (r3 != 0) goto L_0x001c
            goto L_0x002f
        L_0x001c:
            com.oplus.aiunit.vision.fu1 r2 = r2.getReloadInfo()
            ViewData[] r2 = r2.b
            java.lang.Object r2 = r2.clone()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.String r4 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            r3.f13734a = r2
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel.sortViewDataArrayBeforeRefresh(int, int):void");
    }

    private final Job updateAllViewDataSelection() {
        return BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new p(this, null), 2, null);
    }

    public final boolean canMoveInSidePaneForSelectedAlbum() {
        return isCanMoveInSidePane(CollectionsKt.toList(getSelectedItems()));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public String getAlbumsetTaskName() {
        return this.albumsetTaskName;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    public final LiveData<Integer> getExtraFixHeadListCount() {
        return this.extraFixHeadListCount;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public sla<fue> getSelectionModel() {
        return this.selectionModel;
    }

    public final qjk getShortcutAlbumSetInfo() {
        return this.shortcutAlbumSetInfo;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public xsl getTaskConfigStrategy() {
        return (xsl) this.taskConfigStrategy$delegate.getValue();
    }

    public final LiveData<Boolean> isClearDraggingPositionMap() {
        return this.isClearDraggingPositionMap;
    }

    public final boolean isSelectAlbumSupportDelete() {
        shc shc;
        for (fue fue : getSelectedItems()) {
            MediaObject f2 = fue.f();
            if (f2 instanceof shc) {
                shc = (shc) f2;
            } else {
                shc = null;
            }
            if (shc != null && (shc.i0() == pr4.k() || shc.i0() == pr4.v() || shc.i0() == pr4.n())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public boolean isSelectAll() {
        if (getSelectedItemCount() == getTotalSize() - this.allImmutablePathSet.size()) {
            return true;
        }
        return false;
    }

    public final boolean isSupportRenameForSelectedAlbum() {
        shc shc;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List list = CollectionsKt.toList(getSelectedItems());
        boolean z = false;
        if (list.size() != 1) {
            return false;
        }
        MediaObject f2 = ((fue) list.get(0)).f();
        if (f2 instanceof shc) {
            shc = (shc) f2;
        } else {
            shc = null;
        }
        if (shc != null) {
            z = Boolean.valueOf(MediaSetUtils.g(shc)).booleanValue();
        }
        booleanRef.element = z;
        return z;
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInShortcutAlbumSet(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
        ShortcutAlbumSetModel shortcutAlbumSetModel = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveInShortcutAlbumSet(list);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInSidePane(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
        MyAlbumSetModel myAlbumSetModel = this.myAlbumSetModel;
        if (myAlbumSetModel != null) {
            myAlbumSetModel.moveInSidePane(list);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveOutShortcutAlbumSet(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
        ShortcutAlbumSetModel shortcutAlbumSetModel = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveOutShortcutAlbumSet(list);
        }
    }

    public final boolean notifyUserOrderUpdated(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        int i2 = ju5.f6050a;
        int i3 = ju52.f6050a;
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            kg8.s(getTag(), 3, null, new d(i2, i3), 4);
            return false;
        }
        kg8.c(getTag(), 3, new e(i2, i3, this));
        sortViewDataArrayBeforeRefresh(i2, i3);
        this._clearDraggingPositionMap.setValue(Boolean.TRUE);
        obb<wmc>[] obbArr = getReloadInfo().c;
        for (obb<wmc> obb : obbArr) {
            if (obb != null) {
                obb.d = -1;
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new f(ju5, this, ju52, null), 2, null);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onCreate() {
        super.onCreate();
        this.mapCoverLoadObserver.a();
        c7c c7c = this.mapCoverLoadObserver;
        c7c.getClass();
        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
        c7c.f2667a.add(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public AlbumViewData onCreateViewData(wmc wmc, int i2) {
        boolean z;
        AlbumViewData albumViewData;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (MediaSetUtils.b(wmc) == pr4.n()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sla<fue> selectionModel = getSelectionModel();
            fue fue = wmc.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            boolean i3 = selectionModel.i(fue);
            MapLocationViewData.a aVar = MapLocationViewData.Companion;
            Boolean valueOf = Boolean.valueOf(i3);
            aVar.getClass();
            albumViewData = MapLocationViewData.a.a(wmc, i2, valueOf);
        } else {
            albumViewData = super.onCreateViewData(wmc, i2);
        }
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            supportedAbilities.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, isAlbumInShortCut(albumViewData.getAlbumId()));
        }
        return albumViewData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onDestroy() {
        super.onDestroy();
        this.mapCoverLoadObserver.b();
        c7c c7c = this.mapCoverLoadObserver;
        c7c.getClass();
        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
        c7c.f2667a.remove(this);
    }

    @Override // com.oplus.aiunit.vision.c7c.a
    public void onDynamicBitmapLoaded(Bitmap bitmap) {
        List list;
        MapLocationViewData mapLocationViewData;
        AlbumViewData[] albumViewDataArr;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ListViewModel<wmc, AlbumViewData>.a value = getActiveInfoLiveData().getValue();
        if (value == null || (albumViewDataArr = value.f13734a) == null || (list = ArraysKt.filterNotNull(albumViewDataArr)) == null) {
            list = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AlbumViewData) next).getAlbumId() == pr4.n()) {
                z = true;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        AlbumViewData albumViewData = (AlbumViewData) arrayList.get(0);
        Integer num = null;
        if (albumViewData instanceof MapLocationViewData) {
            mapLocationViewData = (MapLocationViewData) albumViewData;
        } else {
            mapLocationViewData = null;
        }
        if (mapLocationViewData != null) {
            hw5 j2 = getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), getStyle(StyleType.TYPE_THUMB_STYLE));
            mapLocationViewData.setThumbnail(j2);
            mapLocationViewData.setMapCoverLoadState(3);
            getThumbTaskManager().a(mapLocationViewData.getPosition(), j2);
            kg8.c(TAG, 3, new h(mapLocationViewData));
            num = Integer.valueOf(mapLocationViewData.getPosition());
        }
        if (num != null) {
            processPostUIData(num.intValue());
        } else {
            kg8.c(TAG, 3, g.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void onLoadingStart(boolean z) {
        super.onLoadingStart(z);
        loadShortcutAlbumIdListIfNeed();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        super.onResume();
        if (this.isShortcutContentDirty) {
            this.isShortcutContentDirty = false;
            refresh(true, "onResume");
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStart() {
        dealOnStartActionWithoutRefresh();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void selectAll() {
        getSelectionModel().t(new j(this, null));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public boolean selectItem(int i2, boolean z) {
        shc shc;
        wmc cacheData = getCacheData(i2);
        if (cacheData instanceof shc) {
            shc = (shc) cacheData;
        } else {
            shc = null;
        }
        if (shc == null || MediaSetUtils.f(shc) || shc.i0() == pr4.v() || shc.i0() == pr4.k() || shc.i0() == pr4.n()) {
            return super.selectItem(i2, z);
        }
        kg8.c(getTag(), 3, k.INSTANCE);
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setViewData(uln uln, Bundle bundle) {
        ShortcutAlbumSetModel shortcutAlbumSetModel;
        MyAlbumSetModel myAlbumSetModel;
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        kg8.c(getTag(), 3, new l(uln));
        ShortcutAlbumSetModel shortcutAlbumSetModel2 = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel2 != null) {
            shortcutAlbumSetModel2.unregisterContentChangedListener(this.contentChangedListener);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("is_support_map", ekl.b());
        ekl.a(bundle2);
        com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle2, "/Local/Shortcut");
        Unit unit = null;
        if (d2 instanceof ShortcutAlbumSetModel) {
            shortcutAlbumSetModel = (ShortcutAlbumSetModel) d2;
        } else {
            shortcutAlbumSetModel = null;
        }
        this.shortcutAlbumSetModel = shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.registerContentChangedListener(this.contentChangedListener);
        }
        String tag = getTag();
        boolean isPositiveOrderFromSetting = isPositiveOrderFromSetting();
        com.oplus.gallery.framework.abilities.data.model.a[] aVarArr = new com.oplus.gallery.framework.abilities.data.model.a[2];
        com.oplus.gallery.framework.abilities.data.model.a<?> d3 = y45.d(new Bundle(), "/Mtp/MtpAlbumSet");
        d3.registerContentChangedListener(new o9e() { // from class: com.oplus.aiunit.vision.tfd
            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar, Uri uri) {
                MyAlbumSetViewModel.setViewData$lambda$3$lambda$2(MyAlbumSetViewModel.this, aVar, uri);
            }
        });
        this.mtpAlbumSetModel = d3;
        Unit unit2 = Unit.INSTANCE;
        aVarArr[0] = d3;
        Bundle bundle3 = new Bundle(bundle);
        bundle3.putString("model_name", getContext().getString(R$string.common_set_label_local_albums));
        bundle3.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        bundle3.putBoolean("is_support_map", ekl.b());
        com.oplus.gallery.framework.abilities.data.model.a d4 = y45.d(bundle3, "/local/MyAlbumSet");
        if (d4 instanceof MyAlbumSetModel) {
            myAlbumSetModel = (MyAlbumSetModel) d4;
        } else {
            myAlbumSetModel = null;
        }
        if (myAlbumSetModel != null) {
            this.myAlbumSetModel = myAlbumSetModel;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H(TAG, 3, m.INSTANCE);
        }
        aVarArr[1] = d4;
        setDataModel(new mn4(tag, isPositiveOrderFromSetting, aVarArr));
        MyAlbumSetModel myAlbumSetModel2 = this.myAlbumSetModel;
        if (myAlbumSetModel2 != null) {
            getSelectionModel().m(myAlbumSetModel2);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void unselectAll() {
        getSelectionModel().A(new o(this, null));
    }

    public final void updateThumbnailRadiusAsync() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new q(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        ax1 ax1 = null;
        if (Intrinsics.areEqual(wmc != null ? wmc.g() : null, com.oplus.gallery.business_lib.model.data.local.set.c.class.getName()) && (drawable = AppCompatResources.getDrawable(getContext(), R$drawable.common_ic_card_case)) != null) {
            ax1 = AlbumSetViewModel.createDrawableThumbnailTask$default(this, drawable, null, 2, null);
        }
        if (albumViewData.getAlbumId() == pr4.n()) {
            ax1 = createMapThumbnailTask();
        }
        return ax1 == null ? super.createThumbnailTask(wmc, albumViewData, styleData) : ax1;
    }

    public void onLoadingFinished(AlbumViewData[] albumViewDataArr, Integer num) {
        super.onLoadingFinished((Object[]) albumViewDataArr, num);
        loadSelectablePath();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue == null) {
            updateAllViewDataSelection();
            return;
        }
        if (!isResumed()) {
            refreshItemViewData(fue);
        }
        hbe<fue> onSelectionListener = getOnSelectionListener();
        if (onSelectionListener != null) {
            onSelectionListener.onSelectionChange(fue, notifyState);
        }
    }
}
