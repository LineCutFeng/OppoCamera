package com.oplus.gallery.albumsetpage.shortcutedit.viewmodel;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.b7c;
import com.oplus.aiunit.vision.bu1;
import com.oplus.aiunit.vision.c7c;
import com.oplus.aiunit.vision.g46;
import com.oplus.aiunit.vision.hw5;
import com.oplus.aiunit.vision.j56;
import com.oplus.aiunit.vision.k56;
import com.oplus.aiunit.vision.k66;
import com.oplus.aiunit.vision.k76;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m76;
import com.oplus.aiunit.vision.o26;
import com.oplus.aiunit.vision.o76;
import com.oplus.aiunit.vision.p46;
import com.oplus.aiunit.vision.po1;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.q46;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r56;
import com.oplus.aiunit.vision.s46;
import com.oplus.aiunit.vision.t46;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.v66;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.w63;
import com.oplus.aiunit.vision.w66;
import com.oplus.aiunit.vision.wi0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x2n;
import com.oplus.aiunit.vision.x56;
import com.oplus.aiunit.vision.x76;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.zfj;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.CoverLoadState;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.helper.EditShortcutViewDataDiffCallback;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.util.screen.ScreenType;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.map.LatLng;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/EditShortcutAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel;", "Lcom/oplus/aiunit/vision/r56;", "Lcom/oplus/aiunit/vision/c7c$a;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEditShortcutAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/EditShortcutAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1111:1\n1#2:1112\n*E\n"})
/* loaded from: classes8.dex */
public final class EditShortcutAlbumSetViewModel extends AlbumSetAllViewModel<r56> implements c7c.a {
    public static final /* synthetic */ int q = 0;
    public Job d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData f;
    public long g;
    public Job h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData j;
    public final MutableLiveData<m76> k;
    public final MutableLiveData l;
    public k66 m;
    public zfj n;

