package com.oplus.aiunit.vision;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.o6m;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoSlotLoadingProxy.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PhotoSlotOverlayScratch.kt\ncom/oplus/gallery/photo_page/ui/PhotoSlotOverlayScratch\n*L\n1#1,1556:1\n1#2:1557\n45#3,2:1558\n76#3,2:1560\n45#3,2:1562\n76#3,2:1564\n45#3,2:1566\n45#3,2:1568\n76#3,2:1570\n*S KotlinDebug\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy\n*L\n984#1:1558,2\n1003#1:1560,2\n1027#1:1562,2\n1046#1:1564,2\n1075#1:1566,2\n1146#1:1568,2\n1160#1:1570,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vvg implements bxk {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f11432a;
    public final PhotoViewModel b;
    public final com.oplus.gallery.photo_page.ui.b c;
    public final ArrayList d = new ArrayList();
    public final nxg e = new nxg();
    public final Lazy f = LazyKt.lazy(r.INSTANCE);
    public g g;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ vvg this$0;

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* renamed from: com.oplus.aiunit.vision.vvg$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0516a extends Lambda implements Function0<String> {
            public static final C0516a INSTANCE = new C0516a();

            public C0516a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "PhotoSlotLoadingProxy.viewDataSetUpdated";
            }
        }

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ vvg this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(vvg vvg) {
                super(0);
                this.this$0 = vvg;
            }

            /* JADX WARNING: Removed duplicated region for block: B:27:0x00bf A[SYNTHETIC] */
            /* JADX WARNING: Removed duplicated region for block: B:29:0x0008 A[SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke() {
                /*
                    r9 = this;
                    com.oplus.aiunit.vision.vvg r9 = r9.this$0
                    java.util.ArrayList r0 = r9.d
                    java.util.Iterator r0 = r0.iterator()
                L_0x0008:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L_0x00c4
                    java.lang.Object r1 = r0.next()
                    com.oplus.aiunit.vision.vvg$b r1 = (com.oplus.aiunit.vision.vvg.b) r1
                    com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = r9.b
                    com.oplus.gallery.photo_page.viewmodel.dataloading.j r2 = r2.H()
                    com.oplus.aiunit.vision.v2h r2 = com.oplus.aiunit.vision.e7j.i(r2)
                    r3 = 0
                    if (r2 == 0) goto L_0x002a
                    int r4 = r1.a()
                    com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r2 = r2.a(r4)
                    goto L_0x002b
                L_0x002a:
                    r2 = r3
                L_0x002b:
                    java.lang.String r4 = "bindDataRequest"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
                    com.oplus.aiunit.vision.t7l r4 = r1.f11433a
                    boolean r4 = r4.c()
                    java.lang.String r5 = "PhotoSlotLoadingProxy"
                    if (r4 != 0) goto L_0x00a7
                    com.oplus.aiunit.vision.t7l r4 = r1.f11433a
                    boolean r6 = r4.d()
                    if (r6 == 0) goto L_0x0043
                    goto L_0x00a7
                L_0x0043:
                    if (r2 != 0) goto L_0x005c
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    java.lang.String r4 = "[handleBindDataRequest] data is null, slot="
                    r2.<init>(r4)
                    int r1 = r1.a()
                    r2.append(r1)
                    java.lang.String r1 = r2.toString()
                    com.oplus.aiunit.vision.kg8.e(r5, r1, r3)
                    r1 = 0
                    goto L_0x00bd
                L_0x005c:
                    int r6 = r1.a()
                    int r7 = r2.b
                    com.oplus.aiunit.vision.vvg$c r8 = r1.b
                    if (r7 != r6) goto L_0x008f
                    int r6 = r1.a()
                    r7 = -1
                    if (r6 != r7) goto L_0x006e
                    goto L_0x008f
                L_0x006e:
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    java.lang.String r7 = "[handleBindDataRequest] bind data, slot="
                    r6.<init>(r7)
                    int r1 = r1.a()
                    r6.append(r1)
                    java.lang.String r1 = ", itemData:"
                    r6.append(r1)
                    r6.append(r2)
                    java.lang.String r1 = r6.toString()
                    com.oplus.aiunit.vision.kg8.e(r5, r1, r3)
                    r9.u(r4, r2, r8)
                    goto L_0x00bc
                L_0x008f:
                    com.oplus.aiunit.vision.wvg r3 = new com.oplus.aiunit.vision.wvg
                    r3.<init>(r2, r1)
                    r1 = 2
                    com.oplus.aiunit.vision.kg8.i(r5, r3, r1)
                    java.lang.String r1 = "failedAction"
                    java.lang.String r2 = "reply.failure.invalid_data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                    r4.b(r2)
                    r8.a()
                    goto L_0x00bc
                L_0x00a7:
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    java.lang.String r4 = "[handleBindDataRequest] reply is invalid, slot="
                    r2.<init>(r4)
                    int r1 = r1.a()
                    r2.append(r1)
                    java.lang.String r1 = r2.toString()
                    com.oplus.aiunit.vision.kg8.e(r5, r1, r3)
                L_0x00bc:
                    r1 = 1
                L_0x00bd:
                    if (r1 == 0) goto L_0x0008
                    r0.remove()
                    goto L_0x0008
                L_0x00c4:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vvg.a.b.invoke():void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vvg vvg) {
            super(1);
            this.this$0 = vvg;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num);
            return Unit.INSTANCE;
        }

        public final void invoke(Integer num) {
            qi8.c(C0516a.INSTANCE, new b(this.this$0));
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;
        final /* synthetic */ e $stage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(e eVar, t7l t7l) {
            super(0);
            this.$stage = eVar;
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            com.oplus.gallery.photopager.d dVar;
            StringBuilder sb = new StringBuilder();
            sb.append(this.$stage);
            sb.append(".start.");
            t7l t7l = this.$reply;
            sb.append((t7l == null || (dVar = t7l.f10242a) == null) ? null : Integer.valueOf(dVar.b));
            return sb.toString();
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes9.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final t7l f11433a;
        public final c b;

        public b(t7l t7l, c cVar) {
            Intrinsics.checkNotNullParameter(t7l, "reply");
            Intrinsics.checkNotNullParameter(cVar, "confirmBlock");
            this.f11433a = t7l;
            this.b = cVar;
        }

        public final int a() {
            return this.f11433a.f10242a.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f11433a, bVar.f11433a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f11433a.hashCode() * 31);
        }

        public final String toString() {
            return "BindDataRequest(reply=" + this.f11433a + ", confirmBlock=" + this.b + ')';
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$watchReplyMethod$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1556:1\n1855#2,2:1557\n1855#2,2:1559\n1855#2,2:1561\n*S KotlinDebug\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$watchReplyMethod$2\n*L\n850#1:1557,2\n862#1:1559,2\n847#1:1561,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b0 extends Lambda implements Function0<Result<? extends c>> {
        final /* synthetic */ Function1<c, Unit> $block;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ e $stage;
        final /* synthetic */ vvg this$0;

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ t7l $reply;
            final /* synthetic */ e $stage;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar, t7l t7l) {
                super(0);
                this.$stage = eVar;
                this.$reply = t7l;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                com.oplus.gallery.photopager.d dVar;
                com.oplus.gallery.photopager.d dVar2;
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.$stage);
                sb.append("] ┏━━ start:  slot=");
                t7l t7l = this.$reply;
                Object obj = null;
                sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
                sb.append(", canceled=");
                t7l t7l2 = this.$reply;
                sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
                sb.append(", viewData=");
                t7l t7l3 = this.$reply;
                if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                    obj = dVar.g;
                }
                return gx2.a(sb, obj, " ━━┓");
            }
        }

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ t7l $reply;
            final /* synthetic */ e $stage;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(e eVar, t7l t7l) {
                super(0);
                this.$stage = eVar;
                this.$reply = t7l;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                com.oplus.gallery.photopager.d dVar;
                com.oplus.gallery.photopager.d dVar2;
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.$stage);
                sb.append("] ┗━━ failed: slot=");
                t7l t7l = this.$reply;
                Object obj = null;
                sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
                sb.append(", canceled=");
                t7l t7l2 = this.$reply;
                sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
                sb.append(", viewData=");
                t7l t7l3 = this.$reply;
                if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                    obj = dVar.g;
                }
                return gx2.a(sb, obj, " ━━┛");
            }
        }

        /* compiled from: PhotoSlotLoadingProxy.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ t7l $reply;
            final /* synthetic */ e $stage;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(e eVar, t7l t7l) {
                super(0);
                this.$stage = eVar;
                this.$reply = t7l;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                com.oplus.gallery.photopager.d dVar;
                com.oplus.gallery.photopager.d dVar2;
                StringBuilder sb = new StringBuilder("[");
                sb.append(this.$stage);
                sb.append("] ┗━━ finish: slot=");
                t7l t7l = this.$reply;
                Object obj = null;
                sb.append((t7l == null || (dVar2 = t7l.f10242a) == null) ? null : Integer.valueOf(dVar2.b));
                sb.append(", canceled=");
                t7l t7l2 = this.$reply;
                sb.append(t7l2 != null ? Boolean.valueOf(t7l2.c()) : null);
                sb.append(", viewData=");
                t7l t7l3 = this.$reply;
                if (!(t7l3 == null || (dVar = t7l3.f10242a) == null)) {
                    obj = dVar.g;
                }
                return gx2.a(sb, obj, " ━━┛");
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.vvg$c, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(t7l t7l, vvg vvg, e eVar, Function1<? super c, Unit> function1) {
            super(0);
            this.$reply = t7l;
            this.this$0 = vvg;
            this.$stage = eVar;
            this.$block = function1;
        }

        /* access modifiers changed from: private */
        public static final void invoke_d1pmJ48$lambda$1(vvg vvg, h hVar, e eVar, t7l t7l) {
            List<f> list;
            List<f> list2;
            Intrinsics.checkNotNullParameter(vvg, "this$0");
            Intrinsics.checkNotNullParameter(eVar, "$stage");
            vvg.getClass();
            kg8.i("PhotoSlotLoadingProxy", new c(eVar, t7l), 2);
            if (!(hVar == null || (list = hVar.j) == null || (list2 = CollectionsKt.toList(list)) == null)) {
                for (f fVar : list2) {
                    fVar.a(hVar, eVar);
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Result<? extends c> invoke() {
            return Result.m98boximpl(m56invoked1pmJ48());
        }

        /* renamed from: invoke-d1pmJ48  reason: not valid java name */
        public final Object m56invoked1pmJ48() {
            h hVar;
            Object obj;
            List<f> list;
            List<f> list2;
            List<f> list3;
            List<f> list4;
            t7l t7l = this.$reply;
            if (t7l != null) {
                this.this$0.getClass();
                hVar = vvg.s(t7l);
            } else {
                hVar = null;
            }
            jxg jxg = new jxg(this.this$0, hVar, this.$stage, this.$reply);
            if (!(hVar == null || (list3 = hVar.j) == null || (list4 = CollectionsKt.toList(list3)) == null)) {
                e eVar = this.$stage;
                for (f fVar : list4) {
                    fVar.b(hVar, eVar);
                }
            }
            this.this$0.getClass();
            kg8.i("PhotoSlotLoadingProxy", new a(this.$stage, this.$reply), 2);
            Function1<c, Unit> function1 = this.$block;
            try {
                Result.Companion companion = Result.Companion;
                function1.invoke(jxg);
                obj = Result.m99constructorimpl(jxg);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            t7l t7l2 = this.$reply;
            vvg vvg = this.this$0;
            e eVar2 = this.$stage;
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                if (t7l2 != null) {
                    t7l2.b("reply.failure.fault");
                }
                vvg.getClass();
                kg8.q("PhotoSlotLoadingProxy", r5, new b(eVar2, t7l2));
                if (!(hVar == null || (list = hVar.j) == null || (list2 = CollectionsKt.toList(list)) == null)) {
                    for (f fVar2 : list2) {
                        fVar2.a(hVar, eVar2);
                    }
                }
            }
            return obj;
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a();
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class d implements f {

        /* renamed from: a  reason: collision with root package name */
        public final e f11434a;
        public final h b;
        public final boolean c = true;
        public final Runnable d;

        public d(e eVar, h hVar, rvg rvg) {
            Intrinsics.checkNotNullParameter(eVar, "targetLoadingStage");
            Intrinsics.checkNotNullParameter(hVar, "targetSlotViewData");
            Intrinsics.checkNotNullParameter(rvg, TrackHelper.KEY_ACTION_NAME);
            this.f11434a = eVar;
            this.b = hVar;
            this.d = rvg;
        }

        @Override // com.oplus.aiunit.vision.vvg.f
        public final void a(h hVar, e eVar) {
            Intrinsics.checkNotNullParameter(hVar, "slotViewData");
            Intrinsics.checkNotNullParameter(eVar, "loadingStage");
            if (eVar == this.f11434a && Intrinsics.areEqual(hVar, this.b)) {
                if (this.c) {
                    hVar.j.remove(this);
                }
                this.d.run();
            }
        }

        @Override // com.oplus.aiunit.vision.vvg.f
        public final void b(h hVar, e eVar) {
            Intrinsics.checkNotNullParameter(hVar, "slotViewData");
            Intrinsics.checkNotNullParameter(eVar, "loadingStage");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class e extends Enum<e> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        private final String logName;
        public static final e CACHE_DATA = new e("CACHE_DATA", 0, "shouldCacheData");
        public static final e BIND_DATA = new e("BIND_DATA", 1, "shouldBindData");
        public static final e PREPARE_THUMBNAIL = new e("PREPARE_THUMBNAIL", 2, "shouldPrepareThumbnail");
        public static final e PREPARE_CONTENT_RENDERER = new e("PREPARE_CONTENT_RENDERER", 3, "shouldPrepareContentRenderer");
        public static final e PREPARE_CONTENT = new e("PREPARE_CONTENT", 4, "shouldPrepareContent");
        public static final e START_PRESENTATION = new e("START_PRESENTATION", 5, "shouldStartPresentation");
        public static final e STOP_PRESENTATION = new e("STOP_PRESENTATION", 6, "shouldStopPresentation");
        public static final e RELEASE_CONTENT = new e("RELEASE_CONTENT", 7, "shouldReleaseContent");
        public static final e RELEASE_CONTENT_RENDERER = new e("RELEASE_CONTENT_RENDERER", 8, "shouldRecycleContentRenderer");
        public static final e RELEASE_THUMBNAIL = new e("RELEASE_THUMBNAIL", 9, "shouldReleaseThumbnail");
        public static final e UNBIND_DATA = new e("UNBIND_DATA", 10, "shouldUnbindData");

        private static final /* synthetic */ e[] $values() {
            return new e[]{CACHE_DATA, BIND_DATA, PREPARE_THUMBNAIL, PREPARE_CONTENT_RENDERER, PREPARE_CONTENT, START_PRESENTATION, STOP_PRESENTATION, RELEASE_CONTENT, RELEASE_CONTENT_RENDERER, RELEASE_THUMBNAIL, UNBIND_DATA};
        }

        static {
            e[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private e(String str, int i, String str2) {
            this.logName = str2;
        }

        public static EnumEntries<e> getEntries() {
            return $ENTRIES;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        @Override // java.lang.Enum, java.lang.Object
        public String toString() {
            return this.logName + '(' + name() + ')';
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public interface f {
        void a(h hVar, e eVar);

        void b(h hVar, e eVar);
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f11435a;
        public final Runnable b;

        public g(int i, ywg ywg) {
            Intrinsics.checkNotNullParameter(ywg, "task");
            this.f11435a = i;
            this.b = ywg;
        }

        public final boolean equals(Object obj) {
            g gVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && this.f11435a == (gVar = (g) obj).f11435a && Intrinsics.areEqual(this.b, gVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f11435a) * 31);
        }

        public final String toString() {
            return "PendingSlotLoadingTask(slot=" + this.f11435a + ", task=" + this.b + ')';
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public final int f11436a;
        public PhotoItemViewData b;
        public o6m c;
        public Drawable d;
        public zv5<View, Drawable> e;
        public kbf f;
        public w0h g;
        public PhotoPlaybackOverlay h;
        public lpf i;
        public final List<f> j;
        public boolean k;

        public h() {
            throw null;
        }

        public h(int i, PhotoItemViewData photoItemViewData, int i2) {
            photoItemViewData = (i2 & 2) != 0 ? null : photoItemViewData;
            ArrayList arrayList = (i2 & 512) != 0 ? new ArrayList() : null;
            Intrinsics.checkNotNullParameter(arrayList, "loadingStageObservers");
            this.f11436a = i;
            this.b = photoItemViewData;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = null;
            this.j = arrayList;
            this.k = false;
        }

        public final boolean equals(Object obj) {
            h hVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof h) && this.f11436a == (hVar = (h) obj).f11436a && Intrinsics.areEqual(this.b, hVar.b) && Intrinsics.areEqual(this.c, hVar.c) && Intrinsics.areEqual(this.d, hVar.d) && Intrinsics.areEqual(this.e, hVar.e) && Intrinsics.areEqual(this.f, hVar.f) && Intrinsics.areEqual(this.g, hVar.g) && Intrinsics.areEqual(this.h, hVar.h) && Intrinsics.areEqual(this.i, hVar.i) && Intrinsics.areEqual(this.j, hVar.j) && this.k == hVar.k) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int hashCode = Integer.hashCode(this.f11436a) * 31;
            PhotoItemViewData photoItemViewData = this.b;
            int i8 = 0;
            if (photoItemViewData == null) {
                i = 0;
            } else {
                i = photoItemViewData.hashCode();
            }
            int i9 = (hashCode + i) * 31;
            o6m o6m = this.c;
            if (o6m == null) {
                i2 = 0;
            } else {
                i2 = o6m.hashCode();
            }
            int i10 = (i9 + i2) * 31;
            Drawable drawable = this.d;
            if (drawable == null) {
                i3 = 0;
            } else {
                i3 = drawable.hashCode();
            }
            int i11 = (i10 + i3) * 31;
            zv5<View, Drawable> zv5 = this.e;
            if (zv5 == null) {
                i4 = 0;
            } else {
                i4 = zv5.hashCode();
            }
            int i12 = (i11 + i4) * 31;
            kbf kbf = this.f;
            if (kbf == null) {
                i5 = 0;
            } else {
                i5 = kbf.hashCode();
            }
            int i13 = (i12 + i5) * 31;
            w0h w0h = this.g;
            if (w0h == null) {
                i6 = 0;
            } else {
                i6 = w0h.hashCode();
            }
            int i14 = (i13 + i6) * 31;
            PhotoPlaybackOverlay photoPlaybackOverlay = this.h;
            if (photoPlaybackOverlay == null) {
                i7 = 0;
            } else {
                i7 = photoPlaybackOverlay.hashCode();
            }
            int i15 = (i14 + i7) * 31;
            lpf lpf = this.i;
            if (lpf != null) {
                i8 = lpf.hashCode();
            }
            return Boolean.hashCode(this.k) + ra3.a(this.j, (i15 + i8) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SlotViewData(slot=");
            sb.append(this.f11436a);
            sb.append(", itemViewData=");
            sb.append(this.b);
            sb.append(", thumbnailDrawable=");
            sb.append(this.c);
            sb.append(", contentDrawable=");
            sb.append(this.d);
            sb.append(", contentRenderer=");
            sb.append(this.e);
            sb.append(", photoCastingOverlay=");
            sb.append(this.f);
            sb.append(", photoTipsOverlay=");
            sb.append(this.g);
            sb.append(", photoPlaybackOverlay=");
            sb.append(this.h);
            sb.append(", photoDetailsOverlay=");
            sb.append(this.i);
            sb.append(", loadingStageObservers=");
            sb.append(this.j);
            sb.append(", isResetRotationRequested=");
            return lg2.c(sb, this.k, ')');
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class i {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11437a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.PREPARE_THUMBNAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.PREPARE_CONTENT_RENDERER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.PREPARE_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11437a = iArr;
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function1<String, Boolean> {
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(vvg vvg) {
            super(1);
            this.this$0 = vvg;
        }

        public final Boolean invoke(String str) {
            Object obj;
            PhotoItemViewData a2;
            PhotoPageManagementViewModel S = this.this$0.b.S();
            int i = S.j;
            boolean z = false;
            IntRange intRange = new IntRange(i, (S.k > 0.0f ? 1 : (S.k == 0.0f ? 0 : -1)) == 0 ? i : i + 1);
            vvg vvg = this.this$0;
            Iterator<Integer> it = intRange.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Integer next = it.next();
                int intValue = next.intValue();
                v2h i2 = e7j.i(vvg.b.H());
                if (!(i2 == null || (a2 = i2.a(intValue)) == null)) {
                    obj = a2.c;
                }
                if (Intrinsics.areEqual(str, obj)) {
                    obj = next;
                    break;
                }
            }
            if (obj != null) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function2<Drawable, Drawable, Unit> {
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(vvg vvg, PhotoItemViewData photoItemViewData) {
            super(2);
            this.this$0 = vvg;
            this.$itemViewData = photoItemViewData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable, Drawable drawable2) {
            invoke(drawable, drawable2);
            return Unit.INSTANCE;
        }

        public final void invoke(Drawable drawable, Drawable drawable2) {
            int i;
            vvg vvg = this.this$0;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            PhotoViewModel photoViewModel = vvg.b;
            PhotoItemViewData f = e7j.f(photoViewModel.H());
            if (f != null && photoItemViewData.d == (i = f.d)) {
                i9f C = photoViewModel.C();
                i9f.b bVar = new i9f.b(i, System.currentTimeMillis(), drawable, drawable2);
                C.getClass();
                Intrinsics.checkNotNullParameter(bVar, "loadingStatus");
                bd2.g(C.f, bVar);
            }
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoSlotLoadingProxy$handleViewDataBound$1", f = "PhotoSlotLoadingProxy.kt", i = {}, l = {921}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ c $confirmBlock;
        final /* synthetic */ PhotoItemViewData $itemData;
        final /* synthetic */ t7l $reply;
        int label;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(PhotoItemViewData photoItemViewData, vvg vvg, t7l t7l, c cVar, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$itemData = photoItemViewData;
            this.this$0 = vvg;
            this.$reply = t7l;
            this.$confirmBlock = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.$itemData, this.this$0, this.$reply, this.$confirmBlock, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            String str3;
            PhotoItemViewData a2;
            String str4;
            PhotoItemViewData a3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.d("PhotoSlotLoadingProxy.correct_itemViewData");
                PhotoItemViewData photoItemViewData = this.$itemData;
                this.label = 1;
                if (exf.a(photoItemViewData, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qi8.g();
            vvg vvg = this.this$0;
            t7l t7l = this.$reply;
            PhotoItemViewData photoItemViewData2 = this.$itemData;
            c cVar = this.$confirmBlock;
            vvg.getClass();
            t7l.f10242a.e.j = vvg.w(photoItemViewData2);
            com.oplus.gallery.photopager.d dVar = t7l.f10242a;
            dVar.g = new h(dVar.b, photoItemViewData2, 2044);
            vvg.B(t7l, null);
            for (kxg kxg : CollectionsKt.toSet(dVar.o)) {
                dVar.d(kxg);
            }
            h t = vvg.t(dVar);
            com.oplus.gallery.photo_page.ui.b bVar = vvg.c;
            if (t != null) {
                if (!vvg.v(t)) {
                    kg8.c("PhotoSlotLoadingProxy", 3, new kwg(dVar, t));
                } else {
                    w0h w0h = t.g;
                    if (w0h != null) {
                        if (!vvg.v(t)) {
                            kg8.i("PhotoSlotLoadingProxy", new lwg(dVar, t), 2);
                        } else {
                            kg8.i("PhotoSlotLoadingProxy", new mwg(dVar, t), 2);
                            View view = w0h.f11514a;
                            if (view.getVisibility() != 0) {
                                z = false;
                            }
                            if (!z) {
                                w0h.a();
                                view.setVisibility(0);
                                dVar.c(w0h);
                            }
                        }
                    } else if (bVar != null) {
                        bVar.a(w0h.class, dVar.b, new ovg(dVar, t, vvg));
                    }
                }
            }
            h t2 = vvg.t(dVar);
            PhotoViewModel photoViewModel = vvg.b;
            if (t2 != null) {
                v2h i2 = e7j.i(photoViewModel.H());
                if (i2 == null || (a3 = i2.a(dVar.b)) == null) {
                    str4 = null;
                } else {
                    str4 = a3.h;
                }
                boolean n = t0d.n(str4);
                if (n) {
                    jwg jwg = new jwg(n, vvg, dVar);
                    kbf kbf = t2.f;
                    if (kbf != null) {
                        jwg.invoke((jwg) kbf);
                        dVar.c(kbf);
                    } else if (bVar != null) {
                        bVar.a(kbf.class, dVar.b, new pvg(t2, jwg, dVar));
                    }
                }
            }
            h t3 = vvg.t(dVar);
            if (t3 != null) {
                v2h i3 = e7j.i(photoViewModel.H());
                if (i3 == null || (a2 = i3.a(dVar.b)) == null) {
                    str2 = null;
                } else {
                    str2 = a2.h;
                }
                if (!t0d.n(str2)) {
                    kg8.e("PhotoSlotLoadingProxy", "[setupPhotoPlaybackOverlay], not video, no need set Playback overlay", null);
                } else {
                    PhotoPlaybackOverlay photoPlaybackOverlay = t3.h;
                    if (photoPlaybackOverlay != null) {
                        int i4 = dVar.b;
                        if (i4 != photoPlaybackOverlay.q) {
                            photoPlaybackOverlay.q = i4;
                        }
                        PhotoItemViewData photoItemViewData3 = t3.b;
                        if (photoItemViewData3 != null) {
                            str3 = photoItemViewData3.c;
                        } else {
                            str3 = null;
                        }
                        photoPlaybackOverlay.r = str3;
                        dVar.c(photoPlaybackOverlay);
                    } else if (bVar != null) {
                        bVar.a(PhotoPlaybackOverlay.class, dVar.b, new qvg(dVar, t3));
                    }
                }
            }
            h t4 = vvg.t(dVar);
            if (t4 != null) {
                lpf lpf = t4.i;
                if (lpf != null) {
                    lpf.e = dVar;
                    PhotoItemViewData photoItemViewData4 = t4.b;
                    if (photoItemViewData4 != null) {
                        str = photoItemViewData4.c;
                    } else {
                        str = null;
                    }
                    lpf.d = str;
                    dVar.c(lpf);
                } else if (bVar != null) {
                    bVar.a(lpf.class, dVar.b, new nq(t4, dVar));
                }
            }
            vvg.e.d(com.oplus.gallery.photo_page.viewmodel.pagemanagement.q.a(photoItemViewData2, null), dVar.e());
            t7l.e();
            cVar.a();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ g $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(g gVar) {
            super(0);
            this.$this_apply = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[shouldReleaseContent] <pending release task (slot="), this.$this_apply.f11435a, ")> end pending.");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performAttachContentToRenderer] replay is isCancelled";
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[performAttachContentToRenderer] slot="), this.$reply.f10242a.b, ", waiting thumbnail ready for video");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "performAttachContentToRenderer:set content " + this.$reply.f10242a.b;
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ c $this_performAttachContentToRenderer;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(t7l t7l, Drawable drawable, vvg vvg, c cVar) {
            super(1);
            this.$reply = t7l;
            this.$drawable = drawable;
            this.this$0 = vvg;
            this.$this_performAttachContentToRenderer = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                this.$reply.e();
                Drawable drawable = this.$drawable;
                if (drawable instanceof e9m) {
                    d9m o = this.this$0.b.E().o();
                    c7m c7m = ((e9m) this.$drawable).w;
                    Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    o.a((t0h) c7m);
                } else if (drawable instanceof oj) {
                    ppa.a(this.this$0.b.a0(), ((oj) this.$drawable).b.hashCode(), ((oj) this.$drawable).b.e.b, "ACTION_CREATE", null, new WeakReference(((oj) this.$drawable).b), null, 40);
                }
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            vvg.o(this.this$0, this.$reply.f10242a, "shouldPrepareContent");
            this.$this_performAttachContentToRenderer.a();
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<ConcurrentHashMap<String, dy2>> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, dy2> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class s implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f11438a;

        public s(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f11438a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f11438a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f11438a;
        }

        public final int hashCode() {
            return this.f11438a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f11438a.invoke(obj);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSlotRecommendSizeIfNeed] slot="), this.$reply.f10242a.b, ". Invalid width or height. Skip.");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSlotRecommendSizeIfNeed] slot="), this.$reply.f10242a.b, ". Invalid drawable width or height. Skip.");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSlotRecommendSizeIfNeed] slot="), this.$reply.f10242a.b, ", pixelWidthHeightRatio not equal to 1.0 shouldn't set recommend size by viewData width and height.");
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class w extends Lambda implements Function1<c, Unit> {
        public static final w INSTANCE = new w();

        public w() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
            cVar.a();
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ h $slotViewData;
        final /* synthetic */ com.oplus.gallery.photopager.d $this_tearDownPhotoTipsOverlay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(com.oplus.gallery.photopager.d dVar, h hVar, String str) {
            super(0);
            this.$this_tearDownPhotoTipsOverlay = dVar;
            this.$slotViewData = hVar;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tearDownPhotoTipsOverlay] tearDown, slot=" + this.$this_tearDownPhotoTipsOverlay.b + ", viewData=" + this.$slotViewData + ", entrance=" + this.$entrance;
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$tearDownPhotoTipsOverlay$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 PhotoSlotOverlayScratch.kt\ncom/oplus/gallery/photo_page/ui/PhotoSlotOverlayScratch\n*L\n1#1,1556:1\n1#2:1557\n76#3,2:1558\n*S KotlinDebug\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$tearDownPhotoTipsOverlay$2\n*L\n1111#1:1558,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class y extends Lambda implements Function0<Unit> {
        final /* synthetic */ w0h $photoTipsOverlay;
        final /* synthetic */ h $slotViewData;
        final /* synthetic */ com.oplus.gallery.photopager.d $this_tearDownPhotoTipsOverlay;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(w0h w0h, com.oplus.gallery.photopager.d dVar, vvg vvg, h hVar) {
            super(0);
            this.$photoTipsOverlay = w0h;
            this.$this_tearDownPhotoTipsOverlay = dVar;
            this.this$0 = vvg;
            this.$slotViewData = hVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$photoTipsOverlay.f11514a.setVisibility(8);
            this.$this_tearDownPhotoTipsOverlay.d(this.$photoTipsOverlay);
            com.oplus.gallery.photo_page.ui.b bVar = this.this$0.c;
            if (bVar != null) {
                bVar.b(w0h.class, this.$slotViewData.f11436a, this.$photoTipsOverlay);
            }
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ String $entrance;
        final /* synthetic */ h $slotViewData;
        final /* synthetic */ com.oplus.gallery.photopager.d $this_tearDownPhotoTipsOverlay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(com.oplus.gallery.photopager.d dVar, h hVar, String str) {
            super(0);
            this.$this_tearDownPhotoTipsOverlay = dVar;
            this.$slotViewData = hVar;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tearDownPhotoTipsOverlay] ignore, no tipsOverlay, slot=" + this.$this_tearDownPhotoTipsOverlay.b + ", viewData=" + this.$slotViewData + ", entrance=" + this.$entrance;
        }
    }

    public vvg(LifecycleOwner lifecycleOwner, PhotoViewModel photoViewModel, com.oplus.gallery.photo_page.ui.b bVar) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(photoViewModel, "mainViewModel");
        this.f11432a = lifecycleOwner;
        this.b = photoViewModel;
        this.c = bVar;
        photoViewModel.H().h.observe(lifecycleOwner, new s(new a(this)));
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), Dispatchers.getMain().getImmediate(), null, new xvg(this, null), 2, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), Dispatchers.getMain().getImmediate(), null, new zvg(this, null), 2, null);
    }

    public static void B(t7l t7l, Drawable drawable) {
        PhotoItemViewData photoItemViewData = s(t7l).b;
        if (photoItemViewData != null) {
            int g2 = photoItemViewData.g();
            int c2 = photoItemViewData.c();
            if (g2 <= 0 || c2 <= 0) {
                kg8.P("PhotoSlotLoadingProxy", null, new t(t7l), 2);
                return;
            }
            Intrinsics.checkNotNullParameter(photoItemViewData, "<this>");
            if (ExtraMap.getInt$default(photoItemViewData.k, "mediaRotation", 0, 2, null) % 180 != 0) {
                g2 = photoItemViewData.c();
                c2 = photoItemViewData.g();
            }
            if (drawable != null) {
                if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                    kg8.P("PhotoSlotLoadingProxy", null, new u(t7l), 2);
                } else if (t0d.n(photoItemViewData.h) && !tgc.j(((float) g2) / ((float) c2), ((float) drawable.getIntrinsicWidth()) / ((float) drawable.getIntrinsicHeight()), 0.01f)) {
                    kg8.i("PhotoSlotLoadingProxy", new v(t7l), 2);
                    return;
                }
            }
            t7l.f10242a.f().setRecommendSize(new Size(g2, c2));
        }
    }

    public static final boolean b(vvg vvg, t7l t7l) {
        vvg.getClass();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.I(new bwg(booleanRef, zv5.k(), vvg));
        }
        PhotoItemViewData photoItemViewData = s(t7l).b;
        if (photoItemViewData != null) {
            vvg.b.E().q(photoItemViewData, new etk.a());
        }
        k3c.a(new StringBuilder("releaseContent isReleased = "), booleanRef.element, "PhotoSlotLoadingProxy", null);
        return booleanRef.element;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object e(com.oplus.aiunit.vision.vvg r6, com.oplus.aiunit.vision.t7l r7, android.graphics.drawable.Drawable r8, kotlin.coroutines.Continuation r9) {
        /*
            r6.getClass()
            boolean r0 = r9 instanceof com.oplus.aiunit.vision.hwg
            if (r0 == 0) goto L_0x0016
            r0 = r9
            com.oplus.aiunit.vision.hwg r0 = (com.oplus.aiunit.vision.hwg) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.hwg r0 = new com.oplus.aiunit.vision.hwg
            r0.<init>(r6, r9)
        L_0x001b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x004a
            if (r2 != r3) goto L_0x0042
            java.lang.Object r6 = r0.L$4
            com.oplus.aiunit.vision.o6m r6 = (com.oplus.aiunit.vision.o6m) r6
            java.lang.Object r7 = r0.L$3
            com.oplus.aiunit.vision.o6m r7 = (com.oplus.aiunit.vision.o6m) r7
            java.lang.Object r7 = r0.L$2
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r7 = (com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData) r7
            java.lang.Object r8 = r0.L$1
            com.oplus.aiunit.vision.t7l r8 = (com.oplus.aiunit.vision.t7l) r8
            java.lang.Object r0 = r0.L$0
            com.oplus.aiunit.vision.vvg r0 = (com.oplus.aiunit.vision.vvg) r0
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r7
            r7 = r8
            goto L_0x008b
        L_0x0042:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x004a:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.aiunit.vision.vvg$h r9 = s(r7)
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r9 = r9.b
            if (r9 != 0) goto L_0x0059
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x00d7
        L_0x0059:
            com.oplus.aiunit.vision.o6m r2 = r6.q(r7, r9)
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r4 = r6.b
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r4 = r4.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c> r4 = r4.n
            java.lang.Object r4 = r4.getValue()
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$c r4 = (com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel.c) r4
            if (r4 == 0) goto L_0x0070
            boolean r4 = r4.I
            goto L_0x0071
        L_0x0070:
            r4 = 0
        L_0x0071:
            com.oplus.aiunit.vision.o6m$a r5 = new com.oplus.aiunit.vision.o6m$a
            r5.<init>(r4)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r9
            r0.L$3 = r2
            r0.L$4 = r2
            r0.label = r3
            java.lang.Object r8 = r2.f(r9, r8, r5, r0)
            if (r8 != r1) goto L_0x0089
            goto L_0x00d7
        L_0x0089:
            r0 = r6
            r6 = r2
        L_0x008b:
            com.oplus.gallery.photopager.d r8 = r7.f10242a
            r8.v(r6)
            java.util.concurrent.ConcurrentHashMap r6 = r0.r()
            java.lang.String r8 = r9.c
            java.lang.Object r6 = r6.get(r8)
            com.oplus.aiunit.vision.dy2 r6 = (com.oplus.aiunit.vision.dy2) r6
            if (r6 == 0) goto L_0x00a1
            r6.cancel()
        L_0x00a1:
            java.util.concurrent.ConcurrentHashMap r6 = r0.r()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r8 = r0.b
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r8 = r8.S()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r8 = r8.u
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            com.oplus.aiunit.vision.iwg r2 = new com.oplus.aiunit.vision.iwg
            r2.<init>(r0, r9, r7)
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.String r7 = "lifecycleOwner"
            androidx.lifecycle.LifecycleOwner r0 = r0.f11432a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            java.lang.String r7 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
            com.oplus.aiunit.vision.mob r7 = new com.oplus.aiunit.vision.mob
            r7.<init>(r1, r2)
            com.oplus.aiunit.vision.kob r7 = com.oplus.aiunit.vision.bd2.e(r8, r0, r7)
            java.lang.String r8 = r9.c
            r6.put(r8, r7)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00d7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vvg.e(com.oplus.aiunit.vision.vvg, com.oplus.aiunit.vision.t7l, android.graphics.drawable.Drawable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean j(vvg vvg, t7l t7l, etk etk) {
        int g2;
        int i2;
        v2h i3;
        IntRange intRange;
        PhotoViewModel photoViewModel = vvg.b;
        Lifecycle lifecycle = photoViewModel.b;
        if ((lifecycle != null && lifecycle.getCurrentState().compareTo(Lifecycle.State.CREATED) <= 0) || (g2 = e7j.g(photoViewModel.H())) == -1) {
            return true;
        }
        boolean z2 = false;
        if (etk instanceof etk.b) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        if (Math.abs(t7l.f10242a.b - g2) > i2 || (i3 = e7j.i(photoViewModel.H())) == null || (intRange = i3.f11076a.c) == null || intRange.isEmpty()) {
            return true;
        }
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i4 = t7l.f10242a.b;
        if (first <= i4 && i4 <= last) {
            z2 = true;
        }
        if (!z2) {
            return true;
        }
        return vvg.x(t7l);
    }

    public static final void o(vvg vvg, com.oplus.gallery.photopager.d dVar, String str) {
        boolean z2;
        vvg.getClass();
        h t2 = t(dVar);
        if (t2 == null || vvg.v(t2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            vvg.C(dVar, str.concat("-tearDownPhotoTipsOverlayIfNeeded"));
        }
    }

    public static final void p(vvg vvg, t7l t7l) {
        PhotoItemViewData a2;
        String str;
        v2h i2 = e7j.i(vvg.b.H());
        if (i2 != null && (a2 = i2.a(t7l.f10242a.b)) != null) {
            PhotoItemViewData photoItemViewData = s(t7l).b;
            if (photoItemViewData != null) {
                str = photoItemViewData.c;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(a2.c, str)) {
                t7l.f10242a.e.j = vvg.w(a2);
                s(t7l).b = a2;
                return;
            }
            kg8.P("PhotoSlotLoadingProxy", null, new ixg(a2, vvg, t7l), 2);
        }
    }

    public static h s(t7l t7l) {
        h hVar;
        com.oplus.gallery.photopager.d dVar = t7l.f10242a;
        Object obj = dVar.g;
        if (obj instanceof h) {
            hVar = (h) obj;
        } else {
            hVar = null;
        }
        if (hVar == null) {
            return new h(dVar.b, null, 2046);
        }
        return hVar;
    }

    public static h t(com.oplus.gallery.photopager.d dVar) {
        Object obj = dVar.g;
        if (obj instanceof h) {
            return (h) obj;
        }
        return null;
    }

    public static void z(e eVar, t7l t7l) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (t7l.f10242a.e().m.j.e % ((float) 360) == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z6 = !z2;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        int i2 = i.f11437a[eVar.ordinal()];
        com.oplus.gallery.photopager.d dVar = t7l.f10242a;
        if (i2 == 1) {
            if (!z6 || dVar.l.a(d.c.b.b)) {
                z3 = false;
            } else {
                z3 = true;
            }
            booleanRef.element = z3;
            if (z6 && !z3) {
                z5 = true;
            }
            booleanRef2.element = z5;
        } else if (i2 == 2) {
            if (!z6 || !s(t7l).k) {
                z4 = false;
            } else {
                z4 = true;
            }
            booleanRef.element = z4;
            booleanRef2.element = false;
        } else if (i2 != 3) {
            kg8.u("PhotoSlotLoadingProxy", null, new cwg(eVar), 2);
            return;
        } else {
            booleanRef.element = z6;
            booleanRef2.element = false;
        }
        kg8.z("PhotoSlotLoadingProxy", null, new dwg(t7l, eVar, z6, booleanRef, booleanRef2));
        s(t7l).k = booleanRef2.element;
        if (booleanRef.element) {
            gwk gwk = dVar.e;
            gwk.h = true;
            gwk.l();
        }
    }

    public final void A(g gVar) {
        if (!Intrinsics.areEqual(gVar, this.g)) {
            g gVar2 = this.g;
            if (gVar2 != null) {
                kg8.c("PhotoSlotLoadingProxy", 3, new m(gVar2));
                gVar2.b.run();
            }
            this.g = gVar;
        }
    }

    public final void C(com.oplus.gallery.photopager.d dVar, String str) {
        h t2 = t(dVar);
        if (t2 != null) {
            w0h w0h = t2.g;
            if (w0h != null) {
                t2.g = null;
                kg8.i("PhotoSlotLoadingProxy", new x(dVar, t2, str), 2);
                y yVar = new y(w0h, dVar, this, t2);
                Intrinsics.checkNotNullParameter(yVar, "onHideAnimCompleted");
                u0h u0h = new u0h(yVar, w0h);
                AnimatorSet animatorSet = w0h.c;
                if (animatorSet != null) {
                    animatorSet.end();
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w0h.b, View.ALPHA, 1.0f, 0.0f);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(w0h.g);
                ofFloat.addListener(new v0h(u0h));
                ofFloat.start();
                return;
            }
            kg8.i("PhotoSlotLoadingProxy", new z(dVar, t2, str), 2);
        }
    }

    public final void D(e eVar, t7l t7l, Function1<? super c, Unit> function1) {
        qi8.c(new a0(eVar, t7l), new b0(t7l, this, eVar, function1));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        D(e.BIND_DATA, u22, new qwg(u22, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        D(e.RELEASE_CONTENT, bpi, new zwg(this, bpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        D(e.PREPARE_CONTENT, zmh, new swg(zmh, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        D(e.START_PRESENTATION, z6l, new bxg(z6l, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        D(e.RELEASE_THUMBNAIL, gpi, new axg(this, gpi));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        D(e.STOP_PRESENTATION, jcl, new cxg(jcl, this));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        D(e.RELEASE_CONTENT_RENDERER, oki, new xwg(this, oki));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i2, int i3) {
        D(e.CACHE_DATA, null, w.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        D(e.PREPARE_THUMBNAIL, fnh, new wwg(this, fnh));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        D(e.UNBIND_DATA, c4n, new dxg(this, c4n));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        D(e.PREPARE_CONTENT_RENDERER, bnh, new uwg(this, bnh));
    }

    public final o6m q(t7l t7l, PhotoItemViewData photoItemViewData) {
        String str;
        o6m o6m = s(t7l).c;
        if (o6m == null) {
            j jVar = new j(this);
            PhotoViewModel photoViewModel = this.b;
            o6m = new o6m(photoViewModel, jVar);
            PhotoInputArgumentsViewModel J = photoViewModel.J();
            Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
            Intrinsics.checkNotNullParameter(J, "argumentsViewModel");
            boolean z2 = false;
            if (photoItemViewData.i != 1) {
                kg8.e("PhotoSlotForceMediumQualityThumbnailHelper", "isNeedForceTransition mediaType != MEDIA_TYPE_IMAGE", null);
            } else {
                InvokeFrom value = J.e.getValue();
                if (value != null) {
                    str = value.b;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual("from_camera", str)) {
                    kg8.e("PhotoSlotForceMediumQualityThumbnailHelper", "isNeedForceTransition KEY_FROM_CAMERA != invokeFrom", null);
                } else {
                    String string = J.o().getString("media-item-path");
                    if (!Intrinsics.areEqual(photoItemViewData.c, string)) {
                        kg8.e("PhotoSlotForceMediumQualityThumbnailHelper", "isNeedForceTransition id != currentMediaItemPath", null);
                    } else {
                        MutableLiveData<Integer> mutableLiveData = J.r;
                        Integer value2 = mutableLiveData.getValue();
                        if (value2 != null && 1 == value2.intValue()) {
                            Integer value3 = mutableLiveData.getValue();
                            if (value3 == null || value3.intValue() != 0) {
                                kg8.e("PhotoInputArgumentsViewModel", "resetTransitionType", null);
                                bd2.f(mutableLiveData, 0);
                                new Intent(J.o).removeExtra("requestedTransitionType");
                            }
                            kg8.i("PhotoSlotForceMediumQualityThumbnailHelper", new nvg(photoItemViewData, string), 2);
                            z2 = true;
                        } else {
                            kg8.e("PhotoSlotForceMediumQualityThumbnailHelper", "isNeedForceTransition transitionType.value!=1", null);
                        }
                    }
                }
            }
            if (!z2) {
                kg8.i("ThumbnailTransitionDrawable", r6m.INSTANCE, 2);
            } else if (o6m.i(o6m.c.TRANSITION_WAIT)) {
                o6m.e = true;
            }
            o6m.d = new k(this, photoItemViewData);
            s(t7l).c = o6m;
        }
        return o6m;
    }

    public final ConcurrentHashMap<String, dy2> r() {
        return (ConcurrentHashMap) this.f.getValue();
    }

    public final void u(t7l t7l, PhotoItemViewData photoItemViewData, c cVar) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.b), Dispatchers.getMain().getImmediate(), null, new l(photoItemViewData, this, t7l, cVar, null), 2, null);
    }

    public final boolean v(h hVar) {
        boolean z2;
        boolean z3;
        PhotoItemViewData photoItemViewData = hVar.b;
        if (photoItemViewData == null) {
            return false;
        }
        PhotoInputArgumentsViewModel.c value = this.b.J().n.getValue();
        if (value == null || !value.H) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (photoItemViewData.a() == PhotoItemViewData.ContentQuality.LOW) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = photoItemViewData.l.getBoolean("result_key_is_fast_capture_temporary_tmp", false);
        if ((z3 || z4) && !z2) {
            return true;
        }
        return false;
    }

    public final boolean w(PhotoItemViewData photoItemViewData) {
        boolean z2;
        PhotoInputArgumentsViewModel.c value = this.b.J().n.getValue();
        if (value == null || !value.F) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 || !photoItemViewData.k.getBoolean("isRotatable", false) || photoItemViewData.a() != PhotoItemViewData.ContentQuality.HIGH) {
            return false;
        }
        return true;
    }

    public final boolean x(t7l t7l) {
        h hVar;
        PhotoItemViewData photoItemViewData;
        PhotoItemViewData a2;
        Object obj = t7l.f10242a.g;
        if (obj instanceof h) {
            hVar = (h) obj;
        } else {
            hVar = null;
        }
        if (hVar == null || (photoItemViewData = hVar.b) == null) {
            return true;
        }
        v2h i2 = e7j.i(this.b.H());
        if (i2 == null || (a2 = i2.a(t7l.f10242a.b)) == null) {
            return false;
        }
        return !Intrinsics.areEqual(photoItemViewData.c, a2.c);
    }

    public final void y(c cVar, t7l t7l, zv5<View, Drawable> zv5, Drawable drawable) {
        boolean z2;
        boolean z3;
        k8a k8a;
        if (t7l.c()) {
            kg8.P("PhotoSlotLoadingProxy", null, n.INSTANCE, 2);
            cVar.a();
            return;
        }
        h s2 = s(t7l);
        PhotoItemViewData photoItemViewData = s2.b;
        boolean z4 = false;
        if (photoItemViewData == null || !photoItemViewData.n()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (s2.c != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || z3) {
            z(e.PREPARE_CONTENT, t7l);
            if (zv5 instanceof k8a) {
                k8a = (k8a) zv5;
            } else {
                k8a = null;
            }
            if (k8a != null) {
                Boolean w2 = k8a.w();
                int i2 = s2.f11436a;
                if (w2 == null) {
                    PhotoPageManagementViewModel.FirstFrameRenderingStatus value = this.b.S().O.getValue();
                    if (value != null && (value.isThumbnailReady() || value.isContentReady())) {
                        z4 = true;
                    }
                    kg8.e("PhotoSlotLoadingProxy", "performAttachContentToRenderer: slot = " + i2 + ",isFirstFrameReady = " + z4, null);
                    k8a.r(Boolean.valueOf(z4 ^ true));
                } else {
                    kg8.e("PhotoSlotLoadingProxy", "performAttachContentToRenderer: slot = " + i2 + ",shouldDelayPrepareContent!=null,skip ", null);
                }
            }
            kg8.c("PhotoSlotLoadingProxy", 3, new p(t7l));
            zv5.t(drawable);
            zv5.H(new q(t7l, drawable, this, cVar));
            return;
        }
        s2.j.add(new d(e.PREPARE_THUMBNAIL, s2, new rvg(this, t7l, drawable, cVar, zv5)));
        kg8.z("PhotoSlotLoadingProxy", null, new o(t7l));
    }
}
