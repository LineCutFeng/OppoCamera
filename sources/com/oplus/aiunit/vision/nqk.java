package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnLoadDataListener.kt */
/* loaded from: classes11.dex */
public class nqk<T> implements nae<T> {
    private final nae<T> listener;

    public nqk() {
        this(null, 1, null);
    }

    public final nae<T> getListener() {
        return this.listener;
    }

    @Override // com.oplus.aiunit.vision.nae
    public void onError(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errCode");
        nae<T> nae = this.listener;
        if (nae != null) {
            nae.onError(errorCode);
        }
    }

    @Override // com.oplus.aiunit.vision.nae
    public void onLoadFinish(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        nae<T> nae = this.listener;
        if (nae != null) {
            nae.onLoadFinish(list);
        }
    }

    @Override // com.oplus.aiunit.vision.nae
    public void onLoadRefresh(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        nae<T> nae = this.listener;
        if (nae != null) {
            nae.onLoadRefresh(list);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.nae<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public nqk(nae<? super T> nae) {
        this.listener = nae;
    }

    public /* synthetic */ nqk(nae nae, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : nae);
    }
}
