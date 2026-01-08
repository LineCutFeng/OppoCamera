package com.oplus.aiunit.vision;

import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.sig;
import com.oplus.aiunit.vision.x5a;
import com.oplus.gallery.framework.abilities.cast.CastType;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CastServiceOs13.kt */
@SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n1#2:343\n*E\n"})
/* loaded from: classes9.dex */
public final class x73 extends un1 {
    public final h7a g;
    public final boolean h = true;
    public final boolean i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public u5a n;
    public List<? extends t5a> o;
    public List<? extends t5a> p;
    public List<? extends t5a> q;
    public final ArrayList r;
    public p5a s;

    /* compiled from: CastServiceOs13.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$autoCast$1", f = "CastServiceOs13.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$autoCast$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$autoCast$1\n*L\n226#1:343,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ x73 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(x73 x73, Continuation<? super a> continuation) {
            super(1, continuation);
            this.this$0 = x73;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:27:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00c5  */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x00e2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
            // Method dump skipped, instructions count: 299
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x73.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CastServiceOs13.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ t5a $castDevice;
        final /* synthetic */ boolean $this_apply;
        final /* synthetic */ x73 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(x73 x73, t5a t5a, boolean z) {
            super(0);
            this.this$0 = x73;
            this.$castDevice = t5a;
            this.$this_apply = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("isDeviceCasting, currentCast=");
            sb.append(this.this$0.s);
            sb.append(" , castingDevice=");
            t5a t5a = this.this$0.f10888a;
            sb.append(t5a != null ? t5a.d() : null);
            sb.append(" , castDevice=");
            sb.append(this.$castDevice.d());
            sb.append(" , isDeviceCasting=");
            sb.append(this.$this_apply);
            return sb.toString();
        }
    }

    /* compiled from: CastServiceOs13.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$sendAction$1", f = "CastServiceOs13.kt", i = {}, l = {300, 303}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$sendAction$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$sendAction$1\n*L\n299#1:343,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ r5a $action;
        final /* synthetic */ Function3<Integer, r5a, String, Unit> $actionStateCallback;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ x73 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(r5a r5a, x73 x73, Function3<? super Integer, ? super r5a, ? super String, Unit> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.$action = r5a;
            this.this$0 = x73;
            this.$actionStateCallback = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.$action, this.this$0, this.$actionStateCallback, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x002a
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                kotlin.ResultKt.throwOnFailure(r6)
                goto L_0x0071
            L_0x0012:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x001a:
                java.lang.Object r1 = r5.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r2 = r5.L$1
                kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
                java.lang.Object r4 = r5.L$0
                com.oplus.aiunit.vision.r5a r4 = (com.oplus.aiunit.vision.r5a) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L_0x0045
            L_0x002a:
                kotlin.ResultKt.throwOnFailure(r6)
                com.oplus.aiunit.vision.r5a r6 = r5.$action
                boolean r1 = r6 instanceof com.oplus.aiunit.vision.wl4
                if (r1 == 0) goto L_0x0060
                com.oplus.aiunit.vision.x73 r6 = r5.this$0
                java.util.List r6 = com.oplus.aiunit.vision.x73.a(r6)
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                com.oplus.aiunit.vision.r5a r1 = r5.$action
                kotlin.jvm.functions.Function3<java.lang.Integer, com.oplus.aiunit.vision.r5a, java.lang.String, kotlin.Unit> r2 = r5.$actionStateCallback
                java.util.Iterator r6 = r6.iterator()
                r4 = r1
                r1 = r6
            L_0x0045:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L_0x0071
                java.lang.Object r6 = r1.next()
                com.oplus.aiunit.vision.p5a r6 = (com.oplus.aiunit.vision.p5a) r6
                r5.L$0 = r4
                r5.L$1 = r2
                r5.L$2 = r1
                r5.label = r3
                java.lang.Object r6 = r6.t(r4, r2, r5)
                if (r6 != r0) goto L_0x0045
                return r0
            L_0x0060:
                com.oplus.aiunit.vision.x73 r1 = r5.this$0
                com.oplus.aiunit.vision.p5a r1 = r1.s
                if (r1 == 0) goto L_0x0071
                kotlin.jvm.functions.Function3<java.lang.Integer, com.oplus.aiunit.vision.r5a, java.lang.String, kotlin.Unit> r3 = r5.$actionStateCallback
                r5.label = r2
                java.lang.Object r5 = r1.t(r6, r3, r5)
                if (r5 != r0) goto L_0x0071
                return r0
            L_0x0071:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x73.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CastServiceOs13.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$startCast$1", f = "CastServiceOs13.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$startCast$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$startCast$1\n*L\n245#1:343,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ t5a $castDevice;
        Object L$0;
        int label;
        final /* synthetic */ x73 this$0;

        /* compiled from: CastServiceOs13.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f12000a;

            static {
                int[] iArr = new int[CastType.values().length];
                try {
                    iArr[CastType.HEY_CAST_OAF.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CastType.DLNA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CastType.PRESENTATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f12000a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(x73 x73, t5a t5a, Continuation<? super d> continuation) {
            super(1, continuation);
            this.this$0 = x73;
            this.$castDevice = t5a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.this$0, this.$castDevice, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p5a p5a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                x73 x73 = this.this$0;
                for (p5a p5a2 : x73.a(this.this$0)) {
                    p5a2.x(x73.c);
                }
                t5a t5a = this.$castDevice;
                x73 x732 = this.this$0;
                p5a p5a3 = x732.s;
                if (p5a3 != null) {
                    p5a3.s(null);
                }
                int i2 = a.f12000a[t5a.c().ordinal()];
                if (i2 == 1) {
                    p5a = (p5a) x732.k.getValue();
                } else if (i2 == 2) {
                    p5a = (p5a) x732.j.getValue();
                } else if (i2 == 3) {
                    p5a = (p5a) x732.l.getValue();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                x732.s = p5a;
                kg8.A("CastServiceOs13", "startCast, currentCast=" + x732.s);
                p5a p5a4 = x732.s;
                if (p5a4 != null) {
                    p5a4.s(x732.e);
                }
                p5a p5a5 = x732.s;
                if (p5a5 != null) {
                    this.L$0 = t5a;
                    this.label = 1;
                    if (p5a5.q(t5a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                t5a t5a2 = (t5a) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((d) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CastServiceOs13.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs13$stopSearch$1", f = "CastServiceOs13.kt", i = {}, l = {Constant.CODE_PASSERBY_DETECT_NOT_SUPPORT_IMAGE_SIZE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCastServiceOs13.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$stopSearch$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1855#2,2:343\n*S KotlinDebug\n*F\n+ 1 CastServiceOs13.kt\ncom/oplus/gallery/framework/abilities/cast/CastServiceOs13$stopSearch$1\n*L\n335#1:343,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ x73 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(x73 x73, Continuation<? super e> continuation) {
            super(1, continuation);
            this.this$0 = x73;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = x73.a(this.this$0).iterator();
            } else if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (it.hasNext()) {
                this.L$0 = it;
                this.label = 1;
                if (((p5a) it.next()).stopSearch() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CastServiceOs13.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAutoCasting;
        final /* synthetic */ boolean $isForceStopAdaptiveCast;
        final /* synthetic */ boolean $isScreenOn;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$isAutoCasting = z;
            this.$isScreenOn = z2;
            this.$isForceStopAdaptiveCast = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ActivityLifecycle onBackground isAutoCasting=" + this.$isAutoCasting + " isScreenOn=" + this.$isScreenOn + " isForceStopAdaptiveCast = " + this.$isForceStopAdaptiveCast;
        }
    }

    public x73(m7a m7a) {
        Intrinsics.checkNotNullParameter(m7a, "configAbility");
        this.g = m7a;
        boolean z = false;
        Boolean l6 = m7a.l6("is_region_cn", false);
        this.i = l6 != null ? l6.booleanValue() : z;
        this.j = LazyKt.lazy(new y73(this));
        this.k = LazyKt.lazy(new z73(this));
        this.l = LazyKt.lazy(new a83(this));
        this.m = LazyKt.lazy(new b83(this));
        this.r = new ArrayList();
        nt ntVar = nt.f7752a;
        nt.a(new w73(this));
    }

    public static final List a(x73 x73) {
        return (List) x73.m.getValue();
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void C3(Function0 function0, boolean z, boolean z2) {
        kg8.A("CastServiceOs13", "stopCast, currentCast=" + this.s);
        cw4.a(new f83(this, z, z2, function0, null));
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void C6(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(r5a, TrackHelper.KEY_ACTION_NAME);
        cw4.a(new c(r5a, this, function3, null));
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void M(sig.g gVar) {
        cw4.a(new d83(this, gVar, null));
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void U5(com.oplus.gallery.photo_page.ui.section.castingsection.b bVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        kg8.A("CastServiceOs13", "startSearch, needCheckPermission=" + z);
        this.n = bVar;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r.clear();
        cw4.a(new e83(this, z, null));
    }

    @VisibleForTesting(otherwise = 2)
    public final void c() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        List<? extends t5a> list = this.p;
        if (list != null) {
            arrayList.addAll(list);
        }
        List<? extends t5a> list2 = this.o;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        List<? extends t5a> list3 = this.q;
        if (list3 != null) {
            arrayList.addAll(list3);
        }
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void j0() {
        if (!this.h) {
            kg8.A("CastServiceOs13", "autoCast supportAutoCast is false");
        } else {
            cw4.a(new a(this, null));
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void k(boolean z) {
        boolean z2;
        if (!L5()) {
            kg8.e("CastServiceOs13", "ActivityLifecycle onBackground isCasting=false release", null);
            cw4.a(new c83(this, null));
            return;
        }
        boolean c2 = skh.c();
        p5a p5a = this.s;
        if (p5a == null || !p5a.u()) {
            z2 = false;
        } else {
            z2 = true;
        }
        kg8.c("CastServiceOs13", 3, new f(z2, c2, z));
        if ((z || c2) && z2) {
            x5a.a.a(this, false, true, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final boolean k8(t5a t5a) {
        boolean z;
        p5a p5a;
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        t5a t5a2 = this.f10888a;
        if (t5a2 == null || (p5a = this.s) == null) {
            z = false;
        } else {
            z = p5a.r(t5a, t5a2);
        }
        kg8.z("CastServiceOs13", null, new b(this, t5a, z));
        return z;
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void m1() {
        k(true);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean m5(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "featureName");
        if (Intrinsics.areEqual(str, "feature_intercept_on_keycode_volume_down_when_video")) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, "feature_intercept_on_keycode_volume_up_when_video");
        }
        CastType castType = null;
        if (z) {
            t5a t5a = this.f10888a;
            if (t5a != null) {
                castType = t5a.c();
            }
            if (castType == CastType.HEY_CAST_OAF) {
                return true;
            }
        } else {
            kg8.e("CastServiceOs13", "getFeature not implemented featureName=".concat(str), null);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final boolean p(int i) {
        p5a p5a = this.s;
        if (p5a != null) {
            boolean p = p5a.p(i);
            kg8.e("CastServiceOs13", "isResCouldBeCast, currentCast=" + p5a + ' ' + p, null);
            if (Intrinsics.areEqual(p5a, (p5a) this.k.getValue()) || Intrinsics.areEqual(p5a, (p5a) this.j.getValue()) ? !(!L5() || !p) : !(!p5a.v() || !p)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void q(t5a t5a) {
        Intrinsics.checkNotNullParameter(t5a, "castDevice");
        kg8.A("CastServiceOs13", "startCast, lastCast=" + this.s);
        cw4.a(new d(this, t5a, null));
    }

    @Override // com.oplus.aiunit.vision.un1, com.oplus.aiunit.vision.x5a
    public final void stopSearch() {
        kg8.A("CastServiceOs13", "stopSearch");
        this.n = null;
        cw4.a(new e(this, null));
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean w5() {
        return this.i;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
