package com.oplus.gallery.business_lib.helper;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import com.oplus.aiunit.vision.IntentSenderNotifier;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.ab2;
import com.oplus.aiunit.vision.bb2;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bi5;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bzi;
import com.oplus.aiunit.vision.cb2;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.da2;
import com.oplus.aiunit.vision.db2;
import com.oplus.aiunit.vision.di5;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ea2;
import com.oplus.aiunit.vision.eb2;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.eyc;
import com.oplus.aiunit.vision.fb2;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fqi;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.g9d;
import com.oplus.aiunit.vision.gb2;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.h8d;
import com.oplus.aiunit.vision.hb2;
import com.oplus.aiunit.vision.hqi;
import com.oplus.aiunit.vision.id5;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.ja2;
import com.oplus.aiunit.vision.jji;
import com.oplus.aiunit.vision.joj;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.ka2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l7k;
import com.oplus.aiunit.vision.lcg;
import com.oplus.aiunit.vision.mdi;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.nxc;
import com.oplus.aiunit.vision.oqi;
import com.oplus.aiunit.vision.p26;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.pnn;
import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.qf0;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qn0;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rkk;
import com.oplus.aiunit.vision.sa2;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.ta2;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tm1;
import com.oplus.aiunit.vision.u9d;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.v9j;
import com.oplus.aiunit.vision.va2;
import com.oplus.aiunit.vision.vcl;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.wza;
import com.oplus.aiunit.vision.xa2;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y92;
import com.oplus.aiunit.vision.ya2;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.yw4;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.z92;
import com.oplus.aiunit.vision.zb0;
import com.oplus.aiunit.vision.zb8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.business_lib.menuoperation.builder.CollageActionBuilder;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.support.appcompat.R$color;
import com.support.dialog.R$style;
import com.support.picker.R$dimen;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BottomMenuHelper.kt */
@SourceDebugExtension({"SMAP\nBottomMenuHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomMenuHelper.kt\ncom/oplus/gallery/business_lib/helper/BottomMenuHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,5189:1\n1#2:5190\n1747#3,3:5191\n1855#3,2:5198\n1549#3:5200\n1620#3,3:5201\n1855#3:5204\n1855#3,2:5205\n1856#3:5207\n766#3:5208\n857#3,2:5209\n29#4:5194\n29#4:5196\n29#4:5211\n81#5:5195\n81#5:5197\n81#5:5212\n*S KotlinDebug\n*F\n+ 1 BottomMenuHelper.kt\ncom/oplus/gallery/business_lib/helper/BottomMenuHelper\n*L\n564#1:5191,3\n1269#1:5198,2\n1961#1:5200\n1961#1:5201,3\n2009#1:5204\n2014#1:5205,2\n2009#1:5207\n2232#1:5208\n2232#1:5209,2\n708#1:5194\n724#1:5196\n4957#1:5211\n708#1:5195\n724#1:5197\n4957#1:5212\n*E\n"})
/* loaded from: classes8.dex */
public final class BottomMenuHelper {
    public static final Lazy<Integer> o = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<Boolean> p = LazyKt.lazy(d.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<BaseActivity> f13559a;
    public final WeakReference<nrj> b;
    public int c;
    public WeakReference<View> d;
    public nxc e;
    public di5 f;
    public vnb g;
    public er4 h;
    public f i;
    public gxc.a j;
    public v9j k;
    public CountDownTimer l;
    public final mdi m = new mdi();
    public final Lazy n = LazyKt.lazy(z.INSTANCE);

    /* compiled from: BottomMenuHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/helper/BottomMenuHelper$LifecycleCallbackWrapper;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class LifecycleCallbackWrapper implements DefaultLifecycleObserver {

        /* renamed from: a  reason: collision with root package name */
        public Function2<? super List<fue>, ? super Integer, Unit> f13560a;

        public LifecycleCallbackWrapper(Lifecycle lifecycle, Function2<? super List<fue>, ? super Integer, Unit> function2) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(function2, Constants.METHOD_CALLBACK);
            this.f13560a = function2;
            lifecycle.addObserver(this);
        }

