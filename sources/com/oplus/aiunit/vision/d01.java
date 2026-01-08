package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.fx2;
import com.oplus.aiunit.vision.qnd;
import com.oplus.aiunit.vision.t3j;
import com.oplus.channel.client.utils.Constants;
import com.oplus.travelengine.IApiCallback;
import com.oplus.travelengine.api.IOCarService;
import com.oplus.travelengine.control.checker.EngineFeatureChecker;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ApiCallFeatureChecker.kt */
/* loaded from: classes4.dex */
public final class d01 extends EngineFeatureChecker {
    public final String e = "ShakeNavi";
    public final Bundle f;

    /* compiled from: ApiCallFeatureChecker.kt */
    /* loaded from: classes4.dex */
    public static final class a implements t3j {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ is7 f3065a;

        public a(is7 is7) {
            this.f3065a = is7;
        }

        @Override // com.oplus.aiunit.vision.t3j
        public final void a(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "result");
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            this.f3065a.featureAvailable(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d01(Bundle bundle, List list, i87 i87) {
        super("feature_shake_navigation", list, null, i87);
        Intrinsics.checkNotNullParameter("feature_shake_navigation", "featureName");
        Intrinsics.checkNotNullParameter("ShakeNavi", "apiName");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(i87, "engine");
        this.f = bundle;
    }

    @Override // com.oplus.travelengine.control.checker.EngineFeatureChecker
    public final void c(Context context, is7 is7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(is7, Constants.METHOD_CALLBACK);
        i87 i87 = this.d;
        if (i87 instanceof qnd) {
            a aVar = new a(is7);
            ((qnd) i87).getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            String str = this.e;
            Intrinsics.checkNotNullParameter(str, "apiName");
            Bundle bundle = this.f;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            fx2 fx2 = new fx2(aVar);
            i87.b(context, new Function0<Unit>(str, bundle, fx2) { // from class: com.oplus.travelengine.engine.OCarEngine$apiCall$1
                final /* synthetic */ String $apiName;
                final /* synthetic */ Bundle $bundle;
                final /* synthetic */ fx2<t3j> $reference;

                {
                    this.$apiName = r1;
                    this.$bundle = r2;
                    this.$reference = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    qnd.j.getClass();
                    IOCarService f = qnd.f();
                    if (f != null) {
                        String str2 = this.$apiName;
                        Bundle bundle2 = this.$bundle;
                        final fx2<t3j> fx22 = this.$reference;
                        f.apiCall(str2, bundle2, new IApiCallback.Stub() { // from class: com.oplus.travelengine.engine.OCarEngine$apiCall$1.1

                            /* compiled from: OCarEngine.kt */
                            /* renamed from: com.oplus.travelengine.engine.OCarEngine$apiCall$1$1$a */
                            /* loaded from: classes4.dex */
                            public static final class a extends Lambda implements Function1<t3j, Unit> {
                                final /* synthetic */ int $code;
                                final /* synthetic */ Bundle $extra;
                                final /* synthetic */ String $result;

                                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                                public a(int i, String str, Bundle bundle) {
                                    super(1);
                                    this.$code = i;
                                    this.$result = str;
                                    this.$extra = bundle;
                                }

                                /* Return type fixed from 'java.lang.Object' to match base method */
                                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(t3j t3j) {
                                    invoke(t3j);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(t3j t3j) {
                                    if (t3j != null) {
                                        int i = this.$code;
                                        String str = this.$result;
                                        if (str == null) {
                                            str = "";
                                        }
                                        t3j.a(i, str);
                                    }
                                }
                            }

                            @Override // com.oplus.travelengine.IApiCallback
                            public void onResult(int i, String str3, Bundle bundle3) {
                                fx22.a(new a(i, str3, bundle3), true);
                            }
                        });
                    }
                }
            }, new pnd(fx2));
        }
    }
}
