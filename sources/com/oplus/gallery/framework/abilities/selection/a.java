package com.oplus.gallery.framework.abilities.selection;

import com.oplus.aiunit.vision.fl;
import com.oplus.aiunit.vision.psj;
import com.oplus.gallery.framework.abilities.selection.ISelectionAbility;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class a extends fl implements ISelectionAbility {
    public final ConcurrentHashMap<Integer, psj<?>> b = new ConcurrentHashMap<>();
    public final a c = this;

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.selection.ISelectionAbility
    public final void n2(int i) {
        this.b.remove(Integer.valueOf(i));
    }

    @Override // com.oplus.gallery.framework.abilities.selection.ISelectionAbility
    public final psj w0(ISelectionAbility.DataSourceType dataSourceType) {
        Intrinsics.checkNotNullParameter(dataSourceType, "dataSourceType");
        psj<?> psj = new psj<>();
        this.b.put(Integer.valueOf(psj.b), psj);
        return psj;
    }

    @Override // com.oplus.gallery.framework.abilities.selection.ISelectionAbility
    public final psj z5(int i) {
        psj<?> psj = this.b.get(Integer.valueOf(i));
        if (psj instanceof psj) {
            return psj;
        }
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
