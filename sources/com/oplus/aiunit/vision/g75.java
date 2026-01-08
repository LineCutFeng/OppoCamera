package com.oplus.aiunit.vision;

import android.net.Uri;
import com.videoeditor.requestconverter.utils.UriUtils;

/* compiled from: DbParams.java */
/* loaded from: classes11.dex */
public final class g75 {
    public static g75 d;

    /* renamed from: a  reason: collision with root package name */
    public final Uri f4446a;
    public final Uri b;
    public final Uri c;

    public g75(String str) {
        this.f4446a = Uri.parse(UriUtils.CONTENT_PREFIX + str + ".EventContentProvider/activity_started_count");
        this.b = Uri.parse(UriUtils.CONTENT_PREFIX + str + ".EventContentProvider/record_count");
        this.c = Uri.parse(UriUtils.CONTENT_PREFIX + str + ".EventContentProvider/reset_record_count_with_type");
    }
}
