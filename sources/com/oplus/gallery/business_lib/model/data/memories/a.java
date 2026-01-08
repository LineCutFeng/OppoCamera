package com.oplus.gallery.business_lib.model.data.memories;

import android.net.Uri;
import android.provider.BaseColumns;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.y11;
import com.videoeditor.requestconverter.utils.UriUtils;

/* compiled from: MemoriesStore.java */
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f13588a;
    public static final String b;

    /* compiled from: MemoriesStore.java */
    /* renamed from: com.oplus.gallery.business_lib.model.data.memories.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0666a implements BaseColumns {
        public static Uri a() {
            return Uri.parse(a.b + "/metaset");
        }
    }

    /* compiled from: MemoriesStore.java */
    /* loaded from: classes8.dex */
    public static final class b implements BaseColumns {
        public static Uri a() {
            return Uri.parse(a.b + "/setmap");
        }
    }

    static {
        String str = (String) y11.c.b.getValue();
        f13588a = str;
        b = lda.b(UriUtils.CONTENT_PREFIX, str);
    }
}
