package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.MenuClickTrackTemplate;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.template.PictureTrackTemplate;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PhotoTrackViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoTrackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,407:1\n215#2,2:408\n*S KotlinDebug\n*F\n+ 1 PhotoTrackViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/track/PhotoTrackViewModel\n*L\n288#1:408,2\n*E\n"})
/* loaded from: classes8.dex */
public final class h2h extends lyg implements sia {
    public final PhotoViewModel c;
    public final /* synthetic */ w5i d;
    public TriggerFuncOnLongPress i;
    public final MutableStateFlow<Boolean> e = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final Lazy f = LazyKt.lazy(i2h.INSTANCE);
    public final Lazy g = LazyKt.lazy(k2h.INSTANCE);
    public final TreeMap<String, Integer> h = new TreeMap<>();
    public final Lazy j = LazyKt.lazy(new g2h(this));

    /* compiled from: PhotoTrackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.PhotoTrackViewModel$onCreate$1", f = "PhotoTrackViewModel.kt", i = {}, l = {VibrateUtils.TYPE_STEPABLE_EDGE}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ h2h this$0;

        /* compiled from: PhotoTrackViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.h2h$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0228a<T> implements FlowCollector {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ h2h f4893a;

            public C0228a(h2h h2h) {
                this.f4893a = h2h;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                PhotoItemViewData photoItemViewData;
                jj5 jj5 = (jj5) obj;
                if (jj5 != null) {
                    photoItemViewData = jj5.b;
                } else {
                    photoItemViewData = null;
                }
                h2h h2h = this.f4893a;
                h2h.getClass();
                if (photoItemViewData != null) {
                    boolean n = photoItemViewData.n();
                    TreeMap<String, Integer> treeMap = h2h.h;
                    if (n) {
                        Integer num = treeMap.get("2");
                        if (num == null) {
                            num = 0;
                        }
                        treeMap.put("2", Integer.valueOf(num.intValue() + 1));
                    } else if (photoItemViewData.l()) {
                        Integer num2 = treeMap.get("3");
                        if (num2 == null) {
                            num2 = 0;
                        }
                        treeMap.put("3", Integer.valueOf(num2.intValue() + 1));
                    } else if (exf.b(photoItemViewData)) {
                        Integer num3 = treeMap.get("4");
                        if (num3 == null) {
                            num3 = 0;
                        }
                        treeMap.put("4", Integer.valueOf(num3.intValue() + 1));
                    } else if (photoItemViewData.k()) {
                        Integer num4 = treeMap.get("1");
                        if (num4 == null) {
                            num4 = 0;
                        }
                        treeMap.put("1", Integer.valueOf(num4.intValue() + 1));
                    } else {
                        Integer num5 = treeMap.get(TrackHelper.VALUE_SOURCE_QQ_0);
                        if (num5 == null) {
                            num5 = 0;
                        }
                        treeMap.put(TrackHelper.VALUE_SOURCE_QQ_0, Integer.valueOf(num5.intValue() + 1));
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h2h h2h, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = h2h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0228a aVar = new C0228a(this.this$0);
                this.label = 1;
                if (u38.b((Flow) this.this$0.j.getValue(), aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $msgTag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$msgTag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("["), this.$msgTag, "] track error");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2h(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.d = new w5i(photoViewModel, d3g);
        bnm bnm = (bnm) i("init recordHandler", new j2h(this));
    }

    public static Object i(String str, Function0 function0) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.P("PhotoTrackViewModel", null, new b(str), 2);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    @Override // com.oplus.aiunit.vision.sia
    public final qlc a() {
        return this.d.a();
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String e() {
        return this.d.e();
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String f() {
        return this.d.f();
    }

    @Override // com.oplus.aiunit.vision.sia
    public final String g() {
        return this.d.g();
    }

    public final ExtraMap h(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "fromPage");
        Intrinsics.checkNotNullParameter(str2, "filePath");
        Intrinsics.checkNotNullParameter(str3, "viewType");
        Intrinsics.checkNotNullParameter(str4, NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP);
        ExtraMap extraMap = new ExtraMap();
        if (ArraysKt.contains((String[]) this.f.getValue(), str)) {
            extraMap.put("from_page", str);
            extraMap.put("viewType", str3);
            extraMap.put(NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, str4);
            List mutableListOf = CollectionsKt.mutableListOf(str2);
            extraMap.put("label", ixj.c(mutableListOf));
            extraMap.put("score", ixj.f(mutableListOf));
        }
        return extraMap;
    }

    public final void j(sia sia, String str) {
        this.d.c(sia, str);
    }

    public final void m(String str, ArrayList arrayList) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "lnsAction");
        Intrinsics.checkNotNullParameter(arrayList, "selectedItemsList");
        w5i w5i = this.d;
        w5i.getClass();
        Intrinsics.checkNotNullParameter(str, "lnsAction");
        Intrinsics.checkNotNullParameter(arrayList, "selectedItemsList");
        LiftShiftProductTracker liftShiftProductTracker = w5i.d;
        liftShiftProductTracker.getClass();
        Intrinsics.checkNotNullParameter(str, "lnsAction");
        Intrinsics.checkNotNullParameter(arrayList, "selectedItemsList");
        if (bi8.G()) {
            kg8.i("LiftShiftProductTracker", new enb(str), 2);
        }
        boolean z = liftShiftProductTracker.b;
        PhotoItemViewData d = liftShiftProductTracker.d();
        if (d == null || (str2 = d.f) == null) {
            str2 = "";
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new fnb(liftShiftProductTracker, arrayList, str2, liftShiftProductTracker.c(), str, z, new ExtraMap(), null), 3, null);
    }

    public final void n(sia sia, String str) {
        this.d.d(sia, str);
    }

    public final void o(sia sia, String str, ExtraMap extraMap, @WorkerThread Function1<? super SingleTrack, Unit> function1) {
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        w5i w5i = this.d;
        w5i.getClass();
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        w5i.b().getClass();
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        MenuClickTrackTemplate menuClickTrackTemplate = new MenuClickTrackTemplate(new PictureTrackTemplate.a(sia.e(), sia.a(), sia.g(), sia.f()), str, extraMap);
        ynm ynm = kom.b;
        if (function1 == null) {
            function1 = f9h.INSTANCE;
        }
        ynm.c(ynm, "2006007002", "2006007", menuClickTrackTemplate, false, function1, 8);
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onCreate() {
        TreeMap<String, Integer> treeMap = this.h;
        treeMap.put("1", 0);
        treeMap.put("2", 0);
        treeMap.put("3", 0);
        treeMap.put("4", 0);
        treeMap.put(TrackHelper.VALUE_SOURCE_QQ_0, 0);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003e, code lost:
        if (r0.equals("picked_year_page") == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007d, code lost:
        if (r0.equals("picked_month_page") == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0092, code lost:
        if (r0.equals("file-manager-recent") == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a8, code lost:
        if (r0.equals("from_file_manager") == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ab, code lost:
        r3 = com.oplus.stdmpp.pixelatesdk.util.TrackHelper.VALUE_SOURCE_QQ_0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b5, code lost:
        if (r0.equals("timeline_page") == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b8, code lost:
        r3 = "7";
     */
    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDestroy() {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h2h.onDestroy():void");
    }

    public final void p(int i, Uri uri, String str, String str2, WeakReference<AVPlayer> weakReference, Function1<? super ExtraMap, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, TrackHelper.KEY_ACTION_NAME);
        Intrinsics.checkNotNullParameter(str2, "actionData");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        Intrinsics.checkNotNullParameter(function1, "content");
        this.d.h(i, uri, str, str2, weakReference, function1);
    }

    public final void q(sia sia, Map<String, String> map, WeakReference<AVPlayer> weakReference) {
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        w5i w5i = this.d;
        w5i.getClass();
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        e9h b2 = w5i.b();
        b2.getClass();
        Intrinsics.checkNotNullParameter(sia, "pictureTrack");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(weakReference, "avPlayerRef");
        e9h.c("2006007019", null, new j9h(weakReference, b2, sia, map), 2);
    }

    public final void r(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "touchEventValue");
        this.d.i(str, str2, str3);
    }
}
