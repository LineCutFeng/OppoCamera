package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.oplus.aiunit.vision.xw1;
import com.oplus.gallery.basebiz.dfm.PluginName;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;

/* compiled from: ImageIconLoader.java */
/* loaded from: classes11.dex */
public final class zta extends xw1<Object> {
    public static volatile zta i;

    /* compiled from: ImageIconLoader.java */
    /* loaded from: classes11.dex */
    public static class a implements xw1.b<Object> {
        @Override // com.oplus.aiunit.vision.xw1.b
        public final void a() {
            kg8.l("ImageIconLoader", 3, "[recycleBitmap] this method is empty", null);
        }

        @Override // com.oplus.aiunit.vision.xw1.b
        public final Bitmap b(Object obj) {
            Bitmap bitmap;
            Context context = zt4.f13129a;
            if (obj instanceof MusicItem) {
                MusicItem musicItem = (MusicItem) obj;
                String thumbnailPath = musicItem.getThumbnailPath();
                if (!TextUtils.isEmpty(thumbnailPath) && (musicItem.isBuiltin() || musicItem.isDefaultIcon())) {
                    bitmap = p42.c(context, thumbnailPath, PluginName.VIDEO_EDITOR.getPluginName());
                } else if (musicItem.isNeedDownloadIcon() || TextUtils.isEmpty(musicItem.getThumbnailPath())) {
                    bitmap = BitmapFactory.decodeResource(context.getResources(), R$drawable.videoeditor_editor_ic_sticker_default_thumbnail);
                } else {
                    bitmap = BitmapFactory.decodeFile(musicItem.getThumbnailPath());
                }
            } else if (obj instanceof ThemeItem) {
                ThemeItem themeItem = (ThemeItem) obj;
                String thumbnailPath2 = themeItem.getThumbnailPath();
                if (!TextUtils.isEmpty(thumbnailPath2) && (themeItem.isBuiltin() || themeItem.isDefaultIcon())) {
                    bitmap = p42.c(context, thumbnailPath2, PluginName.VIDEO_EDITOR.getPluginName());
                } else if (themeItem.isNeedDownloadIcon() || TextUtils.isEmpty(themeItem.getThumbnailPath())) {
                    bitmap = BitmapFactory.decodeResource(context.getResources(), R$drawable.videoeditor_editor_ic_sticker_default_thumbnail);
                } else {
                    bitmap = BitmapFactory.decodeFile(themeItem.getThumbnailPath());
                }
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                return BitmapFactory.decodeResource(context.getResources(), R$drawable.videoeditor_editor_ic_sticker_default_thumbnail);
            }
            return bitmap;
        }
    }

    public static zta c() {
        if (i == null) {
            synchronized (zta.class) {
                if (i == null) {
                    i = new zta();
                }
            }
        }
        return i;
    }
}
