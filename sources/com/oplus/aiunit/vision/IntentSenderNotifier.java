package com.oplus.aiunit.vision;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntentSenderNotifier.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/IntentSenderNotifier;", "", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIntentSenderNotifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentSenderNotifier.kt\ncom/oplus/gallery/foundation/uikit/activityresult/IntentSenderNotifier\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,123:1\n37#2,2:124\n13309#3,2:126\n*S KotlinDebug\n*F\n+ 1 IntentSenderNotifier.kt\ncom/oplus/gallery/foundation/uikit/activityresult/IntentSenderNotifier\n*L\n57#1:124,2\n58#1:126,2\n*E\n"})
/* loaded from: classes9.dex */
public final class IntentSenderNotifier {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1735a = LazyKt.lazy(a.INSTANCE);
    public volatile ActivityResultLauncher<IntentSenderRequest> b;

    /* compiled from: IntentSenderNotifier.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<ActivityResultCallback<ActivityResult>>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<ActivityResultCallback<ActivityResult>> invoke() {
            return new ArrayList();
        }
    }

    public IntentSenderNotifier(ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "activity");
        this.b = componentActivity.registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.n7b
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                IntentSenderNotifier intentSenderNotifier = IntentSenderNotifier.this;
                ActivityResult activityResult = (ActivityResult) obj;
                Intrinsics.checkNotNullParameter(intentSenderNotifier, "this$0");
                synchronized (intentSenderNotifier.a()) {
                    for (Object obj2 : intentSenderNotifier.a().toArray(new ActivityResultCallback[0])) {
                        ((ActivityResultCallback) obj2).onActivityResult(activityResult);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        });
    }

    public final List<ActivityResultCallback<ActivityResult>> a() {
        return (List) this.f1735a.getValue();
    }
}
