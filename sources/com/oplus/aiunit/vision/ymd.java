package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IBinder;
import com.oplus.aiunit.vision.fx2;
import com.oplus.aiunit.vision.h5j;
import com.oplus.aiunit.vision.i87;
import com.oplus.aiunit.vision.ks1;
import com.oplus.aiunit.vision.o8l;
import com.oplus.travelengine.IBinderPool;
import com.oplus.travelengine.IRoamNotionCallback;
import com.oplus.travelengine.api.INotionService;
import com.oplus.travelengine.common.entity.Action;
import com.oplus.travelengine.common.entity.ActionType;
import com.oplus.travelengine.common.entity.AddressInfo;
import com.oplus.travelengine.common.entity.Notion;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NotionEngine.kt */
/* loaded from: classes4.dex */
public final class ymd extends Lambda implements Function0<Unit> {
    final /* synthetic */ AddressInfo $address;
    final /* synthetic */ Context $context;
    final /* synthetic */ h5j $statusListener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ymd(AddressInfo addressInfo, Context context, h5j h5j) {
        super(0);
        this.$address = addressInfo;
        this.$context = context;
        this.$statusListener = h5j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        and and = and.k;
        AddressInfo addressInfo = this.$address;
        and.getClass();
        Notion notion = new Notion();
        HashMap hashMap = new HashMap(2);
        String str = rsl.f9610a;
        Intrinsics.checkNotNullExpressionValue(str, "ADDRESS");
        hashMap.put(str, addressInfo);
        notion.setExtras(hashMap);
        Action action = new Action();
        action.setAction(ActionType.OCAR_NAVI.name());
        notion.setFinalAction(action);
        Context context = this.$context;
        h5j h5j = this.$statusListener;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notion, "notion");
        Intrinsics.checkNotNullParameter(h5j, "statusListener");
        fx2 fx2 = new fx2(h5j);
        i87.b(context, new Function0<Unit>(notion, fx2) { // from class: com.oplus.travelengine.engine.BaseNotionEngine$roamNotion$1
            final /* synthetic */ Notion $notion;
            final /* synthetic */ fx2<h5j> $reference;

            {
                this.$notion = r2;
                this.$reference = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ks1 ks1 = ks1.this;
                if (ks1.j == null) {
                    IBinderPool iBinderPool = i87.b;
                    IBinder iBinder = null;
                    Context context2 = null;
                    if (iBinderPool != null) {
                        Context context3 = i87.c;
                        if (context3 != null) {
                            context2 = context3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        }
                        iBinder = iBinderPool.queryBinder(context2.getPackageName(), 0);
                    }
                    ks1.j = INotionService.Stub.asInterface(iBinder);
                }
                INotionService iNotionService = ks1.j;
                if (iNotionService != null) {
                    final fx2<h5j> fx22 = this.$reference;
                    iNotionService.roamNotion(new IRoamNotionCallback.Stub() { // from class: com.oplus.travelengine.engine.BaseNotionEngine$roamNotion$1.1

                        /* compiled from: BaseNotionEngine.kt */
                        /* renamed from: com.oplus.travelengine.engine.BaseNotionEngine$roamNotion$1$1$a */
                        /* loaded from: classes4.dex */
                        public static final class a extends Lambda implements Function1<h5j, Unit> {
                            final /* synthetic */ int $status;

                            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                            public a(int i) {
                                super(1);
                                this.$status = i;
                            }

                            /* Return type fixed from 'java.lang.Object' to match base method */
                            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(h5j h5j) {
                                invoke(h5j);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(h5j h5j) {
                                if (h5j != null) {
                                    int i = this.$status;
                                    h5j.a(i, o8l.a(i));
                                }
                            }
                        }

                        @Override // com.oplus.travelengine.IRoamNotionCallback
                        public void roamResult(int i) {
                            fx22.a(new a(i), true);
                        }
                    }, this.$notion);
                }
            }
        }, new js1(fx2, and));
        synchronized (and) {
        }
    }
}
