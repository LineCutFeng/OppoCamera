package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: MenuOperation.kt */
@SourceDebugExtension({"SMAP\nMenuOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/base/MenuOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1855#2,2:237\n1#3:239\n*S KotlinDebug\n*F\n+ 1 MenuOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/base/MenuOperation\n*L\n190#1:237,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class gxc<T> implements fy2 {

    /* renamed from: a */
    public final boolean f4827a;
    public final Map<String, Object> b;
    public final Function2<String, Map<String, ? extends Object>, Unit> c;
    public final Function1<Integer, Unit> d;
    public SingleTrack f;
    public final WeakReference<Lifecycle> h;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final Pair<String, String> g = new Pair<>("default_null", "default_null");

    /* compiled from: MenuOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a */
        public WeakReference<Function1<Integer, Unit>> f4828a;

        public final void a() {
            Function1<Integer, Unit> function1;
            WeakReference<Function1<Integer, Unit>> weakReference = this.f4828a;
            if (weakReference != null && (function1 = weakReference.get()) != null) {
                function1.invoke(1);
            }
        }
    }

    /* compiled from: MenuOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a */
        public final ArrayList<zj1> f4829a;
        public final ArrayList<zj1> b;

        public b() {
            this(null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f4829a, bVar.f4829a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            ArrayList<zj1> arrayList = this.f4829a;
            if (arrayList == null) {
                i = 0;
            } else {
                i = arrayList.hashCode();
            }
            int i3 = i * 31;
            ArrayList<zj1> arrayList2 = this.b;
            if (arrayList2 != null) {
                i2 = arrayList2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "OperationList(list=" + this.f4829a + ", cShotList=" + this.b + ')';
        }

        public b(ArrayList<zj1> arrayList, ArrayList<zj1> arrayList2) {
            this.f4829a = arrayList;
            this.b = arrayList2;
        }
    }

    /* compiled from: MenuOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a */
        public final String f4830a;
        public final String b;

        public /* synthetic */ c() {
            throw null;
        }

        public c(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "result");
            this.f4830a = str;
            this.b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f4830a, cVar.f4830a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f4830a.hashCode() * 31;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TrackResult(result=");
            sb.append(this.f4830a);
            sb.append(", resultDescription=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: MenuOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.base.MenuOperation$setResult$1", f = "MenuOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMenuOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/base/MenuOperation$setResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ c $trackResult;
        int label;
        final /* synthetic */ gxc<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gxc<T> gxc, TrackCallerEntry trackCallerEntry, c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = gxc;
            this.$trackCallerEntry = trackCallerEntry;
            this.$trackResult = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, this.$trackCallerEntry, this.$trackResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            String str3;
            String str4;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                gxc<T> gxc = this.this$0;
                SingleTrack singleTrack = gxc.f;
                if (singleTrack != null) {
                    TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
                    c cVar = this.$trackResult;
                    Pair<String, String> e = gxc.e();
                    Map<String, String> c = gxc.c();
                    String str5 = null;
                    if (trackCallerEntry != null) {
                        str = trackCallerEntry.getPage();
                    } else {
                        str = null;
                    }
                    singleTrack.putProperty("caller_page", String.valueOf(str));
                    if (trackCallerEntry != null) {
                        str2 = trackCallerEntry.getPath();
                    } else {
                        str2 = null;
                    }
                    singleTrack.putProperty("caller_page_path", String.valueOf(str2));
                    singleTrack.putProperty("menu_type", gxc.f());
                    if (e != null) {
                        str3 = e.getFirst();
                    } else {
                        str3 = null;
                    }
                    singleTrack.putProperty("param_image_count", String.valueOf(str3));
                    if (e != null) {
                        str4 = e.getSecond();
                    } else {
                        str4 = null;
                    }
                    singleTrack.putProperty("param_video_count", String.valueOf(str4));
                    if (c != null) {
                        str5 = ydb.h(c);
                    }
                    if (str5 == null) {
                        str5 = "default_null";
                    } else {
                        Intrinsics.checkNotNull(str5);
                    }
                    singleTrack.putProperty("menu_param", str5);
                    singleTrack.putProperty(AppUseTimeEvent.BUNDLE_KEY_END_TIME, String.valueOf(System.currentTimeMillis()));
                    singleTrack.putProperty("result", cVar.f4830a);
                    singleTrack.putProperty("result_description", String.valueOf(cVar.b));
                    singleTrack.save();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public gxc(boolean z, Map<String, ? extends Object> map, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, Function1<? super Integer, Unit> function1) {
        WeakReference<Lifecycle> weakReference;
        Intrinsics.checkNotNullParameter(map, "paramMap");
        this.f4827a = z;
        this.b = map;
        this.c = function2;
        this.d = function1;
        Object obj = map.get("key_lifecycle_ref");
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        this.h = weakReference;
    }

    public static Pair d(List list) {
        int i;
        int i2 = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                String fue = ((fue) it.next()).toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                if (StringsKt__StringsKt.contains$default(fue, "image", false, 2, (Object) null)) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        String valueOf = String.valueOf(i);
        if (list != null) {
            i2 = list.size() - i;
        }
        return new Pair(valueOf, String.valueOf(i2));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.gxc */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(gxc gxc, String str, Map map, c cVar, boolean z, int i) {
        if ((i & 1) != 0) {
            str = "result_success";
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            cVar = new c("success", null);
        }
        if ((i & 8) != 0) {
            z = false;
        }
        gxc.l(str, map, cVar, z);
    }

    public abstract Map<String, String> c();

    public abstract Pair<String, String> e();

    public abstract String f();

    public abstract boolean h();

    public abstract T j();

    public final void k() {
        String str;
        SingleTrack singleTrack;
        a aVar;
        String str2;
        Map<String, Object> map = this.b;
        Object obj = map.get("track_id");
        WeakReference weakReference = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null || (singleTrack = (SingleTrack) kom.b.d(Reflection.getOrCreateKotlinClass(SingleTrack.class), str)) == null) {
            singleTrack = null;
        } else {
            singleTrack.putProperty(AppUseTimeEvent.BUNDLE_KEY_START_TIME, String.valueOf(System.currentTimeMillis()));
            Object obj2 = map.get("track_call_time");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            singleTrack.putProperty("call_time", String.valueOf(str2));
        }
        this.f = singleTrack;
        try {
            if (h()) {
                Object obj3 = map.get("menu_event_notifier");
                if (obj3 instanceof WeakReference) {
                    weakReference = (WeakReference) obj3;
                }
                if (!(weakReference == null || (aVar = (a) weakReference.get()) == null)) {
                    aVar.f4828a = new WeakReference<>(new hxc(this));
                }
                long currentTimeMillis = System.currentTimeMillis();
                j();
                kg8.c("MenuOperation", 3, new ixc(currentTimeMillis));
            }
        } catch (Throwable th) {
            kg8.l("MenuOperation", 3, "run,", th);
        }
    }

    public final void l(String str, Map<String, ? extends Object> map, c cVar, boolean z) {
        TrackCallerEntry trackCallerEntry;
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        Intrinsics.checkNotNullParameter(cVar, "trackResult");
        Function2<String, Map<String, ? extends Object>, Unit> function2 = this.c;
        if (function2 != null) {
            function2.invoke(str, map);
        }
        if (!z) {
            Object obj = this.b.get("track_caller_entry");
            if (obj instanceof TrackCallerEntry) {
                trackCallerEntry = (TrackCallerEntry) obj;
            } else {
                trackCallerEntry = null;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new d(this, trackCallerEntry, cVar, null), 3, null);
        }
    }

    public void g(HashMap hashMap) {
    }

    public void i(int i) {
    }
}
