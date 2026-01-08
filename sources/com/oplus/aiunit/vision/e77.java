package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleData.kt */
/* loaded from: classes10.dex */
public final class e77 extends StyleData {
    public static final e77 INSTANCE = new e77();

    private e77() {
    }

    @Override // com.oplus.gallery.standard_lib.graphics.StyleData
    public boolean containsKey(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.graphics.StyleData
    public Object get(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        throw new IndexOutOfBoundsException("EmptyStyleData doesn't contain element");
    }

    @Override // com.oplus.gallery.standard_lib.graphics.StyleData
    public Object getOrDefault(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, IndexProtocol.CONFIG_DFT_VAL);
        throw new IndexOutOfBoundsException("EmptyStyleData doesn't contain element");
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return true;
    }

    public Object put(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, TypedValues.TransitionType.S_FROM);
    }

    public Object putIfAbsent(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        return null;
    }
}
