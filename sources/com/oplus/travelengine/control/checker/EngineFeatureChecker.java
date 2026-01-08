package com.oplus.travelengine.control.checker;

import android.content.Context;
import com.oplus.aiunit.vision.d0c;
import com.oplus.aiunit.vision.fx2;
import com.oplus.aiunit.vision.i87;
import com.oplus.aiunit.vision.is7;
import com.oplus.aiunit.vision.ua3;
import com.oplus.channel.client.utils.Constants;
import com.oplus.travelengine.IFeatureCallback;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EngineFeatureChecker.kt */
@SourceDebugExtension({"SMAP\nEngineFeatureChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineFeatureChecker.kt\ncom/oplus/travelengine/control/checker/EngineFeatureChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1855#2,2:67\n*S KotlinDebug\n*F\n+ 1 EngineFeatureChecker.kt\ncom/oplus/travelengine/control/checker/EngineFeatureChecker\n*L\n19#1:67,2\n*E\n"})
/* loaded from: classes4.dex */
public class EngineFeatureChecker implements ua3 {

    /* renamed from: a  reason: collision with root package name */
    public final String f16207a;
    public final List<ua3> b;
    public final Consumer<IFeatureCallback.Stub> c;
    public final i87 d;

    /* compiled from: EngineFeatureChecker.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ is7 $callback;
        final /* synthetic */ EngineFeatureChecker this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(is7 is7, EngineFeatureChecker engineFeatureChecker) {
            super(0);
            this.$callback = is7;
            this.this$0 = engineFeatureChecker;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            d0c.a("EngineFeatureChecker", "featureAvailable checkServiceConnected connFailed");
            this.$callback.featureAvailable(false);
            synchronized (this.this$0.d) {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.ua3> */
    /* JADX WARN: Multi-variable type inference failed */
    public EngineFeatureChecker(String str, List<? extends ua3> list, Consumer<IFeatureCallback.Stub> consumer, i87 i87) {
        Intrinsics.checkNotNullParameter(str, "featureType");
        Intrinsics.checkNotNullParameter(i87, "engine");
        this.f16207a = str;
        this.b = list;
        this.c = consumer;
        this.d = i87;
    }

    @Override // com.oplus.aiunit.vision.ua3
    public final String a() {
        return "EngineFeatureChecker";
    }

    @Override // com.oplus.aiunit.vision.ua3
    public final boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<ua3> list = this.b;
        if (list == null) {
            return true;
        }
        for (ua3 ua3 : list) {
            if (!ua3.b(context)) {
                String a2 = ua3.a();
                d0c.a("EngineFeatureChecker", "the checker:" + a2 + " check failed");
                return false;
            }
        }
        return true;
    }

    public void c(Context context, is7 is7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(is7, Constants.METHOD_CALLBACK);
        EngineFeatureChecker$featureAvailable$1 engineFeatureChecker$featureAvailable$1 = new Function0<Unit>(is7, this) { // from class: com.oplus.travelengine.control.checker.EngineFeatureChecker$featureAvailable$1
            final /* synthetic */ is7 $callback;
            final /* synthetic */ EngineFeatureChecker this$0;

            /* compiled from: EngineFeatureChecker.kt */
            /* loaded from: classes4.dex */
            public static final class a extends Lambda implements Function1<is7, Unit> {
                public static final a INSTANCE = new a();

                public a() {
                    super(1);
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(is7 is7) {
                    invoke(is7);
                    return Unit.INSTANCE;
                }

                public final void invoke(is7 is7) {
                    if (is7 != null) {
                        is7.featureAvailable(false);
                    }
                }
            }

            {
                this.$callback = r1;
                this.this$0 = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                final fx2 fx2 = new fx2(this.$callback);
                String str = this.this$0.f16207a;
                d0c.a("EngineFeatureChecker", "check feature:" + str + " available");
                try {
                    Consumer<IFeatureCallback.Stub> consumer = this.this$0.c;
                    if (consumer != null) {
                        consumer.accept(new IFeatureCallback.Stub() { // from class: com.oplus.travelengine.control.checker.EngineFeatureChecker$featureAvailable$1.1

                            /* compiled from: EngineFeatureChecker.kt */
                            /* renamed from: com.oplus.travelengine.control.checker.EngineFeatureChecker$featureAvailable$1$1$a */
                            /* loaded from: classes4.dex */
                            public static final class a extends Lambda implements Function1<is7, Unit> {
                                final /* synthetic */ boolean $available;

                                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                                public a(boolean z) {
                                    super(1);
                                    this.$available = z;
                                }

                                /* Return type fixed from 'java.lang.Object' to match base method */
                                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(is7 is7) {
                                    invoke(is7);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(is7 is7) {
                                    if (is7 != null) {
                                        is7.featureAvailable(this.$available);
                                    }
                                }
                            }

                            @Override // com.oplus.travelengine.IFeatureCallback
                            public void featureAvailable(boolean z) {
                                fx2.a(new a(z), true);
                            }
                        });
                    }
                    synchronized (this.this$0.d) {
                    }
                } catch (Exception e) {
                    String str2 = this.this$0.f16207a;
                    d0c.c("EngineFeatureChecker", "check feature:" + str2 + " exception", e);
                    fx2.a(a.INSTANCE, true);
                }
            }
        };
        a aVar = new a(is7, this);
        this.d.getClass();
        i87.b(context, engineFeatureChecker$featureAvailable$1, aVar);
    }
}
