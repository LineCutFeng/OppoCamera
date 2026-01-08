package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class o02 implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q02 f7854a;

    public /* synthetic */ o02(q02 q02) {
        this.f7854a = q02;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        Object obj;
        boolean z;
        q02 q02 = this.f7854a;
        Intrinsics.checkNotNullParameter(q02, "this$0");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        Object obj2 = objArr[0];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj2).intValue();
        Object obj3 = objArr[1];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Function0<kotlin.Unit>");
        Function0 function0 = (Function0) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj3, 0);
        if (q02.i != intValue) {
            kg8.c("BeautyVM", 3, new x02(q02, intValue));
            rz1 rz1 = q02.h;
            if (rz1 != null) {
                rz1.c = intValue;
                rz1.b = intValue;
                List<sl6> r = q02.r();
                Iterator<T> it = r.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((sl6) obj).getViewId() == rz1.f9699a) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
                sl6 sl6 = (sl6) obj;
                if (sl6 != null) {
                    if (!rz1.d) {
                        sl6.setDisableStyle(false);
                        sl6.setIconColorAnimEnable(false);
                    } else {
                        sl6.setDisableStyle(false);
                        sl6.setCenterText(String.valueOf(intValue));
                        q02.p(r);
                    }
                    sl6.setLoadProgress(((float) intValue) / ((float) q02.j));
                    sl6.setOldLoadProgress(sl6.getLoadProgress());
                    if (q02.w() && rz1.d && function0 != null) {
                        function0.invoke();
                    }
                    k8i<Integer> k8i = q02.k;
                    if (k8i != null) {
                        k8i.a(Integer.valueOf(r.indexOf(sl6)));
                    }
                }
                q02.u(rz1);
            }
            q02.i = intValue;
        }
        return Unit.INSTANCE;
    }
}
