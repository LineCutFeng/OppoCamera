package com.oplus.aiunit.aikit.base.aisdk.common;

import android.content.Context;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseDetector;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.aikit.base.callback.InnerCallback;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.aikit.base.data.BaseExpendRequestData;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import com.oplus.aiunit.aikit.base.request.CancelRequest;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.vn1;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public abstract class BaseClient<IP extends BaseInputSlot, OP extends BaseOutputSlot, D extends BaseDetector<IP, OP>> extends AIConnector<IP, OP> implements BaseClientInterface {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "BaseClient";
    private final String bizKey;
    private final Lazy cancelRequestSet$delegate = LazyKt.lazy(BaseClient$cancelRequestSet$2.INSTANCE);

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes6.dex */
    public interface RunActionErrorListener {
        void onError(ErrorCode errorCode, String str);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseClient(Context context, String str, BaseDetector<IP, OP> baseDetector, String str2) {
        super(context, baseDetector, str2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(baseDetector, "detector");
        Intrinsics.checkNotNullParameter(str2, "logTag");
        this.bizKey = str;
    }

    private final Set<String> getCancelRequestSet() {
        return (Set) this.cancelRequestSet$delegate.getValue();
    }

    private final boolean isRequestCanceled(String str) {
        return getCancelRequestSet().contains(str);
    }

    /* access modifiers changed from: private */
    public static final void processAsyn$lambda$2(BaseClient baseClient, Object obj, InnerCallback innerCallback, String str, Ref.ObjectRef objectRef) {
        Intrinsics.checkNotNullParameter(baseClient, "this$0");
        Intrinsics.checkNotNullParameter(str, "$methods");
        Intrinsics.checkNotNullParameter(objectRef, "$listener");
        baseClient.processAsynEvent(obj, innerCallback, str, (RunActionErrorListener) objectRef.element);
    }

    private final <T> void processAsynEvent(T t, InnerCallback innerCallback, String str, RunActionErrorListener runActionErrorListener) {
        runAction(new AIConnector.Action<String>(this, t, innerCallback, str, runActionErrorListener) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1
            public final /* synthetic */ InnerCallback $callback;
            public final /* synthetic */ BaseClient.RunActionErrorListener $listener;
            public final /* synthetic */ String $methods;
            public final /* synthetic */ T $request;
            public final /* synthetic */ BaseClient<IP, OP, D> this$0;

            {
                this.this$0 = r1;
                this.$request = r2;
                this.$callback = r3;
                this.$methods = r4;
                this.$listener = r5;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
                String access$getTAG = BaseClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "failure code:" + errorCode + ", msg: " + str2);
                BaseClient.RunActionErrorListener runActionErrorListener2 = this.$listener;
                if (runActionErrorListener2 != null) {
                    runActionErrorListener2.onError(errorCode, str2);
                }
                return String.valueOf(errorCode.value());
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                return this.this$0.handleInput(this.$request, this.$callback, this.$methods, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0019: RETURN  
                      (wrap: java.lang.String : 0x0015: INVOKE  (r5v2 java.lang.String A[REMOVE]) = 
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> : 0x000d: IGET  (r1v1 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.this$0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient)
                      (wrap: T : 0x000f: IGET  (r2v1 T A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$request java.lang.Object)
                      (wrap: com.oplus.aiunit.aikit.base.callback.InnerCallback : 0x0011: IGET  (r3v1 com.oplus.aiunit.aikit.base.callback.InnerCallback A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$callback com.oplus.aiunit.aikit.base.callback.InnerCallback)
                      (wrap: java.lang.String : 0x0013: IGET  (r5v1 java.lang.String A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$methods java.lang.String)
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1 : 0x000a: CONSTRUCTOR  (r0v0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1 A[REMOVE]) = 
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> : 0x0002: IGET  (r1v0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.this$0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient)
                      (wrap: T : 0x0004: IGET  (r2v0 T A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$request java.lang.Object)
                      (wrap: com.oplus.aiunit.aikit.base.callback.InnerCallback : 0x0006: IGET  (r3v0 com.oplus.aiunit.aikit.base.callback.InnerCallback A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$callback com.oplus.aiunit.aikit.base.callback.InnerCallback)
                      (wrap: java.lang.String : 0x0008: IGET  (r4v0 java.lang.String A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.$methods java.lang.String)
                     call: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1.<init>(com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, java.lang.Object, com.oplus.aiunit.aikit.base.callback.InnerCallback, java.lang.String):void type: CONSTRUCTOR)
                     type: VIRTUAL call: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.handleInput(java.lang.Object, com.oplus.aiunit.aikit.base.callback.InnerCallback, java.lang.String, com.oplus.aiunit.core.callback.IAIMessenger):java.lang.String)
                     in method: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.run():java.lang.String, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1 r0 = new com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1$run$messenger$1
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r1 = r5.this$0
                    T r2 = r5.$request
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r3 = r5.$callback
                    java.lang.String r4 = r5.$methods
                    r0.<init>(r1, r2, r3, r4)
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r1 = r5.this$0
                    T r2 = r5.$request
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r3 = r5.$callback
                    java.lang.String r5 = r5.$methods
                    java.lang.String r5 = r1.handleInput(r2, r3, r5, r0)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsynEvent$1.run():java.lang.String");
            }
        });
    }

    public static /* synthetic */ void processAsynEvent$default(BaseClient baseClient, Object obj, InnerCallback innerCallback, String str, RunActionErrorListener runActionErrorListener, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 8) != 0) {
                runActionErrorListener = null;
            }
            baseClient.processAsynEvent(obj, innerCallback, str, runActionErrorListener);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processAsynEvent");
    }

    private final <T> String processSynEvent(T t, InnerCallback innerCallback, String str, RunActionErrorListener runActionErrorListener) {
        return (String) runAction(new AIConnector.Action<String>(this, t, innerCallback, str, runActionErrorListener) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1
            public final /* synthetic */ InnerCallback $callback;
            public final /* synthetic */ BaseClient.RunActionErrorListener $listener;
            public final /* synthetic */ String $methods;
            public final /* synthetic */ T $request;
            public final /* synthetic */ BaseClient<IP, OP, D> this$0;

            {
                this.this$0 = r1;
                this.$request = r2;
                this.$callback = r3;
                this.$methods = r4;
                this.$listener = r5;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                Intrinsics.checkNotNullParameter(errorCode, "code");
                Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
                String access$getTAG = BaseClient.access$getTAG(this.this$0);
                AILog.e(access$getTAG, "failure code:" + errorCode + ", msg: " + str2);
                BaseClient.RunActionErrorListener runActionErrorListener2 = this.$listener;
                if (runActionErrorListener2 == null) {
                    return null;
                }
                runActionErrorListener2.onError(errorCode, str2);
                return null;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                return this.this$0.handleInput(this.$request, this.$callback, this.$methods, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0019: RETURN  
                      (wrap: java.lang.String : 0x0015: INVOKE  (r5v2 java.lang.String A[REMOVE]) = 
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> : 0x000d: IGET  (r1v1 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.this$0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient)
                      (wrap: T : 0x000f: IGET  (r2v1 T A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$request java.lang.Object)
                      (wrap: com.oplus.aiunit.aikit.base.callback.InnerCallback : 0x0011: IGET  (r3v1 com.oplus.aiunit.aikit.base.callback.InnerCallback A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$callback com.oplus.aiunit.aikit.base.callback.InnerCallback)
                      (wrap: java.lang.String : 0x0013: IGET  (r5v1 java.lang.String A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$methods java.lang.String)
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1 : 0x000a: CONSTRUCTOR  (r0v0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1 A[REMOVE]) = 
                      (wrap: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> : 0x0002: IGET  (r1v0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.this$0 com.oplus.aiunit.aikit.base.aisdk.common.BaseClient)
                      (wrap: T : 0x0004: IGET  (r2v0 T A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$request java.lang.Object)
                      (wrap: com.oplus.aiunit.aikit.base.callback.InnerCallback : 0x0006: IGET  (r3v0 com.oplus.aiunit.aikit.base.callback.InnerCallback A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$callback com.oplus.aiunit.aikit.base.callback.InnerCallback)
                      (wrap: java.lang.String : 0x0008: IGET  (r4v0 java.lang.String A[REMOVE]) = (r5v0 'this' com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.$methods java.lang.String)
                     call: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1.<init>(com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, java.lang.Object, com.oplus.aiunit.aikit.base.callback.InnerCallback, java.lang.String):void type: CONSTRUCTOR)
                     type: VIRTUAL call: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.handleInput(java.lang.Object, com.oplus.aiunit.aikit.base.callback.InnerCallback, java.lang.String, com.oplus.aiunit.core.callback.IAIMessenger):java.lang.String)
                     in method: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.run():java.lang.String, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1 r0 = new com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1$run$messenger$1
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r1 = r5.this$0
                    T r2 = r5.$request
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r3 = r5.$callback
                    java.lang.String r4 = r5.$methods
                    r0.<init>(r1, r2, r3, r4)
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r1 = r5.this$0
                    T r2 = r5.$request
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r3 = r5.$callback
                    java.lang.String r5 = r5.$methods
                    java.lang.String r5 = r1.handleInput(r2, r3, r5, r0)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSynEvent$1.run():java.lang.String");
            }
        });
    }

    public static /* synthetic */ String processSynEvent$default(BaseClient baseClient, Object obj, InnerCallback innerCallback, String str, RunActionErrorListener runActionErrorListener, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 8) != 0) {
                runActionErrorListener = null;
            }
            return baseClient.processSynEvent(obj, innerCallback, str, runActionErrorListener);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processSynEvent");
    }

    public final boolean cancelRequest(CancelRequest cancelRequest) {
        boolean z;
        Intrinsics.checkNotNullParameter(cancelRequest, SearchProtocol.ARG_REQUEST);
        getCancelRequestSet().add(cancelRequest.getRequestId());
        try {
            Boolean bool = (Boolean) ParserUtil.getDataFromJson(processSyn(cancelRequest, null, RequestParamConstant.METHOD_REQUEST_CANCEL), Boolean.TYPE);
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            AILog.d(getTAG(), "cancelTextGenerate = " + z);
            return z;
        } catch (Exception e) {
            AILog.d(getTAG(), "cancelTextGenerate catch " + e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getAlgorithmVersion() {
        return processSyn(null, null, RequestParamConstant.METHOD_GET_ALGORITHM_VERSION);
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginVersion() {
        return processSyn(null, null, RequestParamConstant.METHOD_GET_PLUGIN_VERSION);
    }

    public final void handleCallback(FramePackage framePackage, InnerCallback innerCallback) {
        handleCallback(framePackage, new Function2<String, String, Unit>(this, framePackage, innerCallback) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$handleCallback$1
            public final /* synthetic */ InnerCallback $callback;
            public final /* synthetic */ FramePackage $framePackage;
            public final /* synthetic */ BaseClient<IP, OP, D> this$0;

            {
                this.this$0 = r1;
                this.$framePackage = r2;
                this.$callback = r3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                invoke(str, str2);
                return Unit.INSTANCE;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:15:0x00aa
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1148)
                	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1020)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
                */
            public final void invoke(java.lang.String r6, java.lang.String r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "handleCallback errorCode： "
                    java.lang.String r1 = "handleOSlotResult jsonObject =:"
                    java.lang.String r2 = "handleCallback: callbackType = "
                    java.lang.String r3 = "callbackType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                    java.lang.String r3 = "jsonString"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r3 = r5.this$0     // Catch: Exception -> 0x00aa
                    java.lang.String r3 = com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.access$getTAG(r3)     // Catch: Exception -> 0x00aa
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x00aa
                    r4.<init>(r2)     // Catch: Exception -> 0x00aa
                    r4.append(r6)     // Catch: Exception -> 0x00aa
                    java.lang.String r2 = " jsonString = "
                    r4.append(r2)     // Catch: Exception -> 0x00aa
                    r4.append(r7)     // Catch: Exception -> 0x00aa
                    java.lang.String r2 = r4.toString()     // Catch: Exception -> 0x00aa
                    com.oplus.aiunit.core.utils.AILog.i(r3, r2)     // Catch: Exception -> 0x00aa
                    java.lang.String r2 = "callback_method_on_error"
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)     // Catch: Exception -> 0x00aa
                    if (r2 == 0) goto L_0x009e
                    org.json.JSONObject r6 = new org.json.JSONObject     // Catch: Exception -> 0x008e
                    r6.<init>(r7)     // Catch: Exception -> 0x008e
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r7 = r5.this$0     // Catch: Exception -> 0x008e
                    java.lang.String r7 = com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.access$getTAG(r7)     // Catch: Exception -> 0x008e
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: Exception -> 0x008e
                    r2.<init>(r1)     // Catch: Exception -> 0x008e
                    r2.append(r6)     // Catch: Exception -> 0x008e
                    java.lang.String r1 = r2.toString()     // Catch: Exception -> 0x008e
                    com.oplus.aiunit.core.utils.AILog.i(r7, r1)     // Catch: Exception -> 0x008e
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r7 = r5.this$0     // Catch: Exception -> 0x008e
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r1 = r5.$callback     // Catch: Exception -> 0x008e
                    java.lang.String r2 = "errorCode"
                    int r2 = r6.optInt(r2)     // Catch: Exception -> 0x008e
                    java.lang.String r3 = "errorMsg"
                    java.lang.String r3 = r6.optString(r3)     // Catch: Exception -> 0x008e
                    java.lang.String r4 = "expends"
                    java.lang.String r6 = r6.optString(r4)     // Catch: Exception -> 0x008e
                    java.lang.String r7 = com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.access$getTAG(r7)     // Catch: Exception -> 0x008e
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x008e
                    r4.<init>(r0)     // Catch: Exception -> 0x008e
                    r4.append(r2)     // Catch: Exception -> 0x008e
                    java.lang.String r0 = "，errorMsg："
                    r4.append(r0)     // Catch: Exception -> 0x008e
                    r4.append(r3)     // Catch: Exception -> 0x008e
                    java.lang.String r0 = ",expends:"
                    r4.append(r0)     // Catch: Exception -> 0x008e
                    r4.append(r6)     // Catch: Exception -> 0x008e
                    java.lang.String r0 = r4.toString()     // Catch: Exception -> 0x008e
                    com.oplus.aiunit.core.utils.AILog.d(r7, r0)     // Catch: Exception -> 0x008e
                    if (r1 == 0) goto L_0x00ae
                    r1.onError(r2, r3, r6)     // Catch: Exception -> 0x008e
                    goto L_0x00ae
                L_0x008e:
                    r6 = move-exception
                    com.oplus.aiunit.aikit.base.aisdk.common.BaseClient<IP, OP, D> r5 = r5.this$0     // Catch: Exception -> 0x00aa
                    java.lang.String r5 = com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.access$getTAG(r5)     // Catch: Exception -> 0x00aa
                    java.lang.String r7 = "handleOSlotResult failed"
                    com.oplus.aiunit.core.utils.AILog.e(r5, r7)     // Catch: Exception -> 0x00aa
                    r6.printStackTrace()     // Catch: Exception -> 0x00aa
                    goto L_0x00ae
                L_0x009e:
                    com.oplus.aiunit.core.FramePackage r0 = r5.$framePackage     // Catch: Exception -> 0x00aa
                    if (r0 == 0) goto L_0x00ae
                    com.oplus.aiunit.aikit.base.callback.InnerCallback r5 = r5.$callback     // Catch: Exception -> 0x00aa
                    if (r5 == 0) goto L_0x00ae
                    r5.onDispatch(r7, r6, r0)     // Catch: Exception -> 0x00aa
                    goto L_0x00ae
                L_0x00aa:
                    r5 = move-exception
                    r5.printStackTrace()
                L_0x00ae:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$handleCallback$1.invoke(java.lang.String, java.lang.String):void");
            }
        });
    }

    public final <T> String handleInput(T t, InnerCallback innerCallback, String str, IAIMessenger iAIMessenger) {
        BaseExpendRequestData baseExpendRequestData;
        Intrinsics.checkNotNullParameter(str, "methods");
        Intrinsics.checkNotNullParameter(iAIMessenger, "messenger");
        BaseInputSlot baseInputSlot = (BaseInputSlot) getDetector().createInputSlot();
        baseInputSlot.setMessenger(iAIMessenger);
        baseInputSlot.setParamString(RequestParamConstant.KEY_METHOD_NAME, str);
        String tag = getTAG();
        String str2 = this.bizKey;
        AILog.d(tag, "handleInput bizKey:" + str2);
        baseInputSlot.setParamString(RequestParamConstant.KEY_BIZ_KEY, this.bizKey);
        BaseOutputSlot baseOutputSlot = (BaseOutputSlot) getDetector().createOutputSlot();
        if (t != null) {
            if (t instanceof BaseExpendRequestData) {
                baseExpendRequestData = (BaseExpendRequestData) t;
            } else {
                baseExpendRequestData = null;
            }
            if (baseExpendRequestData != null) {
                AILog.d(getTAG(), "expendRequestData != null");
                Object request = baseExpendRequestData.getRequest();
                if (request != null) {
                    String json = toJson(request);
                    baseInputSlot.setJsonSource(json);
                    String tag2 = getTAG();
                    AILog.d(tag2, "resultRequest jsonString:" + json);
                }
            } else {
                baseInputSlot.setJsonSource(toJson(t));
            }
        }
        baseInputSlot.handleExpendInput(t, str);
        getDetector().process(baseInputSlot, baseOutputSlot);
        String jsonResult = baseOutputSlot.getJsonResult();
        String tag3 = getTAG();
        AILog.d(tag3, "jsonString:" + jsonResult);
        return jsonResult;
    }

    public final <T> void handleResult(T t, FramePackage framePackage, InnerCallback innerCallback, String str) {
        BaseRequest baseRequest;
        Intrinsics.checkNotNullParameter(str, "originMethods");
        if (t instanceof BaseRequest) {
            baseRequest = (BaseRequest) t;
        } else {
            baseRequest = null;
        }
        if (baseRequest == null || !isRequestCanceled(baseRequest.getRequestId())) {
            handleCallback(framePackage, innerCallback);
        }
    }

    public final <T> void processAsyn(T t, InnerCallback innerCallback, String str) {
        StringBuilder sb;
        String str2;
        Intrinsics.checkNotNullParameter(str, "methods");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (innerCallback != null) {
            objectRef.element = (T) new RunActionErrorListener(this, innerCallback) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processAsyn$1$1
                public final /* synthetic */ InnerCallback $callback;
                public final /* synthetic */ BaseClient<IP, OP, D> this$0;

                {
                    this.this$0 = r1;
                    this.$callback = r2;
                }

                @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.RunActionErrorListener
                public void onError(ErrorCode errorCode, String str3) {
                    Intrinsics.checkNotNullParameter(errorCode, "code");
                    Intrinsics.checkNotNullParameter(str3, NotificationCompat.CATEGORY_MESSAGE);
                    String access$getTAG = BaseClient.access$getTAG(this.this$0);
                    int value = errorCode.value();
                    AILog.e(access$getTAG, "processAsyn errorCode:" + value + ",msg:" + str3);
                    this.$callback.onError(errorCode.value(), str3, null);
                }
            };
        }
        if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            new Thread(new vn1(this, t, innerCallback, str, objectRef, 0)).start();
            str2 = getTAG();
            sb = new StringBuilder("BaseClient asyn process()....0 method:");
            sb.append(str);
        } else {
            processAsynEvent(t, innerCallback, str, (RunActionErrorListener) objectRef.element);
            str2 = getTAG();
            sb = new StringBuilder("BaseClient asyn process()....1 method:");
            sb.append(str);
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        AILog.i(str2, sb.toString());
    }

    public final <T> String processSyn(T t, InnerCallback innerCallback, String str) {
        BaseClient$processSyn$1$1 baseClient$processSyn$1$1;
        Intrinsics.checkNotNullParameter(str, "methods");
        if (innerCallback != null) {
            baseClient$processSyn$1$1 = new RunActionErrorListener(this) { // from class: com.oplus.aiunit.aikit.base.aisdk.common.BaseClient$processSyn$1$1
                public final /* synthetic */ BaseClient<IP, OP, D> this$0;

                {
                    this.this$0 = r1;
                }

                @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient.RunActionErrorListener
                public void onError(ErrorCode errorCode, String str2) {
                    Intrinsics.checkNotNullParameter(errorCode, "code");
                    Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
                    String access$getTAG = BaseClient.access$getTAG(this.this$0);
                    int value = errorCode.value();
                    AILog.e(access$getTAG, "processSyn errorCode:" + value + ",msg:" + str2);
                }
            };
        } else {
            baseClient$processSyn$1$1 = null;
        }
        return processSynEvent(t, innerCallback, str, baseClient$processSyn$1$1);
    }

    public final <T> String toJson(T t) {
        String json = new Gson().toJson(t);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private final void handleCallback(FramePackage framePackage, Function2<? super String, ? super String, Unit> function2) {
        if (framePackage != null) {
            String paramStr = framePackage.getParamStr(RequestParamConstant.KEY_CALL_BACK_TYPE);
            try {
                String paramStr2 = framePackage.getParamStr("package::json_result");
                String tag = getTAG();
                AILog.d(tag, "handleCallback ,callbackType: " + paramStr + ", jsonString: " + paramStr2);
                Intrinsics.checkNotNull(paramStr);
                Intrinsics.checkNotNull(paramStr2);
                function2.invoke(paramStr, paramStr2);
            } catch (Exception e) {
                AILog.e(getTAG(), ExceptionsKt.stackTraceToString(e));
            }
        }
    }
}
