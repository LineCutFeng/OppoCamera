package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.selection.NotifyState;

/* compiled from: SelectionData.kt */
/* loaded from: classes8.dex */
public interface fbe<T> {

    /* compiled from: SelectionData.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.fbe */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(fbe fbe, Object obj, NotifyState notifyState, int i) {
            if ((i & 1) != 0) {
                obj = null;
            }
            if ((i & 2) != 0) {
                notifyState = NotifyState.END;
            }
            fbe.onSelectionChange(obj, notifyState);
        }
    }

    void onSelectionChange(T t, NotifyState notifyState);
}