    /* renamed from: a  reason: collision with root package name */
    public final String f13440a = "editShortcutAlbumSet";
    public final Lazy b = LazyKt.lazy(new n(this));
    public final o76<wmc, AlbumViewData> c = new o76<>(new bu1(-1, new ArrayList(), new ArrayList(), -1, new vei(-1, -1), new vei(-1, -1)));
    public final c7c o = new c7c();
    public final LinkedHashSet p = new LinkedHashSet();

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static x56 a(List list, List list2) {
            boolean z;
            List list3 = list;
            boolean z2 = false;
            if (list3 == null || list3.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                List list4 = list2;
                if (list4 == null || list4.isEmpty()) {
                    z2 = true;
                }
                if (!z2) {
                    kg8.c("EditShortcutAlbumSetViewModel", 3, new b(list));
                    x56 x56 = new x56();
                    x56.a(new EditShortcutViewDataDiffCallback(list2, list));
                    return x56;
                }
            }
            kg8.c("EditShortcutAlbumSetViewModel", 3, a.INSTANCE);
            return null;
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13441a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[EditGroupType.values().length];
            try {
                iArr[EditGroupType.Shortcut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditGroupType.My.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EditGroupType.MediaType.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13441a = iArr;
            int[] iArr2 = new int[ScreenType.values().length];
            try {
                iArr2[ScreenType.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ScreenType.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "changeFooterViewDataState fail, viewData is null";
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel$changeFooterViewDataStateAsync$2", f = "EditShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EditGroupType $clickType;
        final /* synthetic */ AlbumViewData $viewData;
        int label;
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, EditGroupType editGroupType, AlbumViewData albumViewData, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = editShortcutAlbumSetViewModel;
            this.$clickType = editGroupType;
            this.$viewData = albumViewData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, this.$clickType, this.$viewData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k66 k66 = this.this$0.m;
                if (k66 != null) {
                    EditGroupType editGroupType = this.$clickType;
                    AlbumViewData albumViewData = this.$viewData;
                    Intrinsics.checkNotNullParameter(editGroupType, "clickType");
                    Intrinsics.checkNotNullParameter(albumViewData, "viewData");
                    boolean z = !x76.h(albumViewData);
                    long r3 = TimeSource.Monotonic.INSTANCE.m1555markNowz9LOYto();
                    o26 o26 = k66.b;
                    if (z) {
                        AlbumViewData copy = albumViewData.copy();
                        x76.j(copy, editGroupType, true);
                        if (copy instanceof MediaAlbumViewData) {
                            thc thc = com.oplus.gallery.albumsetpage.allalbum.ui.g.f;
                            g.a.d((MediaAlbumViewData) copy, true);
                        }
                        o26.f7874a.invoke(editGroupType, new v66(copy));
                    } else {
                        o26.c.invoke(editGroupType, new k76(k66, editGroupType, albumViewData));
                    }
                    kg8.c("EditShortcutOperationHelper", 3, new w66(TimeSource.Monotonic.ValueTimeMark.m1560elapsedNowUwyO8pc(r3)));
                    k66.e.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    @SourceDebugExtension({"SMAP\nEditShortcutAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/EditShortcutAlbumSetViewModel$createReloadTask$1\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,1111:1\n18#2,4:1112\n50#2,7:1116\n*S KotlinDebug\n*F\n+ 1 EditShortcutAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/shortcutedit/viewmodel/EditShortcutAlbumSetViewModel$createReloadTask$1\n*L\n357#1:1112,4\n357#1:1116,7\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* compiled from: EditShortcutAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $time;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$time = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "mixUserOpData cost=" + ((Object) Duration.m1465toStringimpl(this.$time));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(0);
            this.this$0 = editShortcutAlbumSetViewModel;
        }

        /* JADX WARNING: Removed duplicated region for block: B:112:0x0359  */
        /* JADX WARNING: Removed duplicated region for block: B:148:0x035d A[SYNTHETIC] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 1020
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel.e.invoke():void");
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<x56> {
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(0);
            this.this$0 = editShortcutAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final x56 invoke() {
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
            List<? extends AlbumViewData> list = editShortcutAlbumSetViewModel.c.i;
            x2n value = editShortcutAlbumSetViewModel.getResultLiveData().getValue();
            List<AlbumViewData> list2 = value != null ? value.b : null;
            int i = EditShortcutAlbumSetViewModel.q;
            return a.a(list, list2);
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "doReloadFinishResult, newList is null";
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;
        final /* synthetic */ int $nowTotalCount;
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, po1<BaseDiffUpdateEventCallback> po1) {
            super(0);
            this.$nowTotalCount = i;
            this.this$0 = editShortcutAlbumSetViewModel;
            this.$differ = po1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doReloadFinishResult] ");
            sb.append(this.$nowTotalCount);
            sb.append("!=");
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
            int i = EditShortcutAlbumSetViewModel.q;
            sb.append(editShortcutAlbumSetViewModel.getTotalSize());
            sb.append(' ');
            sb.append(this.$differ);
            return sb.toString();
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isItemAddToShortcut, activeViewDataList is null, use model data.";
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ k66 $helper;
        final /* synthetic */ r56 $setModel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(k66 k66, r56 r56) {
            super(0);
            this.$helper = k66;
            this.$setModel = r56;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDynamicBitmapLoaded error, helper=" + this.$helper + ", setModel=" + this.$setModel;
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "processDynamicBitmapLoaded submit task and change";
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel", f = "EditShortcutAlbumSetViewModel.kt", i = {0}, l = {522}, m = "saveShortcutData", n = {"this"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class l extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, Continuation<? super l> continuation) {
            super(continuation);
            this.this$0 = editShortcutAlbumSetViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.K(this);
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(0);
            this.this$0 = editShortcutAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Boolean value = this.this$0.i.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.this$0.i.setValue(bool);
            }
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<a> {
        final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

        /* compiled from: EditShortcutAlbumSetViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ EditShortcutAlbumSetViewModel f13442a;

            public a(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
                this.f13442a = editShortcutAlbumSetViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                this.f13442a.getClass();
                return "EditShortcutAlbumSetViewModelLoad";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel) {
            super(0);
            this.this$0 = editShortcutAlbumSetViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ EditGroupType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(EditGroupType editGroupType) {
            super(0);
            this.$type = editGroupType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateGroupRoundStyle, type is " + this.$type + ", list is empty";
        }
    }

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ EditGroupType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(EditGroupType editGroupType) {
            super(0);
            this.$type = editGroupType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.$type + ", updateGroupRoundStyle only exist title";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditShortcutAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.e = mutableLiveData;
        this.f = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.i = mutableLiveData2;
        this.j = mutableLiveData2;
        MutableLiveData<m76> mutableLiveData3 = new MutableLiveData<>();
        this.k = mutableLiveData3;
        this.l = mutableLiveData3;
    }

    public final void E(EditGroupType editGroupType, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(editGroupType, "clickType");
        if (albumViewData == null) {
            kg8.s("EditShortcutAlbumSetViewModel", 3, null, c.INSTANCE, 4);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new d(this, editGroupType, albumViewData, null), 2, null);
        }
    }

    public final void F(int i2, AlbumViewData albumViewData, EditGroupType editGroupType, View view) {
        Intrinsics.checkNotNullParameter(editGroupType, "clickType");
        if (albumViewData == null) {
            kg8.s("EditShortcutAlbumSetViewModel", 3, null, s46.INSTANCE, 4);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), getReloadTask(Dispatchers.INSTANCE), null, new t46(this, editGroupType, albumViewData, i2, !x76.h(albumViewData), view, null), 2, null);
    }

    public final ArrayList H(r56 r56) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        v56 v56 = r56.f9283a;
        for (EditGroupType editGroupType : v56.e) {
            CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList = r56.d.get(editGroupType);
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (v56.g.invoke(editGroupType).booleanValue()) {
                    AlbumViewData albumViewData = copyOnWriteArrayList.get(0);
                    Intrinsics.checkNotNullExpressionValue(albumViewData, "get(...)");
                    arrayList.add(albumViewData);
                } else {
                    arrayList.addAll(copyOnWriteArrayList);
                }
            }
        }
        this.c.i = arrayList;
        return arrayList;
    }

    public final boolean I(int i2) {
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList;
        boolean z;
        boolean z2;
        r56 model = getModel();
        if (model != null) {
            copyOnWriteArrayList = model.i(EditGroupType.Shortcut);
        } else {
            copyOnWriteArrayList = null;
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.H("EditShortcutAlbumSetViewModel", 3, i.INSTANCE);
            r56 model2 = getModel();
            if (model2 == null) {
                return false;
            }
            List<wmc> list = model2.c.get(EditGroupType.Shortcut);
            if (list != null) {
                for (wmc wmc : list) {
                    if (MediaSetUtils.b(wmc) == i2) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (z2) {
                return true;
            }
            return false;
        }
        Iterator<AlbumViewData> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (i2 == it.next().getAlbumId()) {
                return true;
            }
        }
        return false;
    }

    public final void J(ArrayList arrayList) {
        List<AlbumViewData> list;
        x2n value = getResultLiveData().getValue();
        if (value != null) {
            list = value.b;
        } else {
            list = null;
        }
        postUIData(a.a(arrayList, list), arrayList, arrayList.size());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(21:2|(2:4|(19:6|8|91|(1:(2:11|12)(2:13|14))(5:15|(1:17)(1:18)|19|(1:24)(1:23)|(2:26|27)(7:28|(1:30)(1:31)|32|(1:37)(1:36)|(1:39)(3:40|(3:42|(2:44|95)(4:45|(1:47)|48|94)|49)|93)|50|(2:52|53)(15:54|(4:56|(1:58)(1:59)|60|(1:62))|68|69|71|(1:73)|74|(1:76)|77|(1:81)|(2:83|(1:85))|86|(1:88)|89|90)))|63|(13:65|69|71|(0)|74|(0)|77|(2:79|81)|(0)|86|(0)|89|90)|68|69|71|(0)|74|(0)|77|(0)|(0)|86|(0)|89|90))|7|8|91|(0)(0)|63|(0)|68|69|71|(0)|74|(0)|77|(0)|(0)|86|(0)|89|90) */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x011c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0128, code lost:
        r2 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x017a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object K(kotlin.coroutines.Continuation<? super java.lang.Boolean> r20) {
        /*
        // Method dump skipped, instructions count: 388
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel.K(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void L(List<? extends AlbumViewData> list, EditGroupType editGroupType) {
        boolean z;
        List<? extends AlbumViewData> list2 = list;
        int i2 = 0;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.c("EditShortcutAlbumSetViewModel", 3, new o(editGroupType));
            return;
        }
        zfj zfj = this.n;
        if (zfj != null) {
            int size = list.size();
            if (size <= 1) {
                kg8.s("EditShortcutAlbumSetViewModel", 3, null, new p(editGroupType), 4);
                return;
            }
            int i3 = size - 1;
            for (int i4 = 1; i4 < size; i4++) {
                AlbumViewData albumViewData = (AlbumViewData) CollectionsKt.getOrNull(list, i4);
                if (albumViewData instanceof MediaAlbumViewData) {
                    MediaAlbumViewData mediaAlbumViewData = (MediaAlbumViewData) albumViewData;
                    mediaAlbumViewData.setPosition(i2);
                    mediaAlbumViewData.setPositionInGroup(zfj.b(i3, i2));
                    mediaAlbumViewData.setShowItemDivider(zfj.c(i3, i2));
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final wi0 createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, boolean z, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        g46 g46 = new g46(aVar, this.c, z, this, this, new e(this));
        f fVar = new f(this);
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        g46.s = fVar;
        return g46;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final ax1 createThumbnailTask(AlbumViewData albumViewData, StyleData styleData, List<? extends qlc> list) {
        hw5 hw5;
        qlc qlc;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        ax1 ax1 = null;
        if (albumViewData instanceof MediaAlbumViewData) {
            return null;
        }
        if (w63.e(albumViewData.getAlbumId())) {
            hw5 = x76.b(getContext(), R$drawable.common_ic_card_case, getThumbnailDispatcher(), styleData);
        } else {
            hw5 = null;
        }
        if (albumViewData.getAlbumId() == pr4.n()) {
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
                hw5 = getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), getStyle(StyleType.TYPE_THUMB_STYLE));
            } else {
                Bitmap a2 = b7c.a();
                if (a2 != null) {
                    hw5 = getThumbnailDispatcher().j(new BitmapDrawable((Resources) null, a2), getStyle(StyleType.TYPE_THUMB_STYLE));
                } else {
                    hw5 = null;
                }
            }
        }
        if (hw5 == null) {
            hw5 = x76.c(getContext(), albumViewData, getThumbnailDispatcher(), styleData);
        }
        if (hw5 != null) {
            return hw5;
        }
        if (!(list == null || (qlc = (qlc) CollectionsKt.getOrNull(list, 0)) == null)) {
            ax1 = getThumbnailDispatcher().k(qlc, styleData);
        }
        return ax1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final void doReloadFinishResult(bu1<wmc, AlbumViewData> bu1, po1<BaseDiffUpdateEventCallback> po1) {
        boolean z;
        Intrinsics.checkNotNullParameter(bu1, "it");
        List<? extends AlbumViewData> list = this.c.i;
        if (list == null) {
            kg8.c("EditShortcutAlbumSetViewModel", 3, g.INSTANCE);
            return;
        }
        int size = list.size();
        kg8.c("EditShortcutAlbumSetViewModel", 3, new h(size, this, po1));
        if (size != getTotalSize()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setTotalSize(size);
        }
        postUIData(po1, list, getTotalSize());
    }

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.util.List<? extends com.oplus.gallery.basebiz.uikit.AlbumViewData>, java.util.List<com.oplus.gallery.basebiz.uikit.AlbumViewData> */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final List<AlbumViewData> generateFinalViewDataList() {
        return this.c.i;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final List<qlc> getAlbumCoverItems(AlbumViewData albumViewData) {
        qlc qlc;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (this.m != null) {
            qlc = k66.c(albumViewData);
        } else {
            qlc = null;
        }
        return CollectionsKt.listOf(qlc);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13440a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final bu1 getReloadInfo() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "EditShortcutAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.b.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        c7c c7c = this.o;
        c7c.b();
        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
        c7c.f2667a.remove(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onCreate() {
        super.onCreate();
        c7c c7c = this.o;
        c7c.a();
        Intrinsics.checkNotNullParameter(this, Constants.METHOD_CALLBACK);
        c7c.f2667a.add(this);
    }

    /* Return type fixed from 'com.oplus.gallery.framework.abilities.data.model.a' to match base method */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final r56 onCreateModel(Bundle bundle) {
        return new r56(new v56(bundle, isPositiveOrderFromSetting(), k66.h, new j56(this), new k56(this)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: com.oplus.gallery.albumsetpage.albumset.entry.MediaAlbumViewData */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x007e, code lost:
        if (r7 >= r5) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0080, code lost:
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0096, code lost:
        if (r7 >= r5) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ab, code lost:
        if (r7 >= r5) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ae, code lost:
        if (r4 == null) goto L_0x00b3;
     */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.basebiz.uikit.AlbumViewData onCreateViewData(com.oplus.aiunit.vision.wmc r21, int r22) {
        /*
        // Method dump skipped, instructions count: 451
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel.onCreateViewData(com.oplus.aiunit.vision.wmc, int):com.oplus.gallery.basebiz.uikit.AlbumViewData");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onDestroy() {
        super.onDestroy();
        k66 k66 = this.m;
        if (k66 != null) {
            k66.f.clear();
        }
        this.p.clear();
        Job job = this.d;
        if (job != null && !job.isCancelled()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.d = null;
        Job job2 = this.h;
        if (job2 != null && !job2.isCancelled()) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.h = null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.c7c.a
    public final void onDynamicBitmapLoaded(Bitmap bitmap) {
        AlbumViewData albumViewData;
        boolean z;
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        k66 k66 = this.m;
        r56 model = getModel();
        AlbumViewData albumViewData2 = null;
        if (k66 == null || model == null) {
            kg8.s("EditShortcutAlbumSetViewModel", 3, null, new j(k66, model), 4);
            return;
        }
        int n2 = pr4.n();
        ConcurrentHashMap<EditGroupType, CopyOnWriteArrayList<AlbumViewData>> concurrentHashMap = model.d;
        CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList = concurrentHashMap.get(EditGroupType.Shortcut);
        if (copyOnWriteArrayList != null) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                AlbumViewData albumViewData3 = (AlbumViewData) obj;
                if (albumViewData3 == null || albumViewData3.getAlbumId() != n2) {
                    z2 = false;
                    continue;
                } else {
                    z2 = true;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            albumViewData = (AlbumViewData) obj;
        } else {
            albumViewData = null;
        }
        if (albumViewData == null) {
            CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList2 = concurrentHashMap.get(EditGroupType.My);
            if (copyOnWriteArrayList2 != null) {
                Iterator<T> it2 = copyOnWriteArrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    AlbumViewData albumViewData4 = (AlbumViewData) next;
                    if (albumViewData4 == null || albumViewData4.getAlbumId() != n2) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        albumViewData2 = next;
                        break;
                    }
                }
                albumViewData2 = albumViewData2;
            }
            albumViewData = albumViewData2;
        }
        if (albumViewData != null) {
            hw5 j2 = getThumbnailDispatcher().j(new BitmapDrawable(getContext().getResources(), bitmap), getStyle(StyleType.TYPE_THUMB_STYLE));
            albumViewData.setThumbnail(j2);
            CoverLoadState coverLoadState = CoverLoadState.Success;
            Bundle supportedAbilities = albumViewData.getSupportedAbilities();
            if (supportedAbilities != null) {
                if (coverLoadState == null) {
                    supportedAbilities.remove("supportCoverLoadState");
                } else {
                    supportedAbilities.putString("supportCoverLoadState", coverLoadState.name());
                }
            }
            getThumbTaskManager().a(albumViewData.getPosition(), j2);
            kg8.c("EditShortcutAlbumSetViewModel", 3, k.INSTANCE);
            J(H(model));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.cu1, com.oplus.aiunit.vision.bu1, com.oplus.aiunit.vision.po1] */
    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.jpi
    public final /* bridge */ /* synthetic */ void onReloadFinish(wi0 wi0, bu1<wmc, AlbumViewData> bu1, po1 po1) {
        onReloadFinish(wi0, bu1, (po1<BaseDiffUpdateEventCallback>) po1);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public final void onReloadFinish(wi0 wi0, bu1<wmc, AlbumViewData> bu1, po1<BaseDiffUpdateEventCallback> po1) {
        Intrinsics.checkNotNullParameter(wi0, "task");
        super.onReloadFinish(wi0, bu1, po1);
        Job job = this.d;
        if (!(job != null && job.isCancelled())) {
            kg8.c("EditShortcutAlbumSetViewModel", 3, p46.INSTANCE);
            Job job2 = this.d;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
        }
        MutableLiveData<Boolean> mutableLiveData = this.e;
        if (Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            mutableLiveData.postValue(Boolean.FALSE);
            kg8.c("EditShortcutAlbumSetViewModel", 3, new q46(this));
        }
    }
}
