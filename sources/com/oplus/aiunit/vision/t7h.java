package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.k8h;
import com.oplus.gallery.framework.abilities.transform.MediaType;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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

/* compiled from: PickerShareConvertHelper.kt */
@SourceDebugExtension({"SMAP\nPickerShareConvertHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerShareConvertHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerShareConvertHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1#2:318\n*E\n"})
/* loaded from: classes9.dex */
public final class t7h {
    public static final a i = new a();
    public static volatile t7h j;

    /* renamed from: a  reason: collision with root package name */
    public t5o f10239a;
    public List<fue> b;
    public b c;
    public boolean d;
    public final dt9 e = new dt9(0);
    public final dt9 f = new dt9(0);
    public final Lazy g = LazyKt.lazy(d.INSTANCE);
    public final Lazy h = LazyKt.lazy(new e(this));

    /* compiled from: PickerShareConvertHelper.kt */
    @SourceDebugExtension({"SMAP\nPickerShareConvertHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerShareConvertHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerShareConvertHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1#2:318\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: PickerShareConvertHelper.kt */
    /* loaded from: classes9.dex */
    public interface b {
        void a(int i, Map<fue, Uri> map);
    }

    /* compiled from: PickerShareConvertHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<Map<MediaType, List<fue>>, Unit> {
        final /* synthetic */ Boolean $isNeedConvertImage;
        final /* synthetic */ Boolean $isNeedConvertVideo;
        final /* synthetic */ String $packageName;
        final /* synthetic */ t7h this$0;

        /* compiled from: PickerShareConvertHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.openabilitypage.photopicker.securityshare.PickerShareConvertHelper$checkConvertAndShare$1$1$1", f = "PickerShareConvertHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Boolean $isNeedConvertImage;
            final /* synthetic */ Boolean $isNeedConvertVideo;
            final /* synthetic */ String $packageName;
            final /* synthetic */ Map<MediaType, List<fue>> $pathsMap;
            int label;
            final /* synthetic */ t7h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map<MediaType, List<fue>> map, t7h t7h, Boolean bool, Boolean bool2, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$pathsMap = map;
                this.this$0 = t7h;
                this.$isNeedConvertImage = bool;
                this.$isNeedConvertVideo = bool2;
                this.$packageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$pathsMap, this.this$0, this.$isNeedConvertImage, this.$isNeedConvertVideo, this.$packageName, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:109:0x02a9  */
            /* JADX WARNING: Removed duplicated region for block: B:110:0x02b7  */
            /* JADX WARNING: Removed duplicated region for block: B:135:0x0367  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                /*
                // Method dump skipped, instructions count: 910
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t7h.c.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(t7h t7h, Boolean bool, Boolean bool2, String str) {
            super(1);
            this.this$0 = t7h;
            this.$isNeedConvertImage = bool;
            this.$isNeedConvertVideo = bool2;
            this.$packageName = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<MediaType, List<fue>> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<MediaType, List<fue>> map) {
            Intrinsics.checkNotNullParameter(map, "pathsMap");
            kg8.b("PickerShareConvertHelper", 3, "MSG_TYPE_DETECT_END. ");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(map, this.this$0, this.$isNeedConvertImage, this.$isNeedConvertVideo, this.$packageName, null), 2, null);
        }
    }

    /* compiled from: PickerShareConvertHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<h99> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final h99 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new h99(context);
        }
    }

    /* compiled from: PickerShareConvertHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<k8h> {
        final /* synthetic */ t7h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(t7h t7h) {
            super(0);
            this.this$0 = t7h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final k8h invoke() {
            t5o t5o = this.this$0.f10239a;
            if (t5o == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workerSession");
                t5o = null;
            }
            return new k8h(t5o, TransformMode.HIDDEN_DIR_MEDIA);
        }
    }

    public final void a() {
        k8h k8h = (k8h) this.h.getValue();
        if (k8h != null) {
            Iterator it = k8h.c.iterator();
            while (it.hasNext()) {
                uoa uoa = ((k8h.b) it.next()).f6221a;
                if (uoa != null) {
                    uoa.cancel();
                }
            }
        }
    }

    public final void b(Boolean bool, Boolean bool2, String str) {
        String str2;
        ArrayList arrayList;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        dt9 dt9 = this.e;
        dt9.getClass();
        Intrinsics.checkNotNullParameter("0", "<set-?>");
        dt9.f3407a = "0";
        dt9 dt92 = this.f;
        dt92.getClass();
        Intrinsics.checkNotNullParameter("0", "<set-?>");
        dt92.f3407a = "0";
        dt9.b = 0;
        dt92.b = 0;
        List<fue> list = this.b;
        if (list != null) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            k8h k8h = (k8h) this.h.getValue();
            if (k8h != null) {
                c cVar = new c(this, bool, bool2, str);
                k8h.f6220a.i(new gm9(arrayList), new wd8(arrayList, new LinkedHashMap(), cVar) { // from class: com.oplus.aiunit.vision.g8h
                    public final /* synthetic */ List b;
                    public final /* synthetic */ Map c;
                    public final /* synthetic */ Function1 d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // com.oplus.aiunit.vision.wd8
                    public final void a(Future future) {
                        k8h k8h2 = k8h.this;
                        Intrinsics.checkNotNullParameter(k8h2, "this$0");
                        Map map = this.c;
                        Intrinsics.checkNotNullParameter(map, "$result");
                        Intrinsics.checkNotNullParameter(future, "future");
                        List list2 = (List) d65.b(future);
                        if (list2 != null) {
                            map.put(MediaType.HEIF, list2);
                        }
                        t5o t5o = k8h2.f6220a;
                        List list3 = this.b;
                        t5o.i(new ul9(list3), 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0031: INVOKE  
                              (r6v3 't5o' com.oplus.aiunit.vision.t5o)
                              (wrap: com.oplus.aiunit.vision.ul9 : 0x0027: CONSTRUCTOR  (r2v2 com.oplus.aiunit.vision.ul9 A[REMOVE]) = (r3v0 'list3' java.util.List) call: com.oplus.aiunit.vision.ul9.<init>(java.util.List):void type: CONSTRUCTOR)
                              (wrap: com.oplus.aiunit.vision.i8h : 0x002e: CONSTRUCTOR  (r4v0 com.oplus.aiunit.vision.i8h A[REMOVE]) = 
                              (r0v0 'k8h2' com.oplus.aiunit.vision.k8h)
                              (r3v0 'list3' java.util.List)
                              (r1v1 'map' java.util.Map)
                              (wrap: kotlin.jvm.functions.Function1 : 0x002c: IGET  (r5v1 kotlin.jvm.functions.Function1 A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.vision.g8h A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.g8h.d kotlin.jvm.functions.Function1)
                             call: com.oplus.aiunit.vision.i8h.<init>(com.oplus.aiunit.vision.k8h, java.util.List, java.util.Map, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
                             type: VIRTUAL call: com.oplus.aiunit.vision.t5o.i(com.oplus.aiunit.vision.ecb, com.oplus.aiunit.vision.wd8):com.oplus.aiunit.vision.o5o in method: com.oplus.aiunit.vision.g8h.a(java.util.concurrent.Future):void, file: classes9.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.i8h, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 15 more
                            */
                        /*
                            this = this;
                            com.oplus.aiunit.vision.k8h r0 = com.oplus.aiunit.vision.k8h.this
                            java.lang.String r1 = "this$0"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                            java.util.Map r1 = r5.c
                            java.lang.String r2 = "$result"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                            java.lang.String r2 = "future"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                            java.lang.Object r6 = com.oplus.aiunit.vision.d65.b(r6)
                            java.util.List r6 = (java.util.List) r6
                            if (r6 == 0) goto L_0x0021
                            com.oplus.gallery.framework.abilities.transform.MediaType r2 = com.oplus.gallery.framework.abilities.transform.MediaType.HEIF
                            r1.put(r2, r6)
                        L_0x0021:
                            com.oplus.aiunit.vision.t5o r6 = r0.f6220a
                            com.oplus.aiunit.vision.ul9 r2 = new com.oplus.aiunit.vision.ul9
                            java.util.List r3 = r5.b
                            r2.<init>(r3)
                            com.oplus.aiunit.vision.i8h r4 = new com.oplus.aiunit.vision.i8h
                            kotlin.jvm.functions.Function1 r5 = r5.d
                            r4.<init>(r0, r3, r1, r5)
                            r6.i(r2, r4)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g8h.a(java.util.concurrent.Future):void");
                    }
                });
                return;
            }
            return;
        }
        b bVar = this.c;
        if (bVar != null) {
            bVar.a(-3, null);
        }
    }
}
