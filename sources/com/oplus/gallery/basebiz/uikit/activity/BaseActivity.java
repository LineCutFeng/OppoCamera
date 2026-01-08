package com.oplus.gallery.basebiz.uikit.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.IntentSenderNotifier;
import com.oplus.aiunit.vision.amj;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.dba;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j58;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.md5;
import com.oplus.aiunit.vision.n4o;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.qbe;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.sk1;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tk1;
import com.oplus.aiunit.vision.u0k;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.vzj;
import com.oplus.aiunit.vision.wk1;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yka;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zya;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import com.oplus.gallery.foundation.ui.BaseUiActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0006\r\u000e\u000f\u0010\u0011\u0012B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "Lcom/oplus/gallery/foundation/ui/BaseUiActivity;", "Lcom/oplus/aiunit/vision/uaa;", "Lcom/oplus/aiunit/vision/dba;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/d;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/oplus/aiunit/vision/gao$b;", "Landroid/view/View;", "view", "", "setContentView", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "InteractionType", "b", "c", "PageType", "d", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,886:1\n1855#2,2:887\n1855#2,2:891\n1855#2,2:893\n1855#2,2:895\n215#3,2:889\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity\n*L\n364#1:887,2\n621#1:891,2\n624#1:893,2\n635#1:895,2\n473#1:889,2\n*E\n"})
/* loaded from: classes8.dex */
public class BaseActivity extends BaseUiActivity implements uaa, dba, com.oplus.gallery.foundation.uikit.responsiveui.d, com.oplus.gallery.foundation.uikit.responsiveui.c, gao.b {
    public static final /* synthetic */ int z = 0;
    public boolean c;
    public j58 d;
    public boolean e;
    public boolean f;
    public Integer h;
    public WeakReference<Activity> l;
    public AppUiResponder m;
    public IntentSenderNotifier n;
    public BaseActivity$onCreate$2 u;
    public boolean w;
    public final Lazy b = LazyKt.lazy(new e(this));
    public int g = 16;
    public final Lazy i = LazyKt.lazy(new s(this));
    public final Lazy j = LazyKt.lazy(new f(this));
    public final Lazy k = LazyKt.lazy(h.INSTANCE);
    public final HashSet<qbe> o = new HashSet<>();
    public boolean p = true;
    public final ArrayList<b> q = new ArrayList<>();
    public final ArrayList<c> r = new ArrayList<>();
    public final PageType s = PageType.DEFAULT;
    public final boolean t = true;
    public final LinkedHashMap v = new LinkedHashMap();
    public final Lazy x = LazyKt.lazy(new i(this));
    public final Lazy y = LazyKt.lazy(new u(this));

    /* compiled from: BaseActivity.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity$InteractionType;", "", "(Ljava/lang/String;I)V", "TOUCH", "KEY", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class InteractionType extends Enum<InteractionType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InteractionType[] $VALUES;
        public static final InteractionType TOUCH = new InteractionType("TOUCH", 0);
        public static final InteractionType KEY = new InteractionType("KEY", 1);

        private static final /* synthetic */ InteractionType[] $values() {
            return new InteractionType[]{TOUCH, KEY};
        }

        static {
            InteractionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private InteractionType(String str, int i) {
        }

        public static EnumEntries<InteractionType> getEntries() {
            return $ENTRIES;
        }

        public static InteractionType valueOf(String str) {
            return (InteractionType) Enum.valueOf(InteractionType.class, str);
        }

        public static InteractionType[] values() {
            return (InteractionType[]) $VALUES.clone();
        }
    }

    /* compiled from: BaseActivity.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity$PageType;", "", "(Ljava/lang/String;I)V", "DEFAULT", "MAIN", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PageType extends Enum<PageType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageType[] $VALUES;
        public static final PageType DEFAULT = new PageType("DEFAULT", 0);
        public static final PageType MAIN = new PageType("MAIN", 1);

        private static final /* synthetic */ PageType[] $values() {
            return new PageType[]{DEFAULT, MAIN};
        }

