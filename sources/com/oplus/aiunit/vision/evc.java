package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes11.dex */
public final class evc implements s7a<Void, ContentValues> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaInfo f3860a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public evc(MediaInfo mediaInfo) {
        this.f3860a = mediaInfo;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ContentValues convert(Void r3) {
        ContentValues contentValues = new ContentValues();
        MediaInfo mediaInfo = this.f3860a;
        contentValues.put("is_big_cover", Integer.valueOf(mediaInfo.mIsBigCover ? 1 : 0));
        contentValues.put("is_cover", Integer.valueOf(mediaInfo.mIsCover ? 1 : 0));
        contentValues.put("in_video", Integer.valueOf(mediaInfo.mInVideo ? 1 : 0));
        return contentValues;
    }
}
