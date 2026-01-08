package com.oplus.gallery.business_lib.viewmodel;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.aim;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bj0;
import com.oplus.aiunit.vision.byb;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fle;
import com.oplus.aiunit.vision.foa;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.hw5;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kdd;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.xx4;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001cB\u000f\u0012\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aJJ\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J0\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0007J2\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0007J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\"\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J$\u0010'\u001a\u0004\u0018\u00010&2\b\u0010#\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010%\u001a\u00020$H\u0014J\u001c\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020 2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010$H\u0004J0\u0010/\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020$2\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020 0-H\u0004J\u0018\u00103\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u0002002\u0006\u00102\u001a\u000201H\u0016J\u0018\u00106\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\bH\u0016J\u001e\u00109\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011072\u0006\u00105\u001a\u00020\bH\u0016J\u001e\u0010:\u001a\u00020\b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011072\u0006\u00105\u001a\u00020\bH\u0016J\u0018\u0010;\u001a\u00020\b2\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\bH\u0016J\u0010\u0010<\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0011H\u0016J\u0010\u0010=\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0011H\u0016J\b\u0010>\u001a\u00020\u0011H\u0016J\b\u0010?\u001a\u00020\u0011H\u0016J\u0010\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u0011H\u0016J\b\u0010A\u001a\u00020\u000fH\u0016J\u0018\u0010C\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\bH\u0016J\b\u0010D\u001a\u0004\u0018\u00010\nJ\b\u0010E\u001a\u00020\nH\u0016J\u0010\u0010F\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010G\u001a\u00020\u000fH\u0002R\u001a\u0010H\u001a\u00020\n8\u0016XD¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8VX\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010R\u001a\u00020\n8\u0016XD¢\u0006\f\n\u0004\bR\u0010I\u001a\u0004\bS\u0010KR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00068\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006d"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel;", "Lcom/oplus/aiunit/vision/wmc;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/gallery/framework/abilities/data/model/a;", RequestData.TYPE_MODEL, "Lcom/oplus/aiunit/vision/fu1;", "reloadInfo", "", "needDiff", "", "entrance", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask;", "createReloadTask", "mediaSet", "", "onPrepareMediaSet", "", "layoutStart", "layoutEnd", "setVisibleRange", "index", "buildViewDataIfNeed", "viewData", "oldViewData", "viewDataIndex", "updateActiveViewDataAsyncIfNeed", "updateActiveViewDataIfNeed", "setMoreSupportedAbilities", "onCreateViewData", "freeViewDataIfNeed", "layoutPosition", "Landroid/graphics/drawable/Drawable;", "oldDrawable", "prepareThumbnail", "mediaObject", "Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "thumbStyle", "Lcom/oplus/aiunit/vision/ax1;", "createThumbnailTask", "drawable", "styleData", "Lcom/oplus/aiunit/vision/hw5;", "createDrawableThumbnailTask", "viewStyle", "", "replaceThumbs", "createGridThumbnailTask", "Lcom/oplus/aiunit/vision/uln;", "Landroid/os/Bundle;", "modelBundle", "setViewData", "position", "needNotify", "selectItem", "", "positions", "selectItems", "unselectItems", "unselectItem", "toggleItemSelection", "isItemSelected", "getSelectedItemCount", "enterSelectionMode", "selectionDataId", "exitSelectionMode", "selected", "onSelectItemChange", "getSelectSingleAlbumName", "getTag", "freeViewDataThumbnail", "updateAllViewDataSelection", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy$delegate", "Lkotlin/Lazy;", "getTaskConfigStrategy", "()Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy", "albumsetTaskName", "getAlbumsetTaskName", "Lcom/oplus/aiunit/vision/fu1;", "getReloadInfo", "()Lcom/oplus/aiunit/vision/fu1;", "setReloadInfo", "(Lcom/oplus/aiunit/vision/fu1;)V", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "getModel", "()Lcom/oplus/gallery/framework/abilities/data/model/a;", "setModel", "(Lcom/oplus/gallery/framework/abilities/data/model/a;)V", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,575:1\n1864#2,2:576\n1866#2:579\n1#3:578\n*S KotlinDebug\n*F\n+ 1 AlbumSetViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel\n*L\n285#1:576,2\n285#1:579\n*E\n"})
/* loaded from: classes8.dex */
public abstract class AlbumSetViewModel extends ListViewModel<wmc, AlbumViewData> {
    public static final a Companion = new a();
    private static final int DATA_ACTIVE_SIZE;
    private static final int DATA_CACHE_SIZE;
    private static final int DATA_VISIBLE_SIZE;
    private static final int MAX_LOAD_COUNT;
    private static final int MIN_LOAD_COUNT;
    public static final int SELECTED_SIZE_ONE;
    public static final int SUBTITLE_MAX_LENGTH;
    private static final String TAG;
    private com.oplus.gallery.framework.abilities.data.model.a<wmc> model;
    private final String id = "AlbumSet";
    private final Lazy taskConfigStrategy$delegate = LazyKt.lazy(new s(this));
    private final String albumsetTaskName = "LoadTask";
    private fu1<wmc, AlbumViewData> reloadInfo = new fu1<>(new AlbumViewData[60], new obb[512], -1, -1, 32, 64, 16, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed invalid index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ vei $availableRange;
        final /* synthetic */ int $index;
        final /* synthetic */ AlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, vei vei, AlbumSetViewModel albumSetViewModel) {
            super(0);
            this.$index = i;
            this.$availableRange = vei;
            this.this$0 = albumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed  " + this.$index + " not in " + this.$availableRange + ",active=" + this.this$0.getReloadInfo().j;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed mediaSet is null, index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed version equals viewData.title=" + this.$viewData.getTitle();
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed version equals but position is different";
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends bj0 {
        public final String t;
        public final AlbumSetViewModel u;
        public final String v;
        public final /* synthetic */ AlbumSetViewModel w;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(AlbumSetViewModel albumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, String str, fu1<wmc, AlbumViewData> fu1, boolean z, int i) {
            super(aVar, fu1, z, albumSetViewModel, i);
            this.w = albumSetViewModel;
            this.t = albumSetViewModel.getTaskConfigStrategy().e(aVar);
            this.u = albumSetViewModel;
            this.v = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.v;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.u;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.t;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $selectionDataId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i) {
            super(0);
            this.$selectionDataId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onEnterSelectionMode, create sessionId " + this.$selectionDataId;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataIfNeed invalid index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $viewDataIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$viewDataIndex = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataIfNeed invalid viewDataIndex: " + this.$viewDataIndex;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataThumbnail is null, index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ AlbumViewData $oldViewData;
        final /* synthetic */ int $viewDataIndex;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i, AlbumViewData albumViewData, int i2) {
            super(0);
            this.$index = i;
            this.$oldViewData = albumViewData;
            this.$viewDataIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataThumbnail index: " + this.$index + ", position: " + this.$oldViewData.getPosition() + ", viewDataIndex: " + this.$viewDataIndex;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewData $oldViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(AlbumViewData albumViewData) {
            super(0);
            this.$oldViewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ax1 thumbnail = this.$oldViewData.getThumbnail();
            if (thumbnail != null) {
                thumbnail.i();
            }
            this.$oldViewData.setThumbnail(null);
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutPosition;
        final /* synthetic */ wmc $mediaSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, wmc wmc) {
            super(0);
            this.$layoutPosition = i;
            this.$mediaSet = wmc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("prepareThumbnail, index: ");
            sb.append(this.$layoutPosition);
            sb.append(", mediaSet: ");
            sb.append(this.$mediaSet);
            sb.append(", coverItems: ");
            wmc wmc = this.$mediaSet;
            sb.append(wmc != null ? wmc.s() : null);
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ AlbumSetViewModel $this_run;
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(AlbumSetViewModel albumSetViewModel, AlbumViewData albumViewData) {
            super(1);
            this.$this_run = albumSetViewModel;
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
            this.$this_run.getThumbTaskManager().a(this.$viewData.getPosition(), ax1);
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectItem, item is already selected";
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ uln $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(uln uln) {
            super(0);
            this.$viewData = uln;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewData, viewData: " + this.$viewData;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(AlbumSetViewModel albumSetViewModel) {
            super(0);
            this.this$0 = albumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ListViewModel.postActiveData$default(this.this$0, null, 1, null);
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<a> {
        final /* synthetic */ AlbumSetViewModel this$0;

        /* compiled from: AlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a */
            public final /* synthetic */ AlbumSetViewModel f13726a;

            public a(AlbumSetViewModel albumSetViewModel) {
                this.f13726a = albumSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f13726a.getAlbumsetTaskName();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(AlbumSetViewModel albumSetViewModel) {
            super(0);
            this.this$0 = albumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "unSelectItem, item is not selected";
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $index;
        final /* synthetic */ wmc $mediaSet;
        final /* synthetic */ AlbumViewData $oldViewData;
        final /* synthetic */ AlbumViewData $viewData;
        final /* synthetic */ int $viewDataIndex;
        final /* synthetic */ AlbumSetViewModel this$0;

        /* compiled from: AlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AlbumViewData $oldViewData;
            final /* synthetic */ int $totalCount;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, AlbumViewData albumViewData) {
                super(0);
                this.$totalCount = i;
                this.$oldViewData = albumViewData;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "updateActiveViewDataAsyncIfNeed: " + this.$totalCount + "!=" + this.$oldViewData.getTotalCount();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(wmc wmc, AlbumViewData albumViewData, AlbumSetViewModel albumSetViewModel, AlbumViewData albumViewData2, int i, int i2) {
            super(0);
            this.$mediaSet = wmc;
            this.$oldViewData = albumViewData;
            this.this$0 = albumSetViewModel;
            this.$viewData = albumViewData2;
            this.$index = i;
            this.$viewDataIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int q = this.$mediaSet.q();
            if (q != this.$oldViewData.getTotalCount()) {
                kg8.c(this.this$0.getTag(), 3, new a(q, this.$oldViewData));
                this.this$0.updateActiveViewDataIfNeed(this.$viewData, this.$mediaSet, this.$oldViewData, this.$index, this.$viewDataIndex);
            }
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    @SourceDebugExtension({"SMAP\nAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel$updateActiveViewDataIfNeed$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,575:1\n1#2:576\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $index;
        final /* synthetic */ wmc $mediaSet;
        final /* synthetic */ AlbumViewData $oldViewData;
        final /* synthetic */ AlbumViewData $viewData;
        final /* synthetic */ int $viewDataIndex;
        final /* synthetic */ AlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(AlbumSetViewModel albumSetViewModel, int i, wmc wmc, AlbumViewData albumViewData, AlbumViewData albumViewData2, int i2) {
            super(0);
            this.this$0 = albumSetViewModel;
            this.$index = i;
            this.$mediaSet = wmc;
            this.$viewData = albumViewData;
            this.$oldViewData = albumViewData2;
            this.$viewDataIndex = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            wmc wmc;
            ax1 thumbnail;
            obb<wmc> obb = this.this$0.getReloadInfo().c[this.$index % this.this$0.getReloadInfo().m];
            Drawable drawable = null;
            if (obb != null) {
                wmc = obb.b;
            } else {
                wmc = null;
            }
            if (!Intrinsics.areEqual(this.$mediaSet, wmc)) {
                kg8.w(this.this$0.getTag(), 3, "updateActiveViewDataIfNeed return, cache mediaSet:" + this.$mediaSet + " is not active mediaSet:" + wmc);
                return;
            }
            this.$viewData.setTotalCount(this.$mediaSet.q());
            this.this$0.setMoreSupportedAbilities(this.$viewData, this.$mediaSet);
            if (!this.$viewData.needUpdateUI(this.$oldViewData)) {
                AlbumViewData albumViewData = this.$oldViewData;
                if (albumViewData != null) {
                    a65.b(albumViewData, this.$viewData);
                    return;
                }
                return;
            }
            AlbumViewData albumViewData2 = this.$oldViewData;
            if (albumViewData2 != null) {
                albumViewData2.getPosition();
                foa.a.a(this.this$0.getThumbTaskManager(), this.$index, null, 2);
            }
            AlbumViewData albumViewData3 = this.this$0.getReloadInfo().b[this.$viewDataIndex];
            if (Intrinsics.areEqual(albumViewData3 != null ? albumViewData3.getId() : null, this.$viewData.getId()) && (thumbnail = albumViewData3.getThumbnail()) != null) {
                drawable = thumbnail.d();
            }
            int i = this.$viewDataIndex;
            AlbumViewData albumViewData4 = this.$viewData;
            this.this$0.prepareThumbnail(albumViewData4, this.$index, drawable);
            Unit unit = Unit.INSTANCE;
            this.this$0.getReloadInfo().b[i] = albumViewData4;
        }
    }

    /* compiled from: AlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(AlbumSetViewModel albumSetViewModel) {
            super(0);
            this.this$0 = albumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Bundle supportedAbilities;
            AlbumViewData[] albumViewDataArr = this.this$0.getReloadInfo().b;
            for (AlbumViewData albumViewData : albumViewDataArr) {
                if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
                    sla<fue> selectionModel = this.this$0.getSelectionModel();
                    fue b = fue.b(albumViewData.getId());
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    supportedAbilities.putBoolean("isSelected", selectionModel.i(b));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    public static /* synthetic */ hw5 createDrawableThumbnailTask$default(AlbumSetViewModel albumSetViewModel, Drawable drawable, StyleData styleData, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                styleData = null;
            }
            return albumSetViewModel.createDrawableThumbnailTask(drawable, styleData);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDrawableThumbnailTask");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ax1 createGridThumbnailTask$default(AlbumSetViewModel albumSetViewModel, wmc wmc, StyleData styleData, Map map, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                styleData = albumSetViewModel.getStyle(StyleType.TYPE_GRID_THUMB_STYLE);
            }
            if ((i2 & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            return albumSetViewModel.createGridThumbnailTask(wmc, styleData, map);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createGridThumbnailTask");
    }

    private final int freeViewDataThumbnail(int i2) {
        int i3 = i2 % getReloadInfo().n;
        AlbumViewData albumViewData = getReloadInfo().b[i3];
        if (albumViewData == null) {
            kg8.c(getTag(), 3, new k(i2));
            return -1;
        }
        if (bi8.g()) {
            kg8.c(getTag(), 3, new l(i2, albumViewData, i3));
        }
        ax1 thumbnail = albumViewData.getThumbnail();
        if (thumbnail != null) {
            thumbnail.a();
            foa.a.a(getThumbTaskManager(), albumViewData.getPosition(), null, 2);
        }
        fw4.f(this, getReloadTask(Dispatchers.INSTANCE), new m(albumViewData));
        return i3;
    }

    private final void updateAllViewDataSelection() {
        ew4.e(this, tfj.b(Dispatchers.INSTANCE), new w(this));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public boolean buildViewDataIfNeed(int i2) {
        vei vei;
        wmc wmc;
        boolean z;
        if (i2 <= -1) {
            kg8.c(getTag(), 3, new b(i2));
            return false;
        }
        if (isResumed() || !getReleaseInvisibleViewDataWhenPause()) {
            vei = getReloadInfo().j;
        } else {
            vei = getReloadInfo().i;
        }
        if (!vei.b(i2)) {
            kg8.c(getTag(), 3, new c(i2, vei, this));
            freeViewDataIfNeed(i2);
            return false;
        }
        obb<wmc> obb = getReloadInfo().c[i2 % getReloadInfo().m];
        if (obb != null) {
            wmc = obb.b;
        } else {
            wmc = null;
        }
        if (wmc == null) {
            kg8.c(getTag(), 3, new d(i2));
            freeViewDataIfNeed(i2);
            return false;
        }
        AlbumViewData onCreateViewData = onCreateViewData(wmc, i2);
        int i3 = i2 % getReloadInfo().n;
        AlbumViewData albumViewData = getReloadInfo().b[i3];
        if (albumViewData == null || onCreateViewData.getVersion() != albumViewData.getVersion()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (bi8.g()) {
                kg8.c(getTag(), 3, new e(onCreateViewData));
            }
            updateActiveViewDataAsyncIfNeed(onCreateViewData, wmc, albumViewData, i2, i3);
            if (onCreateViewData.getPosition() != albumViewData.getPosition()) {
                kg8.c(getTag(), 3, f.INSTANCE);
                albumViewData.setPosition(onCreateViewData.getPosition());
                Unit unit = Unit.INSTANCE;
                getReloadInfo().b[i3] = albumViewData;
                return true;
            } else if (!onCreateViewData.needUpdateUI(albumViewData)) {
                return false;
            } else {
                updateActiveViewDataIfNeed(onCreateViewData, wmc, albumViewData, i2, i3);
                return true;
            }
        } else {
            updateActiveViewDataIfNeed(onCreateViewData, wmc, albumViewData, i2, i3);
            return true;
        }
    }

    public final hw5 createDrawableThumbnailTask(Drawable drawable, StyleData styleData) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        vm0 thumbnailDispatcher = getThumbnailDispatcher();
        if (styleData == null) {
            styleData = getStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE);
        }
        return thumbnailDispatcher.j(drawable, styleData);
    }

    public final ax1 createGridThumbnailTask(wmc wmc, StyleData styleData, Map<Integer, ? extends Drawable> map) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        Intrinsics.checkNotNullParameter(styleData, "viewStyle");
        Intrinsics.checkNotNullParameter(map, "replaceThumbs");
        vm0 thumbnailDispatcher = getThumbnailDispatcher();
        List<qlc> s2 = wmc.s();
        Intrinsics.checkNotNullExpressionValue(s2, "getCoverItems(...)");
        iwh subDecodeSession = getSubDecodeSession();
        thumbnailDispatcher.getClass();
        Intrinsics.checkNotNullParameter(s2, "mediaItemList");
        Intrinsics.checkNotNullParameter(map, "replaceThumbs");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        Intrinsics.checkNotNullParameter(subDecodeSession, "subDecodeSession");
        return new kdd(thumbnailDispatcher.m, s2, map, styleData, subDecodeSession);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public BaseReloadTask<wmc, AlbumViewData> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, fu1<wmc, AlbumViewData> fu1, boolean z, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        g gVar = new g(this, aVar, str, fu1, z, getSpanCount());
        gVar.b = getTaskConfigStrategy().d(this, null);
        return gVar;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public int enterSelectionMode() {
        int enterSelectionMode = super.enterSelectionMode();
        kg8.c(getTag(), 3, new h(enterSelectionMode));
        isSelectionMode().postValue(Boolean.TRUE);
        return enterSelectionMode;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public void exitSelectionMode() {
        super.exitSelectionMode();
        updateAllViewDataSelection();
        isSelectionMode().postValue(Boolean.FALSE);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void freeViewDataIfNeed(int i2) {
        if (i2 <= -1) {
            kg8.c(getTag(), 3, new i(i2));
            return;
        }
        int freeViewDataThumbnail = freeViewDataThumbnail(i2);
        if (freeViewDataThumbnail <= -1) {
            kg8.c(getTag(), 3, new j(freeViewDataThumbnail));
        } else {
            getReloadInfo().b[freeViewDataThumbnail] = null;
        }
    }

    public String getAlbumsetTaskName() {
        return this.albumsetTaskName;
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public com.oplus.gallery.framework.abilities.data.model.a<wmc> getModel() {
        return this.model;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public fu1<wmc, AlbumViewData> getReloadInfo() {
        return this.reloadInfo;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getSelectSingleAlbumName() {
        /*
            r3 = this;
            int r0 = r3.getSelectedItemCount()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L_0x0037
            java.util.Set r3 = r3.getSelectedItems()
            java.util.List r3 = kotlin.collections.CollectionsKt.toList(r3)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r3 = r1
        L_0x001c:
            if (r3 == 0) goto L_0x0030
            r0 = 0
            java.lang.Object r3 = r3.get(r0)
            com.oplus.aiunit.vision.fue r3 = (com.oplus.aiunit.vision.fue) r3
            com.oplus.gallery.business_lib.model.data.base.MediaObject r3 = r3.f()
            boolean r0 = r3 instanceof com.oplus.aiunit.vision.shc
            if (r0 == 0) goto L_0x0030
            com.oplus.aiunit.vision.shc r3 = (com.oplus.aiunit.vision.shc) r3
            goto L_0x0031
        L_0x0030:
            r3 = r1
        L_0x0031:
            if (r3 == 0) goto L_0x0037
            java.lang.String r1 = r3.E()
        L_0x0037:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel.getSelectSingleAlbumName():java.lang.String");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public int getSelectedItemCount() {
        return sla.a.b(getSelectionModel(), getReloadInfo().l, false, 2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.aiunit.vision.yca
    public xsl getTaskConfigStrategy() {
        return (xsl) this.taskConfigStrategy$delegate.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public boolean isItemSelected(int i2) {
        fue fue;
        wmc cacheData = getCacheData(i2);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        return getSelectionModel().i(fue);
    }

    public AlbumViewData onCreateViewData(wmc wmc, int i2) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        String fue = wmc.b.toString();
        long j2 = wmc.f13572a;
        String E = wmc.E();
        String G = wmc.G();
        y45.f12397a.getClass();
        String e2 = y45.e(wmc);
        boolean T = wmc.T();
        Bundle bundle = new Bundle();
        sla<fue> selectionModel = getSelectionModel();
        fue fue2 = wmc.b;
        Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
        bundle.putBoolean("isSelected", selectionModel.i(fue2));
        bundle.putBoolean("isSupportDelete", MediaSetUtils.f(wmc));
        bundle.putBoolean("isSupportRename", MediaSetUtils.g(wmc));
        int i3 = 1;
        if ((268435456 & wmc.h()) != 0) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("isSupportCreateMemory", z);
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, wmc.U());
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_VIRTUAL_ALBUM, wmc.V());
        if (wmc.T()) {
            str = ((shc) wmc).k0();
        } else {
            str = "";
        }
        bundle.putString("bucketPath", str);
        if (wmc instanceof com.oplus.gallery.business_lib.model.data.local.set.r) {
            r.a aVar = ((com.oplus.gallery.business_lib.model.data.local.set.r) wmc).C;
            if (!(aVar instanceof r.a)) {
                aVar = null;
            }
            if (!(aVar == null || (str2 = aVar.e) == null)) {
                Intrinsics.checkNotNull(str2);
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str3 = oj5.e.f8082a;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase2 = str3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!(StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null))) {
                    bundle.putBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM, true);
                }
            }
        }
        if (wmc instanceof ssc) {
            ssc.a aVar2 = ((ssc) wmc).y;
            if (aVar2 != null) {
                i3 = aVar2.c;
            }
            bundle.putInt("memoryType", i3);
        }
        if (wmc instanceof byb) {
            bundle.putString(AlbumViewData.SUPPORT_EXTRA_NAMES, ((byb.a) ((byb) wmc).C).i);
        }
        int b2 = MediaSetUtils.b(wmc);
        Intrinsics.checkNotNull(fue);
        return new AlbumViewData(fue, i2, e2, T, j2, 0, E, G, null, null, null, bundle, b2, 1824, null);
    }

    public void onPrepareMediaSet(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        wmc.q();
        wmc.s();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i2, boolean z) {
        Bundle supportedAbilities;
        AlbumViewData albumViewData = getReloadInfo().b[i2 % getReloadInfo().n];
        if (!(albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
            supportedAbilities.putBoolean("isSelected", z);
        }
        hbe<fue> onSelectionListener = getOnSelectionListener();
        if (onSelectionListener != null) {
            onSelectionListener.onSelectItemChange(i2, z);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public boolean selectItem(int i2, boolean z) {
        fue fue;
        wmc cacheData = getCacheData(i2);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        if (getSelectionModel().i(fue)) {
            kg8.c(getTag(), 3, p.INSTANCE);
            return false;
        }
        getSelectionModel().n(i2, fue, z);
        return true;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setModel(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar) {
        this.model = aVar;
    }

    public void setMoreSupportedAbilities(AlbumViewData albumViewData, wmc wmc) {
        String str;
        long j2;
        int i2;
        long j3;
        Iterator it;
        int i3;
        String str2;
        String str3;
        long j4;
        long j5;
        fue fue;
        qlc qlc;
        Bundle supportedAbilities;
        fue fue2;
        String fue3;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        List<qlc> s2 = wmc.s();
        boolean z = wmc instanceof fle;
        String str4 = "null";
        String str5 = AlbumViewData.SUPPORT_COVER_FILE_SIZE;
        int i4 = 0;
        if (z || (wmc instanceof ssc)) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (s2 != null) {
                Iterator it2 = s2.iterator();
                int i5 = 0;
                long j6 = 0;
                long j7 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    qlc qlc2 = (qlc) next;
                    if (qlc2 != null) {
                        i3 = qlc2.K();
                        it = it2;
                    } else {
                        it = it2;
                        i3 = 0;
                    }
                    i5 += i3 * ((int) Math.pow(10.0d, (double) i4));
                    if (qlc2 != null) {
                        str2 = qlc2.o();
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    if (qlc2 == null || (fue = qlc2.b) == null || (str3 = fue.toString()) == null) {
                        str3 = str4;
                    }
                    sb2.append(str3);
                    if (qlc2 != null) {
                        j4 = qlc2.p();
                    } else {
                        j4 = 0;
                    }
                    j6 += j4;
                    if (qlc2 != null) {
                        j5 = qlc2.x();
                    } else {
                        j5 = 0;
                    }
                    j7 += j5;
                    it2 = it;
                    str5 = str5;
                    i4 = i6;
                    str4 = str4;
                }
                str = str5;
                i2 = i5;
                j2 = j6;
                j3 = j7;
            } else {
                str = str5;
                j3 = 0;
                i2 = 0;
                j2 = 0;
            }
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            if (supportedAbilities2 != null) {
                supportedAbilities2.putInt(AlbumViewData.SUPPORT_COVER_ROTATION, i2);
                supportedAbilities2.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, sb.toString());
                supportedAbilities2.putString(AlbumViewData.SUPPORT_COVER_ID, sb2.toString());
                supportedAbilities2.putLong(AlbumViewData.SUPPORT_COVER_DATE_MODIFIED_IN_SEC, j2);
                supportedAbilities2.putLong(str, j3);
                return;
            }
            return;
        }
        if (uwe.class.getName().equals(wmc.g()) && (supportedAbilities = albumViewData.getSupportedAbilities()) != null) {
            Intrinsics.checkNotNull(s2);
            qlc qlc3 = (qlc) CollectionsKt.getOrNull(s2, 0);
            if (!(qlc3 == null || (fue2 = qlc3.b) == null || (fue3 = fue2.toString()) == null)) {
                str4 = fue3;
            }
            supportedAbilities.putString(AlbumViewData.SUPPORT_COVER_ID, str4);
        }
        if (s2 != null && (qlc = (qlc) CollectionsKt.getOrNull(s2, 0)) != null) {
            Bundle supportedAbilities3 = albumViewData.getSupportedAbilities();
            if (supportedAbilities3 != null) {
                supportedAbilities3.putInt(AlbumViewData.SUPPORT_COVER_ROTATION, qlc.K());
            }
            String o2 = qlc.o();
            if (o2 != null) {
                Intrinsics.checkNotNull(o2);
                Bundle supportedAbilities4 = albumViewData.getSupportedAbilities();
                if (supportedAbilities4 != null) {
                    supportedAbilities4.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, o2);
                }
            }
            Bundle supportedAbilities5 = albumViewData.getSupportedAbilities();
            if (supportedAbilities5 != null) {
                supportedAbilities5.putLong(AlbumViewData.SUPPORT_COVER_DATE_MODIFIED_IN_SEC, qlc.p());
                supportedAbilities5.putLong(str5, qlc.x());
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setReloadInfo(fu1<wmc, AlbumViewData> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.reloadInfo = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        kg8.c(getTag(), 3, new q(uln));
        bundle.putString("path_str", uln.getId());
        bundle.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        setDataModel(y45.d(bundle, uln.getModelType()));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void setVisibleRange(int i2, int i3) {
        super.setVisibleRange(i2, i3);
        ew4.e(this, getReloadTask(Dispatchers.INSTANCE), new r(this));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public boolean toggleItemSelection(int i2) {
        fue fue;
        if (i2 < 0) {
            return false;
        }
        wmc cacheData = getCacheData(i2);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        if (getSelectionModel().i(fue)) {
            getSelectionModel().r(i2, fue, true);
            return false;
        }
        getSelectionModel().n(i2, fue, true);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public boolean unselectItem(int i2, boolean z) {
        fue fue;
        wmc cacheData = getCacheData(i2);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        if (!getSelectionModel().i(fue)) {
            kg8.c(getTag(), 3, t.INSTANCE);
            return false;
        }
        getSelectionModel().r(i2, fue, z);
        return true;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @VisibleForTesting
    public final void updateActiveViewDataAsyncIfNeed(AlbumViewData albumViewData, wmc wmc, AlbumViewData albumViewData2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        Intrinsics.checkNotNullParameter(albumViewData2, "oldViewData");
        ew4.e(this, getReloadTask(Dispatchers.INSTANCE), new u(wmc, albumViewData2, this, albumViewData, i2, i3));
    }

    @VisibleForTesting(otherwise = 2)
    public final void updateActiveViewDataIfNeed(AlbumViewData albumViewData, wmc wmc, AlbumViewData albumViewData2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        ew4.e(this, getReloadTask(Dispatchers.INSTANCE), new v(this, i2, wmc, albumViewData, albumViewData2, i3));
    }

    public ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        List<qlc> s2;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (wmc == null || (s2 = wmc.s()) == null) {
            return null;
        }
        Intrinsics.checkNotNull(s2);
        qlc qlc = (qlc) CollectionsKt.getOrNull(s2, 0);
        if (qlc != null) {
            return getThumbnailDispatcher().k(qlc, styleData);
        }
        return null;
    }

    public void prepareThumbnail(AlbumViewData albumViewData, int i2, Drawable drawable) {
        wmc wmc;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        obb<wmc> obb = getReloadInfo().c[i2 % getReloadInfo().m];
        ax1 ax1 = null;
        if (obb != null) {
            wmc = obb.b;
        } else {
            wmc = null;
        }
        if (albumViewData.getThumbnail() == null) {
            if (bi8.g()) {
                kg8.c(getTag(), 3, new n(i2, wmc));
            }
            if (wmc instanceof xx4) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isCreateNewAlbum", true);
                albumViewData.setSupportedAbilities(bundle);
            }
            if (!(wmc instanceof aim)) {
                ax1 createThumbnailTask = createThumbnailTask(wmc, albumViewData, getStyle(StyleType.TYPE_THUMB_STYLE));
                if (createThumbnailTask != null) {
                    createThumbnailTask.g = drawable;
                    o oVar = new o(this, albumViewData);
                    Intrinsics.checkNotNullParameter(oVar, "<set-?>");
                    createThumbnailTask.i = oVar;
                    ax1 = createThumbnailTask;
                }
                albumViewData.setThumbnail(ax1);
                Unit unit = Unit.INSTANCE;
            } else {
                return;
            }
        }
        ax1 thumbnail = albumViewData.getThumbnail();
        if (thumbnail != null) {
            getThumbTaskManager().a(albumViewData.getPosition(), thumbnail);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public void enterSelectionMode(int i2) {
        super.enterSelectionMode(i2);
        updateAllViewDataSelection();
        isSelectionMode().postValue(Boolean.TRUE);
    }
}