        static {
            PageType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PageType(String str, int i) {
        }

        public static EnumEntries<PageType> getEntries() {
            return $ENTRIES;
        }

        public static PageType valueOf(String str) {
            return (PageType) Enum.valueOf(PageType.class, str);
        }

        public static PageType[] values() {
            return (PageType[]) $VALUES.clone();
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void q(InteractionType interactionType);
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a();
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class d implements ecb<Object> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.ecb
        public final Object e(fcb fcb) {
            Intrinsics.checkNotNullParameter(fcb, "jc");
            e01.i().G();
            Context context = zt4.f13129a;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
            yka yka = (yka) ((GalleryApplication) context).a(yka.class);
            if (yka != null) {
                try {
                    Uri uri = amj.g;
                    Intrinsics.checkNotNullExpressionValue(uri, "BACKGROUND_COLLECT_URI");
                    yka.H0(uri);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return th;
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getClass().getSimpleName();
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<iwh> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            hwh hwh = tb5.f10271a;
            hwh hwh2 = tb5.c;
            return hwh2.c(4, this.this$0.N() + "#Decode");
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ qbe $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(qbe qbe) {
            super(0);
            this.$it = qbe;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchTouchEvent: the intercept listener is ".concat(this.$it.getClass().getSimpleName());
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Handler> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.N() + '@' + this.this$0.hashCode();
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCurrentWindowFloating;
        final /* synthetic */ boolean $isCurrentWindowMulti;
        final /* synthetic */ boolean $isFloatingWindowChanged;
        final /* synthetic */ boolean $isMultiWindowChanged;
        final /* synthetic */ boolean $isWidthChanged;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            super(0);
            this.$isFloatingWindowChanged = z;
            this.$isMultiWindowChanged = z2;
            this.$isWidthChanged = z3;
            this.$isCurrentWindowFloating = z4;
            this.$isCurrentWindowMulti = z5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAppUiStateChanged isFloatingWindowChanged=" + this.$isFloatingWindowChanged + " isMultiWindowChanged=" + this.$isMultiWindowChanged + " isWidthChanged=" + this.$isWidthChanged + " isCurrentWindowFloating=" + this.$isCurrentWindowFloating + " isCurrentWindowMulti=" + this.$isCurrentWindowMulti;
        }
    }

    /* compiled from: BaseActivity.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BaseActivity$onBackPressedWithPredictive$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseActivity this$0;

        /* compiled from: BaseActivity.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $dumpInfo;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$dumpInfo = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "dump fragmentStack:" + this.$dumpInfo;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BaseActivity baseActivity, Continuation<? super k> continuation) {
            super(2, continuation);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                j58 j58 = this.this$0.d;
                if (j58 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
                    j58 = null;
                }
                StringBuilder sb = new StringBuilder();
                List<Fragment> fragments = j58.f5755a.getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
                Iterator<T> it = fragments.iterator();
                while (it.hasNext()) {
                    sb.append("tag:" + ((Fragment) it.next()).getTag() + ';');
                }
                kg8.s("BaseActivity", 3, null, new a("current stack:" + j58.c + ", fragments:[" + ((Object) sb) + ']'), 4);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Error, fragmentSize is 0,finish the activity.";
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("onCreate: <"), (String) this.this$0.x.getValue(), Typography.greater);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("onDestroy: <"), (String) this.this$0.x.getValue(), Typography.greater);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q15.a(new StringBuilder("onPause: <"), (String) this.this$0.x.getValue(), Typography.greater);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ BaseActivity this$0;

        /* compiled from: BaseActivity.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ BaseActivity this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseActivity baseActivity) {
                super(0);
                this.this$0 = baseActivity;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return q15.a(new StringBuilder("onResume: <"), (String) this.this$0.x.getValue(), Typography.greater);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("BaseActivity", 3, new a(this.this$0));
            Resources resources = this.this$0.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            BaseActivity baseActivity = this.this$0;
            boolean U = baseActivity.U(baseActivity);
            BaseActivity baseActivity2 = this.this$0;
            md5.e(resources, U, baseActivity2.X(baseActivity2));
            this.this$0.S().m();
            this.this$0.O().m();
            int i = BaseActivity.z;
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), tfj.b(Dispatchers.INSTANCE), null, new c(null), 2, null);
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            Application application = this.this$0.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getIO(), null, new b(false, application, null), 2, null);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onWindowFocusChanged updateFloatingWindowModeOnWindowFocusChanged";
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ com.oplus.gallery.foundation.uikit.responsiveui.c $observer;
        final /* synthetic */ LifecycleOwner $owner;
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(BaseActivity baseActivity, LifecycleOwner lifecycleOwner, com.oplus.gallery.foundation.uikit.responsiveui.c cVar) {
            super(0);
            this.this$0 = baseActivity;
            this.$owner = lifecycleOwner;
            this.$observer = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AppUiResponder appUiResponder = this.this$0.m;
            if (appUiResponder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("appUiResponder");
                appUiResponder = null;
            }
            appUiResponder.w(this.$owner, this.$observer);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<iwh> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final iwh invoke() {
            return hwh.d(tb5.f10271a, 0, this.this$0.N(), 1);
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(boolean z) {
            super(0);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Predictive back setBackInterception: " + this.$enabled;
        }
    }

    /* compiled from: BaseActivity.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<gao> {
        final /* synthetic */ BaseActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(BaseActivity baseActivity) {
            super(0);
            this.this$0 = baseActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gao invoke() {
            return gao.c(this.this$0.getPackageName(), this.this$0.getClass().getName());
        }
    }

    static {
        new a();
    }

    public final void L(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        ArrayList<b> arrayList = this.q;
        if (!arrayList.contains(bVar)) {
            arrayList.add(bVar);
        }
    }

    public final boolean M() {
        boolean z2;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        synchronized (j58) {
            s6o.a();
            z2 = false;
            StackEntry c2 = j58.c(0);
            if (c2 != null) {
                BaseFragment fragment = c2.getFragment(j58.f5755a);
                if (fragment != null) {
                    boolean q2 = fragment.q2();
                    kg8.e("FragmentStack", "backPressed: current: " + fragment.getTag() + ", canBack: " + q2, null);
                    z2 = q2;
                } else {
                    kg8.K("FragmentStack", "backPressed: not found fragment , stack.size: " + j58.c.size() + ' ' + c2 + ';' + j58.c, null);
                    j58.c.pollLast();
                    z2 = true;
                }
            } else {
                kg8.K("FragmentStack", "backPressed: stack size is 0", null);
            }
        }
        return z2;
    }

    public final String N() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final iwh O() {
        return (iwh) this.j.getValue();
    }

    public boolean P() {
        return false;
    }

    public boolean Q() {
        return this.t;
    }

    public PageType R() {
        return this.s;
    }

    public final iwh S() {
        return (iwh) this.i.getValue();
    }

    public final gao T() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (gao) value;
    }

    public boolean U(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final boolean Y(String str) {
        boolean z2;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        synchronized (j58) {
            Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
            z2 = false;
            StackEntry c2 = j58.c(0);
            if (c2 != null) {
                z2 = Intrinsics.areEqual(str, c2.getTag());
            }
        }
        return z2;
    }

    public Context Z(Context context) {
        Configuration configuration;
        int i2;
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean U = U(context);
        boolean X = X(context);
        boolean z2 = md5.f7137a;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean booleanValue = ((Boolean) ps7.p0.getValue()).booleanValue();
        StringBuilder b2 = nx9.b("adjustDensity:isSupportResolutionSwitch:", booleanValue, ",supportDisplaySizeChange = ", U, " , isSupportTextSizeChange = ");
        b2.append(X);
        b2.append("displayMetrics old:");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        b2.append(md5.c(displayMetrics));
        kg8.e("DensityUtils", b2.toString(), null);
        float f3 = 1.0f;
        if (booleanValue) {
            DisplayMetrics displayMetrics2 = Resources.getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics2, "getDisplayMetrics(...)");
            if (X) {
                f3 = displayMetrics2.scaledDensity / displayMetrics2.density;
            }
            configuration = new Configuration();
            if (!md5.f7137a) {
                DisplayMetrics a2 = md5.a(context);
                if (a2 != null) {
                    int coerceAtMost = RangesKt.coerceAtMost(a2.widthPixels, a2.heightPixels);
                    if (coerceAtMost == 1080) {
                        i2 = 420;
                    } else if (coerceAtMost != 1440) {
                        i2 = 480;
                    } else {
                        i2 = 560;
                    }
                    float floatValue = ((Number) tgc.f(Float.valueOf(((float) a2.densityDpi) / ((float) i2)), Float.valueOf(0.85f), Float.valueOf(1.125f))).floatValue();
                    kg8.e("DensityUtils", "adjust2KDensity. Default, density=" + a2.density + ", scaledDensity=" + (a2.density * f3) + ", densityDpi=" + a2.densityDpi, null);
                    if (ps7.p()) {
                        f2 = a2.density;
                    } else {
                        f2 = ((float) coerceAtMost) / 360.0f;
                    }
                    float f4 = (float) 160;
                    md5.b = (int) (f2 * f4);
                    md5.c = (int) (f2 * floatValue * f4);
                    md5.f7137a = true;
                }
            }
            configuration.fontScale = f3;
            if (U) {
                md5.d(configuration, md5.c);
            } else {
                md5.d(configuration, md5.b);
            }
        } else {
            Configuration configuration2 = new Configuration();
            DisplayMetrics displayMetrics3 = Resources.getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics3, "getDisplayMetrics(...)");
            if (X) {
                f3 = displayMetrics3.scaledDensity / displayMetrics3.density;
            }
            configuration2.fontScale = f3;
            if (!U) {
                md5.d(configuration2, ((Number) md5.d.getValue()).intValue());
            }
            configuration = configuration2;
        }
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        StringBuilder sb = new StringBuilder("adjustDensity:displayMetrics new:");
        DisplayMetrics displayMetrics4 = createConfigurationContext.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics4, "getDisplayMetrics(...)");
        sb.append(md5.c(displayMetrics4));
        kg8.e("DensityUtils", sb.toString(), null);
        Intrinsics.checkNotNull(createConfigurationContext);
        return createConfigurationContext;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        boolean b2 = bVar.h.b();
        AppUiResponder.c<Boolean> cVar = bVar.i;
        boolean b3 = cVar.b();
        boolean b4 = bVar.f14055a.b();
        boolean booleanValue = bVar.h.f14056a.booleanValue();
        boolean booleanValue2 = cVar.f14056a.booleanValue();
        kg8.c("BaseActivity", 3, new j(b2, b3, b4, booleanValue, booleanValue2));
        if (b2 || b4) {
            ogj.t(this, booleanValue);
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new d(applicationContext, b2, b3, booleanValue, booleanValue2, null), 2, null);
    }

    public final void a0() {
        int j2 = j();
        if (j2 > 1) {
            if (M()) {
                b0();
            }
            if (j() == 0) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new k(this, null), 2, null);
                kg8.s("BaseActivity", 3, null, l.INSTANCE, 4);
                finish();
            }
        } else if (j2 >= 1 && !M()) {
        } else {
            if (P()) {
                moveTaskToBack(false);
                return;
            }
            BaseActivity$onCreate$2 baseActivity$onCreate$2 = this.u;
            if (baseActivity$onCreate$2 != null) {
                baseActivity$onCreate$2.setEnabled(false);
            }
            getOnBackPressedDispatcher().onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.attachBaseContext(Z(context));
    }

    public final boolean b0() {
        boolean z2;
        String tag;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        synchronized (j58) {
            s6o.a();
            StackEntry peekLast = j58.c.peekLast();
            if (peekLast == null || (tag = peekLast.getTag()) == null) {
                kg8.e("FragmentStack", "pop: stack size is 0", null);
                z2 = false;
            } else {
                z2 = j58.u(1, tag);
            }
        }
        return z2;
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final StackEntry c(int i2) {
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.c(i2);
    }

    public final void c0(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.q.remove(bVar);
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final HashMap<String, l58> d() {
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.d();
    }

    public void d0(boolean z2, Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "anim");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
        for (b bVar : this.q) {
            bVar.q(InteractionType.KEY);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        if (motionEvent.getAction() == 0) {
            for (b bVar : this.q) {
                bVar.q(InteractionType.TOUCH);
            }
            for (qbe qbe : this.o) {
                if (qbe.a(motionEvent)) {
                    kg8.c("BaseActivity", 3, new g(qbe));
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: finally extract failed */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        hwh hwh = tb5.f10271a;
        hwh.getClass();
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        u0k u0k = (u0k) hwh.e.getValue();
        u0k.getClass();
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        ReentrantReadWriteLock.ReadLock readLock = u0k.f10606a.readLock();
        readLock.lock();
        try {
            printWriter.println("dump: --------------start--------------");
            for (vzj vzj = u0k.c; vzj != null; vzj = vzj.b) {
                printWriter.println("dump: " + vzj);
            }
            printWriter.println("dump: currentNode: " + u0k.e);
            printWriter.println("dump: size: " + u0k.b);
            printWriter.println("dump: ---------------end---------------");
            Unit unit = Unit.INSTANCE;
            readLock.unlock();
            super.dump(str, fileDescriptor, printWriter, strArr);
        } catch (Throwable th) {
            readLock.unlock();
            throw th;
        }
    }

    public final void e0(boolean z2) {
        if (!h01.a()) {
            return;
        }
        if (z2 || j() <= 1) {
            BaseActivity$onCreate$2 baseActivity$onCreate$2 = this.u;
            if (baseActivity$onCreate$2 != null) {
                baseActivity$onCreate$2.setEnabled(z2);
            }
            kg8.c("BaseActivity", 3, new t(z2));
        }
    }

    public final void f0() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(R$id.base_fragment_container);
        setContentView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    public boolean g0() {
        Intent intent = getIntent();
        if (intent == null || !intent.getBooleanExtra("key_should_finish_activity", false)) {
            return false;
        }
        return true;
    }

    public final void h0(int i2, String str, Bundle bundle, uaa uaa, int[] iArr) {
        Intrinsics.checkNotNullParameter(str, "routerName");
        Intrinsics.checkNotNullParameter(uaa, "fragmentStack");
        Intrinsics.checkNotNullParameter(iArr, "anim");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        pkh pkh = new pkh(str);
        Intrinsics.checkNotNull(supportFragmentManager);
        i58.e(supportFragmentManager, null, i2, pkh, null, null, bundle, uaa, true, iArr, 0, 521);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public hma i() {
        return new zya(this);
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final int j() {
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.j();
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final AppUiResponder.b k() {
        AppUiResponder appUiResponder = this.m;
        if (appUiResponder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appUiResponder");
            appUiResponder = null;
        }
        return appUiResponder.k();
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final void l(com.oplus.gallery.foundation.uikit.responsiveui.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "observer");
        AppUiResponder appUiResponder = this.m;
        if (appUiResponder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appUiResponder");
            appUiResponder = null;
        }
        appUiResponder.l(cVar);
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final StackEntry o(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.o(str);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "onBackPressedWithPredictive()", imports = {}))
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        a0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x012a A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onConfigurationChanged(android.content.res.Configuration r9) {
        /*
        // Method dump skipped, instructions count: 299
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.uikit.activity.BaseActivity.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList parcelableArrayList;
        Lifecycle.State state;
        String str;
        this.m = new AppUiResponder(this);
        this.n = new IntentSenderNotifier(this);
        qi8.d("BaseActivity.initFragmentStack");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.d = new j58(supportFragmentManager);
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
        HashMap<String, l58> d2 = d();
        Intrinsics.checkNotNullParameter(supportFragmentManager2, "fm");
        Intrinsics.checkNotNullParameter(d2, "stateMap");
        new ArrayList();
        if (!(bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("fragmentStack.key")) == null)) {
            j58 j58 = this.d;
            if (j58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
                j58 = null;
            }
            Intrinsics.checkNotNull(j58, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.FragmentStack");
            LinkedList<StackEntry> linkedList = j58.c;
            linkedList.clear();
            linkedList.addAll(parcelableArrayList);
            int size = parcelableArrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager3, "getSupportFragmentManager(...)");
                BaseFragment fragment = ((StackEntry) parcelableArrayList.get(i2)).getFragment(supportFragmentManager3);
                if (fragment != null) {
                    if (fragment.q == null) {
                        FragmentManager supportFragmentManager4 = getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager4, "getSupportFragmentManager(...)");
                        fragment.q = new l58(supportFragmentManager4, d());
                    }
                    l58 l58 = fragment.q;
                    Intrinsics.checkNotNull(l58);
                    String tag = ((StackEntry) parcelableArrayList.get(i2)).getTag();
                    if (i2 < parcelableArrayList.size() - 1) {
                        state = Lifecycle.State.STARTED;
                    } else {
                        state = Lifecycle.State.RESUMED;
                    }
                    StackEntry stackEntry = (StackEntry) CollectionsKt.getOrNull(parcelableArrayList, i2 - 1);
                    if (stackEntry != null) {
                        str = stackEntry.getTag();
                    } else {
                        str = null;
                    }
                    l58.c(tag, state, str, Lifecycle.State.STARTED);
                }
            }
        }
        qi8.g();
        super.onCreate(bundle);
        qi8.d("BaseActivity.onCreate");
        kg8.c("BaseActivity", 3, new m(this));
        int i3 = getResources().getConfiguration().uiMode & 48;
        if (bundle == null || !bundle.getBoolean("key_should_finish_activity", false) || bundle.getInt("key_save_instance_current_ui_mode", 16) == i3) {
            this.g = i3;
            this.l = new WeakReference<>(this);
            w(this, this);
            qi8.b("BaseActivity.registerZoomWindowObserver", new wk1(this));
            boolean e2 = bq4.e("is_tablet", false, 6);
            boolean e3 = bq4.e("is_fold", false, 6);
            Configuration configuration = getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            if (!v28.a(e2, e3, configuration)) {
                kg8.H("BaseActivity", 3, tk1.INSTANCE);
            } else {
                getWindow().getDecorView().setOnTouchListener(new View.OnTouchListener(e2, e3) { // from class: com.oplus.aiunit.vision.rk1
                    public final /* synthetic */ boolean b;
                    public final /* synthetic */ boolean c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        boolean z2;
                        int i4 = BaseActivity.z;
                        BaseActivity baseActivity = BaseActivity.this;
                        Intrinsics.checkNotNullParameter(baseActivity, "this$0");
                        boolean z3 = true;
                        if (motionEvent == null || motionEvent.getAction() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            Intrinsics.checkNotNull(view);
                            Intrinsics.checkNotNull(motionEvent);
                            Intrinsics.checkNotNullParameter(view, "<this>");
                            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
                            int x = (int) motionEvent.getX();
                            int y = (int) motionEvent.getY();
                            int scaledWindowTouchSlop = ViewConfiguration.get(view.getContext()).getScaledWindowTouchSlop();
                            int i5 = -scaledWindowTouchSlop;
                            if (x >= i5 && y >= i5 && x <= view.getWidth() + scaledWindowTouchSlop && y <= view.getHeight() + scaledWindowTouchSlop) {
                                z3 = false;
                            }
                            if (z3) {
                                kg8.c("BaseActivity", 3, new uk1(baseActivity));
                                nt ntVar = nt.f7752a;
                                for (WeakReference weakReference : nt.b()) {
                                    Activity activity = (Activity) weakReference.get();
                                    if (activity != null) {
                                        Configuration configuration2 = activity.getResources().getConfiguration();
                                        Intrinsics.checkNotNullExpressionValue(configuration2, "getConfiguration(...)");
                                        if (v28.a(this.b, this.c, configuration2)) {
                                            kg8.c("BaseActivity", 3, new vk1(activity));
                                            activity.finish();
                                        }
                                    }
                                }
                            }
                        }
                        return false;
                    }
                });
            }
            if (csd.b(30)) {
                Window window = getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                n4o.d(window, true);
            }
            BaseActivity$onCreate$2 baseActivity$onCreate$2 = new BaseActivity$onCreate$2(this);
            getOnBackPressedDispatcher().addCallback(this, baseActivity$onCreate$2);
            this.u = baseActivity$onCreate$2;
            qi8.g();
            return;
        }
        finish();
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kg8.c("BaseActivity", 3, new n(this));
        S().k();
        O().k();
        ((Handler) this.k.getValue()).removeCallbacksAndMessages(null);
        T().f(this);
        AppUiResponder appUiResponder = this.m;
        if (appUiResponder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appUiResponder");
            appUiResponder = null;
        }
        appUiResponder.c.f(appUiResponder);
        appUiResponder.e.clear();
        appUiResponder.h.clear();
        IntentSenderNotifier intentSenderNotifier = this.n;
        if (intentSenderNotifier != null) {
            ActivityResultLauncher<IntentSenderRequest> activityResultLauncher = intentSenderNotifier.b;
            if (activityResultLauncher != null) {
                activityResultLauncher.unregister();
            }
            intentSenderNotifier.b = null;
        }
        this.n = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        boolean z2;
        BaseFragment fragment;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        j58.getClass();
        s6o.a();
        StackEntry c2 = j58.c(0);
        if (c2 == null || (fragment = c2.getFragment(j58.f5755a)) == null) {
            kg8.e("FragmentStack", "keyDown: stack size is 0", null);
            z2 = false;
        } else {
            z2 = fragment.r2(i2);
            kg8.e("FragmentStack", "keyDown: current: " + fragment.getTag() + ", canBack: " + z2, null);
        }
        if (z2 || super.onKeyDown(i2, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i2, KeyEvent keyEvent) {
        boolean z2;
        BaseFragment fragment;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        j58.getClass();
        s6o.a();
        StackEntry c2 = j58.c(0);
        if (c2 == null || (fragment = c2.getFragment(j58.f5755a)) == null) {
            kg8.e("FragmentStack", "keyLongPress: stack size is 0", null);
            z2 = false;
        } else {
            z2 = fragment.s2(i2);
            kg8.e("FragmentStack", "keyLongPress: current: " + fragment.getTag() + ", canBack: " + z2, null);
        }
        if (z2 || super.onKeyLongPress(i2, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyMultiple(int i2, int i3, KeyEvent keyEvent) {
        BaseFragment fragment;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        j58.getClass();
        s6o.a();
        StackEntry c2 = j58.c(0);
        if (c2 == null || (fragment = c2.getFragment(j58.f5755a)) == null) {
            kg8.e("FragmentStack", "keyMultiple: stack size is 0", null);
            return false;
        }
        boolean t2 = fragment.t2(i2, i3);
        kg8.e("FragmentStack", "keyMultiple: current: " + fragment.getTag() + ", canBack: " + t2, null);
        return t2;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        boolean z2;
        BaseFragment fragment;
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        j58.getClass();
        s6o.a();
        StackEntry c2 = j58.c(0);
        if (c2 == null || (fragment = c2.getFragment(j58.f5755a)) == null) {
            kg8.e("FragmentStack", "keyUp: stack size is 0", null);
            z2 = false;
        } else {
            z2 = fragment.u2(i2);
            kg8.e("FragmentStack", "keyUp: current: " + fragment.getTag() + ", canBack: " + z2, null);
        }
        if (z2 || super.onKeyUp(i2, keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        qi8.d("BaseActivity.onPause");
        kg8.c("BaseActivity", 3, new o(this));
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getIO(), null, new b(true, application, null), 2, null);
        S().l();
        O().l();
        qi8.g();
        LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(this);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, tfj.b(Dispatchers.INSTANCE), null, new a(applicationContext, "onPause", N(), null), 2, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, tfj.b(Dispatchers.INSTANCE), null, new a(applicationContext, "onResume", N(), null), 2, null);
        qi8.b("BaseActivity.onResume", new p(this));
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putInt("key_save_instance_current_ui_mode", this.g);
        bundle.putBoolean("key_should_finish_activity", g0());
        super.onSaveInstanceState(bundle);
        if (!Q()) {
            Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle2 != null) {
                bundle2.remove("android:support:fragments");
            }
        } else {
            j58 j58 = this.d;
            if (j58 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
                j58 = null;
            }
            bundle.putParcelableArrayList("fragmentStack.key", new ArrayList<>(j58.c));
        }
        kg8.b("BaseActivity", 3, "onSaveInstanceState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        qi8.d("BaseActivity.onStart");
        super.onStart();
        qi8.b("BaseActivity.checkWideGamutColor", new sk1(this));
        S().h(new d());
        qi8.g();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        boolean z2;
        Intrinsics.checkNotNullParameter(layoutParams, "params");
        super.onWindowAttributesChanged(layoutParams);
        Integer num = this.h;
        boolean z3 = true;
        if (num != null && num.intValue() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (layoutParams.getColorMode() != 2) {
            z3 = false;
        }
        if (z3 != z2) {
            Iterator<c> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
        this.h = Integer.valueOf(layoutParams.getColorMode());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            if (!this.p) {
                gao T = T();
                T.f = T.d();
                kg8.c("BaseActivity", 3, q.INSTANCE);
            }
            this.p = false;
        }
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final boolean p(int i2, boolean z2, String str, boolean z3) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.p(i2, z2, str, z3);
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final void s(StackEntry stackEntry) {
        Intrinsics.checkNotNullParameter(stackEntry, "stackEntry");
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        j58.s(stackEntry);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i2) {
        super.setContentView(i2);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // com.oplus.aiunit.vision.uaa
    public final boolean u(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        j58 j58 = this.d;
        if (j58 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentStack");
            j58 = null;
        }
        return j58.u(i2, str);
    }

    @Override // com.oplus.aiunit.vision.dba
    public final boolean v() {
        gao T = T();
        if (!T.g) {
            T.f = T.d();
            T.g = true;
        }
        return T.f;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.d
    public final void w(LifecycleOwner lifecycleOwner, com.oplus.gallery.foundation.uikit.responsiveui.c cVar) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(cVar, "observer");
        qi8.b("BaseActivity.registerAppUiObserver", new r(this, lifecycleOwner, cVar));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // com.oplus.aiunit.vision.gao.b
    public void E(boolean z2) {
    }
}
