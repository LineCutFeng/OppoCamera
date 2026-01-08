package com.oplus.gallery.videoeditorpage.resource.room;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.l43;
import com.oplus.aiunit.vision.n0l;
import com.oplus.aiunit.vision.rbn;
import com.oplus.aiunit.vision.u03;
import com.oplus.aiunit.vision.uum;
import com.oplus.aiunit.vision.wzl;
import com.oplus.aiunit.vision.yxl;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;

@Database(entities = {ThemeItem.class, MusicItem.class, VideoAudioItem.class, SongItem.class, CaptionStyleItem.class, CaptionFontItem.class, TextTranslateItem.class, TransitionItem.class}, exportSchema = false, version = 3)
/* loaded from: classes11.dex */
public abstract class VideoEditorSourceDatabase extends RoomDatabase {
    public abstract u03 c();

    public abstract l43 d();

    public abstract aed e();

    public abstract n0l f();

    public abstract yxl g();

    public abstract wzl h();

    public abstract uum i();

    public abstract rbn j();
}
