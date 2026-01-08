package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecordFindType;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdjustRecordHelper.kt */
/* loaded from: classes10.dex */
public final class hv {

    /* renamed from: a  reason: collision with root package name */
    public final EditingVM f5235a;

    /* compiled from: AdjustRecordHelper.kt */
    @SourceDebugExtension({"SMAP\nAdjustRecordHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustRecordHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecordHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1855#2:130\n1855#2,2:131\n1856#2:133\n*S KotlinDebug\n*F\n+ 1 AdjustRecordHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustRecordHelper$Companion\n*L\n116#1:130\n117#1:131,2\n116#1:133\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a {

        /* compiled from: AdjustRecordHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.hv$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0241a extends Lambda implements Function1<yde, Boolean> {
            public static final C0241a INSTANCE = new C0241a();

            public C0241a() {
                super(1);
            }

            /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
                if (r1 > 1) goto L_0x001e;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Boolean invoke(com.oplus.aiunit.vision.yde r2) {
                /*
                    r1 = this;
                    java.lang.String r1 = "record"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                    java.lang.String r1 = r2.e()
                    java.lang.String r0 = "TransformEffect"
                    boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r1 != 0) goto L_0x001d
                    java.util.List r1 = r2.m()
                    int r1 = r1.size()
                    r2 = 1
                    if (r1 <= r2) goto L_0x001d
                    goto L_0x001e
                L_0x001d:
                    r2 = 0
                L_0x001e:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hv.a.C0241a.invoke(com.oplus.aiunit.vision.yde):java.lang.Boolean");
            }
        }

        @JvmStatic
        public static boolean a(xpa xpa) {
            List<yde> list;
            if (xpa != null) {
                list = (List) han.d(xpa, "OperatingVM/FindSpecificRecords", new x18(0, RecordFindType.FIND_ALL, C0241a.INSTANCE));
            } else {
                list = null;
            }
            if (list == null) {
                return false;
            }
            for (yde yde : list) {
                for (yde yde2 : yde.m()) {
                    if (Intrinsics.areEqual(yde2.e(), "TransformEffect")) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: AdjustRecordHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearAdjustEffectCacheIfNeed], should not use cache";
        }
    }

    public hv(EditingVM editingVM) {
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.f5235a = editingVM;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x006e, code lost:
        if (r0 == null) goto L_0x0072;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.gv r6) {
        /*
            r5 = this;
            java.lang.String r0 = "record"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r5 = r5.f5235a
            com.oplus.aiunit.vision.xpa r0 = r5.x
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001f
            java.lang.String r3 = "InputArgumentsVM/MediaItem"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r3)
            com.oplus.aiunit.vision.qlc r0 = (com.oplus.aiunit.vision.qlc) r0
            if (r0 == 0) goto L_0x001f
            boolean r0 = com.oplus.aiunit.vision.vlc.r(r0)
            if (r0 != r1) goto L_0x001f
            r0 = r1
            goto L_0x0020
        L_0x001f:
            r0 = r2
        L_0x0020:
            if (r0 != 0) goto L_0x007c
            com.oplus.aiunit.vision.xpa r0 = r5.x
            if (r0 == 0) goto L_0x0033
            java.lang.String r3 = "InputArgumentsVM/ParametricDataSource"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r3)
            com.oplus.aiunit.vision.mse r0 = (com.oplus.aiunit.vision.mse) r0
            if (r0 == 0) goto L_0x0033
            boolean r0 = r0.d
            goto L_0x0034
        L_0x0033:
            r0 = r2
        L_0x0034:
            if (r0 == 0) goto L_0x007c
            com.oplus.aiunit.vision.xpa r0 = r5.x
            if (r0 == 0) goto L_0x0057
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$j0 r3 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.j0.f14111a
            r3.getClass()
            java.lang.String r3 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.j0.b
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "OperatingVM/FindALLRecord"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.d(r0, r4, r3)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0057
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r1
            goto L_0x0058
        L_0x0057:
            r0 = r2
        L_0x0058:
            if (r0 == 0) goto L_0x0071
            com.oplus.aiunit.vision.xpa r0 = r5.x
            if (r0 == 0) goto L_0x006d
            java.lang.String r3 = "TransformEffect"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "OperatingVM/FindRecordUntilNonParametric"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.d(r0, r4, r3)
            com.oplus.aiunit.vision.tqm r0 = (com.oplus.aiunit.vision.tqm) r0
            goto L_0x006e
        L_0x006d:
            r0 = 0
        L_0x006e:
            if (r0 != 0) goto L_0x0071
            goto L_0x0072
        L_0x0071:
            r1 = r2
        L_0x0072:
            if (r1 != 0) goto L_0x007c
            com.oplus.aiunit.vision.xpa r5 = r5.x
            boolean r5 = com.oplus.aiunit.vision.hv.a.a(r5)
            if (r5 == 0) goto L_0x0091
        L_0x007c:
            com.oplus.aiunit.vision.hv$b r5 = com.oplus.aiunit.vision.hv.b.INSTANCE
            java.lang.String r0 = "AdjustRecordHelper"
            r1 = 3
            com.oplus.aiunit.vision.kg8.c(r0, r1, r5)
            r6.S = r2
            androidx.collection.ArrayMap r5 = r6.d()
            java.lang.String r6 = "key_keep_cache"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.put(r6, r0)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hv.a(com.oplus.aiunit.vision.gv):void");
    }
}