        public final void b(List<fue> list, int i) {
            Function2<? super List<fue>, ? super Integer, Unit> function2 = this.f13560a;
            if (function2 != null) {
                function2.invoke(list, Integer.valueOf(i));
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onDestroy(LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            this.f13560a = null;
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a implements g {

        /* renamed from: a  reason: collision with root package name */
        public final tm1<? extends Object> f13561a;

        public a(tm1<? extends Object> tm1) {
            Intrinsics.checkNotNullParameter(tm1, "dialog");
            this.f13561a = tm1;
        }

        @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.g
        public final void a(lcg.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "listener");
            this.f13561a.j(new vcl(aVar, 1));
        }

        @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.g
        public final void cancel() {
            this.f13561a.a();
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ ArrayList<fue> $pathList;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, ArrayList<fue> arrayList, Ref.IntRef intRef, Ref.IntRef intRef2, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(0);
            this.this$0 = bottomMenuHelper;
            this.$lifecycle = lifecycle;
            this.$pathList = arrayList;
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BottomMenuHelper.f(this.this$0, this.$lifecycle, this.$pathList, this.$imageCount.element, this.$videoCount.element, this.$trackCallerEntry, this.$callbackWrapper);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final a f13562a = new a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return -1624454723;
            }

            public final String toString() {
                return "HaveVideos";
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0650b extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final C0650b f13563a = new C0650b();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0650b)) {
                    return false;
                }
                C0650b bVar = (C0650b) obj;
                return true;
            }

            public final int hashCode() {
                return 1790010151;
            }

            public final String toString() {
                return "ImageCountOutOfLimit";
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class c extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final c f13564a = new c();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return 792478033;
            }

            public final String toString() {
                return "ImageFormatNotSupport";
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class d extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final d f13565a = new d();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            public final int hashCode() {
                return -1503277272;
            }

            public final String toString() {
                return "OliveDurationOutOfLimit";
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class e extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final e f13566a = new e();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return true;
            }

            public final int hashCode() {
                return -1790925242;
            }

            public final String toString() {
                return IndexProtocol.ERROR_MSG_SUCCESS;
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ Context $context;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ nrj $it;
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ ArrayList<fue> $pathList;
        final /* synthetic */ BottomMenuHelper $this_run;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ Ref.IntRef $imageCount;
            final /* synthetic */ nrj $it;
            final /* synthetic */ Lifecycle $lifecycle;
            final /* synthetic */ ArrayList<fue> $pathList;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ BottomMenuHelper $this_run;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ Ref.IntRef $videoCount;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$b0$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0651a extends Lambda implements Function0<Unit> {
                final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
                final /* synthetic */ Lifecycle $lifecycle;
                final /* synthetic */ ArrayList<fue> $pathList;
                final /* synthetic */ BottomMenuHelper $this_run;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0651a(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, ArrayList<fue> arrayList, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                    super(0);
                    this.$this_run = bottomMenuHelper;
                    this.$lifecycle = lifecycle;
                    this.$pathList = arrayList;
                    this.$trackCallerEntry = trackCallerEntry;
                    this.$callbackWrapper = lifecycleCallbackWrapper;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    BottomMenuHelper bottomMenuHelper = this.$this_run;
                    Lifecycle lifecycle = this.$lifecycle;
                    ArrayList<fue> arrayList = this.$pathList;
                    TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                    LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.getClass();
                    bottomMenuHelper.X(new ab2(bottomMenuHelper, arrayList), new bb2(bottomMenuHelper));
                    if (lifecycleCallbackWrapper != null) {
                        lifecycleCallbackWrapper.b(null, 1);
                    }
                    bottomMenuHelper.y(lifecycle, arrayList, 50, trackCallerEntry, new z92(bottomMenuHelper, arrayList, new w(lifecycleCallbackWrapper)));
                }
            }

            /* compiled from: BottomMenuHelper.kt */
            /* loaded from: classes8.dex */
            public static final class b extends Lambda implements Function1<Bundle, Unit> {
                final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
                final /* synthetic */ Ref.IntRef $imageCount;
                final /* synthetic */ Lifecycle $lifecycle;
                final /* synthetic */ ArrayList<fue> $pathList;
                final /* synthetic */ BottomMenuHelper $this_run;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;
                final /* synthetic */ Ref.IntRef $videoCount;

                /* compiled from: BottomMenuHelper.kt */
                /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$b0$a$b$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public static final class C0652a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
                    final /* synthetic */ Ref.IntRef $imageCount;
                    final /* synthetic */ Lifecycle $lifecycle;
                    final /* synthetic */ ArrayList<fue> $pathList;
                    final /* synthetic */ BottomMenuHelper $this_run;
                    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
                    final /* synthetic */ Ref.IntRef $videoCount;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0652a(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, ArrayList<fue> arrayList, Ref.IntRef intRef, Ref.IntRef intRef2, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                        super(0);
                        this.$this_run = bottomMenuHelper;
                        this.$lifecycle = lifecycle;
                        this.$pathList = arrayList;
                        this.$imageCount = intRef;
                        this.$videoCount = intRef2;
                        this.$trackCallerEntry = trackCallerEntry;
                        this.$callbackWrapper = lifecycleCallbackWrapper;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        BottomMenuHelper.f(this.$this_run, this.$lifecycle, this.$pathList, this.$imageCount.element, this.$videoCount.element, this.$trackCallerEntry, this.$callbackWrapper);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref.IntRef intRef, Ref.IntRef intRef2, BottomMenuHelper bottomMenuHelper, ArrayList<fue> arrayList, Lifecycle lifecycle, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
                    super(1);
                    this.$imageCount = intRef;
                    this.$videoCount = intRef2;
                    this.$this_run = bottomMenuHelper;
                    this.$pathList = arrayList;
                    this.$lifecycle = lifecycle;
                    this.$trackCallerEntry = trackCallerEntry;
                    this.$callbackWrapper = lifecycleCallbackWrapper;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                    invoke(bundle);
                    return Unit.INSTANCE;
                }

                public final void invoke(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    this.$imageCount.element = bundle.getInt("key_image_count", 0);
                    this.$videoCount.element = bundle.getInt("key_video_count", 0);
                    BottomMenuHelper bottomMenuHelper = this.$this_run;
                    ArrayList<fue> arrayList = this.$pathList;
                    Lifecycle lifecycle = this.$lifecycle;
                    C0652a aVar = new C0652a(bottomMenuHelper, lifecycle, arrayList, this.$imageCount, this.$videoCount, this.$trackCallerEntry, this.$callbackWrapper);
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.f0(arrayList, lifecycle, aVar);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ArrayList<fue> arrayList, Set<fue> set, BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, nrj nrj, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper, Ref.IntRef intRef, Ref.IntRef intRef2) {
                super(0);
                this.$pathList = arrayList;
                this.$set = set;
                this.$this_run = bottomMenuHelper;
                this.$lifecycle = lifecycle;
                this.$it = nrj;
                this.$trackCallerEntry = trackCallerEntry;
                this.$callbackWrapper = lifecycleCallbackWrapper;
                this.$imageCount = intRef;
                this.$videoCount = intRef2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$pathList.addAll(this.$set);
                BottomMenuHelper bottomMenuHelper = this.$this_run;
                ArrayList<fue> arrayList = this.$pathList;
                Lazy<Integer> lazy = BottomMenuHelper.o;
                bottomMenuHelper.getClass();
                if (BottomMenuHelper.M(arrayList)) {
                    BottomMenuHelper bottomMenuHelper2 = this.$this_run;
                    ArrayList<fue> arrayList2 = this.$pathList;
                    Lifecycle lifecycle = this.$lifecycle;
                    bottomMenuHelper2.f0(arrayList2, lifecycle, new C0651a(bottomMenuHelper2, lifecycle, arrayList2, this.$trackCallerEntry, this.$callbackWrapper));
                    return;
                }
                this.$it.getSelectedItemImageAndVideoCount(new b(this.$imageCount, this.$videoCount, this.$this_run, this.$pathList, this.$lifecycle, this.$trackCallerEntry, this.$callbackWrapper));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(BottomMenuHelper bottomMenuHelper, Context context, ArrayList<fue> arrayList, Lifecycle lifecycle, nrj nrj, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper, Ref.IntRef intRef, Ref.IntRef intRef2) {
            super(1);
            this.$this_run = bottomMenuHelper;
            this.$context = context;
            this.$pathList = arrayList;
            this.$lifecycle = lifecycle;
            this.$it = nrj;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            BottomMenuHelper bottomMenuHelper = this.$this_run;
            mdi mdi = bottomMenuHelper.m;
            Context context = this.$context;
            a aVar = new a(this.$pathList, set, bottomMenuHelper, this.$lifecycle, this.$it, this.$trackCallerEntry, this.$callbackWrapper, this.$imageCount, this.$videoCount);
            mdi.getClass();
            mdi.b(context, set, aVar);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("collage_support_edit_max_olive_duration", 0));
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "tryShowCommonSafeBoxConfirmDialog isSafeBoxNotRemindAgain";
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_quick_photo_delete", false, 6));
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onConfirmAction;
        final /* synthetic */ List<fue> $pathList;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ joj $this_apply;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BottomMenuHelper bottomMenuHelper, joj joj) {
                super(0);
                this.this$0 = bottomMenuHelper;
                this.$this_apply = joj;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                nxc nxc = this.this$0.e;
                if (nxc != null) {
                    nxc.a();
                }
                this.$this_apply.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(BottomMenuHelper bottomMenuHelper, List<fue> list, Function0<Unit> function0) {
            super(0);
            this.this$0 = bottomMenuHelper;
            this.$pathList = list;
            this.$onConfirmAction = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(BottomMenuHelper bottomMenuHelper, Function0 function0, int i, boolean z) {
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            Intrinsics.checkNotNullParameter(bottomMenuHelper, "this$0");
            Intrinsics.checkNotNullParameter(function0, "$onConfirmAction");
            if (i == -2) {
                nxc nxc = bottomMenuHelper.e;
                if (nxc != null) {
                    nxc.a();
                }
            } else if (i == -1) {
                boolean z2 = q9j.f8880a;
                Context context = zt4.f13129a;
                th = 0;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = th;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(yla.class);
                } else {
                    autoCloseable = th;
                }
                yla yla = (yla) autoCloseable;
                if (yla != null) {
                    try {
                        yla.P2(z);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th);
                        }
                    }
                }
                function0.invoke();
            }
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$1(BottomMenuHelper bottomMenuHelper, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(bottomMenuHelper, "this$0");
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            nxc nxc = bottomMenuHelper.e;
            if (nxc != null) {
                nxc.a();
            }
            dialogInterface.dismiss();
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseActivity baseActivity;
            int i;
            int i2;
            WeakReference<BaseActivity> weakReference = this.this$0.f13559a;
            if (weakReference != null && (baseActivity = weakReference.get()) != null) {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                List<fue> list = this.$pathList;
                bottomMenuHelper.getClass();
                boolean M = BottomMenuHelper.M(list);
                if (M) {
                    i = R$plurals.base_encrypt_folder_confirm_title;
                } else {
                    i = R$plurals.base_encrypt_confirm_title;
                }
                if (M) {
                    i2 = R$string.base_encrypt_filder_confirm_content;
                } else {
                    i2 = R$string.base_encrypt_confirm_content;
                }
                joj.a aVar = new joj.a(baseActivity, R$style.COUIAlertDialog_Security);
                COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = aVar.e;
                cOUISecurityAlertDialogBuilder.setMessage(i2);
                cOUISecurityAlertDialogBuilder.setHasCheckBox(true);
                cOUISecurityAlertDialogBuilder.setNegativeString(R$string.common_cancel);
                cOUISecurityAlertDialogBuilder.setPositiveString(R$string.common_confirm);
                db2 db2 = new db2(this.this$0, this.$onConfirmAction);
                Intrinsics.checkNotNullParameter(db2, "listener");
                cOUISecurityAlertDialogBuilder.setOnSelectedListener(db2);
                aVar.e(false);
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                aVar.j(context.getResources().getQuantityString(i, this.$pathList.size(), Integer.valueOf(this.$pathList.size())));
                aVar.h(new eb2(this.this$0));
                joj joj = (joj) aVar.a();
                joj.k();
                bi5.a(joj.b, new a(this.this$0, joj));
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e {
        public static void a(Context context, ImageView imageView) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Drawable drawable = context.getDrawable(R$drawable.base_loading_view);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Resources resources = context.getResources();
            int i = R$dimen.coui_selected_background_horizontal_padding;
            layoutParams.height = resources.getDimensionPixelSize(i);
            layoutParams.width = context.getResources().getDimensionPixelSize(i);
            imageView.setImageDrawable(drawable);
            imageView.setVisibility(0);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function0<Unit> {
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(BottomMenuHelper bottomMenuHelper) {
            super(0);
            this.this$0 = bottomMenuHelper;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.G(3, "BottomMenuHelper", "tryShowCommonSafeBoxConfirmDialog can not show");
            nxc nxc = this.this$0.e;
            if (nxc != null) {
                nxc.a();
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public final class f implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnCancelListener {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<? super Integer, Unit> f13567a;
        public final /* synthetic */ BottomMenuHelper b;

        public f(Function1 function1, BottomMenuHelper bottomMenuHelper) {
            Intrinsics.checkNotNullParameter(function1, "resultCallback");
            this.b = bottomMenuHelper;
            this.f13567a = function1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Function1<? super Integer, Unit> function1 = this.f13567a;
            if (function1 != null) {
                function1.invoke(-2);
            }
            CountDownTimer countDownTimer = this.b.l;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
            Function1<? super Integer, Unit> function1 = this.f13567a;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
            BottomMenuHelper bottomMenuHelper = this.b;
            bottomMenuHelper.g = null;
            bottomMenuHelper.i = null;
            CountDownTimer countDownTimer = bottomMenuHelper.l;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public interface g {
        void a(lcg.a aVar);

        void cancel();
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public interface h {
        void a(List list);

        void b();
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class j {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13568a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[GifSynthesisSpecificationChecker.ResultCode.values().length];
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_NOT_ENOUGH_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_COUNT_INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_IMG_NUMBER_NOT_ENOUGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_HAS_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_PIXEL_INVALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_FORMAT_INVALID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f13568a = iArr;
            int[] iArr2 = new int[MoveAlbumAction$OperationType.values().length];
            try {
                iArr2[MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MoveAlbumAction$OperationType.MOVE_OUT_SHORTCUT_ALBUMSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[MoveAlbumAction$OperationType.MOVE_IN_SHORTCUT_ALBUM_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            b = iArr2;
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ String $actionId;
        final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ String $confirmMsg;
        final /* synthetic */ String $hint;
        final /* synthetic */ String $title;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ String $actionId;
            final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TrackCallerEntry trackCallerEntry, String str, Set<fue> set, LifecycleCallbackWrapper lifecycleCallbackWrapper, BottomMenuHelper bottomMenuHelper) {
                super(1);
                this.$trackCallerEntry = trackCallerEntry;
                this.$actionId = str;
                this.$set = set;
                this.$callbackWrapper = lifecycleCallbackWrapper;
                this.this$0 = bottomMenuHelper;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
                String str = Intrinsics.areEqual(this.$actionId, "action_merge_person_pet_album") ? TrackHelper.VALUE_SOURCE_MESSENGER_2 : "14";
                String currentAlbumName = this.$trackCallerEntry.getCurrentAlbumName();
                String path = this.$trackCallerEntry.getPath();
                List list = CollectionsKt.toList(this.$set);
                int i2 = 1;
                if (i != -3) {
                    i2 = 2;
                }
                fn0.g(null, null, str, currentAlbumName, path, albumsActionCurrentPage, null, null, null, Integer.valueOf(i2), list, 2951);
                if (i != -3) {
                    LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                    if (lifecycleCallbackWrapper != null) {
                        lifecycleCallbackWrapper.b(null, 3);
                    }
                } else if (Intrinsics.areEqual(this.$actionId, "action_merge_person_pet_album")) {
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    List<fue> list2 = CollectionsKt.toList(this.$set);
                    TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                    LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.getClass();
                    kg8.c("BottomMenuHelper", 3, new u(list2));
                    if (list2.size() > 1) {
                        bottomMenuHelper.e0(R$string.base_merging, list2.size(), 0);
                    }
                    if (lifecycleCallbackWrapper2 != null) {
                        lifecycleCallbackWrapper2.b(list2, 1);
                    }
                    eyc eyc = new eyc();
                    Intrinsics.checkNotNullParameter(list2, "paths");
                    eyc.e = list2;
                    eyc.d = false;
                    eyc.f8198a = trackCallerEntry;
                    jxc.f(6, eyc.a(), new v(bottomMenuHelper, lifecycleCallbackWrapper2, list2), 8);
                } else if (Intrinsics.areEqual(this.$actionId, "action_remove_person_pet_album")) {
                    BottomMenuHelper bottomMenuHelper2 = this.this$0;
                    List<fue> list3 = CollectionsKt.toList(this.$set);
                    TrackCallerEntry trackCallerEntry2 = this.$trackCallerEntry;
                    LifecycleCallbackWrapper lifecycleCallbackWrapper3 = this.$callbackWrapper;
                    Lazy<Integer> lazy2 = BottomMenuHelper.o;
                    bottomMenuHelper2.getClass();
                    if (!list3.isEmpty()) {
                        bottomMenuHelper2.e0(R$string.base_hiding, list3.size(), 0);
                    }
                    if (lifecycleCallbackWrapper3 != null) {
                        lifecycleCallbackWrapper3.b(list3, 1);
                    }
                    rkk rkk = new rkk();
                    Intrinsics.checkNotNullParameter(list3, "paths");
                    rkk.e = list3;
                    rkk.d = false;
                    rkk.f8198a = trackCallerEntry2;
                    jxc.f(7, rkk.a(), new c0(bottomMenuHelper2, lifecycleCallbackWrapper3, list3), 8);
                    fn0.h(null, "", null, null, null, null, 61);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BottomMenuHelper bottomMenuHelper, String str, String str2, String str3, String str4, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$confirmMsg = str;
            this.$hint = str2;
            this.$title = str3;
            this.$actionId = str4;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            BottomMenuHelper bottomMenuHelper = this.this$0;
            String str = this.$confirmMsg;
            String str2 = this.$hint;
            String str3 = this.$title;
            String str4 = this.$actionId;
            BottomMenuHelper.a0(bottomMenuHelper, str, str2, str3, str4, new a(this.$trackCallerEntry, str4, set, this.$callbackWrapper, bottomMenuHelper), 8);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ fue $albumPath;
        final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ boolean $isFromTimeline;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
            final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
            final /* synthetic */ ArrayList<fue> $paths;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ BottomMenuHelper this$0;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$l$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0653a extends Lambda implements Function1<Bundle, Unit> {
                final /* synthetic */ Map<String, Object> $resultMap;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0653a(TrackCallerEntry trackCallerEntry, Map<String, ? extends Object> map) {
                    super(1);
                    this.$trackCallerEntry = trackCallerEntry;
                    this.$resultMap = map;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                    invoke(bundle);
                    return Unit.INSTANCE;
                }

                public final void invoke(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
                    String valueOf = String.valueOf(bundle.getInt("key_image_count", 0));
                    String valueOf2 = String.valueOf(bundle.getInt("key_video_count", 0));
                    String currentAlbumName = this.$trackCallerEntry.getCurrentAlbumName();
                    String path = this.$trackCallerEntry.getPath();
                    Map<String, Object> map = this.$resultMap;
                    fn0.g(null, String.valueOf(map != null ? map.get("album_name") : null), "3", currentAlbumName, path, albumsActionCurrentPage, valueOf2, valueOf, null, 1, null, 6659);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(LifecycleCallbackWrapper lifecycleCallbackWrapper, ArrayList<fue> arrayList, BottomMenuHelper bottomMenuHelper, TrackCallerEntry trackCallerEntry) {
                super(2);
                this.$callbackWrapper = lifecycleCallbackWrapper;
                this.$paths = arrayList;
                this.this$0 = bottomMenuHelper;
                this.$trackCallerEntry = trackCallerEntry;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                invoke(str, map);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, Map<String, ? extends Object> map) {
                WeakReference<nrj> weakReference;
                nrj nrj;
                nrj nrj2;
                Intrinsics.checkNotNullParameter(str, "result");
                if (Intrinsics.areEqual(str, "result_cancel")) {
                    LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                    if (lifecycleCallbackWrapper != null) {
                        lifecycleCallbackWrapper.b(this.$paths, 3);
                        return;
                    }
                    return;
                }
                WeakReference<nrj> weakReference2 = this.this$0.b;
                if (!(weakReference2 == null || (nrj2 = weakReference2.get()) == null)) {
                    nrj2.exitSelectionMode();
                }
                if (!(!Intrinsics.areEqual(str, "result_success") || (weakReference = this.this$0.b) == null || (nrj = weakReference.get()) == null)) {
                    nrj.getSelectedItemImageAndVideoCount(new C0653a(this.$trackCallerEntry, map));
                }
                LifecycleCallbackWrapper lifecycleCallbackWrapper2 = this.$callbackWrapper;
                if (lifecycleCallbackWrapper2 != null) {
                    lifecycleCallbackWrapper2.b(this.$paths, 2);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BottomMenuHelper bottomMenuHelper, boolean z, BaseFragment baseFragment, fue fue, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$isFromTimeline = z;
            this.$fragment = baseFragment;
            this.$albumPath = fue;
            this.$trackCallerEntry = trackCallerEntry;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(set, "set");
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null && nrj.getSelectedItems() != null) {
                boolean z = this.$isFromTimeline;
                BaseFragment baseFragment = this.$fragment;
                fue fue = this.$albumPath;
                TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
                BottomMenuHelper bottomMenuHelper = this.this$0;
                ArrayList arrayList = new ArrayList(set);
                int c = z1n.c(arrayList);
                g9d g9d = new g9d();
                Intrinsics.checkNotNullParameter(arrayList, "paths");
                g9d.d = arrayList;
                g9d.h = z;
                g9d.e(baseFragment);
                g9d.g = c;
                String fue2 = fue.toString();
                Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                Intrinsics.checkNotNullParameter(fue2, "albumSetPath");
                g9d.f = fue2;
                g9d.f8198a = trackCallerEntry;
                g9d.d(baseFragment.getLifecycle());
                jxc.f(25, g9d.a(), new a(lifecycleCallbackWrapper, arrayList, bottomMenuHelper, trackCallerEntry), 8);
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        public static final m INSTANCE = new m();

        public m() {
            super(2);
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "result");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ int $albumSetType;
        final /* synthetic */ long $groupId;
        final /* synthetic */ Ref.IntRef $imageCount;
        final /* synthetic */ Resources $resource;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ Ref.IntRef $videoCount;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ int $albumSetType;
            final /* synthetic */ long $groupId;
            final /* synthetic */ Ref.IntRef $imageCount;
            final /* synthetic */ Resources $resource;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ Ref.IntRef $videoCount;
            final /* synthetic */ BottomMenuHelper this$0;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$n$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0654a extends Lambda implements Function1<Integer, Unit> {
                final /* synthetic */ int $albumSetType;
                final /* synthetic */ long $groupId;
                final /* synthetic */ Ref.IntRef $imageCount;
                final /* synthetic */ Set<fue> $set;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;
                final /* synthetic */ Ref.IntRef $videoCount;
                final /* synthetic */ BottomMenuHelper this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0654a(TrackCallerEntry trackCallerEntry, Ref.IntRef intRef, Ref.IntRef intRef2, BottomMenuHelper bottomMenuHelper, Set<fue> set, long j, int i) {
                    super(1);
                    this.$trackCallerEntry = trackCallerEntry;
                    this.$imageCount = intRef;
                    this.$videoCount = intRef2;
                    this.this$0 = bottomMenuHelper;
                    this.$set = set;
                    this.$groupId = j;
                    this.$albumSetType = i;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
                    String valueOf = String.valueOf(this.$imageCount.element);
                    fn0.g(null, null, "16", this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), albumsActionCurrentPage, String.valueOf(this.$videoCount.element), valueOf, null, Integer.valueOf(i == -3 ? 1 : 2), null, 6663);
                    if (i == -3) {
                        BottomMenuHelper bottomMenuHelper = this.this$0;
                        List<fue> list = CollectionsKt.toList(this.$set);
                        long j = this.$groupId;
                        TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                        int i2 = this.$albumSetType;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper.G(list, j, trackCallerEntry, i2, ja2.INSTANCE);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref.IntRef intRef, Ref.IntRef intRef2, Resources resources, BottomMenuHelper bottomMenuHelper, TrackCallerEntry trackCallerEntry, Set<fue> set, long j, int i) {
                super(1);
                this.$imageCount = intRef;
                this.$videoCount = intRef2;
                this.$resource = resources;
                this.this$0 = bottomMenuHelper;
                this.$trackCallerEntry = trackCallerEntry;
                this.$set = set;
                this.$groupId = j;
                this.$albumSetType = i;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                String quantityString;
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                this.$imageCount.element = bundle.getInt("key_image_count", 0);
                this.$videoCount.element = bundle.getInt("key_video_count", 0);
                int i = this.$imageCount.element;
                if (i == 0) {
                    Resources resources = this.$resource;
                    int i2 = R$plurals.base_characters_move_selection_video;
                    int i3 = this.$videoCount.element;
                    quantityString = resources.getQuantityString(i2, i3, Integer.valueOf(i3));
                } else {
                    int i4 = this.$videoCount.element;
                    if (i4 == 0) {
                        quantityString = this.$resource.getQuantityString(R$plurals.base_characters_merge_selection_photo, i, Integer.valueOf(i));
                    } else {
                        int i5 = i + i4;
                        quantityString = this.$resource.getQuantityString(R$plurals.base_characters_move_selection_project, i5, Integer.valueOf(i5));
                    }
                }
                Intrinsics.checkNotNull(quantityString);
                BottomMenuHelper bottomMenuHelper = this.this$0;
                String string = this.$resource.getString(R$string.base_side_pane_remove);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                BottomMenuHelper.a0(bottomMenuHelper, string, null, quantityString, "action_not_this_person", new C0654a(this.$trackCallerEntry, this.$imageCount, this.$videoCount, this.this$0, this.$set, this.$groupId, this.$albumSetType), 10);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BottomMenuHelper bottomMenuHelper, Ref.IntRef intRef, Ref.IntRef intRef2, Resources resources, TrackCallerEntry trackCallerEntry, long j, int i) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$imageCount = intRef;
            this.$videoCount = intRef2;
            this.$resource = resources;
            this.$trackCallerEntry = trackCallerEntry;
            this.$groupId = j;
            this.$albumSetType = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(set, "set");
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null) {
                nrj.getSelectedItemImageAndVideoCount(new a(this.$imageCount, this.$videoCount, this.$resource, this.this$0, this.$trackCallerEntry, set, this.$groupId, this.$albumSetType));
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ BottomMenuHelper $this_run;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BottomMenuHelper bottomMenuHelper, FragmentActivity fragmentActivity, TrackCallerEntry trackCallerEntry) {
            super(1);
            this.$this_run = bottomMenuHelper;
            this.$activity = fragmentActivity;
            this.$trackCallerEntry = trackCallerEntry;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "set");
            List<fue> list = CollectionsKt.toList(set);
            if (list.size() > 1) {
                BottomMenuHelper bottomMenuHelper = this.$this_run;
                int i = R$string.base_importing;
                int size = list.size();
                Lazy<Integer> lazy = BottomMenuHelper.o;
                bottomMenuHelper.e0(i, size, 0);
            }
            BottomMenuHelper bottomMenuHelper2 = this.$this_run;
            FragmentActivity fragmentActivity = this.$activity;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            Lazy<Integer> lazy2 = BottomMenuHelper.o;
            bottomMenuHelper2.K(list, fragmentActivity, trackCallerEntry);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ Function1<b, Unit> $checkFailureCallback;
        final /* synthetic */ String $currentPage;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ boolean $liveCollage;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function1<b, Unit> $checkFailureCallback;
            final /* synthetic */ String $currentPage;
            final /* synthetic */ BaseFragment $fragment;
            final /* synthetic */ boolean $liveCollage;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ BottomMenuHelper this$0;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$p$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0655a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
                final /* synthetic */ Function1<b, Unit> $checkFailureCallback;
                final /* synthetic */ BottomMenuHelper this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0655a(Function1<? super b, Unit> function1, BottomMenuHelper bottomMenuHelper) {
                    super(2);
                    this.$checkFailureCallback = function1;
                    this.this$0 = bottomMenuHelper;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                    invoke(str, map);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Map<String, ? extends Object> map) {
                    nrj nrj;
                    Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                    if (Intrinsics.areEqual(str, "result_error_not_support_ratio")) {
                        this.$checkFailureCallback.invoke(b.c.f13564a);
                        return;
                    }
                    WeakReference<nrj> weakReference = this.this$0.b;
                    if (weakReference != null && (nrj = weakReference.get()) != null) {
                        nrj.exitSelectionMode();
                    }
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, Set<fue> set, String str, boolean z, TrackCallerEntry trackCallerEntry, Function1<? super b, Unit> function1) {
                super(0);
                this.this$0 = bottomMenuHelper;
                this.$fragment = baseFragment;
                this.$set = set;
                this.$currentPage = str;
                this.$liveCollage = z;
                this.$trackCallerEntry = trackCallerEntry;
                this.$checkFailureCallback = function1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                BottomMenuHelper.g(bottomMenuHelper, this.$fragment, this.$set, this.$currentPage, this.$liveCollage, this.$trackCallerEntry, new C0655a(this.$checkFailureCallback, bottomMenuHelper));
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$b, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, String str, boolean z, TrackCallerEntry trackCallerEntry, Function1<? super b, Unit> function1) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$fragment = baseFragment;
            this.$currentPage = str;
            this.$liveCollage = z;
            this.$trackCallerEntry = trackCallerEntry;
            this.$checkFailureCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            nrj nrj;
            Set<fue> selectedItems;
            Intrinsics.checkNotNullParameter(set, "set");
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null && (selectedItems = nrj.getSelectedItems()) != null) {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                BaseFragment baseFragment = this.$fragment;
                String str = this.$currentPage;
                boolean z = this.$liveCollage;
                TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                Function1<b, Unit> function1 = this.$checkFailureCallback;
                mdi mdi = bottomMenuHelper.m;
                Context context = baseFragment.getContext();
                a aVar = new a(bottomMenuHelper, baseFragment, set, str, z, trackCallerEntry, function1);
                mdi.getClass();
                mdi.b(context, selectedItems, aVar);
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ LifecycleCallbackWrapper $callbackWrapper;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(BottomMenuHelper bottomMenuHelper, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
            super(2);
            this.this$0 = bottomMenuHelper;
            this.$callbackWrapper = lifecycleCallbackWrapper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            WeakReference<nrj> weakReference = this.this$0.b;
            if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                nrj.exitSelectionMode();
            }
            LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
            if (lifecycleCallbackWrapper != null) {
                lifecycleCallbackWrapper.b(null, 2);
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Integer, Unit> $clickCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Function1<? super Integer, Unit> function1) {
            super(0);
            this.$clickCallback = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$clickCallback.invoke(-3);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Integer, Unit> $clickCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(Function1<? super Integer, Unit> function1) {
            super(0);
            this.$clickCallback = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$clickCallback.invoke(-2);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<g, Unit> {
        final /* synthetic */ Function1<Integer, Unit> $clickCallback;
        final /* synthetic */ String $confirmMsg;
        final /* synthetic */ String $hint;
        final /* synthetic */ Function1<g, Unit> $showCallback;
        final /* synthetic */ String $title;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ Function1<Integer, Unit> $clickCallback;
            final /* synthetic */ String $confirmMsg;
            final /* synthetic */ String $hint;
            final /* synthetic */ g $it;
            final /* synthetic */ Function1<g, Unit> $showCallback;
            final /* synthetic */ String $title;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
            /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$g, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(g gVar, BottomMenuHelper bottomMenuHelper, String str, String str2, String str3, Function1<? super Integer, Unit> function1, Function1<? super g, Unit> function12) {
                super(0);
                this.$it = gVar;
                this.this$0 = bottomMenuHelper;
                this.$title = str;
                this.$hint = str2;
                this.$confirmMsg = str3;
                this.$clickCallback = function1;
                this.$showCallback = function12;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                g gVar = this.$it;
                if (gVar == null) {
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    String str = this.$title;
                    String str2 = this.$hint;
                    String str3 = this.$confirmMsg;
                    Function1<Integer, Unit> function1 = this.$clickCallback;
                    Function1<g, Unit> function12 = this.$showCallback;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.b0(str, str2, str3, function1, function12);
                    return;
                }
                Function1<g, Unit> function13 = this.$showCallback;
                if (function13 != null) {
                    function13.invoke(gVar);
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.helper.BottomMenuHelper$g, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(BottomMenuHelper bottomMenuHelper, String str, String str2, String str3, Function1<? super Integer, Unit> function1, Function1<? super g, Unit> function12) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$title = str;
            this.$hint = str2;
            this.$confirmMsg = str3;
            this.$clickCallback = function1;
            this.$showCallback = function12;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(g gVar) {
            invoke(gVar);
            return Unit.INSTANCE;
        }

        public final void invoke(g gVar) {
            fw4.b(y41.f12395a, new a(gVar, this.this$0, this.$title, this.$hint, this.$confirmMsg, this.$clickCallback, this.$showCallback));
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function2<Boolean, String, Unit> $actionCallback;
        final /* synthetic */ shc $it;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.BottomMenuHelper$doRenameAlbumAction$1$1$1", f = "BottomMenuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BottomMenuHelper bottomMenuHelper, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = bottomMenuHelper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                nrj nrj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    WeakReference<nrj> weakReference = this.this$0.b;
                    if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                        nrj.exitSelectionMode();
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: BottomMenuHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.BottomMenuHelper$doRenameAlbumAction$1$1$2", f = "BottomMenuHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ shc $it;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(shc shc, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$it = shc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    e01.c().V(this.$it);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(shc shc, Function2<? super Boolean, ? super String, Unit> function2, BottomMenuHelper bottomMenuHelper) {
            super(2);
            this.$it = shc;
            this.$actionCallback = function2;
            this.this$0 = bottomMenuHelper;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(str, "result");
            String str2 = this.$it.U() ? "user_create_album" : "other";
            int hashCode = str.hashCode();
            if (hashCode != -1962196511) {
                if (hashCode != -1232242468) {
                    if (hashCode == -117465201 && str.equals("result_error_no_data")) {
                        Function2<Boolean, String, Unit> function2 = this.$actionCallback;
                        if (function2 != null) {
                            function2.invoke(Boolean.FALSE, null);
                        }
                        kg8.l("BottomMenuHelper", 3, "doRenameAlbumAction, rename album action param no data", null);
                    }
                } else if (str.equals("result_cancel")) {
                    Function2<Boolean, String, Unit> function22 = this.$actionCallback;
                    if (function22 != null) {
                        function22.invoke(Boolean.FALSE, null);
                    }
                    fn0.a("2006002021", new qn0(str2, TrackHelper.KEY_CANCEL));
                }
            } else if (str.equals("result_success")) {
                shc shc = this.$it;
                Object obj = map != null ? map.get("album_name") : null;
                shc.c0(obj instanceof String ? (String) obj : null);
                Function2<Boolean, String, Unit> function23 = this.$actionCallback;
                if (function23 != null) {
                    function23.invoke(Boolean.TRUE, this.$it.t());
                }
                y41 y41 = y41.f12395a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, null), 2, null);
                fn0.a("2006002021", new qn0(str2, "save"));
                BuildersKt.launch(y41, Dispatchers.getIO(), CoroutineStart.DEFAULT, new b(this.$it, null));
            }
            this.this$0.j = null;
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ fue $focusPath;
        final /* synthetic */ int $focusPosition;
        final /* synthetic */ Set<fue> $it;
        final /* synthetic */ Function1<Integer, Unit> $onCompleteCallback;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(BaseActivity baseActivity, Bundle bundle, fue fue, int i, Set<fue> set, Function1<? super Integer, Unit> function1, TrackCallerEntry trackCallerEntry) {
            super(0);
            this.$activity = baseActivity;
            this.$bundle = bundle;
            this.$focusPath = fue;
            this.$focusPosition = i;
            this.$it = set;
            this.$onCompleteCallback = function1;
            this.$trackCallerEntry = trackCallerEntry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.b("BottomMenuHelper", 3, "[doShareAction] is not quick");
            Lazy lazy = l7k.f6653a;
            BaseActivity baseActivity = this.$activity;
            Intrinsics.checkNotNull(baseActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            l7k.g(baseActivity, this.$bundle, this.$focusPath, this.$focusPosition, this.$it, this.$onCompleteCallback, this.$trackCallerEntry);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ String $currentPage;
        final /* synthetic */ BaseFragment $fragment;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ String $currentPage;
            final /* synthetic */ BaseFragment $fragment;
            final /* synthetic */ Set<fue> $set;
            final /* synthetic */ TrackCallerEntry $trackCallerEntry;
            final /* synthetic */ BottomMenuHelper this$0;

            /* compiled from: BottomMenuHelper.kt */
            /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$w$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0656a extends Lambda implements Function1<Bundle, Unit> {
                final /* synthetic */ String $currentPage;
                final /* synthetic */ BaseFragment $fragment;
                final /* synthetic */ Set<fue> $set;
                final /* synthetic */ TrackCallerEntry $trackCallerEntry;
                final /* synthetic */ BottomMenuHelper this$0;

                /* compiled from: BottomMenuHelper.kt */
                /* renamed from: com.oplus.gallery.business_lib.helper.BottomMenuHelper$w$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes8.dex */
                public /* synthetic */ class C0657a extends FunctionReferenceImpl implements Function2<String, Map<String, ? extends Object>, Unit> {
                    public C0657a(Object obj) {
                        super(2, obj, BottomMenuHelper.class, "onTrimClickResult", "onTrimClickResult(Ljava/lang/String;Ljava/util/Map;)V", 0);
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                        invoke(str, map);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(String str, Map<String, ? extends Object> map) {
                        WeakReference<nrj> weakReference;
                        nrj nrj;
                        Intrinsics.checkNotNullParameter(str, "p0");
                        BottomMenuHelper bottomMenuHelper = (BottomMenuHelper) this.receiver;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper.getClass();
                        kg8.b("BottomMenuHelper", 3, "onGifClick on complete: resultCode:" + str + "resultMap:" + map);
                        int hashCode = str.hashCode();
                        if (hashCode != -1962196511) {
                            Context context = null;
                            if (hashCode != 35438266) {
                                if (hashCode == 1098949822 && str.equals("unsupported_some")) {
                                    Object obj = map != null ? map.get("unsupported_num") : null;
                                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                                    int intValue = num != null ? num.intValue() : 0;
                                    Context context2 = zt4.f13129a;
                                    if (context2 != null) {
                                        context = context2;
                                    } else {
                                        Intrinsics.throwUninitializedPropertyAccessException("context");
                                    }
                                    kim.f(context.getResources().getQuantityString(R$plurals.common_trim_unsupported_some, intValue, Integer.valueOf(intValue)));
                                }
                            } else if (str.equals("unsupported_gif")) {
                                Context context3 = zt4.f13129a;
                                if (context3 != null) {
                                    context = context3;
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                }
                                kim.f(context.getResources().getString(R$string.common_trim_unsupported_gif));
                            }
                        } else if (str.equals("result_success") && (weakReference = bottomMenuHelper.b) != null && (nrj = weakReference.get()) != null) {
                            nrj.exitSelectionMode();
                        }
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0656a(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, Set<fue> set, String str, TrackCallerEntry trackCallerEntry) {
                    super(1);
                    this.this$0 = bottomMenuHelper;
                    this.$fragment = baseFragment;
                    this.$set = set;
                    this.$currentPage = str;
                    this.$trackCallerEntry = trackCallerEntry;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                    invoke(bundle);
                    return Unit.INSTANCE;
                }

                public final void invoke(Bundle bundle) {
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    boolean z = false;
                    int i = bundle.getInt("key_image_count", 0);
                    int i2 = bundle.getInt("key_video_count", 0);
                    BottomMenuHelper bottomMenuHelper = this.this$0;
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    bottomMenuHelper.getClass();
                    if (i + i2 > 50) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        String string = context.getResources().getString(R$string.base_select_max_count_limit_toast);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String format = String.format(string, Arrays.copyOf(new Object[]{50}, 1));
                        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                        kim.h(format);
                    } else {
                        z = true;
                    }
                    if (z) {
                        BottomMenuHelper bottomMenuHelper2 = this.this$0;
                        BaseFragment baseFragment = this.$fragment;
                        Set<fue> set = this.$set;
                        String str = this.$currentPage;
                        TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                        C0657a aVar = new C0657a(this.this$0);
                        bottomMenuHelper2.getClass();
                        p26 p26 = new p26();
                        List<fue> list = CollectionsKt.toList(set);
                        Intrinsics.checkNotNullParameter(list, "pathList");
                        p26.d = list;
                        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
                        p26.e = new WeakReference<>(baseFragment);
                        p26.f = str;
                        p26.f8198a = trackCallerEntry;
                        p26.d(baseFragment.getLifecycle());
                        bottomMenuHelper2.e = jxc.f(56, p26.a(), aVar, 8);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, Set<fue> set, String str, TrackCallerEntry trackCallerEntry) {
                super(0);
                this.this$0 = bottomMenuHelper;
                this.$fragment = baseFragment;
                this.$set = set;
                this.$currentPage = str;
                this.$trackCallerEntry = trackCallerEntry;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                nrj nrj;
                WeakReference<nrj> weakReference = this.this$0.b;
                if (weakReference != null && (nrj = weakReference.get()) != null) {
                    nrj.getSelectedItemImageAndVideoCount(new C0656a(this.this$0, this.$fragment, this.$set, this.$currentPage, this.$trackCallerEntry));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, String str, TrackCallerEntry trackCallerEntry) {
            super(1);
            this.this$0 = bottomMenuHelper;
            this.$fragment = baseFragment;
            this.$currentPage = str;
            this.$trackCallerEntry = trackCallerEntry;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            nrj nrj;
            Set<fue> selectedItems;
            Intrinsics.checkNotNullParameter(set, "set");
            WeakReference<nrj> weakReference = this.this$0.b;
            if (weakReference != null && (nrj = weakReference.get()) != null && (selectedItems = nrj.getSelectedItems()) != null) {
                BottomMenuHelper bottomMenuHelper = this.this$0;
                BaseFragment baseFragment = this.$fragment;
                String str = this.$currentPage;
                TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                mdi mdi = bottomMenuHelper.m;
                Context context = baseFragment.getContext();
                a aVar = new a(bottomMenuHelper, baseFragment, set, str, trackCallerEntry);
                mdi.getClass();
                mdi.b(context, selectedItems, aVar);
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ Function2<String, Map<String, ? extends Object>, Unit> $onCompleted;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(BottomMenuHelper bottomMenuHelper, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
            super(2);
            this.this$0 = bottomMenuHelper;
            this.$onCompleted = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            kg8.b("BottomMenuHelper", 3, "freeFaceFromGroup on complete: resultCode:" + str + "resultMap:" + map);
            this.this$0.U();
            WeakReference<nrj> weakReference = this.this$0.b;
            if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                nrj.exitSelectionMode();
            }
            if (Intrinsics.areEqual(str, "result_failed")) {
                kim.g(R$string.base_free_failed_desp);
            }
            this.$onCompleted.invoke(str, map);
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ WeakReference<FragmentActivity> $activityRef;
        final /* synthetic */ BottomMenuHelper this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(BottomMenuHelper bottomMenuHelper, WeakReference<FragmentActivity> weakReference, FragmentActivity fragmentActivity) {
            super(2);
            this.this$0 = bottomMenuHelper;
            this.$activityRef = weakReference;
            this.$activity = fragmentActivity;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
            invoke(str, map);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Map<String, ? extends Object> map) {
            nrj nrj;
            Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            kg8.b("BottomMenuHelper", 3, "doImportAction: resultCode:" + str + "resultMap:" + map);
            WeakReference<nrj> weakReference = this.this$0.b;
            if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                nrj.exitSelectionMode();
            }
            this.this$0.U();
            int hashCode = str.hashCode();
            Context context = null;
            if (hashCode != -1962196511) {
                if (hashCode != -1232242468) {
                    if (hashCode != -1146495329 || !str.equals("result_failed")) {
                        return;
                    }
                } else if (!str.equals("result_cancel")) {
                    return;
                }
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                kim.d(context.getString(R$string.base_import_fail));
            } else if (str.equals("result_success")) {
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                kim.d(context3.getString(R$string.base_import_complete));
                if (this.$activityRef.get() != null) {
                    FragmentActivity fragmentActivity = this.$activity;
                    Bundle bundle = new Bundle();
                    bundle.putString("key_id", t1l.i0.c(MediaSetUtils.b).toString());
                    Context context4 = zt4.f13129a;
                    if (context4 != null) {
                        context = context4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    bundle.putString("key_title", context.getString(R$string.model_folder_imported));
                    bundle.putString("key_model_type", "/Local/LocalAlbum");
                    new a7l.a((Object) fragmentActivity, bundle, new pkh("router://main/picture_extend_activity"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                }
            }
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<Boolean> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE));
        }
    }

    static {
        new e();
    }

    public BottomMenuHelper(BaseActivity baseActivity, nrj nrj) {
        this.f13559a = new WeakReference<>(baseActivity);
        this.b = new WeakReference<>(nrj);
    }

    public static void C(BottomMenuHelper bottomMenuHelper, Context context, Lifecycle lifecycle, fue fue, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper, int i2) {
        fue fue2;
        LifecycleCallbackWrapper lifecycleCallbackWrapper2;
        nrj nrj;
        if ((i2 & 4) != 0) {
            fue2 = null;
        } else {
            fue2 = fue;
        }
        if ((i2 & 16) != 0) {
            lifecycleCallbackWrapper2 = null;
        } else {
            lifecycleCallbackWrapper2 = lifecycleCallbackWrapper;
        }
        bottomMenuHelper.getClass();
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        WeakReference<BaseActivity> weakReference = bottomMenuHelper.f13559a;
        if (weakReference != null && weakReference.get() != null) {
            if (!bottomMenuHelper.N()) {
                kim.g(R$string.base_feature_is_disabled_tip);
            } else if (fue2 != null) {
                bottomMenuHelper.R(context, lifecycle, fue2, trackCallerEntry, lifecycleCallbackWrapper2);
            } else {
                WeakReference<nrj> weakReference2 = bottomMenuHelper.b;
                if (weakReference2 != null && (nrj = weakReference2.get()) != null) {
                    nrj.submitSelection(new r(bottomMenuHelper, lifecycle, context, fue2, trackCallerEntry, lifecycleCallbackWrapper2));
                }
            }
        }
    }

    public static void D(BottomMenuHelper bottomMenuHelper, String str, int i2, Bundle bundle, TrackCallerEntry trackCallerEntry, boolean z2, String str2, Integer num, LifecycleCallbackWrapper lifecycleCallbackWrapper, int i3) {
        int i4;
        Bundle bundle2;
        boolean z3;
        String str3;
        Integer num2;
        LifecycleCallbackWrapper lifecycleCallbackWrapper2;
        Resources resources;
        WeakReference<nrj> weakReference;
        nrj nrj;
        int i5;
        BaseActivity baseActivity;
        if ((i3 & 2) != 0) {
            i4 = 0;
        } else {
            i4 = i2;
        }
        if ((i3 & 4) != 0) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        if ((i3 & 32) != 0) {
            z3 = false;
        } else {
            z3 = z2;
        }
        if ((i3 & 64) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i3 & 256) != 0) {
            lifecycleCallbackWrapper2 = null;
        } else {
            lifecycleCallbackWrapper2 = lifecycleCallbackWrapper;
        }
        bottomMenuHelper.getClass();
        Intrinsics.checkNotNullParameter(str, "actionId");
        Intrinsics.checkNotNullParameter(bundle2, "specialCount");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        WeakReference<BaseActivity> weakReference2 = bottomMenuHelper.f13559a;
        if (weakReference2 == null || (baseActivity = weakReference2.get()) == null) {
            resources = null;
        } else {
            resources = baseActivity.getResources();
        }
        if (resources != null && (weakReference = bottomMenuHelper.b) != null && (nrj = weakReference.get()) != null) {
            if (Intrinsics.areEqual(str, "action_delete_all")) {
                i5 = i4;
            } else {
                i5 = nrj.getSelectedItemCount();
            }
            nrj nrj2 = weakReference.get();
            if (nrj2 != null) {
                nrj2.submitSelection(new o(bottomMenuHelper, str, intRef, bundle2, intRef2, booleanRef, i5, i4, resources, str3, num2, z3, trackCallerEntry, lifecycleCallbackWrapper2));
            }
        }
    }

    public static boolean M(List list) {
        if (!(!list.isEmpty()) || !(((fue) list.get(0)).f() instanceof shc)) {
            return false;
        }
        return true;
    }

    public static void W(List list, String str, TrackCallerEntry trackCallerEntry, Function0 function0) {
        Intrinsics.checkNotNullParameter(list, "itemPathList");
        Intrinsics.checkNotNullParameter(str, "displayListId");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        hqi hqi = new hqi();
        Intrinsics.checkNotNullParameter(list, "pathList");
        hqi.d = list;
        Intrinsics.checkNotNullParameter(str, "displayListId");
        hqi.e = str;
        hqi.f8198a = trackCallerEntry;
        jxc.f(36, hqi.a(), new ta2(function0), 8);
    }

    public static void Y(int i2, boolean z2, BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "navigationBar");
        MenuItem findItem = bottomNavigationView.getMenu().findItem(i2);
        if (findItem != null && findItem.isEnabled() != z2) {
            findItem.setEnabled(z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.gallery.business_lib.helper.BottomMenuHelper r5, java.lang.String r6) {
        /*
            r5.getClass()
            int r0 = r6.hashCode()
            java.lang.ref.WeakReference<com.oplus.gallery.basebiz.uikit.activity.BaseActivity> r5 = r5.f13559a
            r1 = 4
            r2 = 0
            java.lang.Class<com.oplus.aiunit.vision.yla> r3 = com.oplus.aiunit.vision.yla.class
            r4 = 0
            switch(r0) {
                case -1973462346: goto L_0x007a;
                case -1420225670: goto L_0x0027;
                case -832831094: goto L_0x001d;
                case 1323263036: goto L_0x0013;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x00ca
        L_0x0013:
            java.lang.String r0 = "action_delete_recycled"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0083
            goto L_0x00ca
        L_0x001d:
            java.lang.String r0 = "action_recycle"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0031
            goto L_0x00ca
        L_0x0027:
            java.lang.String r0 = "action_recycle_album"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0031
            goto L_0x00ca
        L_0x0031:
            java.lang.String r6 = "recycle_tips_as_first_show"
            boolean r6 = com.oplus.aiunit.vision.bq4.e(r6, r2, r1)
            if (r6 == 0) goto L_0x003c
            goto L_0x00ca
        L_0x003c:
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r6 = com.oplus.aiunit.vision.e01.c()
            boolean r6 = r6.b1()
            if (r6 != 0) goto L_0x0048
            goto L_0x00ca
        L_0x0048:
            if (r5 == 0) goto L_0x00ca
            java.lang.Object r5 = r5.get()
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r5 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r5
            if (r5 == 0) goto L_0x00ca
            android.content.Context r5 = r5.getApplicationContext()
            boolean r6 = r5 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r6 == 0) goto L_0x005d
            com.oplus.gallery.framework.app.GalleryApplication r5 = (com.oplus.gallery.framework.app.GalleryApplication) r5
            goto L_0x005e
        L_0x005d:
            r5 = r4
        L_0x005e:
            if (r5 == 0) goto L_0x0065
            java.lang.AutoCloseable r5 = r5.a(r3)
            goto L_0x0066
        L_0x0065:
            r5 = r4
        L_0x0066:
            com.oplus.aiunit.vision.yla r5 = (com.oplus.aiunit.vision.yla) r5
            if (r5 == 0) goto L_0x00ca
            r5.K3()     // Catch: all -> 0x0073
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0073
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r4)
            goto L_0x00ca
        L_0x0073:
            r6 = move-exception
            throw r6     // Catch: all -> 0x0075
        L_0x0075:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r6)
            throw r0
        L_0x007a:
            java.lang.String r0 = "action_delete_all"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L_0x0083
            goto L_0x00ca
        L_0x0083:
            java.lang.String r6 = "recently_delete_tips_as_first_show"
            boolean r6 = com.oplus.aiunit.vision.bq4.e(r6, r2, r1)
            if (r6 == 0) goto L_0x008d
            goto L_0x00ca
        L_0x008d:
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r6 = com.oplus.aiunit.vision.e01.c()
            boolean r6 = r6.b1()
            if (r6 != 0) goto L_0x0098
            goto L_0x00ca
        L_0x0098:
            if (r5 == 0) goto L_0x00ca
            java.lang.Object r5 = r5.get()
            com.oplus.gallery.basebiz.uikit.activity.BaseActivity r5 = (com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r5
            if (r5 == 0) goto L_0x00ca
            android.content.Context r5 = r5.getApplicationContext()
            boolean r6 = r5 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r6 == 0) goto L_0x00ad
            com.oplus.gallery.framework.app.GalleryApplication r5 = (com.oplus.gallery.framework.app.GalleryApplication) r5
            goto L_0x00ae
        L_0x00ad:
            r5 = r4
        L_0x00ae:
            if (r5 == 0) goto L_0x00b5
            java.lang.AutoCloseable r5 = r5.a(r3)
            goto L_0x00b6
        L_0x00b5:
            r5 = r4
        L_0x00b6:
            com.oplus.aiunit.vision.yla r5 = (com.oplus.aiunit.vision.yla) r5
            if (r5 == 0) goto L_0x00ca
            r5.K1()     // Catch: all -> 0x00c3
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00c3
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r4)
            goto L_0x00ca
        L_0x00c3:
            r6 = move-exception
            throw r6     // Catch: all -> 0x00c5
        L_0x00c5:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r5, r6)
            throw r0
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.a(com.oplus.gallery.business_lib.helper.BottomMenuHelper, java.lang.String):void");
    }

    public static /* synthetic */ tm1 a0(BottomMenuHelper bottomMenuHelper, String str, String str2, String str3, String str4, Function1 function1, int i2) {
        String str5;
        String str6;
        String str7;
        if ((i2 & 2) != 0) {
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i2 & 4) != 0) {
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i2 & 16) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        return bottomMenuHelper.Z(null, str, str5, str6, str7, function1);
    }

    public static final void b(BottomMenuHelper bottomMenuHelper, List list, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        bottomMenuHelper.getClass();
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(null, 1);
        }
        if (list.size() > 1) {
            bottomMenuHelper.e0(R$string.base_deleting, list.size(), 0);
        }
        id5 id5 = new id5();
        Intrinsics.checkNotNullParameter(list, "deleteList");
        id5.d = list;
        id5.f8198a = trackCallerEntry;
        jxc.f(12, id5.a(), new y92(12, bottomMenuHelper, false, new c(lifecycleCallbackWrapper, list)), 8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(com.oplus.gallery.business_lib.helper.BottomMenuHelper r18, java.lang.String r19, int r20, java.util.Set r21, com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry r22, int r23, int r24) {
        /*
            r0 = r19
            r1 = r20
            r18.getClass()
            int r2 = r19.hashCode()
            r3 = 1
            r4 = 2
            r5 = -3
            switch(r2) {
                case -1420225670: goto L_0x008c;
                case -832831094: goto L_0x005a;
                case -818191995: goto L_0x0027;
                case 404864999: goto L_0x001d;
                case 1446565228: goto L_0x0013;
                default: goto L_0x0011;
            }
        L_0x0011:
            goto L_0x00b9
        L_0x0013:
            java.lang.String r2 = "action_recycle_all"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0063
            goto L_0x00b9
        L_0x001d:
            java.lang.String r2 = "action_restore_all"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0031
            goto L_0x00b9
        L_0x0027:
            java.lang.String r2 = "action_restore"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0031
            goto L_0x00b9
        L_0x0031:
            java.lang.String r11 = r22.getAlbumsActionCurrentPage()
            java.lang.String r13 = java.lang.String.valueOf(r23)
            java.lang.String r12 = java.lang.String.valueOf(r24)
            java.lang.String r9 = r22.getCurrentAlbumName()
            java.lang.String r10 = r22.getPath()
            if (r1 != r5) goto L_0x0048
            goto L_0x0049
        L_0x0048:
            r3 = r4
        L_0x0049:
            r6 = 0
            r7 = 0
            java.lang.String r8 = "20"
            r14 = 0
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)
            r16 = 0
            r17 = 6663(0x1a07, float:9.337E-42)
            com.oplus.aiunit.vision.fn0.g(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x00b9
        L_0x005a:
            java.lang.String r2 = "action_recycle"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0063
            goto L_0x00b9
        L_0x0063:
            java.lang.String r11 = r22.getAlbumsActionCurrentPage()
            java.lang.String r13 = java.lang.String.valueOf(r23)
            java.lang.String r12 = java.lang.String.valueOf(r24)
            java.lang.String r9 = r22.getCurrentAlbumName()
            java.lang.String r10 = r22.getPath()
            if (r1 != r5) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r3 = r4
        L_0x007b:
            r6 = 0
            r7 = 0
            java.lang.String r8 = "5"
            r14 = 0
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)
            r16 = 0
            r17 = 6663(0x1a07, float:9.337E-42)
            com.oplus.aiunit.vision.fn0.g(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x00b9
        L_0x008c:
            java.lang.String r2 = "action_recycle_album"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0095
            goto L_0x00b9
        L_0x0095:
            java.lang.String r11 = r22.getAlbumsActionCurrentPage()
            java.lang.String r9 = r22.getCurrentAlbumName()
            java.lang.String r10 = r22.getPath()
            if (r1 != r5) goto L_0x00a4
            goto L_0x00a5
        L_0x00a4:
            r3 = r4
        L_0x00a5:
            java.util.List r16 = kotlin.collections.CollectionsKt.toList(r21)
            r6 = 0
            r7 = 0
            java.lang.String r8 = "5"
            r12 = 0
            r13 = 0
            r14 = 0
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)
            r17 = 2951(0xb87, float:4.135E-42)
            com.oplus.aiunit.vision.fn0.g(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.c(com.oplus.gallery.business_lib.helper.BottomMenuHelper, java.lang.String, int, java.util.Set, com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry, int, int):void");
    }

    public static final ArrayList d(BottomMenuHelper bottomMenuHelper, List list) {
        shc shc;
        List<qlc> M;
        bottomMenuHelper.getClass();
        ArrayList arrayList = new ArrayList();
        if (M(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaObject f2 = ((fue) it.next()).f();
                if (f2 instanceof shc) {
                    shc = (shc) f2;
                } else {
                    shc = null;
                }
                if (!(shc == null || (M = shc.M(0, shc.n0(false))) == null)) {
                    Intrinsics.checkNotNull(M);
                    for (qlc qlc : M) {
                        arrayList.add(qlc.b);
                    }
                }
            }
        } else {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static final boolean e(BottomMenuHelper bottomMenuHelper, List list) {
        bottomMenuHelper.getClass();
        List<fue> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (fue fue : list2) {
                if (qf0.a(fue)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void f(BottomMenuHelper bottomMenuHelper, Lifecycle lifecycle, ArrayList arrayList, int i2, int i3, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        bottomMenuHelper.getClass();
        bottomMenuHelper.X(new ab2(bottomMenuHelper, arrayList), new bb2(bottomMenuHelper));
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(null, 1);
        }
        bottomMenuHelper.y(lifecycle, arrayList, 0, trackCallerEntry, new z92(bottomMenuHelper, arrayList, new y(lifecycleCallbackWrapper)));
        String albumsActionCurrentPage = trackCallerEntry.getAlbumsActionCurrentPage();
        String valueOf = String.valueOf(i2);
        fn0.g(null, null, "2", trackCallerEntry.getCurrentAlbumName(), trackCallerEntry.getPath(), albumsActionCurrentPage, String.valueOf(i3), valueOf, null, null, null, 7687);
    }

    public static final void g(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, Set set, String str, boolean z2, TrackCallerEntry trackCallerEntry, Function2 function2) {
        CollageActionBuilder.CollageType collageType;
        nrj nrj;
        bottomMenuHelper.getClass();
        CollageActionBuilder collageActionBuilder = new CollageActionBuilder();
        List<fue> list = CollectionsKt.toList(set);
        Intrinsics.checkNotNullParameter(list, "pathList");
        collageActionBuilder.d = list;
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        collageActionBuilder.e = new WeakReference<>(baseFragment);
        collageActionBuilder.f = str;
        if (z2) {
            collageType = CollageActionBuilder.CollageType.LIVE_PHOTO;
        } else {
            collageType = CollageActionBuilder.CollageType.IMAGE;
        }
        Intrinsics.checkNotNullParameter(collageType, "liveCollage");
        collageActionBuilder.g = collageType;
        collageActionBuilder.f8198a = trackCallerEntry;
        collageActionBuilder.d(baseFragment.getLifecycle());
        bottomMenuHelper.e = jxc.f(1, collageActionBuilder.a(), function2, 8);
        WeakReference<nrj> weakReference = bottomMenuHelper.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.getSelectedItemImageAndVideoCount(new ka2(trackCallerEntry));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List g0(java.util.List r5) {
        /*
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0.element = r1
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0045
            r1 = r5
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: all -> 0x0045
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: all -> 0x0045
            int r3 = kotlin.collections.CollectionsKt.h(r1)     // Catch: all -> 0x0045
            r2.<init>(r3)     // Catch: all -> 0x0045
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x0045
        L_0x001d:
            boolean r3 = r1.hasNext()     // Catch: all -> 0x0045
            if (r3 == 0) goto L_0x003c
            java.lang.Object r3 = r1.next()     // Catch: all -> 0x0045
            com.oplus.aiunit.vision.fue r3 = (com.oplus.aiunit.vision.fue) r3     // Catch: all -> 0x0045
            java.lang.String r3 = r3.b     // Catch: all -> 0x0045
            java.lang.String r4 = "getSuffix(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: all -> 0x0045
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: all -> 0x0045
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x0045
            r2.add(r3)     // Catch: all -> 0x0045
            goto L_0x001d
        L_0x003c:
            r0.element = r2     // Catch: all -> 0x0045
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0045
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0045
            goto L_0x0050
        L_0x0045:
            r1 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x0050:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x006c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "toLocalIdList fail, pathList:"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r1 = 0
            java.lang.String r2 = "BottomMenuHelper"
            r3 = 3
            com.oplus.aiunit.vision.kg8.l(r2, r3, r5, r1)
        L_0x006c:
            T r5 = r0.element
            java.util.List r5 = (java.util.List) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.g0(java.util.List):java.util.List");
    }

    public static final void h(BottomMenuHelper bottomMenuHelper, boolean z2, boolean z3) {
        int i2;
        bottomMenuHelper.getClass();
        if (z2) {
            if (z3) {
                i2 = R$string.base_merge_and_show_success;
            } else {
                i2 = R$string.base_merge_and_show_fail;
            }
        } else if (z3) {
            i2 = R$string.base_merge_success;
        } else {
            i2 = R$string.base_merge_fail;
        }
        kim.g(i2);
    }

    public static final void i(LifecycleCallbackWrapper lifecycleCallbackWrapper, BottomMenuHelper bottomMenuHelper, TrackCallerEntry trackCallerEntry, List list, boolean z2) {
        bottomMenuHelper.getClass();
        bgi.b("PhotoRecycle");
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(null, 1);
        }
        if (list.size() > 1) {
            bottomMenuHelper.e0(R$string.base_deleting, list.size(), 0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        kg8.b("BottomMenuHelper", 3, "recycle action start");
        jji jji = new jji();
        Intrinsics.checkNotNullParameter(list, "recycleList");
        jji.d = list;
        jji.e = Boolean.valueOf(z2);
        jji.f8198a = trackCallerEntry;
        jxc.f(10, jji.a(), new y92(10, bottomMenuHelper, false, new a0(lifecycleCallbackWrapper, list, currentTimeMillis)), 8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003e, code lost:
        if (r1.W() == true) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void i0(java.util.Set r5, com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView r6) {
        /*
            java.lang.String r0 = "selectedItems"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "navigationBar"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy<java.lang.Boolean> r0 = com.oplus.gallery.business_lib.helper.BottomMenuHelper.p
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0069
            java.util.Iterator r5 = r5.iterator()
        L_0x001e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0069
            java.lang.Object r0 = r5.next()
            com.oplus.aiunit.vision.fue r0 = (com.oplus.aiunit.vision.fue) r0
            com.oplus.gallery.business_lib.model.data.base.MediaObject r1 = com.oplus.aiunit.vision.j45.g(r0)
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.qlc
            if (r2 == 0) goto L_0x0035
            com.oplus.aiunit.vision.qlc r1 = (com.oplus.aiunit.vision.qlc) r1
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            r2 = 0
            if (r1 == 0) goto L_0x0041
            boolean r3 = r1.W()
            r4 = 1
            if (r3 != r4) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r4 = r2
        L_0x0042:
            if (r4 == 0) goto L_0x001e
            boolean r1 = com.oplus.aiunit.vision.vlc.v(r1)
            if (r1 == 0) goto L_0x001e
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "updateBottomMenu: "
            r5.<init>(r1)
            r5.append(r0)
            java.lang.String r0 = " is quick, disable delete"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "BottomMenuHelper"
            r1 = 3
            com.oplus.aiunit.vision.kg8.b(r0, r1, r5)
            int r5 = com.oplus.gallery.basebiz.R$id.action_recycle
            Y(r5, r2, r6)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.i0(java.util.Set, com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView):void");
    }

    public static final void j(LifecycleCallbackWrapper lifecycleCallbackWrapper, BottomMenuHelper bottomMenuHelper, TrackCallerEntry trackCallerEntry, List list, boolean z2) {
        bottomMenuHelper.getClass();
        if (list.size() > 1) {
            bottomMenuHelper.e0(R$string.base_restoring, list.size(), 0);
            if (lifecycleCallbackWrapper != null) {
                lifecycleCallbackWrapper.b(null, 1);
            }
        }
        bzi bzi = new bzi();
        Intrinsics.checkNotNullParameter(list, "restoreList");
        bzi.d = list;
        bzi.e = Boolean.valueOf(z2);
        bzi.g = bottomMenuHelper.f13559a;
        bzi.f8198a = trackCallerEntry;
        jxc.f(11, bzi.a(), new y92(11, bottomMenuHelper, false, new d0(lifecycleCallbackWrapper, list)), 8);
    }

    public static void j0(int i2, Set set, BottomNavigationView bottomNavigationView) {
        boolean z2;
        Intrinsics.checkNotNullParameter(bottomNavigationView, "navigationBar");
        if (i2 < 1) {
            Y(R$id.action_recycle, false, bottomNavigationView);
            Y(R$id.action_share, false, bottomNavigationView);
            Y(R$id.action_video_trim, false, bottomNavigationView);
            Y(R$id.action_move_to, false, bottomNavigationView);
            Y(R$id.action_photo_creation, false, bottomNavigationView);
            Y(R$id.action_photo_jigsaw, false, bottomNavigationView);
            Y(R$id.action_free_face_from_group, false, bottomNavigationView);
            Y(R$id.action_delete_all_recycled, true, bottomNavigationView);
            Y(R$id.action_restore_all_recycled, true, bottomNavigationView);
            Y(R$id.action_remove_from_label, false, bottomNavigationView);
            Y(R$id.action_more_info, false, bottomNavigationView);
            Y(R$id.action_import, false, bottomNavigationView);
            Y(R$id.action_more, false, bottomNavigationView);
        } else {
            Y(R$id.action_recycle, true, bottomNavigationView);
            Y(R$id.action_share, true, bottomNavigationView);
            Y(R$id.action_move_to, true, bottomNavigationView);
            Y(R$id.action_free_face_from_group, true, bottomNavigationView);
            Y(R$id.action_delete_all_recycled, false, bottomNavigationView);
            Y(R$id.action_restore_all_recycled, false, bottomNavigationView);
            Y(R$id.action_remove_from_label, true, bottomNavigationView);
            Y(R$id.action_more_info, true, bottomNavigationView);
            Y(R$id.action_import, true, bottomNavigationView);
            Y(R$id.action_more, true, bottomNavigationView);
            int i3 = R$id.action_photo_creation;
            if (1 > i2 || i2 >= 51) {
                z2 = false;
            } else {
                z2 = true;
            }
            Y(i3, z2, bottomNavigationView);
            Y(R$id.action_photo_jigsaw, true, bottomNavigationView);
            Y(R$id.action_video_trim, true, bottomNavigationView);
        }
        if (!p.getValue().booleanValue() && set != null) {
            i0(set, bottomNavigationView);
        }
        int i4 = R$id.action_more;
        Intrinsics.checkNotNullParameter(bottomNavigationView, "navigationBar");
        bottomNavigationView.setTipsViewByItemId(i4, 0, 3);
    }

    public static void l(BottomMenuHelper bottomMenuHelper, String str, String str2, String str3, String str4, boolean z2, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper, int i2) {
        String str5;
        String str6;
        String str7;
        boolean z3;
        LifecycleCallbackWrapper lifecycleCallbackWrapper2;
        BottomMenuHelper bottomMenuHelper2;
        nrj nrj;
        if ((i2 & 2) != 0) {
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i2 & 4) != 0) {
            str6 = "";
        } else {
            str6 = str3;
        }
        if ((i2 & 8) != 0) {
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        } else {
            z3 = z2;
        }
        if ((i2 & 64) != 0) {
            bottomMenuHelper2 = bottomMenuHelper;
            lifecycleCallbackWrapper2 = null;
        } else {
            bottomMenuHelper2 = bottomMenuHelper;
            lifecycleCallbackWrapper2 = lifecycleCallbackWrapper;
        }
        WeakReference<nrj> weakReference = bottomMenuHelper2.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new d(str, bottomMenuHelper, z3, trackCallerEntry, lifecycleCallbackWrapper2, str6, str7, str5));
        }
    }

    public final void A(List<fue> list, String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1, Function1<? super g, Unit> function12) {
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        IntentSenderNotifier intentSenderNotifier;
        if (Intrinsics.areEqual(e01.d().h(), Boolean.TRUE)) {
            r rVar = new r(function1);
            s sVar = new s(function1);
            t tVar = new t(this, str2, str, str3, function1, function12);
            WeakReference<BaseActivity> weakReference = this.f13559a;
            if (weakReference == null || (baseActivity2 = weakReference.get()) == null || (intentSenderNotifier = baseActivity2.n) == null) {
                StringBuilder sb = new StringBuilder("tryToShowCloudDeleteConfirmDialog activity:");
                if (weakReference != null) {
                    baseActivity = weakReference.get();
                } else {
                    baseActivity = null;
                }
                sb.append(baseActivity);
                kg8.l("BottomMenuHelper", 3, sb.toString(), null);
                tVar.invoke((t) null);
                return;
            }
            f0 f0Var = new f0();
            gb2 gb2 = new gb2(f0Var, rVar);
            fb2 fb2 = new fb2(f0Var, sVar);
            g0 g0Var = new g0(tVar, f0Var);
            if (Intrinsics.areEqual(str4, "action_delete_all")) {
                e01.d().b(intentSenderNotifier, gb2, fb2, g0Var);
            } else {
                e01.d().d(intentSenderNotifier, g0(list), gb2, fb2, g0Var, new hb2(this));
            }
        } else {
            b0(str2, str, str3, function1, function12);
        }
    }

    public final void B(Context context, TrackCallerEntry trackCallerEntry, Function2<? super Boolean, ? super String, Unit> function2, fue fue) {
        MediaObject mediaObject;
        shc shc;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        if (fue != null) {
            mediaObject = fue.f();
        } else {
            mediaObject = null;
        }
        if (mediaObject instanceof shc) {
            shc = (shc) mediaObject;
        } else {
            shc = null;
        }
        if (shc == null) {
            kg8.l("BottomMenuHelper", 3, "doRenameAlbumAction, album is null, do nothing", null);
        } else if (!shc.p().isEmpty()) {
            List<Integer> r2 = zb0.q().r(shc.p().get(0));
            Intrinsics.checkNotNullExpressionValue(r2, "getMergeAlbumsBucketIds(...)");
            if (r2.isEmpty()) {
                r2 = shc.p();
                Intrinsics.checkNotNullExpressionValue(r2, "getBucketIds(...)");
            }
            this.j = new gxc.a();
            oqi oqi = new oqi();
            Intrinsics.checkNotNullParameter(context, "context");
            oqi.d = new WeakReference<>(context);
            String G = shc.G();
            if (G == null) {
                G = shc.E();
            }
            Intrinsics.checkNotNull(G);
            Intrinsics.checkNotNullParameter(G, SmartOpenProvider.COLUMN_ALBUM_NAME);
            oqi.e = G;
            String k0 = shc.k0();
            Intrinsics.checkNotNullExpressionValue(k0, "getBucketPath(...)");
            Intrinsics.checkNotNullParameter(k0, "path");
            oqi.f = k0;
            Intrinsics.checkNotNullParameter(r2, "ids");
            oqi.g = new ArrayList(r2);
            oqi.c(this.j);
            oqi.f8198a = trackCallerEntry;
            jxc.f(35, oqi.a(), new u(shc, function2, this), 8);
        }
    }

    public final void E(Context context, Bundle bundle, Function1<? super Integer, Unit> function1, fue fue, int i2, TrackCallerEntry trackCallerEntry) {
        BaseActivity baseActivity;
        nrj nrj;
        Set<fue> selectedItems;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference != null) {
            baseActivity = weakReference.get();
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            kg8.l("BottomMenuHelper", 3, "doShareAction: activity is " + baseActivity, null);
            return;
        }
        WeakReference<nrj> weakReference2 = this.b;
        if (weakReference2 != null && (nrj = weakReference2.get()) != null && (selectedItems = nrj.getSelectedItems()) != null) {
            v vVar = new v(baseActivity, bundle, fue, i2, selectedItems, function1, trackCallerEntry);
            this.m.getClass();
            mdi.b(context, selectedItems, vVar);
        }
    }

    public final void F(BaseFragment baseFragment, String str, TrackCallerEntry trackCallerEntry) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new w(this, baseFragment, str, trackCallerEntry));
        }
    }

    public final void G(List<fue> list, long j2, TrackCallerEntry trackCallerEntry, int i2, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        kg8.b("BottomMenuHelper", 3, "freeFaceFromGroup: path list: " + list);
        if (list.size() > 1) {
            e0(R$string.base_regrouping, list.size(), 0);
        }
        zb8 zb8 = new zb8();
        Intrinsics.checkNotNullParameter(list, "paths");
        zb8.d = list;
        zb8.e = j2;
        zb8.f = i2;
        zb8.f8198a = trackCallerEntry;
        jxc.f(5, zb8.a(), new x(this, function2), 8);
    }

    public final String H(int i2, int i3) {
        BaseActivity baseActivity;
        Resources resources;
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference == null || (baseActivity = weakReference.get()) == null || (resources = baseActivity.getResources()) == null) {
            return null;
        }
        if (!L()) {
            i2 = i3;
        }
        return resources.getString(i2);
    }

    public final String I(int i2, int i3, int i4) {
        BaseActivity baseActivity;
        Resources resources;
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference == null || (baseActivity = weakReference.get()) == null || (resources = baseActivity.getResources()) == null) {
            return null;
        }
        if (!L()) {
            i2 = i3;
        }
        return resources.getQuantityString(i2, i4, Integer.valueOf(i4));
    }

    public final void J(int i2, int i3, Intent intent) {
        nxc nxc;
        if ((i2 == 4 || i2 == 7 || i2 == 26) && i3 == -1 && (nxc = this.e) != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Constants.MessagerConstants.INTENT_KEY, intent);
            nxc.f7824a.g(hashMap);
        }
    }

    public final void K(List<fue> list, FragmentActivity fragmentActivity, TrackCallerEntry trackCallerEntry) {
        WeakReference weakReference = new WeakReference(fragmentActivity);
        wza wza = new wza();
        Intrinsics.checkNotNullParameter(list, "pathList");
        wza.d.addAll(list);
        wza.f8198a = trackCallerEntry;
        jxc.f(28, wza.a(), new y(this, weakReference, fragmentActivity), 8);
    }

    public final boolean L() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v10 */
    public final boolean N() {
        BaseActivity baseActivity;
        GalleryApplication galleryApplication;
        Object obj;
        WeakReference<BaseActivity> weakReference = this.f13559a;
        boolean z2 = false;
        if (!(weakReference == null || (baseActivity = weakReference.get()) == null)) {
            Context applicationContext = baseActivity.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(h7a.class);
            } else {
                obj = th;
            }
            h7a h7a = (h7a) obj;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_user_custom_safe_box", false);
                    if (l6 != null) {
                        z2 = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return z2;
    }

    public final Triple<String, String, String> O(Resources resources, boolean z2, int i2) {
        int i3;
        if (z2) {
            return new Triple<>(resources.getString(R$string.base_recycle_delete_close_cloud_and_delete_title), resources.getString(R$string.base_recycle_delete_close_cloud_and_delete_hint), resources.getString(R$string.base_recycle_delete_local_all));
        }
        int i4 = R$string.base_recycle_delete_only_local_all;
        if (!L()) {
            i3 = i4;
        } else if (i2 == 1) {
            i3 = R$string.base_export_recycle_delete_selected_photo_hint;
        } else if (i2 != 3) {
            i3 = R$string.base_export_recycle_delete_selected_project_hint;
        } else {
            i3 = R$string.base_export_recycle_delete_selected_video_hint;
        }
        return new Triple<>(resources.getString(i4), resources.getString(i3), resources.getString(R$string.base_recycle_delete_all_devices));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x02c4  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02dd  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String P(android.content.res.Resources r8, java.lang.String r9, int r10, boolean r11, int r12, java.lang.String r13, int r14) {
        /*
        // Method dump skipped, instructions count: 842
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.P(android.content.res.Resources, java.lang.String, int, boolean, int, java.lang.String, int):java.lang.String");
    }

    public final String Q(String str, boolean z2, int i2, String str2, boolean z3, int i3, int i4) {
        BaseActivity baseActivity;
        Resources resources;
        BaseActivity baseActivity2;
        Resources resources2;
        BaseActivity baseActivity3;
        Resources resources3;
        BaseActivity baseActivity4;
        Resources resources4;
        BaseActivity baseActivity5;
        Resources resources5;
        BaseActivity baseActivity6;
        Resources resources6;
        BaseActivity baseActivity7;
        Resources resources7;
        BaseActivity baseActivity8;
        Resources resources8;
        BaseActivity baseActivity9;
        Resources resources9;
        BaseActivity baseActivity10;
        Resources resources10;
        BaseActivity baseActivity11;
        Resources resources11;
        BaseActivity baseActivity12;
        Resources resources12;
        BaseActivity baseActivity13;
        Resources resources13;
        BaseActivity baseActivity14;
        Resources resources14;
        BaseActivity baseActivity15;
        Resources resources15;
        BaseActivity baseActivity16;
        Resources resources16;
        String str3;
        BaseActivity baseActivity17;
        Resources resources17;
        int i5;
        Resources resources18;
        BaseActivity baseActivity18;
        BaseActivity baseActivity19;
        Resources resources19;
        int i6;
        String string;
        Intrinsics.checkNotNullParameter(str, "actionId");
        boolean areEqual = Intrinsics.areEqual(str, "action_delete_all");
        WeakReference<BaseActivity> weakReference = this.f13559a;
        boolean z4 = true;
        if (areEqual || Intrinsics.areEqual(str, "action_delete_recycled")) {
            if (!z2) {
                if (z3) {
                    if (i2 == 3) {
                        if (weakReference == null || (baseActivity16 = weakReference.get()) == null || (resources16 = baseActivity16.getResources()) == null) {
                            return null;
                        }
                        return resources16.getString(R$string.base_delete_local_selected_permanently_this_video_title);
                    } else if (weakReference == null || (baseActivity15 = weakReference.get()) == null || (resources15 = baseActivity15.getResources()) == null) {
                        return null;
                    } else {
                        return resources15.getString(R$string.base_delete_local_selected_permanently_this_photo_title);
                    }
                } else if (i3 == i4) {
                    if (i2 != 1) {
                        if (i2 != 3) {
                            if (weakReference == null || (baseActivity14 = weakReference.get()) == null || (resources14 = baseActivity14.getResources()) == null) {
                                return null;
                            }
                            return resources14.getString(R$string.base_delete_local_selected_permanently_all_project_title);
                        } else if (weakReference == null || (baseActivity13 = weakReference.get()) == null || (resources13 = baseActivity13.getResources()) == null) {
                            return null;
                        } else {
                            return resources13.getString(R$string.base_delete_local_selected_permanently_all_video_title);
                        }
                    } else if (weakReference == null || (baseActivity12 = weakReference.get()) == null || (resources12 = baseActivity12.getResources()) == null) {
                        return null;
                    } else {
                        return resources12.getString(R$string.base_delete_local_selected_permanently_all_photo_title);
                    }
                } else if (i2 != 1) {
                    if (i2 != 3) {
                        if (weakReference == null || (baseActivity11 = weakReference.get()) == null || (resources11 = baseActivity11.getResources()) == null) {
                            return null;
                        }
                        return resources11.getQuantityString(R$plurals.base_delete_local_selected_permanently_project_title, i3, Integer.valueOf(i3));
                    } else if (weakReference == null || (baseActivity10 = weakReference.get()) == null || (resources10 = baseActivity10.getResources()) == null) {
                        return null;
                    } else {
                        return resources10.getQuantityString(R$plurals.base_delete_local_selected_permanently_video_title, i3, Integer.valueOf(i3));
                    }
                } else if (weakReference == null || (baseActivity9 = weakReference.get()) == null || (resources9 = baseActivity9.getResources()) == null) {
                    return null;
                } else {
                    return resources9.getQuantityString(R$plurals.base_delete_local_selected_permanently_photo_title, i3, Integer.valueOf(i3));
                }
            } else if (z3) {
                if (i2 == 3) {
                    if (weakReference == null || (baseActivity8 = weakReference.get()) == null || (resources8 = baseActivity8.getResources()) == null) {
                        return null;
                    }
                    return resources8.getString(R$string.base_delete_selected_permanently_this_video_title);
                } else if (weakReference == null || (baseActivity7 = weakReference.get()) == null || (resources7 = baseActivity7.getResources()) == null) {
                    return null;
                } else {
                    return resources7.getString(R$string.base_delete_selected_permanently_this_photo_title);
                }
            } else if (i3 == i4) {
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (weakReference == null || (baseActivity6 = weakReference.get()) == null || (resources6 = baseActivity6.getResources()) == null) {
                            return null;
                        }
                        return resources6.getString(R$string.base_delete_selected_permanently_all_project_title);
                    } else if (weakReference == null || (baseActivity5 = weakReference.get()) == null || (resources5 = baseActivity5.getResources()) == null) {
                        return null;
                    } else {
                        return resources5.getString(R$string.base_delete_selected_permanently_all_video_title);
                    }
                } else if (weakReference == null || (baseActivity4 = weakReference.get()) == null || (resources4 = baseActivity4.getResources()) == null) {
                    return null;
                } else {
                    return resources4.getString(R$string.base_delete_selected_permanently_all_photo_title);
                }
            } else if (i2 != 1) {
                if (i2 != 3) {
                    if (weakReference == null || (baseActivity3 = weakReference.get()) == null || (resources3 = baseActivity3.getResources()) == null) {
                        return null;
                    }
                    return resources3.getQuantityString(R$plurals.base_delete_selected_permanently_project_title, i3, Integer.valueOf(i3));
                } else if (weakReference == null || (baseActivity2 = weakReference.get()) == null || (resources2 = baseActivity2.getResources()) == null) {
                    return null;
                } else {
                    return resources2.getQuantityString(R$plurals.base_delete_selected_permanently_video_title, i3, Integer.valueOf(i3));
                }
            } else if (weakReference == null || (baseActivity = weakReference.get()) == null || (resources = baseActivity.getResources()) == null) {
                return null;
            } else {
                return resources.getQuantityString(R$plurals.base_delete_selected_permanently_photo_title, i3, Integer.valueOf(i3));
            }
        } else if (!z2) {
            if (Intrinsics.areEqual(str, "action_recycle")) {
                if (z3) {
                    if (i3 > 1) {
                        string = I(R$plurals.base_export_delete_local_selected_schot_project_hint, R$plurals.base_delete_local_selected_schot_project_hint, i3);
                    } else if (i2 == 3) {
                        string = H(R$string.base_export_recycle_delete_local_selected_this_video_hint, R$string.base_recycle_delete_local_selected_this_video_hint);
                    } else {
                        string = H(R$string.base_export_recycle_delete_local_selected_this_photo_hint, R$string.base_recycle_delete_local_selected_this_photo_hint);
                    }
                } else if (i3 == i4) {
                    if (i2 == 1) {
                        string = H(R$string.base_export_recycle_delete_local_selected_all_photo_hint, R$string.base_recycle_delete_local_selected_all_photo_hint);
                    } else if (i2 != 3) {
                        string = H(R$string.base_export_recycle_delete_local_selected_all_project_hint, R$string.base_recycle_delete_local_selected_all_project_hint);
                    } else {
                        string = H(R$string.base_export_recycle_delete_local_selected_all_video_hint, R$string.base_recycle_delete_local_selected_all_video_hint);
                    }
                } else if (i2 == 1) {
                    string = I(R$plurals.base_export_recycle_delete_local_selected_photo_hint, R$plurals.base_recycle_delete_local_selected_photo_hint, i3);
                } else if (i2 != 3) {
                    string = I(R$plurals.base_export_recycle_delete_local_selected_project_hint, R$plurals.base_recycle_delete_local_selected_project_hint, i3);
                } else {
                    string = I(R$plurals.base_export_recycle_delete_local_selected_video_hint, R$plurals.base_recycle_delete_local_selected_video_hint, i3);
                }
            } else if (!Intrinsics.areEqual(str, "action_recycle_album")) {
                return null;
            } else {
                if (!(str2 == null || str2.length() == 0)) {
                    z4 = false;
                }
                if (z4) {
                    string = I(R$plurals.base_export_recycle_delete_local_selected_album_hint, R$plurals.base_recycle_delete_local_selected_album_hint, i3);
                } else if (weakReference == null || (baseActivity19 = weakReference.get()) == null || (resources19 = baseActivity19.getResources()) == null) {
                    return null;
                } else {
                    if (L()) {
                        i6 = R$string.base_export_recycle_delete_local_selected_single_album_hint;
                    } else {
                        i6 = R$string.base_recycle_delete_local_selected_single_album_hint;
                    }
                    string = resources19.getString(i6, str2);
                }
            }
            return string;
        } else {
            if (Intrinsics.areEqual(str, "action_recycle")) {
                if (weakReference == null || (baseActivity18 = weakReference.get()) == null) {
                    resources18 = null;
                } else {
                    resources18 = baseActivity18.getResources();
                }
                if (z3) {
                    if (i3 > 1) {
                        str3 = I(R$plurals.base_export_delete_selected_schot_project_hint, R$plurals.base_delete_selected_schot_project_hint, i3);
                    } else if (i2 == 3) {
                        str3 = H(R$string.base_export_recycle_delete_this_video_hint, R$string.base_recycle_delete_this_video_hint);
                    } else {
                        str3 = H(R$string.base_export_recycle_delete_this_photo_hint, R$string.base_recycle_delete_this_photo_hint);
                    }
                } else if (!bq4.e("recycle_tips_as_first_show", false, 4)) {
                    if (L()) {
                        if (i2 != 1) {
                            if (i2 != 3) {
                                if (resources18 != null) {
                                    return resources18.getString(R$string.base_export_recycle_delete_selected_project_hint);
                                }
                                return null;
                            } else if (resources18 != null) {
                                return resources18.getString(R$string.base_export_recycle_delete_selected_video_hint);
                            } else {
                                return null;
                            }
                        } else if (resources18 != null) {
                            return resources18.getString(R$string.base_export_recycle_delete_selected_photo_hint);
                        } else {
                            return null;
                        }
                    } else if (resources18 != null) {
                        return resources18.getString(R$string.base_recycle_delete_selected_other_hint);
                    } else {
                        return null;
                    }
                } else if (i3 == i4) {
                    if (i2 == 1) {
                        str3 = H(R$string.base_export_recycle_delete_selected_all_photo_hint, R$string.base_recycle_delete_selected_all_photo_hint);
                    } else if (i2 != 3) {
                        str3 = H(R$string.base_export_recycle_delete_selected_all_project_hint, R$string.base_recycle_delete_selected_all_project_hint);
                    } else {
                        str3 = H(R$string.base_export_recycle_delete_selected_all_video_hint, R$string.base_recycle_delete_selected_all_video_hint);
                    }
                } else if (i2 == 1) {
                    str3 = I(R$plurals.base_export_recycle_delete_selected_photo_hint, R$plurals.base_recycle_delete_selected_photo_hint, i3);
                } else if (i2 != 3) {
                    str3 = I(R$plurals.base_export_recycle_delete_selected_project_hint, R$plurals.base_recycle_delete_selected_project_hint, i3);
                } else {
                    str3 = I(R$plurals.base_export_recycle_delete_selected_video_hint, R$plurals.base_recycle_delete_selected_video_hint, i3);
                }
            } else if (!Intrinsics.areEqual(str, "action_recycle_album")) {
                return null;
            } else {
                if (!bq4.e("recycle_tips_as_first_show", false, 4)) {
                    str3 = H(R$string.base_export_recycle_delete_selected_album_hint, R$string.base_recycle_delete_selected_other_hint);
                } else {
                    if (!(str2 == null || str2.length() == 0)) {
                        z4 = false;
                    }
                    if (z4) {
                        str3 = I(R$plurals.base_export_recycle_delete_selected_album_hint, R$plurals.base_recycle_delete_selected_album_hint, i3);
                    } else if (weakReference == null || (baseActivity17 = weakReference.get()) == null || (resources17 = baseActivity17.getResources()) == null) {
                        return null;
                    } else {
                        if (L()) {
                            i5 = R$string.base_export_recycle_delete_selected_single_album_hint;
                        } else {
                            i5 = R$string.base_recycle_delete_selected_single_album_hint;
                        }
                        str3 = resources17.getString(i5, str2);
                    }
                }
            }
            return str3;
        }
    }

    public final void R(Context context, Lifecycle lifecycle, fue fue, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        nrj nrj;
        qlc qlc;
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        if (fue != null) {
            arrayList.add(fue);
            MediaObject f2 = fue.f();
            Unit unit = null;
            if (f2 instanceof qlc) {
                qlc = (qlc) f2;
            } else {
                qlc = null;
            }
            if (qlc == null) {
                kg8.l("BottomMenuHelper", 3, "【moveToSafeBoxPrepareData】Conversion failed , path.object is " + fue.f(), null);
            } else {
                if (qlc.G() == 3) {
                    intRef2.element = 1;
                } else {
                    intRef.element = 1;
                }
                f0(arrayList, lifecycle, new a0(this, lifecycle, arrayList, intRef, intRef2, trackCallerEntry, lifecycleCallbackWrapper));
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new b0(this, context, arrayList, lifecycle, nrj, trackCallerEntry, lifecycleCallbackWrapper, intRef, intRef2));
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:77:0x00fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void S(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, boolean r8) {
        /*
        // Method dump skipped, instructions count: 393
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.S(java.lang.String, java.util.Map, boolean):void");
    }

    public final void T() {
        v9j v9j = this.k;
        if (v9j != null) {
            v9j.b();
        }
        this.k = null;
        nxc nxc = this.e;
        if (nxc != null) {
            nxc.a();
        }
        di5 di5 = this.f;
        if (di5 != null) {
            di5.removeCallbacksAndMessages(null);
        }
        this.h = null;
    }

    public final void U() {
        di5 di5 = this.f;
        if (di5 != null) {
            di5.b();
            this.f = null;
            pnn.b();
        }
    }

    public final void V(int i2, TrackCallerEntry trackCallerEntry, List list, Function2 function2) {
        kg8.e("BottomMenuHelper", "removeFromLabel: path list: " + list, null);
        if (list.size() > 1) {
            e0(R$string.base_regrouping, list.size(), 500);
        }
        fqi fqi = new fqi();
        Intrinsics.checkNotNullParameter(list, "paths");
        fqi.d = list;
        fqi.e = i2;
        fqi.f8198a = trackCallerEntry;
        jxc.f(31, fqi.a(), new sa2(this, function2), 8);
    }

    public final void X(Function0<Unit> function0, Function0<Unit> function02) {
        BaseActivity baseActivity;
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (!(weakReference == null || (baseActivity = weakReference.get()) == null)) {
            Unit unit = null;
            if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                if (function02 != null) {
                    function02.invoke();
                    unit = Unit.INSTANCE;
                }
            } else if (function0 != null) {
                function0.invoke();
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        if (function02 != null) {
            function02.invoke();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002c, code lost:
        if (r12.equals("action_recycle_all") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (r12.equals("action_merge_and_move_to_person_album") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r12.equals("action_restore_all") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004a, code lost:
        if (r12.equals("action_not_this_person") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0054, code lost:
        if (r12.equals("action_restore") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (r12.equals("action_recycle") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0068, code lost:
        if (r12.equals("action_recycle_album") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0072, code lost:
        if (r12.equals("action_merge_person_pet_album") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0076, code lost:
        r8 = r7.h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007b, code lost:
        if (r8 == null) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0081, code lost:
        if (r8.f() == false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0083, code lost:
        com.oplus.aiunit.vision.kg8.G(3, "BottomMenuHelper", "showDialogAndNotWarning: center dialog is showing");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008d, code lost:
        r8 = r7.f13559a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0090, code lost:
        if (r8 == null) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0092, code lost:
        r1 = r8.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0098, code lost:
        if (r1 == null) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009a, code lost:
        r1 = r1.getResources();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009f, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a0, code lost:
        if (r8 == null) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
        r8 = r8.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a8, code lost:
        if (r8 == null) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ab, code lost:
        if (r9 == null) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b1, code lost:
        if (r9.length() != 0) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b4, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b6, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b7, code lost:
        if (r3 == false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00be, code lost:
        if (r8.isFinishing() != false) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c4, code lost:
        if (r8.isDestroyed() == false) goto L_0x00c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c7, code lost:
        r3 = new com.oplus.aiunit.vision.er4.a(r8);
        r3.j(r11);
        r3.m(r10);
        r3.f8573a.setButtonLayoutDynamicLayout(false);
        r8 = r7.i;
        r3.c = r8;
        r3.o(r9, r8);
        r3.n(com.oplus.gallery.basebiz.R$string.common_cancel, r7.i);
        r3.g(r7.i);
        r3.f(false);
        r8 = r3.a();
        r8.k();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f5, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f6, code lost:
        r7.h = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00f8, code lost:
        if (r8 == null) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00fa, code lost:
        r11 = r8.l(-3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ff, code lost:
        if (r11 == null) goto L_0x010c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0101, code lost:
        if (r1 == null) goto L_0x010c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0103, code lost:
        r11.setTextColor(r1.getColor(com.support.appcompat.R$color.coui_color_primary_on_popup_blue, null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x010c, code lost:
        com.oplus.aiunit.vision.kg8.c("BottomMenuHelper", 3, new com.oplus.aiunit.vision.wa2(r9, r10, r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x011e, code lost:
        if (r12.equals("action_not_this_label") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        return r7.h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        return c0(r11, r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r12.equals("action_remove_person_pet_album") == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (r12.equals("action_delete_memories") == false) goto L_0x0126;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.tm1 Z(@androidx.annotation.ColorInt java.lang.Integer r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, kotlin.jvm.functions.Function1 r13) {
        /*
        // Method dump skipped, instructions count: 352
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.helper.BottomMenuHelper.Z(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):com.oplus.aiunit.vision.tm1");
    }

    public final void b0(String str, String str2, String str3, Function1<? super Integer, Unit> function1, Function1<? super g, Unit> function12) {
        er4 er4;
        Resources resources;
        er4 er42;
        BaseActivity baseActivity;
        boolean z2;
        BaseActivity baseActivity2;
        this.i = new f(function1, this);
        a aVar = null;
        if (!e01.c().b1() || bq4.e("recently_delete_tips_as_first_show", false, 4)) {
            er4 = c0(str, str3, str2);
        } else {
            er4 er43 = this.h;
            if (er43 == null || !er43.f()) {
                WeakReference<BaseActivity> weakReference = this.f13559a;
                if (weakReference == null || (baseActivity2 = weakReference.get()) == null) {
                    resources = null;
                } else {
                    resources = baseActivity2.getResources();
                }
                if (weakReference == null || (baseActivity = weakReference.get()) == null) {
                    er42 = null;
                } else {
                    if (str3 == null || str3.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 && !baseActivity.isFinishing() && !baseActivity.isDestroyed()) {
                        er4.a aVar2 = new er4.a(baseActivity);
                        aVar2.j(str);
                        aVar2.m(str2);
                        aVar2.f8573a.setButtonLayoutDynamicLayout(false);
                        f fVar = this.i;
                        aVar2.c = fVar;
                        aVar2.o(str3, fVar);
                        aVar2.n(R$string.common_cancel, this.i);
                        aVar2.g(this.i);
                        aVar2.f(false);
                        er42 = aVar2.a();
                        er42.k();
                    }
                    er4 = null;
                }
                this.h = er42;
                if (er42 != null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    Button l2 = er42.l(-2);
                    if (l2 != null) {
                        l2.setLayoutParams(layoutParams);
                    }
                    Button l3 = er42.l(-3);
                    if (l3 != null) {
                        l3.setLayoutParams(layoutParams);
                        l3.setSingleLine(false);
                        l3.setEnabled(false);
                        if (resources != null) {
                            l3.setTextColor(resources.getColor(R$color.coui_borderless_button_text_color_disabled, null));
                            this.l = new cb2(resources, l3, str3).start();
                        }
                    }
                    kg8.c("BottomMenuHelper", 3, new va2(str3, str2, this));
                    er4 = er42;
                }
                er4 = null;
            } else {
                kg8.G(3, "BottomMenuHelper", "showActionDialog: center dialog is showing");
                er4 = this.h;
            }
        }
        if (er4 != null) {
            aVar = new a(er4);
        }
        if (function12 != null) {
            function12.invoke(aVar);
        }
    }

    public final er4 c0(String str, String str2, String str3) {
        er4 er4;
        BaseActivity baseActivity;
        boolean z2;
        BaseActivity baseActivity2;
        er4 er42 = this.h;
        if (er42 == null || !er42.f()) {
            WeakReference<BaseActivity> weakReference = this.f13559a;
            if (!(weakReference == null || (baseActivity2 = weakReference.get()) == null)) {
                baseActivity2.getResources();
            }
            if (weakReference == null || (baseActivity = weakReference.get()) == null) {
                er4 = null;
            } else {
                if (str2 == null || str2.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                    return null;
                }
                er4.a aVar = new er4.a(baseActivity);
                aVar.j(str);
                aVar.m(str3);
                aVar.f8573a.setButtonLayoutDynamicLayout(false);
                f fVar = this.i;
                aVar.c = fVar;
                aVar.o(str2, fVar);
                aVar.n(R$string.common_cancel, this.i);
                aVar.g(this.i);
                aVar.f(true);
                er4 = aVar.a();
                er4.k();
            }
            this.h = er4;
            if (er4 == null) {
                return null;
            }
            kg8.c("BottomMenuHelper", 3, new ua2(str2, str3, this));
            return er4;
        }
        kg8.G(3, "BottomMenuHelper", "showActionDialog: center dialog is showing");
        return this.h;
    }

    public final tm1 d0(String str, String str2, String str3, String str4, @ColorInt Integer num, @ColorInt Integer num2) {
        vnb vnb;
        BaseActivity baseActivity;
        boolean z2;
        View view;
        View view2;
        er4 er4 = this.h;
        if (er4 == null || !er4.f()) {
            WeakReference<BaseActivity> weakReference = this.f13559a;
            if (weakReference == null || (baseActivity = weakReference.get()) == null) {
                vnb = null;
            } else if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
                return null;
            } else {
                vnb.a aVar = new vnb.a(baseActivity);
                aVar.c = this.i;
                aVar.j(str);
                f fVar = this.i;
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setPositiveButton((CharSequence) str2, (DialogInterface.OnClickListener) fVar);
                cOUIAlertDialogBuilder.setNeutralButton((CharSequence) str3, (DialogInterface.OnClickListener) this.i);
                aVar.l(R$string.common_cancel, this.i);
                aVar.g(this.i);
                if (str4 == null || str4.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    cOUIAlertDialogBuilder.setMessage((CharSequence) str4);
                }
                WeakReference<View> weakReference2 = this.d;
                if (weakReference2 == null || (view2 = weakReference2.get()) == null) {
                    view = null;
                } else {
                    view = view2.findViewById(this.c);
                }
                aVar.k(view);
                vnb = (vnb) aVar.a();
                vnb.k();
            }
            this.g = vnb;
            if (vnb == null) {
                return null;
            }
            if (num != null) {
                num.intValue();
                vnb.i(-3, num);
            }
            if (num2 != null) {
                num2.intValue();
                vnb.i(-1, num2);
            }
            kg8.c("BottomMenuHelper", 3, new xa2(str3, str4, this));
            return vnb;
        }
        kg8.G(3, "BottomMenuHelper", "showActionDialog: center dialog is showing");
        return this.h;
    }

    public final void e0(int i2, int i3, int i4) {
        BaseActivity baseActivity;
        Object obj;
        WeakReference<BaseActivity> weakReference = this.f13559a;
        Context context = null;
        if (weakReference != null) {
            baseActivity = weakReference.get();
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            kg8.l("BottomMenuHelper", 3, "showLoadingDialog: activity is " + baseActivity, null);
            return;
        }
        di5 di5 = this.f;
        if (di5 == null) {
            mtb.a aVar = new mtb.a((Context) baseActivity, false);
            aVar.k(i2);
            aVar.e(false);
            di5 = new di5(baseActivity, aVar);
        }
        this.f = di5;
        ij8.b(bl2.a("show dialog title: ", i2, " total size: ", i3, " delayTime:"), i4, "BottomMenuHelper", 3);
        try {
            Result.Companion companion = Result.Companion;
            di5 di52 = this.f;
            if (di52 != null) {
                Message obtain = Message.obtain();
                obtain.what = 0;
                obtain.arg1 = 0;
                di52.sendMessageDelayed(obtain, (long) i4);
            }
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            pnn.a(context, "BottomMenuHelper");
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            kg8.b.l("business_lib", "BottomMenuHelper", 3, "showDialog == error", r10);
            pnn.b();
        }
    }

    public final void f0(ArrayList arrayList, Lifecycle lifecycle, Function0 function0) {
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        IntentSenderNotifier intentSenderNotifier;
        if (!Intrinsics.areEqual(e01.d().h(), Boolean.TRUE)) {
            h0(arrayList, function0);
            return;
        }
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference == null || (baseActivity2 = weakReference.get()) == null || (intentSenderNotifier = baseActivity2.n) == null) {
            StringBuilder sb = new StringBuilder("showSafeBoxConfirmDialog activity:");
            if (weakReference != null) {
                baseActivity = weakReference.get();
            } else {
                baseActivity = null;
            }
            sb.append(baseActivity);
            kg8.l("BottomMenuHelper", 3, sb.toString(), null);
            h0(arrayList, function0);
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getIO(), null, new ya2(this, arrayList, intentSenderNotifier, function0, null), 2, null);
    }

    public final void h0(List<fue> list, Function0<Unit> function0) {
        boolean z2 = q9j.f8880a;
        if (bq4.e("safe_box_confirm_not_remind_again", false, 6)) {
            kg8.c("BottomMenuHelper", 3, c0.INSTANCE);
            function0.invoke();
            return;
        }
        if (csd.b(34)) {
            bq4.e("is_region_cn", false, 6);
        }
        X(new d0(this, list, function0), new e0(this));
    }

    public final void k(ViewGroup viewGroup) {
        View view;
        WeakReference<View> weakReference = this.d;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (!Intrinsics.areEqual(viewGroup, view)) {
            this.d = new WeakReference<>(viewGroup);
        }
    }

    public final void k0() {
        View view;
        WeakReference<View> weakReference = this.d;
        if (!(weakReference == null || (view = weakReference.get()) == null)) {
            view.post(new bk3(this, 4));
        }
        gxc.a aVar = this.j;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void m(String str, String str2, String str3, String str4, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        nrj nrj;
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new k(this, str3, str4, str2, str, trackCallerEntry, lifecycleCallbackWrapper));
        }
    }

    public final void n(Context context, Lifecycle lifecycle, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference != null && weakReference.get() != null) {
            if (!N()) {
                kim.g(R$string.base_feature_is_disabled_tip);
                return;
            }
            WeakReference<nrj> weakReference2 = this.b;
            if (weakReference2 != null && (nrj = weakReference2.get()) != null) {
                nrj.submitSelection(new r(this, lifecycle, context, null, trackCallerEntry, lifecycleCallbackWrapper));
            }
        }
    }

    public final void o(BaseFragment baseFragment, fue fue, TrackCallerEntry trackCallerEntry, boolean z2, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        Unit unit;
        WeakReference<nrj> weakReference;
        nrj nrj;
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(null, 1);
        }
        if (fue == null || (weakReference = this.b) == null || (nrj = weakReference.get()) == null) {
            unit = null;
        } else {
            nrj.submitSelection(new l(this, z2, baseFragment, fue, trackCallerEntry, lifecycleCallbackWrapper));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.l("BottomMenuHelper", 3, "doAppendToAction, album path = null", null);
        }
    }

    public final void p(BaseFragment baseFragment, TrackCallerEntry trackCallerEntry) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        this.j = new gxc.a();
        yw4 yw4 = new yw4();
        yw4.e(baseFragment);
        yw4.c(this.j);
        yw4.f8198a = trackCallerEntry;
        jxc.f(24, yw4.a(), m.INSTANCE, 8);
    }

    public final void q(long j2, TrackCallerEntry trackCallerEntry, int i2) {
        Resources resources;
        nrj nrj;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference == null || (baseActivity2 = weakReference.get()) == null) {
            resources = null;
        } else {
            resources = baseActivity2.getResources();
        }
        if (resources == null) {
            StringBuilder sb = new StringBuilder("doFreeFaceFromSelectionAction: Activity get is ");
            if (weakReference != null) {
                baseActivity = weakReference.get();
            } else {
                baseActivity = null;
            }
            sb.append(baseActivity);
            kg8.l("BottomMenuHelper", 3, sb.toString(), null);
            return;
        }
        WeakReference<nrj> weakReference2 = this.b;
        if (weakReference2 != null && (nrj = weakReference2.get()) != null) {
            nrj.submitSelection(new n(this, intRef, intRef2, resources, trackCallerEntry, j2, i2));
        }
    }

    public final void r(fue fue, FragmentActivity fragmentActivity, TrackCallerEntry trackCallerEntry) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        if (fue != null) {
            K(CollectionsKt.arrayListOf(fue), fragmentActivity, trackCallerEntry);
            return;
        }
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new o(this, fragmentActivity, trackCallerEntry));
        }
    }

    public final void s(TemplateFragment templateFragment, BottomNavigationView bottomNavigationView, int i2, int i3, int i4, List list, String str, TrackCallerEntry trackCallerEntry, Function1 function1) {
        Object obj;
        boolean z2;
        Intrinsics.checkNotNullParameter(templateFragment, "fragment");
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Intrinsics.checkNotNullParameter(function1, "checkFailureCallback");
        if (i3 > 0) {
            obj = b.a.f13562a;
        } else {
            if (2 > i2 || i2 >= 10) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                obj = b.C0650b.f13563a;
            } else {
                obj = b.e.f13566a;
            }
        }
        if (!Intrinsics.areEqual(obj, b.e.f13566a)) {
            function1.invoke(obj);
        } else if (i4 <= 0 || !bq4.e("feature_is_support_collage_live_photo", false, 6)) {
            t(templateFragment, str, i2, i3, false, trackCallerEntry, list, false, function1);
            rkb.b("4", templateFragment.d2(), i2, i3, null, 48);
        } else if (bottomNavigationView != null) {
            bottomNavigationView.b(R$id.action_photo_jigsaw, da2.INSTANCE, new g(this, templateFragment, str, i2, i3, trackCallerEntry, list, function1));
        }
    }

    public final void t(BaseFragment baseFragment, String str, int i2, int i3, boolean z2, TrackCallerEntry trackCallerEntry, List<Integer> list, boolean z3, Function1<? super b, Unit> function1) {
        nrj nrj;
        Object obj;
        boolean z4;
        if (z3) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((Number) obj2).intValue() >= o.getValue().intValue()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() > 0) {
                obj = b.d.f13565a;
            } else {
                obj = b.e.f13566a;
            }
            if (!Intrinsics.areEqual(obj, b.e.f13566a)) {
                function1.invoke(obj);
                return;
            }
        }
        rkb.b("4", baseFragment.d2(), i2, i3, null, 48);
        WeakReference<nrj> weakReference = this.b;
        if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
            nrj.submitSelection(new p(this, baseFragment, str, z2, trackCallerEntry, function1));
        }
    }

    public final void u(LifecycleCallbackWrapper lifecycleCallbackWrapper, TrackCallerEntry trackCallerEntry, boolean z2) {
        Resources resources;
        int i2;
        nrj nrj;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        WeakReference<BaseActivity> weakReference = this.f13559a;
        if (weakReference == null || (baseActivity2 = weakReference.get()) == null) {
            resources = null;
        } else {
            resources = baseActivity2.getResources();
        }
        if (resources == null) {
            StringBuilder sb = new StringBuilder("dispatchPersonAlbumAction: Activity get is ");
            if (weakReference != null) {
                baseActivity = weakReference.get();
            } else {
                baseActivity = null;
            }
            sb.append(baseActivity);
            kg8.l("BottomMenuHelper", 3, sb.toString(), null);
            return;
        }
        WeakReference<nrj> weakReference2 = this.b;
        if (weakReference2 == null || (nrj = weakReference2.get()) == null) {
            i2 = 0;
        } else {
            i2 = nrj.getSelectedItemCount();
        }
        if (z2) {
            String string = resources.getString(R$string.base_hide_face_album_set);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = resources.getString(R$string.base_merge_selected_these_characters_message, Integer.valueOf(i2));
            String string3 = resources.getString(R$string.base_merge_face_album);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            l(this, "action_merge_and_move_to_person_album", string2, string3, resources.getQuantityString(R$plurals.base_merge_and_remove_other_album, i2, Integer.valueOf(i2), string), false, trackCallerEntry, lifecycleCallbackWrapper, 16);
            return;
        }
        String string4 = resources.getString(R$string.base_merge_selected_these_characters_message, Integer.valueOf(i2));
        String string5 = resources.getString(R$string.base_merge_face_album);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        l(this, "action_merge_person_pet_album", string4, string5, null, false, trackCallerEntry, lifecycleCallbackWrapper, 24);
    }

    public final void v(TemplateFragment templateFragment, BottomNavigationView bottomNavigationView, String str, fue fue, LifecycleCallbackWrapper lifecycleCallbackWrapper, TrackCallerEntry trackCallerEntry, int i2, ArrayList arrayList) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(templateFragment, "fragment");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Intrinsics.checkNotNullParameter(arrayList, "menuList");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new k(this, intRef, intRef2, intRef3, arrayList, templateFragment, str, bottomNavigationView, fue, lifecycleCallbackWrapper, trackCallerEntry, i2));
        }
    }

    public final void w(MoveAlbumAction$OperationType moveAlbumAction$OperationType, Set<fue> set, AlbumMovable albumMovable, TrackCallerEntry trackCallerEntry, LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        String str;
        nrj nrj;
        Set<fue> selectedItems;
        Intrinsics.checkNotNullParameter(moveAlbumAction$OperationType, "operationType");
        Intrinsics.checkNotNullParameter(set, "selectedItems");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        List list = null;
        if (lifecycleCallbackWrapper != null) {
            lifecycleCallbackWrapper.b(null, 1);
        }
        h8d h8d = new h8d();
        List<fue> list2 = CollectionsKt.toList(set);
        Intrinsics.checkNotNullParameter(list2, "pathList");
        h8d.d = list2;
        h8d.e = albumMovable;
        Intrinsics.checkNotNullParameter(moveAlbumAction$OperationType, "operationTypeType");
        h8d.f = moveAlbumAction$OperationType;
        h8d.f8198a = trackCallerEntry;
        jxc.f(20, h8d.a(), new q(this, lifecycleCallbackWrapper), 8);
        String albumsActionCurrentPage = trackCallerEntry.getAlbumsActionCurrentPage();
        int i2 = j.b[moveAlbumAction$OperationType.ordinal()];
        if (i2 == 1) {
            str = "27";
        } else if (i2 == 2) {
            str = "28";
        } else if (i2 == 3) {
            str = "29";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String currentAlbumName = trackCallerEntry.getCurrentAlbumName();
        String path = trackCallerEntry.getPath();
        WeakReference<nrj> weakReference = this.b;
        if (!(weakReference == null || (nrj = weakReference.get()) == null || (selectedItems = nrj.getSelectedItems()) == null)) {
            list = CollectionsKt.toList(selectedItems);
        }
        fn0.g(null, null, str, currentAlbumName, path, albumsActionCurrentPage, null, null, null, null, list, 3975);
    }

    public final void y(Lifecycle lifecycle, ArrayList arrayList, int i2, TrackCallerEntry trackCallerEntry, z92 z92) {
        kg8.l("BottomMenuHelper", 3, "doMoveToSafeBox: path list" + arrayList, null);
        u9d u9d = new u9d();
        Intrinsics.checkNotNullParameter(arrayList, "paths");
        u9d.d = arrayList;
        u9d.f8198a = trackCallerEntry;
        u9d.d(lifecycle);
        this.e = jxc.e(i2, u9d.a(), z92, new ea2(this));
    }

    public final void z(TemplateFragment templateFragment, BottomNavigationView bottomNavigationView, String str, TrackCallerEntry trackCallerEntry, String str2, Function1 function1) {
        nrj nrj;
        Intrinsics.checkNotNullParameter(templateFragment, "fragment");
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        Intrinsics.checkNotNullParameter(function1, "checkFailureCallback");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        WeakReference<nrj> weakReference = this.b;
        if (weakReference != null && (nrj = weakReference.get()) != null) {
            nrj.submitSelection(new l(this, intRef, intRef2, templateFragment, bottomNavigationView, str, trackCallerEntry, str2, function1));
        }
    }

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static class i implements h {
        @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.h
        public final void b() {
        }
    }
}
