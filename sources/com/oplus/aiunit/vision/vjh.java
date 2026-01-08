package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PortraitBlurSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nPortraitBlurSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortraitBlurSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/portraitblur/PortraitBlurSupportCheckStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1747#2,3:75\n*S KotlinDebug\n*F\n+ 1 PortraitBlurSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/component/portraitblur/PortraitBlurSupportCheckStrategy\n*L\n50#1:75,3\n*E\n"})
/* loaded from: classes10.dex */
public final class vjh implements pna {

    /* renamed from: a  reason: collision with root package name */
    public final xpa f11299a;
    public zfi b;

    /* compiled from: PortraitBlurSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$function = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: PortraitBlurSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $function;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$function = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            invoke(bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "it");
            this.$function.invoke(Boolean.FALSE);
        }
    }

    public vjh(xpa xpa) {
        this.f11299a = xpa;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        boolean z;
        List list;
        boolean z2;
        mse mse;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "function");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        boolean z3 = false;
        xpa xpa = this.f11299a;
        if (xpa == null || (mse = (mse) han.b(xpa, "InputArgumentsVM/ParametricDataSource")) == null) {
            z = false;
        } else {
            z = mse.d;
        }
        if (xpa != null) {
            list = (List) han.d(xpa, "OperatingVM/FindALLOperatingRecords", "all_operating_records");
        } else {
            list = null;
        }
        if (z) {
            if (list != null) {
                List<yde> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (yde yde : list2) {
                        if (!yde.j()) {
                            z2 = true;
                            break;
                        }
                    }
                }
            }
            z2 = false;
            if (z2) {
                z3 = true;
            }
        }
        zfi zfi = new zfi(CollectionsKt.listOf(new xjh((Application) context, function12, z3)), new a(function1), new b(function1));
        this.b = zfi;
        Bundle bundle = Bundle.EMPTY;
        Intrinsics.checkNotNullExpressionValue(bundle, "EMPTY");
        zfi.e(bundle);
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void destroy() {
        zfi zfi = this.b;
        if (zfi != null) {
            zfi.d();
        }
        this.b = null;
    }
}
