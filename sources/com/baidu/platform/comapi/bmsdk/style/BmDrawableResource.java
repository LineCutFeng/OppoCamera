package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BmDrawableResource extends BmObject {

    /* renamed from: a  reason: collision with root package name */
    private static Object f1054a = new Object();
    private static List<WeakReference<BmDrawableResource>> b = new ArrayList();
    private a c = null;

    /* loaded from: classes.dex */
    public interface a {
    }

    private BmDrawableResource() {
        super(55, 0);
    }

    private static native boolean nativeSetListener(long j, boolean z);

    public BmDrawableResource(int i, long j) {
        super(i, j);
    }
}
