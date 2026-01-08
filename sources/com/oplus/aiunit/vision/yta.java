package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.yw1;
import com.oplus.gallery.videoeditorpage.resource.room.entity.FilterEntity;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.resource.room.entity.TransitionEntity;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ImageIconLoader.java */
/* loaded from: classes11.dex */
public final class yta implements yw1.b<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ aua f12709a;

    public yta(aua aua) {
        this.f12709a = aua;
    }

    @Override // com.oplus.aiunit.vision.yw1.b
    public final void a() {
        kg8.l("ImageIconLoader", 3, "[recycleBitmap] this method is empty", null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: com.oplus.aiunit.vision.aua */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.yw1.b
    public final Bitmap b(Object obj) {
        Throwable th;
        IOException e;
        InputStream inputStream;
        Bitmap decodeStream;
        Throwable th2;
        IOException e2;
        InputStream inputStream2;
        if (obj instanceof TransitionEntity) {
            return BitmapFactory.decodeFile(((TransitionEntity) obj).getIconPath());
        }
        boolean z = obj instanceof FilterEntity;
        InputStream inputStream3 = null;
        aua aua = this.f12709a;
        if (z) {
            FilterEntity filterEntity = (FilterEntity) obj;
            if (filterEntity.getIsBuiltin() != 1) {
                return BitmapFactory.decodeFile(filterEntity.getIconPath());
            }
            try {
                inputStream2 = aua.j.getAssets().open(((FilterEntity) obj).getIconPath());
                try {
                    try {
                        decodeStream = BitmapFactory.decodeStream(inputStream2);
                        t9n.c(inputStream2);
                        return decodeStream;
                    } catch (IOException e3) {
                        e2 = e3;
                        kg8.l("ImageIconLoader", 3, "onThumbNailLoad, fail:" + e2.getMessage(), null);
                        t9n.c(inputStream2);
                        return null;
                    }
                } catch (Throwable th3) {
                    inputStream3 = inputStream2;
                    th2 = th3;
                    t9n.c(inputStream3);
                    throw th2;
                }
            } catch (IOException e4) {
                e2 = e4;
                inputStream2 = null;
            } catch (Throwable th4) {
                th2 = th4;
                t9n.c(inputStream3);
                throw th2;
            }
        } else {
            if (obj instanceof SongEntity) {
                SongEntity songEntity = (SongEntity) obj;
                try {
                    if (songEntity.getBuiltin() != 1) {
                        return BitmapFactory.decodeFile(songEntity.getIconPath());
                    }
                    try {
                        inputStream = aua.j.getAssets().open(((SongEntity) obj).getIconPath());
                        try {
                            decodeStream = BitmapFactory.decodeStream(inputStream);
                            t9n.c(inputStream);
                            return decodeStream;
                        } catch (IOException e5) {
                            e = e5;
                            kg8.l("ImageIconLoader", 3, "onThumbNailLoad, fail:" + e.getMessage(), null);
                            t9n.c(inputStream);
                            return null;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        inputStream = null;
                    } catch (Throwable th5) {
                        th = th5;
                        t9n.c(inputStream3);
                        throw th;
                    }
                } catch (Throwable th6) {
                    inputStream3 = aua;
                    th = th6;
                }
            }
            return null;
        }
    }
}
