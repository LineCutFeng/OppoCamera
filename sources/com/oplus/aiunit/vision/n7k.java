package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.util.ArraySet;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareHelper.kt */
/* loaded from: classes8.dex */
public final class n7k extends Lambda implements Function1<List<? extends fue>, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ cpj $securityShareHelper;
    final /* synthetic */ List<fue> $selectedItems;
    final /* synthetic */ t5o $session;

    /* compiled from: ShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareHelper$downloadOrigAndShare$2$1", f = "ShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseActivity $activity;
        final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ List<fue> $it;
        final /* synthetic */ cpj $securityShareHelper;
        final /* synthetic */ List<fue> $selectedItems;
        final /* synthetic */ t5o $session;
        int label;

        /* compiled from: ShareHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.n7k$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0346a extends Lambda implements Function0<String> {
            final /* synthetic */ List<fue> $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0346a(List<fue> list) {
                super(0);
                this.$it = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return dic.a(this.$it, new StringBuilder("[downloadOrigAndShare] pathList size = "));
            }
        }

        /* compiled from: ShareHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
            final /* synthetic */ Intent $secureIntent;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Function1<? super Intent, Unit> function1, Intent intent) {
                super(1);
                this.$handleShareAction = function1;
                this.$secureIntent = intent;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                this.$handleShareAction.invoke(this.$secureIntent);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<fue> list, cpj cpj, BaseActivity baseActivity, t5o t5o, List<fue> list2, Function1<? super Intent, Unit> function1, Intent intent, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$it = list;
            this.$securityShareHelper = cpj;
            this.$activity = baseActivity;
            this.$session = t5o;
            this.$selectedItems = list2;
            this.$handleShareAction = function1;
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$it, this.$securityShareHelper, this.$activity, this.$session, this.$selectedItems, this.$handleShareAction, this.$intent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.i("ShareHelper", new C0346a(this.$it), 2);
                ShareUtils.n(new ArraySet(this.$it));
                cpj cpj = this.$securityShareHelper;
                Intent intent = this.$intent;
                List<fue> list = this.$selectedItems;
                Function1<Intent, Unit> function1 = this.$handleShareAction;
                if (cpj.i()) {
                    Intent intent2 = new Intent(intent);
                    cpj.d = new b(function1, intent2);
                    String d = y11.f.d();
                    Intrinsics.checkNotNullParameter(list, "pathList");
                    cpj.p = intent2;
                    cpj.n = d;
                    cpj.i = -1;
                    if (list.isEmpty()) {
                        kg8.K("SecurityShareHelper", "startSecurityShare : pathList is empty , return! ", null);
                    } else {
                        cpj.j = list;
                        cpj.k(list);
                        kg8.F("SecurityShareHelper", "startSecurityShare pathList:" + list + " , eraseLoc:" + cpj.e + " , eraseShot:" + cpj.f + " , needConvertImage:" + cpj.g + " , needConvertVideo:" + cpj.h + ' ');
                    }
                    return Unit.INSTANCE;
                }
                if (!this.$securityShareHelper.h() || !ShareUtils.i(y11.f.d())) {
                    this.$handleShareAction.invoke(this.$intent);
                } else {
                    new q6k(this.$activity, this.$session, new ArraySet(this.$selectedItems), new c(this.$intent, this.$selectedItems, this.$handleShareAction)).a(-1, Boxing.boxBoolean(this.$securityShareHelper.g), Boxing.boxBoolean(this.$securityShareHelper.h), y11.f.d(), false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: ShareHelper.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> {
            final /* synthetic */ Function1<Intent, Unit> $handleShareAction;
            final /* synthetic */ Intent $intent;
            final /* synthetic */ List<fue> $selectedItems;

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(Intent intent, List<fue> list, Function1<? super Intent, Unit> function1) {
                super(3);
                this.$intent = intent;
                this.$selectedItems = list;
                this.$handleShareAction = function1;
            }

            public final void invoke(int i, Map<fue, ? extends Uri> map, boolean z) {
                Intent intent = new Intent(this.$intent);
                ShareUtils.o(intent, new ArraySet(this.$selectedItems), map);
                this.$handleShareAction.invoke(intent);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Map<fue, ? extends Uri> map, Boolean bool) {
                invoke(num.intValue(), map, bool.booleanValue());
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7k(BaseActivity baseActivity, cpj cpj, t5o t5o, List<fue> list, Function1<? super Intent, Unit> function1, Intent intent) {
        super(1);
        this.$activity = baseActivity;
        this.$securityShareHelper = cpj;
        this.$session = t5o;
        this.$selectedItems = list;
        this.$handleShareAction = function1;
        this.$intent = intent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
        invoke((List<fue>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.$activity), Dispatchers.getIO(), null, new a(list, this.$securityShareHelper, this.$activity, this.$session, this.$selectedItems, this.$handleShareAction, this.$intent, null), 2, null);
    }
}
