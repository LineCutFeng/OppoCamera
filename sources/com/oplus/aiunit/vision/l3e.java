package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveSupportCheckStrategy.kt */
@SourceDebugExtension({"SMAP\nOliveSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSupportCheckStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes10.dex */
public final class l3e implements pna {
    public static final List<String> c;

    /* renamed from: a  reason: collision with root package name */
    public final xpa f6603a;
    public zfi b;

    /* compiled from: OliveSupportCheckStrategy.kt */
    @SourceDebugExtension({"SMAP\nOliveSupportCheckStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSupportCheckStrategy$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1726#2,3:154\n288#2,2:157\n1726#2,3:159\n*S KotlinDebug\n*F\n+ 1 OliveSupportCheckStrategy.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSupportCheckStrategy$Companion\n*L\n120#1:154,3\n140#1:157,2\n150#1:159,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* compiled from: OliveSupportCheckStrategy.kt */
        /* renamed from: com.oplus.aiunit.vision.l3e$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0299a extends Lambda implements Function1<yde, Boolean> {
            public static final C0299a INSTANCE = new C0299a();

            public C0299a() {
                super(1);
            }

            public final Boolean invoke(yde yde) {
                Intrinsics.checkNotNullParameter(yde, "it");
                String e = yde.e();
                AvEffect.k0.f14113a.getClass();
                return Boolean.valueOf(Intrinsics.areEqual(e, AvEffect.k0.b) && !yde.j());
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:59:0x0072 A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static boolean a(java.util.List r6, java.lang.Integer r7) {
            /*
            // Method dump skipped, instructions count: 255
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l3e.a.a(java.util.List, java.lang.Integer):boolean");
        }
    }

    /* compiled from: OliveSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $isSupportCallBack;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$isSupportCallBack = function1;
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
            this.$isSupportCallBack.invoke(Boolean.TRUE);
        }
    }

    /* compiled from: OliveSupportCheckStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Bundle, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $isSupportCallBack;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$isSupportCallBack = function1;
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
            this.$isSupportCallBack.invoke(Boolean.FALSE);
        }
    }

    static {
        List createListBuilder = CollectionsKt.createListBuilder();
        AvEffect.y.f14126a.getClass();
        createListBuilder.add(AvEffect.y.b);
        AvEffect.z.f14127a.getClass();
        createListBuilder.add(AvEffect.z.b);
        AvEffect.a0.f14093a.getClass();
        createListBuilder.add(AvEffect.a0.b);
        AvEffect.j0.f14111a.getClass();
        createListBuilder.add(AvEffect.j0.b);
        AvEffect.c.f14096a.getClass();
        createListBuilder.add(AvEffect.c.b);
        AvEffect.e.f14100a.getClass();
        createListBuilder.add(AvEffect.e.b);
        if (bq4.e("feature_is_support_photo_editor_watermark", false, 6)) {
            AvEffect.k0.f14113a.getClass();
            createListBuilder.add(AvEffect.k0.b);
        }
        if (bi8.C()) {
            AvEffect.t.f14121a.getClass();
            createListBuilder.add(AvEffect.t.b);
        }
        c = CollectionsKt.build(createListBuilder);
    }

    public l3e(xpa xpa) {
        this.f6603a = xpa;
    }

    @Override // com.oplus.aiunit.vision.pna
    public final void a(Context context, Function1<? super Boolean, Unit> function1, Function1<? super NotificationAction, Unit> function12) {
        List list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "isSupportCallBack");
        Intrinsics.checkNotNullParameter(function12, "postNotificationAction");
        boolean z = false;
        boolean e = bq4.e("feature_is_support_save_olive", false, 4);
        yde yde = null;
        xpa xpa = this.f6603a;
        if (!e) {
            if (xpa != null) {
                yde = (yde) han.d(xpa, "OperatingVM/FindTopRecord", new Object[0]);
            }
            if (yde != null && !(yde instanceof hnd)) {
                String e2 = yde.e();
                AvEffect.y.f14126a.getClass();
                if (!Intrinsics.areEqual(e2, AvEffect.y.b)) {
                    z = true;
                }
            }
        } else {
            if (xpa != null) {
                list = (List) han.d(xpa, "OperatingVM/FindALLOperatingRecords", "all_operating_records");
            } else {
                list = null;
            }
            if (list != null) {
                z = !a.a(list, null);
            }
        }
        zfi zfi = new zfi(CollectionsKt.listOf(new n3e((Application) context, function12, z)), new b(function1), new c(function1));
        this.b = zfi;
        ogc.a(zfi);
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
