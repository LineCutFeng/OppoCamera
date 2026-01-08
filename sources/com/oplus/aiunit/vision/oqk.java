package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnLoadFileListener.kt */
/* loaded from: classes11.dex */
public class oqk<T> implements oae<T> {
    private final oae<T> listener;

    public oqk() {
        this(null, 1, null);
    }

    public final oae<T> getListener() {
        return this.listener;
    }

    @Override // com.oplus.aiunit.vision.oae
    public void onCancel(T t) {
        oae<T> oae = this.listener;
        if (oae != null) {
            oae.onCancel(t);
        }
    }

    @Override // com.oplus.aiunit.vision.oae
    public void onError(ErrorCode errorCode, T t) {
        Intrinsics.checkNotNullParameter(errorCode, "errCode");
        oae<T> oae = this.listener;
        if (oae != null) {
            oae.onError(errorCode, t);
        }
    }

    @Override // com.oplus.aiunit.vision.oae
    public void onFinish(T t) {
        oae<T> oae = this.listener;
        if (oae != null) {
            oae.onFinish(t);
        }
    }

    @Override // com.oplus.aiunit.vision.oae
    public void onProgress(int i, T t) {
        oae<T> oae = this.listener;
        if (oae != null) {
            oae.onProgress(i, t);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.oae<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public oqk(oae<? super T> oae) {
        this.listener = oae;
    }

    public /* synthetic */ oqk(oae oae, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : oae);
    }
}
