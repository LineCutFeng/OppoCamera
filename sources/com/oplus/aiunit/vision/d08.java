package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.zz7;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FilterRecordHelper.kt */
/* loaded from: classes10.dex */
public final class d08 {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f3070a;
    public final List<zz7.b> b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);
    public final Lazy d;
    public final Lazy e;
    public final c08 f;

    /* compiled from: FilterRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_filter", false, 4));
        }
    }

    /* compiled from: FilterRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ d08 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d08 d08) {
            super(0);
            this.this$0 = d08;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Boolean) this.this$0.c.getValue()).booleanValue() ? "default" : Const.CMD_FILTER_ORIGINAL;
        }
    }

    /* compiled from: FilterRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ d08 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(d08 d08) {
            super(0);
            this.this$0 = d08;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return ((Boolean) this.this$0.c.getValue()).booleanValue() ? "default" : Const.KEY_FILTER_ORIGINAL;
        }
    }

    /* compiled from: FilterRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<List<Integer>> $labelIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<List<Integer>> objectRef) {
            super(0);
            this.$labelIds = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestLabelIds. labelIds: " + this.$labelIds.element;
        }
    }

    /* compiled from: FilterRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestLabelIds. MediaItem is null. Skip...";
        }
    }

    public d08(EditingVM editingVM) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.f3070a = editingVM;
        zz7 zz7 = zz7.f13195a;
        List<Integer> a2 = a();
        zz7.getClass();
        this.b = CollectionsKt.toMutableList((Collection) zz7.a(a2, editingVM));
        Lazy lazy = LazyKt.lazy(new b(this));
        this.d = lazy;
        Lazy lazy2 = LazyKt.lazy(new c(this));
        this.e = lazy2;
        this.f = new c08((String) lazy.getValue(), (String) lazy2.getValue(), 1.0f, (String) null, 0.0f, 0, false, (Float) null, (Float) null, (Float) null, (Rect[]) null, (hz1) null, 8184);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.Collection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v11, types: [T, java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.Integer> a() {
        /*
            r5 = this;
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r5 = r5.f3070a
            com.oplus.aiunit.vision.xpa r5 = r5.x
            r0 = 3
            java.lang.String r1 = "FilterRecordHelper"
            if (r5 == 0) goto L_0x004f
            java.lang.String r2 = "InputArgumentsVM/MediaItem"
            java.lang.Object r5 = com.oplus.aiunit.vision.han.b(r5, r2)
            com.oplus.aiunit.vision.qlc r5 = (com.oplus.aiunit.vision.qlc) r5
            if (r5 != 0) goto L_0x0014
            goto L_0x004f
        L_0x0014:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.String r3 = r5.w()
            java.util.ArrayList r3 = com.oplus.aiunit.vision.cjj.m(r3)
            r2.element = r3
            r4 = 0
            if (r3 == 0) goto L_0x002f
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = r4
            goto L_0x0030
        L_0x002f:
            r3 = 1
        L_0x0030:
            if (r3 == 0) goto L_0x003c
            com.oplus.gallery.business_lib.api.IScanDM r3 = com.oplus.aiunit.vision.e01.i()
            java.util.ArrayList r5 = r3.t(r5, r4)
            r2.element = r5
        L_0x003c:
            com.oplus.aiunit.vision.d08$d r5 = new com.oplus.aiunit.vision.d08$d
            r5.<init>(r2)
            com.oplus.aiunit.vision.kg8.c(r1, r0, r5)
            T r5 = r2.element
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L_0x004e
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L_0x004e:
            return r5
        L_0x004f:
            com.oplus.aiunit.vision.d08$e r5 = com.oplus.aiunit.vision.d08.e.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r1, r0, r5)
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.d08.a():java.util.List");
    }
}
