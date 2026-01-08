package com.oplus.aiunit.vision;

import com.oplus.aiunit.breakframe.data.ImageRspData;
import com.oplus.aiunit.breakframe.data.VideoRspData;
import com.oplus.gallery.collagepage.viewmodel.popout.SourceType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class cjh {

    /* renamed from: a  reason: collision with root package name */
    public final String f2819a;
    public VideoRspData b;
    public ImageRspData c;
    public boolean d;
    public boolean e;

    public cjh(String str) {
        Intrinsics.checkNotNullParameter(str, "srcType");
        this.f2819a = str;
    }

    public final boolean a() {
        String value = SourceType.IMAGE.getValue();
        String str = this.f2819a;
        if (Intrinsics.areEqual(str, value)) {
            if (this.c != null && this.e) {
                return true;
            }
        } else if (Intrinsics.areEqual(str, SourceType.VIDEO.getValue())) {
            if (this.b != null && this.d) {
                return true;
            }
        } else if (Intrinsics.areEqual(str, SourceType.LIVE_PHOTO.getValue()) && this.c != null && this.b != null && this.e && this.d) {
            return true;
        }
        return false;
    }
}
