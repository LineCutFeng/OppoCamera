package com.oplus.gallery.foundation.uikit.broadcast.bus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.of2;
import com.oplus.aiunit.vision.qgi;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.ske;
import com.oplus.aiunit.vision.xs;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ActionReceiver.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/broadcast/bus/ActionReceiver;", "Landroid/content/BroadcastReceiver;", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nActionReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionReceiver.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/ActionReceiver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1#2:198\n1313#3,2:199\n1855#4,2:201\n1855#4,2:203\n*S KotlinDebug\n*F\n+ 1 ActionReceiver.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/ActionReceiver\n*L\n71#1:199,2\n137#1:201,2\n148#1:203,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ActionReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final xs f14049a;
    public final Handler b;
    public final Function1<ske, Boolean> c;
    public volatile boolean d;
    public final LinkedHashSet e = new LinkedHashSet();
    public final LinkedHashSet f = new LinkedHashSet();

    /* compiled from: ActionReceiver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qgi $it;
        final /* synthetic */ ActionReceiver this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActionReceiver actionReceiver, qgi qgi) {
            super(0);
            this.this$0 = actionReceiver;
            this.$it = qgi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReceive] act=" + this.this$0.f14049a.f12243a + " receiver=" + this.$it.f8985a.c;
        }
    }

    /* compiled from: ActionReceiver.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ qgi $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qgi qgi, Context context, Intent intent) {
            super(0);
            this.$it = qgi;
            this.$context = context;
            this.$intent = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BroadcastReceiver broadcastReceiver = this.$it.f8985a.c;
            if (broadcastReceiver != null) {
                broadcastReceiver.onReceive(this.$context, this.$intent);
            }
        }
    }

    /* compiled from: ActionReceiver.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ActionReceiver $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActionReceiver actionReceiver) {
            super(0);
            this.$this_runCatching = actionReceiver;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            context.unregisterReceiver(this.$this_runCatching);
        }
    }

    public ActionReceiver(xs xsVar, nf2.a aVar, of2 of2) {
        Intrinsics.checkNotNullParameter(xsVar, "properties");
        Intrinsics.checkNotNullParameter(aVar, "coordinatorHandler");
        Intrinsics.checkNotNullParameter(of2, "checkOriginalReceiverActiveAction");
        this.f14049a = xsVar;
        this.b = aVar;
        this.c = of2;
    }

    public final void a() {
        Object obj;
        xs xsVar = this.f14049a;
        try {
            Result.Companion companion = Result.Companion;
            qi8.b("unregisterReceiver act=" + xsVar.f12243a, new c(this));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("ActionReceiver", "Unregister fail for action " + xsVar.f12243a, r3);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        xs xsVar = this.f14049a;
        if (!Intrinsics.areEqual(str, xsVar.f12243a)) {
            StringBuilder sb = new StringBuilder("[onReceive] ");
            if (intent != null) {
                str2 = intent.getAction();
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(" is received in the receiver of ");
            sb.append(xsVar.f12243a);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            kg8.K("ActionReceiver", sb.toString(), null);
            return;
        }
        this.b.post(new Runnable(intent, context) { // from class: com.oplus.aiunit.vision.ts
            public final /* synthetic */ Intent b;
            public final /* synthetic */ Context c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Handler handler;
                ActionReceiver actionReceiver = ActionReceiver.this;
                Intent intent2 = this.b;
                Context context2 = this.c;
                int i = ActionReceiver.g;
                Intrinsics.checkNotNullParameter(actionReceiver, "this$0");
                synchronized (actionReceiver) {
                    for (qgi qgi : actionReceiver.e) {
                        if (!actionReceiver.c.invoke(qgi.f8985a).booleanValue()) {
                            kg8.K("ActionReceiver", "[onReceive] " + qgi.f8985a + " not activated, ignore " + actionReceiver.f14049a.f12243a + FilenameUtils.EXTENSION_SEPARATOR, null);
                            nf2 nf2 = nf2.f7573a;
                            ske ske = qgi.f8985a;
                            nf2.getClass();
                            nf2.j(ske);
                        } else if (qgi.b.matchCategories(intent2.getCategories()) == null && (handler = qgi.d) != null) {
                            handler.post(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x007b: INVOKE  
                                  (r4v8 'handler' android.os.Handler)
                                  (wrap: com.oplus.aiunit.vision.us : 0x0078: CONSTRUCTOR  (r5v4 com.oplus.aiunit.vision.us A[REMOVE]) = 
                                  (r3v2 'qgi' com.oplus.aiunit.vision.qgi)
                                  (r0v0 'actionReceiver' com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver)
                                  (r7v1 'context2' android.content.Context)
                                  (r1v0 'intent2' android.content.Intent)
                                 call: com.oplus.aiunit.vision.us.<init>(com.oplus.aiunit.vision.qgi, com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver, android.content.Context, android.content.Intent):void type: CONSTRUCTOR)
                                 type: VIRTUAL call: android.os.Handler.post(java.lang.Runnable):boolean in method: com.oplus.aiunit.vision.ts.run():void, file: classes9.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:221)
                                	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                                	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(RegionGen.java:254)
                                	at jadx.core.dex.regions.SynchronizedRegion.generate(SynchronizedRegion.java:44)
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
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.us, state: NOT_LOADED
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
                                	... 37 more
                                */
                            /*
                                this = this;
                                com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver r0 = com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver.this
                                android.content.Intent r1 = r7.b
                                android.content.Context r7 = r7.c
                                int r2 = com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver.g
                                java.lang.String r2 = "this$0"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
                                monitor-enter(r0)
                                java.util.LinkedHashSet r2 = r0.e     // Catch: all -> 0x0083
                                java.util.Iterator r2 = r2.iterator()     // Catch: all -> 0x0083
                            L_0x0015:
                                boolean r3 = r2.hasNext()     // Catch: all -> 0x0083
                                if (r3 == 0) goto L_0x007f
                                java.lang.Object r3 = r2.next()     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.qgi r3 = (com.oplus.aiunit.vision.qgi) r3     // Catch: all -> 0x0083
                                kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.ske, java.lang.Boolean> r4 = r0.c     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.ske r5 = r3.f8985a     // Catch: all -> 0x0083
                                java.lang.Object r4 = r4.invoke(r5)     // Catch: all -> 0x0083
                                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: all -> 0x0083
                                boolean r4 = r4.booleanValue()     // Catch: all -> 0x0083
                                if (r4 != 0) goto L_0x0066
                                java.lang.String r4 = "ActionReceiver"
                                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0083
                                r5.<init>()     // Catch: all -> 0x0083
                                java.lang.String r6 = "[onReceive] "
                                r5.append(r6)     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.ske r6 = r3.f8985a     // Catch: all -> 0x0083
                                r5.append(r6)     // Catch: all -> 0x0083
                                java.lang.String r6 = " not activated, ignore "
                                r5.append(r6)     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.xs r6 = r0.f14049a     // Catch: all -> 0x0083
                                java.lang.String r6 = r6.f12243a     // Catch: all -> 0x0083
                                r5.append(r6)     // Catch: all -> 0x0083
                                r6 = 46
                                r5.append(r6)     // Catch: all -> 0x0083
                                java.lang.String r5 = r5.toString()     // Catch: all -> 0x0083
                                r6 = 0
                                com.oplus.aiunit.vision.kg8.K(r4, r5, r6)     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.nf2 r4 = com.oplus.aiunit.vision.nf2.f7573a     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.ske r3 = r3.f8985a     // Catch: all -> 0x0083
                                r4.getClass()     // Catch: all -> 0x0083
                                com.oplus.aiunit.vision.nf2.j(r3)     // Catch: all -> 0x0083
                                goto L_0x0015
                            L_0x0066:
                                android.content.IntentFilter r4 = r3.b     // Catch: all -> 0x0083
                                java.util.Set r5 = r1.getCategories()     // Catch: all -> 0x0083
                                java.lang.String r4 = r4.matchCategories(r5)     // Catch: all -> 0x0083
                                if (r4 != 0) goto L_0x0015
                                android.os.Handler r4 = r3.d     // Catch: all -> 0x0083
                                if (r4 == 0) goto L_0x0015
                                com.oplus.aiunit.vision.us r5 = new com.oplus.aiunit.vision.us     // Catch: all -> 0x0083
                                r5.<init>(r3, r0, r7, r1)     // Catch: all -> 0x0083
                                r4.post(r5)     // Catch: all -> 0x0083
                                goto L_0x0015
                            L_0x007f:
                                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0083
                                monitor-exit(r0)
                                return
                            L_0x0083:
                                r7 = move-exception
                                monitor-exit(r0)
                                throw r7
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ts.run():void");
                        }
                    });
                }
            }
