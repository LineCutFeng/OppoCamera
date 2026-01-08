package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class d2j implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3097a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d2j(Object obj, int i) {
        this.f3097a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f3097a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                f3j f3j = (f3j) obj2;
                Void r3 = (Void) obj;
                Intrinsics.checkNotNullParameter(f3j, "$entity");
                h2j.f4894a.getClass();
                return h2j.a(f3j);
            default:
                String str = (String) obj2;
                Void r32 = (Void) obj;
                int[] iArr = SearchActivity.o0;
                ContentValues contentValues = new ContentValues();
                contentValues.put("display1", str);
                contentValues.put(AIAskManager.KEY_QUERY, str);
                contentValues.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, Long.valueOf(System.currentTimeMillis()));
                return contentValues;
        }
    }
}
