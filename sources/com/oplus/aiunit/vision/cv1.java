package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseResourceStorage.kt */
/* loaded from: classes11.dex */
public abstract class cv1<T extends Item> {
    public int a(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        return -1;
    }

    public abstract T b(String str);

    public abstract List<T> c();

    public abstract long d(T t);

    public abstract boolean e(List<? extends T> list);
}
