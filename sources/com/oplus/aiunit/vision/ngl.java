package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.archv2.lifecycle.VMLifecycleDispatcher;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SubViewModelSetManager.kt */
@SourceDebugExtension({"SMAP\nSubViewModelSetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubViewModelSetManager.kt\ncom/oplus/gallery/foundation/archv2/SubViewModelSetManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1855#2,2:72\n*S KotlinDebug\n*F\n+ 1 SubViewModelSetManager.kt\ncom/oplus/gallery/foundation/archv2/SubViewModelSetManager\n*L\n61#1:72,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ngl implements lna {

    /* renamed from: a  reason: collision with root package name */
    public final cda f7593a;
    public final VMLifecycleDispatcher b;
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: SubViewModelSetManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ngl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ngl ngl) {
            super(0);
            this.this$0 = ngl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "release subViewModels, viewModels' size = " + this.this$0.c.size();
        }
    }

    public ngl(EditingVM editingVM, VMLifecycleDispatcher vMLifecycleDispatcher) {
        Intrinsics.checkNotNullParameter(editingVM, "mainViewModel");
        this.f7593a = editingVM;
        this.b = vMLifecycleDispatcher;
    }

    @Override // com.oplus.aiunit.vision.lna
    public final <T extends kna> T a(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        LinkedHashMap linkedHashMap = this.c;
        T t = (T) ((kna) linkedHashMap.get(cls));
        if (t == null) {
            cda cda = this.f7593a;
            t = (T) ((kna) cls.getConstructor(cda.getClass()).newInstance(cda));
            Intrinsics.checkNotNull(t);
            linkedHashMap.put(cls, t);
            VMLifecycleDispatcher vMLifecycleDispatcher = this.b;
            if (vMLifecycleDispatcher != null) {
                Intrinsics.checkNotNullParameter(t, "observer");
                vMLifecycleDispatcher.b(t);
                vMLifecycleDispatcher.d(SetsKt.setOf(t));
            }
            t.b();
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.oplus.gallery.foundation.archv2.SubViewModelSetManager.get");
        return t;
    }

    @Override // java.lang.Iterable
    public final Iterator<kna> iterator() {
        return this.c.values().iterator();
    }

    @Override // com.oplus.aiunit.vision.lna
    public final <T extends kna> T n(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        T t = (T) ((kna) this.c.remove(cls));
        if (t != null) {
            t.G();
            VMLifecycleDispatcher vMLifecycleDispatcher = this.b;
            if (vMLifecycleDispatcher != null) {
                Intrinsics.checkNotNullParameter(t, "observer");
                vMLifecycleDispatcher.e(SetsKt.setOf(t));
                vMLifecycleDispatcher.g(t);
            }
        } else {
            t = null;
        }
        if (t instanceof kna) {
            return t;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.lna
    public final void release() {
        kg8.c("SubViewModelSetManager", 3, new a(this));
        LinkedHashMap linkedHashMap = this.c;
        for (kna kna : linkedHashMap.values()) {
            kna.G();
            VMLifecycleDispatcher vMLifecycleDispatcher = this.b;
            if (vMLifecycleDispatcher != null) {
                Intrinsics.checkNotNullParameter(kna, "observer");
                vMLifecycleDispatcher.e(SetsKt.setOf(kna));
                vMLifecycleDispatcher.g(kna);
            }
        }
        linkedHashMap.clear();
    }
}
