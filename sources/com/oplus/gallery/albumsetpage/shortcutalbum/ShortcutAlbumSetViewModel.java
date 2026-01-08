package com.oplus.gallery.albumsetpage.shortcutalbum;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.oplus.aiunit.vision.apa;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.b7c;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bu1;
import com.oplus.aiunit.vision.c7c;
import com.oplus.aiunit.vision.cu1;
import com.oplus.aiunit.vision.ekl;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hw5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kh0;
import com.oplus.aiunit.vision.kji;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.po1;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x2n;
import com.oplus.aiunit.vision.x76;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.albumsetpage.map.diff.AlbumViewDataDiffCallback;
import com.oplus.gallery.albumsetpage.map.ui.MapLocationViewData;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.DefaultDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.data.model.ShortcutAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ShortcutAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001UB\u000f\u0012\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u0014\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0007J\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0014\u001a\u00020\u0006H\u0016J,\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0014J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0004J\b\u0010!\u001a\u00020 H\u0016J\u0016\u0010$\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0016J\u0016\u0010%\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0016J\u0016\u0010&\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020\u001eH\u0002J\b\u0010+\u001a\u00020\u0006H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J$\u0010/\u001a\u00020\u00062\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018H\u0002J*\u00102\u001a\b\u0012\u0004\u0012\u000201002\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018H\u0002R\u001a\u00103\u001a\u00020 8\u0016XD¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u00107\u001a\u0004\u0018\u00010 8\u0016XD¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u001b\u0010>\u001a\u0002098VX\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR&\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120B8\u0014X\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010I\u001a\u0010\u0012\f\u0012\n H*\u0004\u0018\u00010\u00100\u00100G8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006V"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel;", "Lcom/oplus/aiunit/vision/vi0;", "Lcom/oplus/gallery/framework/abilities/data/sortablemodel/sort/AlbumMovable;", "Lcom/oplus/aiunit/vision/c7c$a;", "shortcutModel", "", "updateSafeBoxStatus", "updateThumbnailRadiusAsync", "onCreate", "onDestroy", "Landroid/os/Bundle;", "argument", "onCreateModel", "Lcom/oplus/aiunit/vision/wmc;", "mediaSet", "", "index", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "onCreateViewData", "onResume", "viewData", "Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "thumbStyle", "", "Lcom/oplus/aiunit/vision/qlc;", "coverItems", "Lcom/oplus/aiunit/vision/ax1;", "createThumbnailTask", "task", "", "addThumbTask", "", "getTag", "Lcom/oplus/aiunit/vision/fue;", "pathList", "moveInSidePane", "moveOutShortcutAlbumSet", "moveInShortcutAlbumSet", "Landroid/graphics/Bitmap;", "bitmap", "onDynamicBitmapLoaded", "shouldShowSafeBox", "updateRecycleBinWhenPasswordChanged", "createMapThumbnailTask", "oldList", "newList", "processPostUIData", "Lcom/oplus/aiunit/vision/po1;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback;", "getDiffer", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.RUBY_CONTAINER, "getContainer", "Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy$delegate", "Lkotlin/Lazy;", "getTaskConfigStrategy", "()Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy", "Lcom/oplus/aiunit/vision/c7c;", "mapCoverLoadObserver", "Lcom/oplus/aiunit/vision/c7c;", "Lcom/oplus/aiunit/vision/bu1;", "reloadInfo", "Lcom/oplus/aiunit/vision/bu1;", "getReloadInfo", "()Lcom/oplus/aiunit/vision/bu1;", "Landroidx/lifecycle/MediatorLiveData;", "kotlin.jvm.PlatformType", "internalRecycleAlbumIndexLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/LiveData;", "recycleAlbumIndexLiveData", "Landroidx/lifecycle/LiveData;", "getRecycleAlbumIndexLiveData", "()Landroidx/lifecycle/LiveData;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShortcutAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1#2:349\n766#3:350\n857#3,2:351\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel\n*L\n299#1:350\n299#1:351,2\n*E\n"})
/* loaded from: classes8.dex */
public class ShortcutAlbumSetViewModel extends AlbumSetAllViewModel<vi0> implements AlbumMovable, c7c.a {
    public static final int ALBUM_MAX_COUNT;
    public static final a Companion = new a();
    private static final String SHORTCUT_LOAD_NAME;
    private static final String TAG;
    private final MediatorLiveData<Integer> internalRecycleAlbumIndexLiveData;
    private final LiveData<Integer> recycleAlbumIndexLiveData;
    private final String id = "shortcutAlbumSet";
    private final String container = "AlbumSetTab";
    private final Lazy taskConfigStrategy$delegate = LazyKt.lazy(d.INSTANCE);
    private c7c mapCoverLoadObserver = new c7c();
    private final bu1<wmc, AlbumViewData> reloadInfo = new bu1<>(-1, new ArrayList(), new ArrayList(), -1, new vei(-1, -1), new vei(-1, -1));

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends po1<BaseDiffUpdateEventCallback> {

        /* renamed from: a */
        public final DefaultDiffUpdateEventCallback f13432a = new DefaultDiffUpdateEventCallback();

        @Override // com.oplus.aiunit.vision.po1
        public final BaseDiffUpdateEventCallback c() {
            return this.f13432a;
        }
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<AlbumViewData> $newList;
        final /* synthetic */ List<AlbumViewData> $oldList;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData> */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<? extends AlbumViewData> list, List<? extends AlbumViewData> list2) {
            super(0);
            this.$oldList = list;
            this.$newList = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processPostUIData old " + this.$oldList + ", new " + this.$newList;
        }
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<a> {
        public static final d INSTANCE = new d();

        /* compiled from: ShortcutAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {
            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return ShortcutAlbumSetViewModel.SHORTCUT_LOAD_NAME;
            }
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel$updateRecycleBinWhenPasswordChanged$1", f = "ShortcutAlbumSetViewModel.kt", i = {0, 0}, l = {EventType.SCENE_MODE_VPN}, m = "invokeSuspend", n = {"viewDataIterator", "found"}, s = {"L$0", "I$0"})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ ShortcutAlbumSetViewModel this$0;

        /* compiled from: ShortcutAlbumSetViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel$updateRecycleBinWhenPasswordChanged$1$1", f = "ShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $index;
            int label;
            final /* synthetic */ ShortcutAlbumSetViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ShortcutAlbumSetViewModel shortcutAlbumSetViewModel, int i, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = shortcutAlbumSetViewModel;
                this.$index = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$index, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.internalRecycleAlbumIndexLiveData.setValue(Boxing.boxInt(this.$index));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ShortcutAlbumSetViewModel shortcutAlbumSetViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = shortcutAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Iterator it;
            boolean z;
            boolean z2;
            AbsLoadTask.RunningState runningState;
            boolean z3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                cu1 currentTask = this.this$0.getCurrentTask();
                if (currentTask != null) {
                    runningState = currentTask.d;
                } else {
                    runningState = null;
                }
                if (runningState == AbsLoadTask.RunningState.RUNNING) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return Unit.INSTANCE;
                }
                it = CollectionsKt.withIndex(CollectionsKt.toMutableList((Collection) this.this$0.getReloadInfo().c).iterator());
                i = 0;
            } else if (i2 == 1) {
                int i3 = this.I$0;
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = i3;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (i == 0 && it.hasNext()) {
                IndexedValue indexedValue = (IndexedValue) it.next();
                AlbumViewData albumViewData = (AlbumViewData) indexedValue.getValue();
                int index = indexedValue.getIndex();
                if (albumViewData == null || albumViewData.getAlbumId() != pr4.s()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                    if (supportedAbilities == null || !supportedAbilities.getBoolean(AlbumViewData.SUPPORT_RECYCLE_ALBUM_IS_NEED_VERIFY_PASSWORD, false)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    boolean d = kh0.d(this.this$0.getContext());
                    if (z2 != d) {
                        Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
                        if (supportedAbilities2 != null) {
                            supportedAbilities2.putBoolean(AlbumViewData.SUPPORT_RECYCLE_ALBUM_IS_NEED_VERIFY_PASSWORD, d);
                        }
                        MainCoroutineDispatcher i4 = tfj.i(Dispatchers.INSTANCE);
                        a aVar = new a(this.this$0, index, null);
                        this.L$0 = it;
                        this.I$0 = 1;
                        this.label = 1;
                        if (BuildersKt.withContext(i4, aVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    i = 1;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel$updateSafeBoxStatus$1", f = "ShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ vi0 $shortcutModel;
        int label;
        final /* synthetic */ ShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(vi0 vi0, ShortcutAlbumSetViewModel shortcutAlbumSetViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$shortcutModel = vi0;
            this.this$0 = shortcutAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$shortcutModel, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            apa apa;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                vi0 vi0 = this.$shortcutModel;
                if (vi0 instanceof apa) {
                    apa = (apa) vi0;
                } else {
                    apa = null;
                }
                if (apa != null) {
                    ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = this.this$0;
                    apa.updateSafeBoxStatus(shortcutAlbumSetViewModel.shouldShowSafeBox());
                    shortcutAlbumSetViewModel.getContext().getContentResolver().notifyChange(Uri.parse("content://com.oplus.gallery.database.provider.cache/albumShortcut"), (ContentObserver) null, 32768);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShortcutAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel$updateThumbnailRadiusAsync$1", f = "ShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nShortcutAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel$updateThumbnailRadiusAsync$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1855#2,2:349\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel$updateThumbnailRadiusAsync$1\n*L\n127#1:349,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ShortcutAlbumSetViewModel shortcutAlbumSetViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = shortcutAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<AlbumViewData> list;
            ax1 thumbnail;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                x2n value = this.this$0.getResultLiveData().getValue();
                if (!(value == null || (list = value.b) == null)) {
                    ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = this.this$0;
                    for (AlbumViewData albumViewData : list) {
                        if (!(albumViewData == null || (thumbnail = albumViewData.getThumbnail()) == null)) {
                            StyleData style = shortcutAlbumSetViewModel.getStyle(StyleType.TYPE_THUMB_STYLE);
                            Intrinsics.checkNotNullParameter(style, "thumbStyle");
                            thumbnail.b = style;
                            shortcutAlbumSetViewModel.getThumbTaskManager().a(albumViewData.getPosition(), thumbnail);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>(-1);
        this.internalRecycleAlbumIndexLiveData = mediatorLiveData;
        this.recycleAlbumIndexLiveData = mediatorLiveData;
    }

    private final ax1 createMapThumbnailTask(StyleData styleData) {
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
            return getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), styleData);
        }
        Bitmap a2 = b7c.a();
        if (a2 != null) {
            return getThumbnailDispatcher().j(new BitmapDrawable((Resources) null, a2), styleData);
        }
        return null;
    }

    private final po1<BaseDiffUpdateEventCallback> getDiffer(List<? extends AlbumViewData> list, List<? extends AlbumViewData> list2) {
        b bVar = new b();
        bVar.a(new AlbumViewDataDiffCallback(list, list2));
        return bVar;
    }

    private final void processPostUIData(List<? extends AlbumViewData> list, List<? extends AlbumViewData> list2) {
        ArrayList arrayList;
        List<AlbumViewData> list3;
        List filterNotNull;
        po1<BaseDiffUpdateEventCallback> differ = getDiffer(list, list2);
        x2n value = getResultLiveData().getValue();
        if (value == null || (list3 = value.b) == null || (filterNotNull = CollectionsKt.filterNotNull(list3)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(filterNotNull);
        }
        int totalSize = getTotalSize();
        kg8.c(TAG, 3, new c(list, list2));
        if (arrayList != null) {
            postUIData(differ, arrayList, totalSize);
        }
    }

    public final boolean shouldShowSafeBox() {
        if (!bq4.e("feature_is_support_safe_box_album", false, 6) || !bq4.d("show_safe_box_album", true, true)) {
            return false;
        }
        return true;
    }

    private final void updateRecycleBinWhenPasswordChanged() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new e(this, null), 2, null);
    }

    public static /* synthetic */ void updateSafeBoxStatus$default(ShortcutAlbumSetViewModel shortcutAlbumSetViewModel, vi0 vi0, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                vi0 = shortcutAlbumSetViewModel.getModel();
            }
            shortcutAlbumSetViewModel.updateSafeBoxStatus(vi0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSafeBoxStatus");
    }

    public final boolean addThumbTask(ax1 ax1) {
        if (ax1 == null) {
            return false;
        }
        getThumbTaskManager().a(getThumbTaskManager().size(), ax1);
        return true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public ax1 createThumbnailTask(AlbumViewData albumViewData, StyleData styleData, List<? extends qlc> list) {
        ax1 ax1;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        if (w63.e(albumViewData.getAlbumId())) {
            ax1 = x76.b(getContext(), R$drawable.common_ic_card_case, getThumbnailDispatcher(), styleData);
        } else {
            ax1 = null;
        }
        if (albumViewData.getAlbumId() == pr4.n()) {
            ax1 = createMapThumbnailTask(styleData);
        }
        if (ax1 == null) {
            ax1 = x76.c(getContext(), albumViewData, getThumbnailDispatcher(), styleData);
        }
        if (ax1 == null) {
            return super.createThumbnailTask(albumViewData, styleData, list);
        }
        return ax1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    public final LiveData<Integer> getRecycleAlbumIndexLiveData() {
        return this.recycleAlbumIndexLiveData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public bu1<wmc, AlbumViewData> getReloadInfo() {
        return this.reloadInfo;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.yca
    public xsl getTaskConfigStrategy() {
        return (xsl) this.taskConfigStrategy$delegate.getValue();
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInShortcutAlbumSet(List<fue> list) {
        ShortcutAlbumSetModel shortcutAlbumSetModel;
        Intrinsics.checkNotNullParameter(list, "pathList");
        vi0 model = getModel();
        if (model instanceof ShortcutAlbumSetModel) {
            shortcutAlbumSetModel = (ShortcutAlbumSetModel) model;
        } else {
            shortcutAlbumSetModel = null;
        }
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveInShortcutAlbumSet(list);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveInSidePane(List<fue> list) {
        ShortcutAlbumSetModel shortcutAlbumSetModel;
        Intrinsics.checkNotNullParameter(list, "pathList");
        vi0 model = getModel();
        if (model instanceof ShortcutAlbumSetModel) {
            shortcutAlbumSetModel = (ShortcutAlbumSetModel) model;
        } else {
            shortcutAlbumSetModel = null;
        }
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveInSidePane(list);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable
    public void moveOutShortcutAlbumSet(List<fue> list) {
        ShortcutAlbumSetModel shortcutAlbumSetModel;
        Intrinsics.checkNotNullParameter(list, "pathList");
        vi0 model = getModel();
        if (model instanceof ShortcutAlbumSetModel) {
            shortcutAlbumSetModel = (ShortcutAlbumSetModel) model;
        } else {
            shortcutAlbumSetModel = null;
        }
        if (shortcutAlbumSetModel != null) {
            shortcutAlbumSetModel.moveOutShortcutAlbumSet(list);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onCreate() {
        super.onCreate();
        this.mapCoverLoadObserver.a();
        c7c c7c = this.mapCoverLoadObserver;
        c7c.getClass();
        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
        c7c.f2667a.add(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public AlbumViewData onCreateViewData(wmc wmc, int i) {
        boolean z;
        AlbumViewData albumViewData;
        Bundle supportedAbilities;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (MediaSetUtils.b(wmc) == pr4.n()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            MapLocationViewData.Companion.getClass();
            albumViewData = MapLocationViewData.a.a(wmc, i, null);
        } else {
            albumViewData = super.onCreateViewData(wmc, i);
        }
        if ((wmc instanceof kji) && (supportedAbilities = albumViewData.getSupportedAbilities()) != null) {
            supportedAbilities.putBoolean(AlbumViewData.SUPPORT_RECYCLE_ALBUM_IS_NEED_VERIFY_PASSWORD, kh0.d(getContext()));
        }
        Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
        if (supportedAbilities2 != null) {
            supportedAbilities2.putBoolean(AlbumViewData.SUPPORT_IS_ADDED, true);
        }
        x76.i(getContext(), albumViewData);
        return albumViewData;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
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
        List<? extends AlbumViewData> list;
        AlbumViewData albumViewData;
        List<? extends AlbumViewData> list2;
        List<AlbumViewData> list3;
        List filterNotNull;
        List<AlbumViewData> list4;
        List<AlbumViewData> list5;
        List filterNotNull2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        x2n value = getResultLiveData().getValue();
        if (value == null || (list5 = value.b) == null || (filterNotNull2 = CollectionsKt.filterNotNull(list5)) == null) {
            list = CollectionsKt.emptyList();
        } else {
            list = new ArrayList<>(filterNotNull2);
        }
        x2n value2 = getResultLiveData().getValue();
        MapLocationViewData mapLocationViewData = null;
        if (value2 == null || (list4 = value2.b) == null) {
            albumViewData = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list4.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AlbumViewData albumViewData2 = (AlbumViewData) next;
                if (albumViewData2 != null && albumViewData2.getAlbumId() == pr4.n()) {
                    z = true;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            albumViewData = (AlbumViewData) arrayList.get(0);
        }
        if (albumViewData instanceof MapLocationViewData) {
            mapLocationViewData = (MapLocationViewData) albumViewData;
        }
        if (mapLocationViewData != null) {
            hw5 j = getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), getStyle(StyleType.TYPE_THUMB_STYLE));
            mapLocationViewData.setThumbnail(j);
            mapLocationViewData.setMapCoverLoadState(3);
            getThumbTaskManager().a(mapLocationViewData.getPosition(), j);
            kg8.b(TAG, 3, "processDynamicBitmapLoaded submit task and change ");
        }
        x2n value3 = getResultLiveData().getValue();
        if (value3 == null || (list3 = value3.b) == null || (filterNotNull = CollectionsKt.filterNotNull(list3)) == null) {
            list2 = CollectionsKt.emptyList();
        } else {
            list2 = new ArrayList<>(filterNotNull);
        }
        processPostUIData(list, list2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        super.onResume();
        updateRecycleBinWhenPasswordChanged();
    }

    @SuppressLint({"WrongConstant"})
    public final void updateSafeBoxStatus(vi0 vi0) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new f(vi0, this, null), 2, null);
    }

    public final void updateThumbnailRadiusAsync() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new g(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public vi0 onCreateModel(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("is_support_map", ekl.b());
        ekl.a(bundle);
        com.oplus.gallery.framework.abilities.data.model.a d2 = y45.d(bundle, "/Local/Shortcut");
        vi0 vi0 = d2 instanceof vi0 ? (vi0) d2 : null;
        updateSafeBoxStatus(vi0);
        return vi0;
    }
}
