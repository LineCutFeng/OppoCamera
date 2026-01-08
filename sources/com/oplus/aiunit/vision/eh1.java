package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AvEffectManager.kt */
@SourceDebugExtension({"SMAP\nAvEffectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvEffectManager.kt\ncom/oplus/gallery/framework/editingability/effect/AvEffectManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n1549#2:126\n1620#2,3:127\n766#2:130\n857#2,2:131\n1549#2:133\n1620#2,2:134\n1549#2:136\n1620#2,3:137\n1#3:140\n*S KotlinDebug\n*F\n+ 1 AvEffectManager.kt\ncom/oplus/gallery/framework/editingability/effect/AvEffectManager\n*L\n58#1:126\n58#1:127,3\n68#1:130\n68#1:131,2\n69#1:133\n69#1:134,2\n69#1:136\n69#1:137,3\n*E\n"})
/* loaded from: classes9.dex */
public final class eh1 implements c4a {

    /* renamed from: a  reason: collision with root package name */
    public final rg1 f3682a;
    public final co0 b;
    public List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> c = CollectionsKt.emptyList();
    public final ArrayList d = new ArrayList();
    public final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AvEffectManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new tt7(context.getFilesDir(), "edit/effect/cache.txt").f();
        }
    }

    /* compiled from: AvEffectManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[supportedVideoEffects]";
        }
    }

    public eh1(Application application, rg1 rg1, co0 co0) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(rg1, "algoManager");
        Intrinsics.checkNotNullParameter(co0, "algoBootstrap");
        this.f3682a = rg1;
        this.b = co0;
    }

    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: java.util.List<? extends com.oplus.gallery.framework.abilities.editing.effect.a>, java.util.List<com.oplus.gallery.framework.abilities.editing.effect.a> */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.LinkedHashMap, T] */
    /* JADX WARN: Type inference failed for: r0v78, types: [T, java.util.Map] */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0298, code lost:
        if (com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager.getInstance(r3).forceLoadPluginMetaByName(r12) != false) goto L_0x02b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02b4, code lost:
        if (r0 != false) goto L_0x02b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02b6, code lost:
        r16 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0262  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0283  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x02bd  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x02ef  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.c4a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.framework.abilities.editing.effect.a> a(boolean r25, boolean r26) {
        /*
        // Method dump skipped, instructions count: 1111
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eh1.a(boolean, boolean):java.util.List");
    }

    public final List<String> b(AvEffect avEffect) {
        List<String> b2;
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        rg1 rg1 = this.f3682a;
        rg1.getClass();
        Intrinsics.checkNotNullParameter(avEffect, "effect");
        y3a y3a = rg1.b.get(avEffect);
        if (y3a == null || (b2 = y3a.b()) == null) {
            return CollectionsKt.emptyList();
        }
        return b2;
    }

    public final ArrayList c(String str) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            Object value = this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            arrayList.addAll(pdb.a(ckl[].class, (String) value));
            if (str != null) {
                AvEffect.c0.f14097a.getClass();
                arrayList.add(new ckl(AvEffect.c0.b, CollectionsKt.arrayListOf(str)));
            }
        }
        return arrayList;
    }
}
