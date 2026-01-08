package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.ekl;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qjk;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseFooterAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 o*\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00042\u00020\u00052\u00020\u0006:\u0001pB\u000f\u0012\u0006\u0010l\u001a\u00020k¢\u0006\u0004\bm\u0010nJ\u0010\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0019\u0010\u000b\u001a\u00028\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000e\u001a\u00020\rH&J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0013\u001a\u00020\tH\u0014J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0014J\u0016\u0010\u0019\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0014J\u0016\u0010\u001c\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016J\u0016\u0010\u001d\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016J\u0016\u0010\u001e\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0015H\u0014J\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\tH\u0016J\b\u0010%\u001a\u00020\tH\u0016J\b\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\tH\u0014J\b\u0010(\u001a\u00020\rH\u0016J\b\u0010)\u001a\u00020\tH\u0002J\u0010\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\rH\u0002J\b\u0010,\u001a\u00020\tH\u0002R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u00118\u0014XD¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\"\u00104\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001038\u0016X\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001038\u0016X\u0004¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u00107R\u001b\u0010?\u001a\u00020:8VX\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R&\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00170@8\u0004X\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR#\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00170E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR \u0010J\u001a\b\u0012\u0004\u0012\u00020\u000f0@8\u0004X\u0004¢\u0006\f\n\u0004\bJ\u0010B\u001a\u0004\bK\u0010DR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000f0E8\u0006¢\u0006\f\n\u0004\bL\u0010G\u001a\u0004\bM\u0010IR$\u0010N\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u00101R$\u0010V\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\u00118\u0004@BX\u000e¢\u0006\f\n\u0004\bV\u00101\u001a\u0004\bV\u00102R*\u0010X\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\u00118\u0006@FX\u000e¢\u0006\u0012\n\u0004\bX\u00101\u001a\u0004\bY\u00102\"\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0017\u0010c\u001a\u00020b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020g8VX\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006q"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel;", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/aiunit/vision/wmc;", "MODEL", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/os/Bundle;", "arguments", "", "init", "onCreateModel", "(Landroid/os/Bundle;)Lcom/oplus/gallery/framework/abilities/data/model/a;", "", "getReloadTaskName", "", "albumId", "", "isAlbumInShortCut", "onLoadTaskStart", "mediaSet", "Lcom/oplus/gallery/albumsetpage/albumset/entry/MediaAlbumViewData;", "onCreateViewData", "", "mediaAlbums", "postAlbumViewData", "Lcom/oplus/aiunit/vision/fue;", "pathList", "moveInSidePane", "moveInShortcutAlbumSet", "moveOutShortcutAlbumSet", "mediaAlbumViewData", "onUpdateViewData", "onCreate", "onDestroy", "onPause", "onResume", "onStart", "onStop", "onCleared", "getTag", "initShortcutAlbumSetModel", "entrance", "refresh", "loadShortcutAlbumIdListIfNeed", "Lcom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel;", "shortcutAlbumSetModel", "Lcom/oplus/gallery/framework/abilities/data/model/ShortcutAlbumSetModel;", "isSupportAlbumMovable", "Z", "()Z", "", "linkages", "Ljava/util/Set;", "getLinkages", "()Ljava/util/Set;", "affinities", "getAffinities", "Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy$delegate", "Lkotlin/Lazy;", "getTaskConfigStrategy", "()Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy", "Landroidx/lifecycle/MutableLiveData;", "internalAlbumsLiveData", "Landroidx/lifecycle/MutableLiveData;", "getInternalAlbumsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "albumsLiveData", "Landroidx/lifecycle/LiveData;", "getAlbumsLiveData", "()Landroidx/lifecycle/LiveData;", "internalTotalCountLiveData", "getInternalTotalCountLiveData", "totalCountLiveData", "getTotalCountLiveData", RequestData.TYPE_MODEL, "Lcom/oplus/gallery/framework/abilities/data/model/a;", "getModel", "()Lcom/oplus/gallery/framework/abilities/data/model/a;", "setModel", "(Lcom/oplus/gallery/framework/abilities/data/model/a;)V", "isActive", "<set-?>", "isContentChange", "value", "needSkipRefreshData", "getNeedSkipRefreshData", "setNeedSkipRefreshData", "(Z)V", "Lcom/oplus/aiunit/vision/o9e;", "contentChangedListener", "Lcom/oplus/aiunit/vision/o9e;", "", "shortcutAlbumSetModelVersion", "J", "Lcom/oplus/aiunit/vision/qjk;", "shortcutAlbumSetInfo", "Lcom/oplus/aiunit/vision/qjk;", "getShortcutAlbumSetInfo", "()Lcom/oplus/aiunit/vision/qjk;", "Landroidx/lifecycle/Lifecycle$Event;", "getLifeCycleEvent", "()Landroidx/lifecycle/Lifecycle$Event;", "lifeCycleEvent", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseFooterAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFooterAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,296:1\n1#2:297\n29#3:298\n29#3:304\n29#3:306\n29#3:308\n29#3:310\n81#4:299\n81#4:305\n81#4:307\n81#4:309\n81#4:311\n1549#5:300\n1620#5,3:301\n*S KotlinDebug\n*F\n+ 1 BaseFooterAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel\n*L\n184#1:298\n248#1:304\n254#1:306\n259#1:308\n264#1:310\n184#1:299\n248#1:305\n254#1:307\n259#1:309\n264#1:311\n199#1:300\n199#1:301,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseFooterAlbumSetViewModel<MODEL extends com.oplus.gallery.framework.abilities.data.model.a<wmc>> extends BaseViewModel implements AlbumMovable, yca {
    public static final a Companion = new a();
    private static final String TAG = "FooterAlbumSetViewModel";
    private final Set<String> affinities;
    private final LiveData<List<MediaAlbumViewData>> albumsLiveData;
    private final MutableLiveData<List<MediaAlbumViewData>> internalAlbumsLiveData;
    private final MutableLiveData<Integer> internalTotalCountLiveData;
    private boolean isContentChange;
    private final boolean isSupportAlbumMovable;
    private final Set<String> linkages;
    private MODEL model;
    private boolean needSkipRefreshData;
    private ShortcutAlbumSetModel shortcutAlbumSetModel;
    private long shortcutAlbumSetModelVersion;
    private final LiveData<Integer> totalCountLiveData;
    private final Lazy taskConfigStrategy$delegate = LazyKt.lazy(new j(this));
    private boolean isActive = true;
    private final o9e contentChangedListener = new o9e() { // from class: com.oplus.aiunit.vision.op1
        @Override // com.oplus.aiunit.vision.o9e
        public final void onContentChanged(a aVar, Uri uri) {
            BaseFooterAlbumSetViewModel.contentChangedListener$lambda$0(BaseFooterAlbumSetViewModel.this, aVar, uri);
        }
    };
    private final qjk shortcutAlbumSetInfo = new qjk(new LinkedHashSet(), new LinkedHashSet());

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel) {
            super(0);
            this.this$0 = baseFooterAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentChanged], needSkipRefreshData, VM=" + this.this$0;
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "FooterAlbumSetViewModel.onContentChanged";
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel) {
            super(0);
            this.this$0 = baseFooterAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.refresh("onContentChanged");
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel) {
            super(0);
            this.$value = z;
            this.this$0 = baseFooterAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needSkipRefreshData, value: " + this.$value + ", field: " + ((BaseFooterAlbumSetViewModel) this.this$0).needSkipRefreshData;
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel$postAlbumViewData$1", f = "BaseFooterAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<MediaAlbumViewData> $mediaAlbums;
        int label;
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel, List<MediaAlbumViewData> list, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = baseFooterAlbumSetViewModel;
            this.$mediaAlbums = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, this.$mediaAlbums, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getInternalAlbumsLiveData().setValue(this.$mediaAlbums);
                this.this$0.getInternalTotalCountLiveData().setValue(Boxing.boxInt(this.$mediaAlbums.size()));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("refresh,model is null,entrance:"), this.$entrance, ' ');
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel, String str) {
            super(0);
            this.this$0 = baseFooterAlbumSetViewModel;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("refresh,onRunning isActive=");
            sb.append(((BaseFooterAlbumSetViewModel) this.this$0).isActive);
            sb.append(" entrance:");
            return q15.a(sb, this.$entrance, ' ');
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends AbsLoadTask<Unit> {
        public final String j;
        public final BaseFooterAlbumSetViewModel k;
        public final String l;
        public final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> m;

        public i(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel, String str) {
            this.m = baseFooterAlbumSetViewModel;
            this.j = baseFooterAlbumSetViewModel.getReloadTaskName();
            this.k = baseFooterAlbumSetViewModel;
            this.l = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.l;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String b() {
            String str;
            StringBuilder sb = new StringBuilder("modelName:");
            com.oplus.gallery.framework.abilities.data.model.a model = this.m.getModel();
            if (model != null) {
                str = model.getName();
            } else {
                str = null;
            }
            sb.append(str);
            return sb.toString();
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.k;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.j;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final Unit h() {
            return (Unit) qi8.c(b.INSTANCE, new c(this.m));
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final void i() {
            super.i();
            BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel = this.m;
            baseFooterAlbumSetViewModel.loadShortcutAlbumIdListIfNeed();
            baseFooterAlbumSetViewModel.onLoadTaskStart();
        }
    }

    /* compiled from: BaseFooterAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0 {
        final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> this$0;

        /* compiled from: BaseFooterAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BaseFooterAlbumSetViewModel<MODEL> f13339a;

            public a(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel) {
                this.f13339a = baseFooterAlbumSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f13339a.getReloadTaskName();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseFooterAlbumSetViewModel<MODEL> baseFooterAlbumSetViewModel) {
            super(0);
            this.this$0 = baseFooterAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFooterAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<List<MediaAlbumViewData>> mutableLiveData = new MutableLiveData<>();
        this.internalAlbumsLiveData = mutableLiveData;
        this.albumsLiveData = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.internalTotalCountLiveData = mutableLiveData2;
        this.totalCountLiveData = mutableLiveData2;
    }

    /* access modifiers changed from: private */
    public static final void contentChangedListener$lambda$0(BaseFooterAlbumSetViewModel baseFooterAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(baseFooterAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        if (baseFooterAlbumSetViewModel.needSkipRefreshData) {
            kg8.c(baseFooterAlbumSetViewModel.getTag(), 3, new b(baseFooterAlbumSetViewModel));
            return;
        }
        baseFooterAlbumSetViewModel.isContentChange = true;
        qi8.c(c.INSTANCE, new d(baseFooterAlbumSetViewModel));
    }

    private final void initShortcutAlbumSetModel() {
        ShortcutAlbumSetModel shortcutAlbumSetModel;
        if (isSupportAlbumMovable()) {
            ShortcutAlbumSetModel shortcutAlbumSetModel2 = this.shortcutAlbumSetModel;
            if (shortcutAlbumSetModel2 != null) {
                shortcutAlbumSetModel2.unregisterContentChangedListener(this.contentChangedListener);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_support_map", ekl.b());
            ekl.a(bundle);
            com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle, "/Local/Shortcut");
            if (d2 instanceof ShortcutAlbumSetModel) {
                shortcutAlbumSetModel = (ShortcutAlbumSetModel) d2;
            } else {
                shortcutAlbumSetModel = null;
            }
            this.shortcutAlbumSetModel = shortcutAlbumSetModel;
            if (shortcutAlbumSetModel != null) {
                shortcutAlbumSetModel.registerContentChangedListener(this.contentChangedListener);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void loadShortcutAlbumIdListIfNeed() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* access modifiers changed from: private */
    public final void refresh(String str) {
        GalleryApplication galleryApplication;
        Object obj;
        Throwable th = null;
        if (this.model == null) {
            kg8.s(getTag(), 3, th, new g(str), 4);
            return;
        }
        kg8.c(getTag(), 3, new h(this, str));
        if (this.isActive) {
            i iVar = new i(this, str);
            iVar.b = getTaskConfigStrategy().d(this, th);
            Context applicationContext = getContext().getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(eoa.class);
            } else {
                obj = th;
            }
            eoa eoa = (eoa) obj;
            if (eoa != null) {
                try {
                    eoa.D2(iVar);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(eoa, th2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getAffinities() {
        return this.affinities;
    }

    public final LiveData<List<MediaAlbumViewData>> getAlbumsLiveData() {
        return this.albumsLiveData;
    }

    @Override // com.oplus.aiunit.vision.yca
    public abstract /* synthetic */ String getContainer();

    @Override // com.oplus.aiunit.vision.yca
    public abstract /* synthetic */ String getId();

    public final MutableLiveData<List<MediaAlbumViewData>> getInternalAlbumsLiveData() {
        return this.internalAlbumsLiveData;
    }

    public final MutableLiveData<Integer> getInternalTotalCountLiveData() {
        return this.internalTotalCountLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, com.oplus.aiunit.vision.yca
    public Lifecycle.Event getLifeCycleEvent() {
        return getLifeEvent();
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getLinkages() {
        return this.linkages;
    }

    public final MODEL getModel() {
        return this.model;
    }

    public final boolean getNeedSkipRefreshData() {
        return this.needSkipRefreshData;
    }

    public abstract String getReloadTaskName();

    public final qjk getShortcutAlbumSetInfo() {
        return this.shortcutAlbumSetInfo;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.aiunit.vision.yca
    public xsl getTaskConfigStrategy() {
        return (xsl) this.taskConfigStrategy$delegate.getValue();
    }

    public final LiveData<Integer> getTotalCountLiveData() {
        return this.totalCountLiveData;
    }

    public boolean hasAffinity() {
        return yca.a.a(this);
    }

    public boolean hasLinkages() {
        return yca.a.b(this);
    }

    public final void init(Bundle bundle) {
        initShortcutAlbumSetModel();
        MODEL model = this.model;
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        MODEL onCreateModel = onCreateModel(bundle);
        this.model = onCreateModel;
        if (onCreateModel != null) {
            onCreateModel.registerContentChangedListener(this.contentChangedListener);
        }
        refresh("setDataModel");
    }

    public final boolean isAlbumInShortCut(int i2) {
        return this.shortcutAlbumSetInfo.f9025a.contains(Integer.valueOf(i2));
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isChild() {
        if (getContainer() != null) {
            return true;
        }
        return false;
    }

    public final boolean isContentChange() {
        return this.isContentChange;
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isInForeground() {
        return yca.a.d(this);
    }

    public boolean isOnCreate() {
        if (getLifeCycleEvent() == Lifecycle.Event.ON_CREATE) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnStart() {
        return yca.a.h(this);
    }

    public boolean isSupportAlbumMovable() {
        return this.isSupportAlbumMovable;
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
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveOutShortcutAlbumSet(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "pathList");
        ShortcutAlbumSetModel shortcutAlbumSetModel = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveOutShortcutAlbumSet(list);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        MODEL model = this.model;
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        this.model = null;
        ShortcutAlbumSetModel shortcutAlbumSetModel = this.shortcutAlbumSetModel;
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.unregisterContentChangedListener(this.contentChangedListener);
        }
        this.shortcutAlbumSetModel = null;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onCreate() {
        GalleryApplication galleryApplication;
        Context applicationContext = getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            eoa.S4(this);
        }
        super.onCreate();
    }

    public abstract MODEL onCreateModel(Bundle bundle);

    public MediaAlbumViewData onCreateViewData(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
        MediaAlbumViewData b2 = g.a.b(getContext(), wmc);
        onUpdateViewData(b2);
        return b2;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onDestroy() {
        GalleryApplication galleryApplication;
        super.onDestroy();
        Context applicationContext = getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            eoa.W3(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onPause() {
        GalleryApplication galleryApplication;
        super.onPause();
        Context applicationContext = getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            eoa.O6(this);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        GalleryApplication galleryApplication;
        super.onResume();
        Context applicationContext = getContext().getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            eoa.L6(this);
        }
        if (this.isContentChange) {
            this.isContentChange = false;
            refresh("onResume");
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStart() {
        super.onStart();
        this.isActive = true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStop() {
        super.onStop();
        this.isActive = false;
    }

    public void onUpdateViewData(MediaAlbumViewData mediaAlbumViewData) {
        Intrinsics.checkNotNullParameter(mediaAlbumViewData, "mediaAlbumViewData");
    }

    public void postAlbumViewData(List<MediaAlbumViewData> list) {
        Intrinsics.checkNotNullParameter(list, "mediaAlbums");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new f(this, list, null), 2, null);
    }

    public final void setModel(MODEL model) {
        this.model = model;
    }

    public final void setNeedSkipRefreshData(boolean z) {
        kg8.c(getTag(), 3, new e(z, this));
        if (!z && this.needSkipRefreshData) {
            refresh("needSkipRefreshData");
        }
        this.needSkipRefreshData = z;
    }

    public void onLoadTaskStart() {
    }
}
